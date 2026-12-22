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
  MerchantId,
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
  private kitchenReadyAtLookup?: (parentOrderId: ParentOrderId, merchantOrderId: MerchantOrderId) => string | undefined;

  constructor(
    private readonly catalog: CatalogService,
    private readonly orderCore: OrderCoreService,
    private readonly maps: MapsAdapter
  ) { }

  setKitchenReadyAtLookup(
    lookup: (parentOrderId: ParentOrderId, merchantOrderId: MerchantOrderId) => string | undefined
  ): void {
    this.kitchenReadyAtLookup = lookup;
  }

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

  private getMerchantReadyTimeMs(
    parentOrderId: ParentOrderId,
    mo: { id: MerchantOrderId; merchantId: MerchantId; status: string; estimatedPrepSec: number },
    nowMs: number
  ): number {
    if (mo.status === "READY_FOR_PICKUP" || mo.status === "PICKED_UP" || mo.status === "COMPLETED") {
      return nowMs;
    }
    const scheduledIso = this.kitchenReadyAtLookup?.(parentOrderId, mo.id);
    if (scheduledIso) {
      const parsed = Date.parse(scheduledIso);
      if (!Number.isNaN(parsed)) return parsed;
    }
    const merchant = this.catalog.getMerchant(mo.merchantId);
    return nowMs + (mo.estimatedPrepSec + (merchant.busyPrepBoostSec ?? 0)) * 1000;
  }

  private async orderMerchantsByMinCompletionTime<
    T extends { id: MerchantOrderId; merchantId: MerchantId; status: string; estimatedPrepSec: number }
  >(
    parentOrderId: ParentOrderId,
    startPt: { lat: number; lng: number },
    merchants: readonly T[],
    dropPt: { lat: number; lng: number },
    nowMs: number
  ): Promise<T[]> {
    if (merchants.length <= 1) return [...merchants];

    const routeCache = new Map<string, { durationSeconds: number; distanceMeters: number }>();
    const leg = async (a: { lat: number; lng: number }, b: { lat: number; lng: number }) => {
      const key = `${a.lat},${a.lng}->${b.lat},${b.lng}`;
      const hit = routeCache.get(key);
      if (hit) return hit;
      const res = await this.maps.estimateRoute(a, b);
      routeCache.set(key, res);
      return res;
    };

    const scoreSequence = async (seq: readonly T[]): Promise<number> => {
      let curPt = startPt;
      let curMs = nowMs;
      for (const mo of seq) {
        const m = this.catalog.getMerchant(mo.merchantId);
        const l = await leg(curPt, m);
        const arrivalMs = curMs + l.durationSeconds * 1000;
        const readyMs = this.getMerchantReadyTimeMs(parentOrderId, mo, nowMs);
        curMs = Math.max(arrivalMs, readyMs);
        curPt = m;
      }
      const dropLeg = await leg(curPt, dropPt);
      return curMs + dropLeg.durationSeconds * 1000;
    };

    if (merchants.length <= 4) {
      const perms: T[][] = [];
      const permute = (arr: T[], idx: number) => {
        if (idx === arr.length - 1) {
          perms.push([...arr]);
          return;
        }
        for (let i = idx; i < arr.length; i++) {
          [arr[idx], arr[i]] = [arr[i]!, arr[idx]!];
          permute(arr, idx + 1);
          [arr[idx], arr[i]] = [arr[i]!, arr[idx]!];
        }
      };
      permute([...merchants], 0);

      let bestSeq = perms[0]!;
      let bestFinish = Number.POSITIVE_INFINITY;
      for (const seq of perms) {
        const finish = await scoreSequence(seq);
        if (finish < bestFinish) {
          bestFinish = finish;
          bestSeq = seq;
        }
      }
      return bestSeq;
    }

    // Greedy earliest-departure for N > 4
    const remaining = [...merchants];
    const ordered: T[] = [];
    let curPt = startPt;
    let curMs = nowMs;
    while (remaining.length > 0) {
      let bestIdx = 0;
      let bestDepart = Number.POSITIVE_INFINITY;
      for (let i = 0; i < remaining.length; i++) {
        const mo = remaining[i]!;
        const m = this.catalog.getMerchant(mo.merchantId);
        const l = await leg(curPt, m);
        const departMs = Math.max(curMs + l.durationSeconds * 1000, this.getMerchantReadyTimeMs(parentOrderId, mo, nowMs));
        if (departMs < bestDepart) {
          bestDepart = departMs;
          bestIdx = i;
        }
      }
      const chosen = remaining.splice(bestIdx, 1)[0]!;
      curPt = this.catalog.getMerchant(chosen.merchantId);
      curMs = bestDepart;
      ordered.push(chosen);
    }
    return ordered;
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

    const nowMs = Date.now();
    const earliestMo = [...activeMerchantOrders].sort(
      (a, b) => this.getMerchantReadyTimeMs(parentOrderId, a, nowMs) - this.getMerchantReadyTimeMs(parentOrderId, b, nowMs)
    )[0]!;
    const firstMerchant = this.catalog.getMerchant(earliestMo.merchantId);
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

    const dropPt = { lat: order.deliveryAddressSnapshot.lat, lng: order.deliveryAddressSnapshot.lng };
    const orderedMerchants = await this.orderMerchantsByMinCompletionTime(
      parentOrderId,
      { lat: rider.lat, lng: rider.lng },
      activeMerchantOrders,
      dropPt,
      nowMs
    );

    // Build 1..N pickup stops + 1 customer drop stop
    const stops: DeliveryStop[] = [];
    let totalDist = 0;
    let curMs = nowMs;
    let prevLat = rider.lat;
    let prevLng = rider.lng;

    for (let i = 0; i < orderedMerchants.length; i++) {
      const mo = orderedMerchants[i]!;
      const m = this.catalog.getMerchant(mo.merchantId);
      const leg = await this.maps.estimateRoute({ lat: prevLat, lng: prevLng }, { lat: m.lat, lng: m.lng });
      totalDist += leg.distanceMeters;
      curMs = Math.max(curMs + leg.durationSeconds * 1000, this.getMerchantReadyTimeMs(parentOrderId, mo, nowMs));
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

    const dropLeg = await this.maps.estimateRoute({ lat: prevLat, lng: prevLng }, dropPt);
    totalDist += dropLeg.distanceMeters;
    curMs += dropLeg.durationSeconds * 1000;
    const totalSec = Math.max(60, Math.round((curMs - nowMs) / 1000));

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

    const stop = plan.stops.find((s) => s.stopType === "PICKUP" && s.merchantOrderId === merchantOrderId);
    const order = this.orderCore.getOrder(a.parentOrderId);
    const mo = order.merchantOrders.find((m) => m.id === merchantOrderId);
    if (mo && (mo.status === "PICKED_UP" || mo.status === "COMPLETED")) {
      if (stop) stop.status = "COMPLETED";
      return plan;
    }

    await this.orderCore.merchantUpdateStatus(a.parentOrderId, merchantOrderId, "PICKED_UP");
    if (stop) stop.status = "COMPLETED";
    return plan;
  }

  async confirmDrop(assignmentId: AssignmentId): Promise<{ plan: DeliveryPlan; assignment: Assignment }> {
    const a = this.getAssignment(assignmentId);
    const plan = this.plansByOrder.get(a.parentOrderId);
    if (!plan) throw new DomainError("PLAN_NOT_FOUND", "DeliveryPlan not found", 404);

    if (a.status === "COMPLETED") {
      return { plan, assignment: a };
    }

    const order = this.orderCore.getOrder(a.parentOrderId);
    for (const mo of order.merchantOrders) {
      if (mo.status === "REJECTED" || mo.status === "CANCELLED" || mo.status === "COMPLETED") continue;
      await this.orderCore.merchantUpdateStatus(a.parentOrderId, mo.id, "COMPLETED");
    }

    const dropStop = plan.stops.find((s) => s.stopType === "DROP");
    if (dropStop) dropStop.status = "COMPLETED";

    assertTransition("Assignment", ASSIGNMENT_TRANSITIONS, a.status, "COMPLETED");
    a.status = "COMPLETED";
    a.completedAt = new Date().toISOString();
    return { plan, assignment: a };
  }

  async resequencePendingStops(parentOrderId: ParentOrderId): Promise<DeliveryPlan | undefined> {
    const plan = this.plansByOrder.get(parentOrderId);
    if (!plan) return undefined;
    const order = this.orderCore.getOrder(parentOrderId);
    const activeAssign = this.getActiveAssignmentForOrder(parentOrderId);
    const rider = activeAssign ? this.riders.get(activeAssign.riderId) : undefined;
    const startPt = rider
      ? { lat: rider.lat, lng: rider.lng }
      : { lat: plan.stops[0]?.lat ?? 12.935, lng: plan.stops[0]?.lng ?? 77.624 };

    const fixedPickups = plan.stops.filter((s) => s.stopType === "PICKUP" && s.status !== "PENDING");
    const pendingPickups = plan.stops.filter((s) => s.stopType === "PICKUP" && s.status === "PENDING");
    const dropStop = plan.stops.find((s) => s.stopType === "DROP");

    const pendingMos = pendingPickups
      .map((s) => order.merchantOrders.find((mo) => mo.id === s.merchantOrderId))
      .filter((mo): mo is NonNullable<typeof mo> => Boolean(mo && mo.status !== "REJECTED" && mo.status !== "CANCELLED"));

    const dropPt = dropStop
      ? { lat: dropStop.lat, lng: dropStop.lng }
      : { lat: order.deliveryAddressSnapshot.lat, lng: order.deliveryAddressSnapshot.lng };

    const orderedPendingMos = await this.orderMerchantsByMinCompletionTime(
      parentOrderId,
      startPt,
      pendingMos,
      dropPt,
      Date.now()
    );

    const reorderedPendingStops = orderedPendingMos
      .map((mo) => pendingPickups.find((s) => s.merchantOrderId === mo.id))
      .filter((s): s is DeliveryStop => Boolean(s));

    const nextStops: DeliveryStop[] = [
      ...fixedPickups,
      ...reorderedPendingStops,
      ...(dropStop ? [dropStop] : [])
    ].map((s, idx) => ({ ...s, sequenceIndex: idx }));

    plan.stops.splice(0, plan.stops.length, ...nextStops);
    return plan;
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

