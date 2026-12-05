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
  acceptedAt?: string;
  completedAt?: string;
}

export class DispatchRoutingService {
  private readonly riders = new Map<RiderId, RiderProfile>();
  private readonly plansByOrder = new Map<ParentOrderId, DeliveryPlan>();
  private readonly assignments = new Map<AssignmentId, Assignment>();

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

  async createPlanAndOffer(parentOrderId: ParentOrderId): Promise<{ plan: DeliveryPlan; assignment: Assignment }> {
    const order = this.orderCore.getOrder(parentOrderId);
    const onlineRiders = Array.from(this.riders.values()).filter((r) => r.isOnline);
    if (onlineRiders.length === 0) {
      throw new DomainError("NO_RIDERS_AVAILABLE", "No online riders available", 503);
    }

    const activeMerchantOrders = order.merchantOrders.filter(
      (m) => m.status !== "REJECTED" && m.status !== "CANCELLED"
    );
    if (activeMerchantOrders.length === 0) {
      throw new DomainError("NO_ACTIVE_MERCHANTS", "No active merchant orders to dispatch", 409);
    }

    // Evaluate pickup sequence (for N=2, compare A->B->Drop vs B->A->Drop)
    let orderedMerchants = [...activeMerchantOrders];
    if (activeMerchantOrders.length === 2) {
      const [mA, mB] = activeMerchantOrders as [typeof activeMerchantOrders[0], typeof activeMerchantOrders[1]];
      const merchA = this.catalog.getMerchant(mA.merchantId);
      const merchB = this.catalog.getMerchant(mB.merchantId);
      const drop = { lat: order.deliveryAddressSnapshot.lat, lng: order.deliveryAddressSnapshot.lng };
      const riderPt = { lat: onlineRiders[0]!.lat, lng: onlineRiders[0]!.lng };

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
    }

    // Build 1..N pickup stops + 1 customer drop stop
    const stops: DeliveryStop[] = [];
    let totalDist = 0;
    let totalSec = 0;
    let prevLat = onlineRiders[0]!.lat;
    let prevLng = onlineRiders[0]!.lng;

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

    const rider = onlineRiders[0]!;
    const assignment: Assignment = {
      id: newId<AssignmentId>(),
      deliveryPlanId: plan.id,
      parentOrderId,
      riderId: rider.id,
      status: "OFFERED",
      offeredAt: new Date().toISOString()
    };
    this.assignments.set(assignment.id, assignment);

    return { plan, assignment };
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

  private getAssignment(id: AssignmentId): Assignment {
    const a = this.assignments.get(id);
    if (!a) throw new DomainError("ASSIGNMENT_NOT_FOUND", `Assignment ${id} not found`, 404);
    return a;
  }
}

