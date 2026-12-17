import { MapsAdapter } from "@instantcart/adapters";
import { CatalogService } from "@instantcart/catalog";
import { OrderCoreService } from "@instantcart/order-core";
import {
  ASSIGNMENT_TRANSITIONS,
  AssignmentId,
  AssignmentStatus,
  DeliveryPlanId,
  DeliveryStopId,
  DomainError,
  MerchantOrderId,
  ParentOrderId,
  RiderId,
  assertTransition,
  newId
} from "@instantcart/shared-kernel";

export interface RiderProfile {
  readonly id: RiderId;
  readonly name: string;
  isOnline: boolean;
  lat: number;
  lng: number;
  lastLocationAt: string;
}

export interface DeliveryStop {
  readonly id: DeliveryStopId;
  readonly sequenceIndex: number;
  readonly stopType: "PICKUP" | "DROP";
  readonly merchantOrderId?: MerchantOrderId;
  readonly label: string;
  readonly lat: number;
  readonly lng: number;
  status: "PENDING" | "ARRIVED" | "COMPLETED";
}

export interface DeliveryPlan {
  readonly id: DeliveryPlanId;
  readonly parentOrderId: ParentOrderId;
  readonly estimatedTotalSec: number;
  readonly estimatedDistanceMeters: number;
  readonly stops: DeliveryStop[];
}

export interface Assignment {
  readonly id: AssignmentId;
  readonly deliveryPlanId: DeliveryPlanId;
  readonly parentOrderId: ParentOrderId;
  readonly riderId: RiderId;
  status: AssignmentStatus;
  readonly offeredAt: string;
  readonly expiresAt: string;
  acceptedAt?: string;
  completedAt?: string;
  endReason?: string;
}

const OFFER_TTL_MS = 5 * 60 * 1000; // 5 minutes so multi-tab acceptance never expires prematurely

function haversineMeters(lat1: number, lng1: number, lat2: number, lng2: number): number {
  const R = 6371000;
  const toRad = (d: number) => (d * Math.PI) / 180;
  const dLat = toRad(lat2 - lat1);
  const dLng = toRad(lng2 - lng1);
  const a =
    Math.sin(dLat / 2) ** 2 +
    Math.cos(toRad(lat1)) * Math.cos(toRad(lat2)) * Math.sin(dLng / 2) ** 2;
  return 2 * R * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
}

export class DispatchRoutingService {
  private readonly riders = new Map<RiderId, RiderProfile>();
  private readonly plansByOrder = new Map<ParentOrderId, DeliveryPlan>();
  private readonly assignments = new Map<AssignmentId, Assignment>();
  private readonly excludedRidersByOrder = new Map<ParentOrderId, Set<RiderId>>();

  constructor(
    private readonly catalog: CatalogService,
    private readonly orderCore: OrderCoreService,
    private readonly maps: MapsAdapter
  ) {}

  registerRider(rider: RiderProfile): void {
    this.riders.set(rider.id, { ...rider });
  }

  updateRiderStatus(riderId: RiderId, isOnline: boolean, lat?: number, lng?: number): RiderProfile {
    const rider = this.riders.get(riderId);
    if (!rider) {
      throw new DomainError("RIDER_NOT_FOUND", `Rider ${riderId} not found`, 404);
    }
    rider.isOnline = isOnline;
    if (lat !== undefined) rider.lat = lat;
    if (lng !== undefined) rider.lng = lng;
    rider.lastLocationAt = new Date().toISOString();
    return rider;
  }

  getRider(riderId: RiderId): RiderProfile | undefined {
    return this.riders.get(riderId);
  }

  listRiders(): RiderProfile[] {
    return Array.from(this.riders.values());
  }

  private isRiderBusy(riderId: RiderId): boolean {
    for (const a of this.assignments.values()) {
      if (
        a.riderId === riderId &&
        (a.status === "OFFERED" || a.status === "ACCEPTED" || a.status === "ACTIVE")
      ) {
        return true;
      }
    }
    return false;
  }

  private pickNearestAvailableRider(
    targetLat: number,
    targetLng: number,
    excluded: ReadonlySet<RiderId>
  ): RiderProfile {
    const onlineFree = Array.from(this.riders.values()).filter(
      (r) => r.isOnline && !this.isRiderBusy(r.id)
    );
    const unexcluded = onlineFree.filter((r) => !excluded.has(r.id));
    const candidates = unexcluded.length > 0 ? unexcluded : onlineFree;
    if (candidates.length === 0) {
      throw new DomainError("NO_RIDERS_AVAILABLE", "No online riders available", 503);
    }
    candidates.sort(
      (a, b) =>
        haversineMeters(a.lat, a.lng, targetLat, targetLng) -
        haversineMeters(b.lat, b.lng, targetLat, targetLng)
    );
    return candidates[0]!;
  }

  async createPlanAndOffer(
    parentOrderId: ParentOrderId,
    preferredRiderId?: RiderId
  ): Promise<{ plan: DeliveryPlan; assignment: Assignment }> {
    const order = this.orderCore.getOrder(parentOrderId);
    const activeMerchantOrders = order.merchantOrders.filter(
      (m) => m.status !== "REJECTED" && m.status !== "CANCELLED"
    );
    if (activeMerchantOrders.length === 0) {
      throw new DomainError("NO_ACTIVE_MERCHANTS", "No active merchant orders to dispatch", 409);
    }

    const firstMerchant = this.catalog.getMerchant(activeMerchantOrders[0]!.merchantId);
    const excluded = this.excludedRidersByOrder.get(parentOrderId) ?? new Set<RiderId>();
    const rider = preferredRiderId
      ? (() => {
          const found = this.riders.get(preferredRiderId);
          if (!found) {
            throw new DomainError("RIDER_NOT_FOUND", `Rider ${preferredRiderId} not found`, 404);
          }
          if (!found.isOnline) {
            throw new DomainError("RIDER_OFFLINE", `Rider ${found.name} is currently offline`, 409);
          }
          return found;
        })()
      : this.pickNearestAvailableRider(firstMerchant.lat, firstMerchant.lng, excluded);

    // If a seeded demo rider is in another city (> 25 km away), place them ~500m from the first pickup
    // so route distances and ETAs stay local to the customer's city.
    if (haversineMeters(rider.lat, rider.lng, firstMerchant.lat, firstMerchant.lng) > 25_000) {
      rider.lat = Number((firstMerchant.lat + 0.004).toFixed(6));
      rider.lng = Number((firstMerchant.lng + 0.004).toFixed(6));
      rider.lastLocationAt = new Date().toISOString();
    }

    // Evaluate pickup sequence (for N=2 compare A->B->Drop vs B->A->Drop; for N>2 greedy nearest-neighbor from rider)
    let orderedMerchants = [...activeMerchantOrders];
    if (activeMerchantOrders.length === 2) {
      const [mA, mB] = activeMerchantOrders as [typeof activeMerchantOrders[0], typeof activeMerchantOrders[1]];
      const merchA = this.catalog.getMerchant(mA.merchantId);
      const merchB = this.catalog.getMerchant(mB.merchantId);
      const drop = { lat: order.deliveryAddressSnapshot.lat, lng: order.deliveryAddressSnapshot.lng };
      const riderPt = { lat: rider.lat, lng: rider.lng };

      const abCost =
        (await this.maps.estimateRoute(riderPt, merchA)).durationSeconds +
        (await this.maps.estimateRoute(merchA, merchB)).durationSeconds +
        (await this.maps.estimateRoute(merchB, drop)).durationSeconds;

      const baCost =
        (await this.maps.estimateRoute(riderPt, merchB)).durationSeconds +
        (await this.maps.estimateRoute(merchB, merchA)).durationSeconds +
        (await this.maps.estimateRoute(merchA, drop)).durationSeconds;

      if (baCost < abCost) {
        orderedMerchants = [mB, mA];
      }
    } else if (activeMerchantOrders.length > 2) {
      const remaining = [...activeMerchantOrders];
      const sorted: typeof activeMerchantOrders = [];
      let curLat = rider.lat;
      let curLng = rider.lng;
      while (remaining.length > 0) {
        let bestIdx = 0;
        let bestDist = Number.POSITIVE_INFINITY;
        for (let i = 0; i < remaining.length; i++) {
          const m = this.catalog.getMerchant(remaining[i]!.merchantId);
          const d = haversineMeters(curLat, curLng, m.lat, m.lng);
          if (d < bestDist) {
            bestDist = d;
            bestIdx = i;
          }
        }
        const picked = remaining.splice(bestIdx, 1)[0]!;
        const pm = this.catalog.getMerchant(picked.merchantId);
        curLat = pm.lat;
        curLng = pm.lng;
        sorted.push(picked);
      }
      orderedMerchants = sorted;
    }

    // Build 1..N pickup stops + 1 customer drop stop
    const stops: DeliveryStop[] = [];
    let totalDist = 0;
    let totalSec = 0;
    let prevLat = rider.lat;
    let prevLng = rider.lng;

    for (let i = 0; i < orderedMerchants.length; i++) {
      const mo = orderedMerchants[i]!;
      const m = this.catalog.getMerchant(mo.merchantId);
      const leg = await this.maps.estimateRoute({ lat: prevLat, lng: prevLng }, { lat: m.lat, lng: m.lng });
      totalDist += leg.distanceMeters;
      totalSec += leg.durationSeconds;
      prevLat = m.lat;
      prevLng = m.lng;

      stops.push({
        id: newId<DeliveryStopId>(),
        sequenceIndex: i,
        stopType: "PICKUP",
        merchantOrderId: mo.id,
        label: m.name,
        lat: m.lat,
        lng: m.lng,
        status: "PENDING"
      });
    }

    const dropLeg = await this.maps.estimateRoute(
      { lat: prevLat, lng: prevLng },
      { lat: order.deliveryAddressSnapshot.lat, lng: order.deliveryAddressSnapshot.lng }
    );
    totalDist += dropLeg.distanceMeters;
    totalSec += dropLeg.durationSeconds;

    stops.push({
      id: newId<DeliveryStopId>(),
      sequenceIndex: stops.length,
      stopType: "DROP",
      label: order.deliveryAddressSnapshot.formattedAddress,
      lat: order.deliveryAddressSnapshot.lat,
      lng: order.deliveryAddressSnapshot.lng,
      status: "PENDING"
    });

    const plan: DeliveryPlan = {
      id: newId<DeliveryPlanId>(),
      parentOrderId,
      estimatedTotalSec: totalSec,
      estimatedDistanceMeters: totalDist,
      stops
    };
    this.plansByOrder.set(parentOrderId, plan);

    const now = Date.now();
    const assignment: Assignment = {
      id: newId<AssignmentId>(),
      deliveryPlanId: plan.id,
      parentOrderId,
      riderId: rider.id,
      status: "OFFERED",
      offeredAt: new Date(now).toISOString(),
      expiresAt: new Date(now + OFFER_TTL_MS).toISOString()
    };
    this.assignments.set(assignment.id, assignment);

    return { plan, assignment };
  }

  async declineOrTimeoutAssignment(
    assignmentId: AssignmentId,
    riderId: RiderId,
    reason: "DECLINED" | "TIMED_OUT" = "DECLINED"
  ): Promise<{ previous: Assignment; next?: { plan: DeliveryPlan; assignment: Assignment } }> {
    const a = this.getAssignment(assignmentId);
    if (a.riderId !== riderId) {
      throw new DomainError("FORBIDDEN", "Assignment belongs to another rider", 403);
    }
    assertTransition("Assignment", ASSIGNMENT_TRANSITIONS, a.status, reason);
    a.status = reason;
    a.endReason = reason;

    let excluded = this.excludedRidersByOrder.get(a.parentOrderId);
    if (!excluded) {
      excluded = new Set<RiderId>();
      this.excludedRidersByOrder.set(a.parentOrderId, excluded);
    }
    excluded.add(riderId);

    try {
      const next = await this.createPlanAndOffer(a.parentOrderId);
      return { previous: a, next };
    } catch {
      return { previous: a };
    }
  }

  async expireTimedOutOffers(): Promise<number> {
    const now = Date.now();
    let cascaded = 0;
    for (const a of Array.from(this.assignments.values())) {
      if (a.status === "OFFERED" && Date.parse(a.expiresAt) <= now) {
        await this.declineOrTimeoutAssignment(a.id, a.riderId, "TIMED_OUT");
        cascaded++;
      }
    }
    return cascaded;
  }

  acceptAssignment(assignmentId: AssignmentId, riderId: RiderId): Assignment {
    const a = this.getAssignment(assignmentId);
    if (a.riderId !== riderId) {
      throw new DomainError("FORBIDDEN", "Assignment belongs to another rider", 403);
    }
    assertTransition("Assignment", ASSIGNMENT_TRANSITIONS, a.status, "ACCEPTED");
    a.status = "ACCEPTED";
    a.acceptedAt = new Date().toISOString();

    assertTransition("Assignment", ASSIGNMENT_TRANSITIONS, a.status, "ACTIVE");
    a.status = "ACTIVE";
    return a;
  }

  arriveAtStop(assignmentId: AssignmentId, stopId: DeliveryStopId, riderId: RiderId): DeliveryPlan {
    const a = this.getAssignment(assignmentId);
    if (a.riderId !== riderId) {
      throw new DomainError("FORBIDDEN", "Assignment belongs to another rider", 403);
    }
    const plan = this.plansByOrder.get(a.parentOrderId);
    if (!plan) throw new DomainError("PLAN_NOT_FOUND", "DeliveryPlan not found", 404);
    const stop = plan.stops.find((s) => s.id === stopId);
    if (!stop) throw new DomainError("STOP_NOT_FOUND", "DeliveryStop not found", 404);
    if (stop.status === "PENDING") {
      stop.status = "ARRIVED";
    }
    const rider = this.riders.get(riderId);
    if (rider) {
      rider.lat = stop.lat;
      rider.lng = stop.lng;
      rider.lastLocationAt = new Date().toISOString();
    }
    return plan;
  }

  simulateRiderStep(assignmentId: AssignmentId, riderId: RiderId): { rider: RiderProfile; nextStop?: DeliveryStop } {
    const a = this.getAssignment(assignmentId);
    if (a.riderId !== riderId) {
      throw new DomainError("FORBIDDEN", "Assignment belongs to another rider", 403);
    }
    const rider = this.riders.get(riderId);
    if (!rider) throw new DomainError("RIDER_NOT_FOUND", "Rider not found", 404);
    const plan = this.plansByOrder.get(a.parentOrderId);
    if (!plan) throw new DomainError("PLAN_NOT_FOUND", "DeliveryPlan not found", 404);

    const nextStop = plan.stops.find((s) => s.status !== "COMPLETED");
    if (!nextStop) return { rider };

    const dist = haversineMeters(rider.lat, rider.lng, nextStop.lat, nextStop.lng);
    if (dist <= 120) {
      rider.lat = nextStop.lat;
      rider.lng = nextStop.lng;
      if (nextStop.status === "PENDING") nextStop.status = "ARRIVED";
    } else {
      // Advance 35% closer toward the next stop
      rider.lat = rider.lat + (nextStop.lat - rider.lat) * 0.35;
      rider.lng = rider.lng + (nextStop.lng - rider.lng) * 0.35;
    }
    rider.lastLocationAt = new Date().toISOString();
    return { rider, nextStop };
  }

  async confirmPickup(assignmentId: AssignmentId, merchantOrderId: MerchantOrderId): Promise<DeliveryPlan> {
    const a = this.getAssignment(assignmentId);
    const plan = this.plansByOrder.get(a.parentOrderId);
    if (!plan) throw new DomainError("PLAN_NOT_FOUND", "DeliveryPlan not found", 404);

    await this.orderCore.merchantUpdateStatus(a.parentOrderId, merchantOrderId, "PICKED_UP");
    const stop = plan.stops.find((s) => s.stopType === "PICKUP" && s.merchantOrderId === merchantOrderId);
    if (stop) stop.status = "COMPLETED";
    return plan;
  }

  async confirmDrop(assignmentId: AssignmentId): Promise<{ plan: DeliveryPlan; assignment: Assignment }> {
    const a = this.getAssignment(assignmentId);
    const plan = this.plansByOrder.get(a.parentOrderId);
    if (!plan) throw new DomainError("PLAN_NOT_FOUND", "DeliveryPlan not found", 404);

    const order = this.orderCore.getOrder(a.parentOrderId);
    for (const mo of order.merchantOrders) {
      if (mo.status === "REJECTED" || mo.status === "CANCELLED") continue;
      await this.orderCore.merchantUpdateStatus(a.parentOrderId, mo.id, "COMPLETED");
    }

    const dropStop = plan.stops.find((s) => s.stopType === "DROP");
    if (dropStop) dropStop.status = "COMPLETED";

    assertTransition("Assignment", ASSIGNMENT_TRANSITIONS, a.status, "COMPLETED");
    a.status = "COMPLETED";
    a.completedAt = new Date().toISOString();
    return { plan, assignment: a };
  }

  getPlanForOrder(parentOrderId: ParentOrderId): DeliveryPlan | undefined {
    return this.plansByOrder.get(parentOrderId);
  }

  getActiveAssignmentForOrder(parentOrderId: ParentOrderId): Assignment | undefined {
    const list = Array.from(this.assignments.values()).filter((a) => a.parentOrderId === parentOrderId);
    return (
      list.find((a) => a.status === "ACTIVE" || a.status === "ACCEPTED" || a.status === "OFFERED") ??
      list[list.length - 1]
    );
  }

  getRiderAssignments(riderId: RiderId): Array<{ assignment: Assignment; plan?: DeliveryPlan }> {
    return Array.from(this.assignments.values())
      .filter((a) => a.riderId === riderId)
      .sort((a, b) => Date.parse(b.offeredAt) - Date.parse(a.offeredAt))
      .map((assignment) => ({
        assignment,
        plan: this.plansByOrder.get(assignment.parentOrderId)
      }));
  }

  private getAssignment(id: AssignmentId): Assignment {
    const a = this.assignments.get(id);
    if (!a) throw new DomainError("ASSIGNMENT_NOT_FOUND", `Assignment ${id} not found`, 404);
    return a;
  }
}

