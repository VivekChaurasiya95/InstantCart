import { randomUUID } from "node:crypto";
import { DispatchRoutingService } from "@instantcart/dispatch-routing";
import { OrderCoreService } from "@instantcart/order-core";
import { PolicyService } from "@instantcart/policy-config";
import {
  CorrelationContext,
  DomainError,
  MerchantOrderId,
  PARENT_ORDER_TRANSITIONS,
  ParentOrderId,
  assertTransition
} from "@instantcart/shared-kernel";

export type RecoveryStrategy =
  | "WAIT_AND_BUNDLE"
  | "SPLIT_DELIVERY"
  | "REQUEST_CUSTOMER_CONSENT"
  | "CANCEL_DELAYED_MERCHANT";

export interface RecoveryCase {
  readonly id: string;
  readonly parentOrderId: ParentOrderId;
  readonly delayedMerchantOrderId: MerchantOrderId;
  readonly triggerType: "SEVERE_KITCHEN_DELAY" | "HOLDING_TIME_BREACH" | "RIDER_NO_SHOW";
  readonly projectedHoldSeconds: number;
  readonly maxHoldingSeconds: number;
  readonly recommendedStrategy: RecoveryStrategy;
  chosenStrategy?: RecoveryStrategy;
  overrideBy?: string;
  overrideReason?: string;
  status: "OPEN" | "EXECUTED" | "OVERRIDDEN";
  readonly createdAt: string;
}

export interface RecoveryAuditEntry {
  readonly id: string;
  readonly recoveryCaseId: string;
  readonly actorId: string;
  readonly action: string;
  readonly recommendedStrategy: RecoveryStrategy;
  readonly chosenStrategy: RecoveryStrategy;
  readonly reason: string;
  readonly correlationId: string;
  readonly createdAt: string;
}

export class RecoveryService {
  private readonly cases = new Map<string, RecoveryCase>();
  private readonly audits: RecoveryAuditEntry[] = [];

  constructor(
    private readonly orderCore: OrderCoreService,
    private readonly dispatch: DispatchRoutingService,
    private readonly policies: PolicyService
  ) {}

  /**
   * Contextual split-delivery evaluator:
   * Compares projected holding-time decay of an already-ready/picked-up merchant
   * against the configurable `instantcart.max_food_holding_seconds` ceiling.
   */
  async evaluateDelay(input: {
    parentOrderId: ParentOrderId;
    delayedMerchantOrderId: MerchantOrderId;
    additionalDelaySeconds: number;
    triggerType?: RecoveryCase["triggerType"];
  }): Promise<RecoveryCase> {
    const order = this.orderCore.getOrder(input.parentOrderId);
    const delayedMo = order.merchantOrders.find((m) => m.id === input.delayedMerchantOrderId);
    if (!delayedMo) {
      throw new DomainError("MERCHANT_ORDER_NOT_FOUND", "Delayed MerchantOrder not found", 404);
    }

    const maxHoldingSeconds = await this.policies.get("instantcart.max_food_holding_seconds");
    const hasReadyOrPickedSibling = order.merchantOrders.some(
      (m) =>
        m.id !== input.delayedMerchantOrderId &&
        (m.status === "READY_FOR_PICKUP" || m.status === "PICKED_UP")
    );

    const projectedHoldSeconds = input.additionalDelaySeconds;
    const recommendedStrategy: RecoveryStrategy =
      order.merchantOrders.length > 1 && hasReadyOrPickedSibling && projectedHoldSeconds > maxHoldingSeconds
        ? "SPLIT_DELIVERY"
        : projectedHoldSeconds > maxHoldingSeconds
          ? "REQUEST_CUSTOMER_CONSENT"
          : "WAIT_AND_BUNDLE";

    const rc: RecoveryCase = {
      id: randomUUID(),
      parentOrderId: input.parentOrderId,
      delayedMerchantOrderId: input.delayedMerchantOrderId,
      triggerType: input.triggerType ?? (hasReadyOrPickedSibling ? "HOLDING_TIME_BREACH" : "SEVERE_KITCHEN_DELAY"),
      projectedHoldSeconds,
      maxHoldingSeconds,
      recommendedStrategy,
      status: "OPEN",
      createdAt: new Date().toISOString()
    };

    this.cases.set(rc.id, rc);
    return rc;
  }

  overrideCase(
    caseId: string,
    opsActorId: string,
    chosenStrategy: RecoveryStrategy,
    reason: string
  ): RecoveryCase {
    if (!reason || reason.trim().length < 3) {
      throw new DomainError(
        "OVERRIDE_REASON_REQUIRED",
        "Ops override requires a mandatory audit reason",
        400
      );
    }
    const rc = this.getCase(caseId);
    rc.chosenStrategy = chosenStrategy;
    rc.overrideBy = opsActorId;
    rc.overrideReason = reason.trim();
    rc.status = "OVERRIDDEN";

    this.audits.push({
      id: randomUUID(),
      recoveryCaseId: rc.id,
      actorId: opsActorId,
      action: "RECOVERY_OPS_OVERRIDE",
      recommendedStrategy: rc.recommendedStrategy,
      chosenStrategy,
      reason: rc.overrideReason,
      correlationId: CorrelationContext.getOrCreateCorrelationId(),
      createdAt: new Date().toISOString()
    });

    return rc;
  }

  async executeSplitDelivery(caseId: string): Promise<{
    recoveryCase: RecoveryCase;
    splitPlan: Awaited<ReturnType<DispatchRoutingService["createPlanAndOffer"]>>;
  }> {
    const rc = this.getCase(caseId);
    const order = this.orderCore.getOrder(rc.parentOrderId);

    if (order.status === "IN_FULFILLMENT" || order.status === "AWAITING_CUSTOMER_CONSENT") {
      assertTransition("ParentOrder", PARENT_ORDER_TRANSITIONS, order.status, "SPLIT_FULFILLMENT");
      order.status = "SPLIT_FULFILLMENT";
      order.version += 1;
    }

    const splitPlan = await this.dispatch.createPlanAndOffer(order.id);
    rc.chosenStrategy = rc.chosenStrategy ?? "SPLIT_DELIVERY";
    rc.status = "EXECUTED";

    return { recoveryCase: rc, splitPlan };
  }

  requestCustomerConsent(parentOrderId: ParentOrderId) {
    const order = this.orderCore.getOrder(parentOrderId);
    assertTransition("ParentOrder", PARENT_ORDER_TRANSITIONS, order.status, "AWAITING_CUSTOMER_CONSENT");
    order.status = "AWAITING_CUSTOMER_CONSENT";
    order.version += 1;
    return order;
  }

  resolveCustomerConsent(
    parentOrderId: ParentOrderId,
    decision: "ACCEPT_SPLIT" | "CONTINUE_WAIT" | "CANCEL_ALL"
  ) {
    const order = this.orderCore.getOrder(parentOrderId);
    if (order.status !== "AWAITING_CUSTOMER_CONSENT") {
      throw new DomainError("NOT_AWAITING_CONSENT", "Order is not awaiting customer consent", 409);
    }
    const nextStatus =
      decision === "ACCEPT_SPLIT"
        ? "SPLIT_FULFILLMENT"
        : decision === "CONTINUE_WAIT"
          ? "IN_FULFILLMENT"
          : "CANCELLED";
    assertTransition("ParentOrder", PARENT_ORDER_TRANSITIONS, order.status, nextStatus);
    order.status = nextStatus;
    order.version += 1;
    return order;
  }

  listCases(): readonly RecoveryCase[] {
    return Array.from(this.cases.values());
  }

  listAudits(): readonly RecoveryAuditEntry[] {
    return this.audits;
  }

  private getCase(caseId: string): RecoveryCase {
    const rc = this.cases.get(caseId);
    if (!rc) {
      throw new DomainError("RECOVERY_CASE_NOT_FOUND", `RecoveryCase ${caseId} not found`, 404);
    }
    return rc;
  }
}

