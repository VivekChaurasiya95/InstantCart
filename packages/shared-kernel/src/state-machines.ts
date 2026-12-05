import { DomainError } from "./result.js";

/**
 * Four decoupled state machines per docs/08 and docs/18:
 * 1. ParentOrderStatus
 * 2. MerchantOrderStatus
 * 3. PaymentIntentStatus
 * 4. AssignmentStatus
 */

export type ParentOrderStatus =
  | "CREATED"
  | "VALIDATED"
  | "PAYMENT_PENDING"
  | "CONFIRMED"
  | "IN_FULFILLMENT"
  | "OUT_FOR_DELIVERY"
  | "DELIVERED"
  | "AWAITING_CUSTOMER_CONSENT"
  | "PARTIALLY_FULFILLED"
  | "SPLIT_FULFILLMENT"
  | "CANCELLED"
  | "FAILED";

export type MerchantOrderStatus =
  | "CREATED"
  | "RESERVED"
  | "AWAITING_ACCEPTANCE"
  | "SCHEDULED_HOLD"
  | "READY_TO_PREP"
  | "PREPARING"
  | "PACKING"
  | "READY_FOR_PICKUP"
  | "PICKED_UP"
  | "COMPLETED"
  | "REJECTED"
  | "RESERVATION_EXPIRED"
  | "DELAYED"
  | "CANCELLED"
  | "UNABLE_TO_FULFILL";

export type PaymentIntentStatus =
  | "INITIATED"
  | "AUTHORIZED"
  | "CAPTURED"
  | "PARTIALLY_CAPTURED"
  | "SETTLED"
  | "FAILED"
  | "VOIDED"
  | "REFUND_PENDING"
  | "PARTIALLY_REFUNDED"
  | "REFUNDED";

export type AssignmentStatus =
  | "PROPOSED"
  | "OFFERED"
  | "ACCEPTED"
  | "ACTIVE"
  | "COMPLETED"
  | "DECLINED"
  | "TIMED_OUT"
  | "REASSIGNED"
  | "CANCELLED"
  | "FAILED";

export const PARENT_ORDER_TRANSITIONS: Record<ParentOrderStatus, readonly ParentOrderStatus[]> = {
  CREATED: ["VALIDATED", "CANCELLED", "FAILED"],
  VALIDATED: ["PAYMENT_PENDING", "CANCELLED", "FAILED"],
  PAYMENT_PENDING: ["CONFIRMED", "CANCELLED", "FAILED"],
  CONFIRMED: ["IN_FULFILLMENT", "AWAITING_CUSTOMER_CONSENT", "CANCELLED", "FAILED"],
  IN_FULFILLMENT: [
    "OUT_FOR_DELIVERY",
    "AWAITING_CUSTOMER_CONSENT",
    "SPLIT_FULFILLMENT",
    "PARTIALLY_FULFILLED",
    "CANCELLED",
    "FAILED"
  ],
  AWAITING_CUSTOMER_CONSENT: ["IN_FULFILLMENT", "SPLIT_FULFILLMENT", "PARTIALLY_FULFILLED", "CANCELLED"],
  SPLIT_FULFILLMENT: ["OUT_FOR_DELIVERY", "PARTIALLY_FULFILLED", "DELIVERED", "CANCELLED"],
  OUT_FOR_DELIVERY: ["DELIVERED", "PARTIALLY_FULFILLED", "CANCELLED", "FAILED"],
  PARTIALLY_FULFILLED: ["DELIVERED", "CANCELLED"],
  DELIVERED: [],
  CANCELLED: [],
  FAILED: []
};

export const MERCHANT_ORDER_TRANSITIONS: Record<MerchantOrderStatus, readonly MerchantOrderStatus[]> = {
  CREATED: ["RESERVED", "CANCELLED"],
  RESERVED: ["AWAITING_ACCEPTANCE", "RESERVATION_EXPIRED", "CANCELLED"],
  AWAITING_ACCEPTANCE: ["SCHEDULED_HOLD", "READY_TO_PREP", "REJECTED", "CANCELLED"],
  SCHEDULED_HOLD: ["READY_TO_PREP", "DELAYED", "CANCELLED", "UNABLE_TO_FULFILL"],
  READY_TO_PREP: ["PREPARING", "DELAYED", "CANCELLED", "UNABLE_TO_FULFILL"],
  PREPARING: ["PACKING", "READY_FOR_PICKUP", "DELAYED", "CANCELLED", "UNABLE_TO_FULFILL"],
  PACKING: ["READY_FOR_PICKUP", "DELAYED", "CANCELLED", "UNABLE_TO_FULFILL"],
  DELAYED: ["PREPARING", "PACKING", "READY_FOR_PICKUP", "CANCELLED", "UNABLE_TO_FULFILL"],
  READY_FOR_PICKUP: ["PICKED_UP", "CANCELLED", "UNABLE_TO_FULFILL"],
  PICKED_UP: ["COMPLETED", "UNABLE_TO_FULFILL"],
  COMPLETED: [],
  REJECTED: [],
  RESERVATION_EXPIRED: [],
  CANCELLED: [],
  UNABLE_TO_FULFILL: []
};

export const PAYMENT_INTENT_TRANSITIONS: Record<PaymentIntentStatus, readonly PaymentIntentStatus[]> = {
  INITIATED: ["AUTHORIZED", "CAPTURED", "FAILED", "VOIDED"],
  AUTHORIZED: ["CAPTURED", "PARTIALLY_CAPTURED", "VOIDED", "FAILED"],
  CAPTURED: ["SETTLED", "REFUND_PENDING", "PARTIALLY_REFUNDED", "REFUNDED"],
  PARTIALLY_CAPTURED: ["SETTLED", "REFUND_PENDING", "PARTIALLY_REFUNDED", "REFUNDED"],
  SETTLED: ["REFUND_PENDING", "PARTIALLY_REFUNDED", "REFUNDED"],
  REFUND_PENDING: ["PARTIALLY_REFUNDED", "REFUNDED", "FAILED"],
  PARTIALLY_REFUNDED: ["REFUND_PENDING", "REFUNDED"],
  REFUNDED: [],
  VOIDED: [],
  FAILED: []
};

export const ASSIGNMENT_TRANSITIONS: Record<AssignmentStatus, readonly AssignmentStatus[]> = {
  PROPOSED: ["OFFERED", "CANCELLED"],
  OFFERED: ["ACCEPTED", "DECLINED", "TIMED_OUT", "CANCELLED"],
  ACCEPTED: ["ACTIVE", "REASSIGNED", "CANCELLED", "FAILED"],
  ACTIVE: ["COMPLETED", "REASSIGNED", "CANCELLED", "FAILED"],
  COMPLETED: [],
  DECLINED: [],
  TIMED_OUT: [],
  REASSIGNED: [],
  CANCELLED: [],
  FAILED: []
};

export function canTransition<S extends string>(
  table: Record<S, readonly S[]>,
  from: S,
  to: S
): boolean {
  return table[from].includes(to);
}

export function assertTransition<S extends string>(
  machineName: string,
  table: Record<S, readonly S[]>,
  from: S,
  to: S
): void {
  if (!canTransition(table, from, to)) {
    throw new DomainError(
      "INVALID_STATE_TRANSITION",
      `${machineName} cannot transition from ${from} to ${to}`,
      409,
      { machineName, from, to }
    );
  }
}

/**
 * Domain invariant (docs/18 §3):
 * When a ParentOrder has 1 MerchantOrder, kitchen-orchestration bypasses SCHEDULED_HOLD -> READY_TO_PREP.
 */
export function resolvePostAcceptanceMerchantStatus(merchantOrderCount: number): MerchantOrderStatus {
  if (merchantOrderCount < 1) {
    throw new DomainError("INVALID_ORDER_COUNT", "ParentOrder must have at least 1 MerchantOrder", 400);
  }
  return merchantOrderCount === 1 ? "READY_TO_PREP" : "SCHEDULED_HOLD";
}

/**
 * Domain invariant (docs/18 §3):
 * MerchantOrder cannot transition to PICKED_UP unless READY_FOR_PICKUP (or an audited Ops override exists).
 */
export function assertMerchantPickupAllowed(
  currentStatus: MerchantOrderStatus,
  hasAuditedOpsOverride = false
): void {
  if (currentStatus !== "READY_FOR_PICKUP" && !hasAuditedOpsOverride) {
    throw new DomainError(
      "PICKUP_PRECONDITION_FAILED",
      `Cannot mark PICKED_UP from ${currentStatus} without READY_FOR_PICKUP or audited Ops override`,
      409,
      { currentStatus }
    );
  }
}

