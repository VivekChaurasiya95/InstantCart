import { randomUUID } from "node:crypto";
import { PaymentAdapter } from "@instantcart/adapters";
import { DispatchRoutingService } from "@instantcart/dispatch-routing";
import { OrderCoreService } from "@instantcart/order-core";
import {
  DomainError,
  MerchantId,
  MerchantOrderId,
  PAYMENT_INTENT_TRANSITIONS,
  ParentOrderId,
  RiderId,
  assertTransition
} from "@instantcart/shared-kernel";

export interface RefundRecord {
  readonly id: string;
  readonly parentOrderId: ParentOrderId;
  readonly merchantOrderId?: MerchantOrderId;
  readonly amountMinor: number;
  readonly reason: string;
  readonly providerRef: string;
  readonly status: "REFUND_PENDING" | "REFUNDED";
  readonly createdAt: string;
}

export interface MerchantPayoutEntry {
  readonly id: string;
  readonly merchantId: MerchantId;
  readonly merchantOrderId: MerchantOrderId;
  readonly grossMinor: number;
  readonly commissionMinor: number;
  readonly netPayoutMinor: number;
  readonly status: "PENDING" | "SETTLED";
  readonly createdAt: string;
}

export interface RiderEarningEntry {
  readonly id: string;
  readonly riderId: RiderId;
  readonly parentOrderId: ParentOrderId;
  readonly basePayMinor: number;
  readonly distancePayMinor: number;
  readonly multiStopBonusMinor: number;
  readonly totalMinor: number;
  readonly createdAt: string;
}

export interface ReconciliationReport {
  readonly checkedOrders: number;
  readonly totalCapturedMinor: number;
  readonly totalRefundedMinor: number;
  readonly mismatches: ReadonlyArray<{ parentOrderId: ParentOrderId; issue: string }>;
  readonly ranAt: string;
}

export class PaymentsLedgerService {
  private readonly refunds: RefundRecord[] = [];
  private readonly merchantPayouts: MerchantPayoutEntry[] = [];
  private readonly riderEarnings: RiderEarningEntry[] = [];

  constructor(
    private readonly orderCore: OrderCoreService,
    private readonly dispatch: DispatchRoutingService,
    private readonly payments: PaymentAdapter
  ) {}

  async issueRefund(input: {
    parentOrderId: ParentOrderId;
    merchantOrderId?: MerchantOrderId;
    amountMinor: number;
    reason: string;
  }): Promise<RefundRecord> {
    if (input.amountMinor <= 0) {
      throw new DomainError("INVALID_REFUND_AMOUNT", "Refund amount must be positive", 400);
    }
    const order = this.orderCore.getOrder(input.parentOrderId);
    const alreadyRefunded = this.refunds
      .filter((r) => r.parentOrderId === input.parentOrderId)
      .reduce((s, r) => s + r.amountMinor, 0);

    if (alreadyRefunded + input.amountMinor > order.paymentIntent.amountMinor) {
      throw new DomainError(
        "REFUND_EXCEEDS_PAYMENT",
        "Total refund cannot exceed original payment amount",
        409
      );
    }

    const res = await this.payments.refund(order.paymentIntent.providerRef, {
      minor: input.amountMinor,
      currency: order.currency
    } as never, input.reason);

    const nextIntentStatus =
      alreadyRefunded + input.amountMinor === order.paymentIntent.amountMinor
        ? "REFUNDED"
        : "PARTIALLY_REFUNDED";

    assertTransition(
      "PaymentIntent",
      PAYMENT_INTENT_TRANSITIONS,
      order.paymentIntent.status,
      nextIntentStatus
    );
    order.paymentIntent.status = nextIntentStatus;
    order.paymentIntent.version += 1;

    const record: RefundRecord = {
      id: randomUUID(),
      parentOrderId: input.parentOrderId,
      merchantOrderId: input.merchantOrderId,
      amountMinor: input.amountMinor,
      reason: input.reason,
      providerRef: res.refundRef,
      status: res.status,
      createdAt: new Date().toISOString()
    };
    this.refunds.push(record);
    return record;
  }

  recordSettlementForOrder(parentOrderId: ParentOrderId, riderId: RiderId, commissionBps = 1800): {
    payouts: MerchantPayoutEntry[];
    riderEarning: RiderEarningEntry;
  } {
    const order = this.orderCore.getOrder(parentOrderId);
    const payouts: MerchantPayoutEntry[] = [];

    for (const mo of order.merchantOrders) {
      const existing = this.merchantPayouts.find((p) => p.merchantOrderId === mo.id);
      if (existing) {
        payouts.push(existing);
        continue;
      }
      const commissionMinor = Math.round((mo.subtotalMinor * commissionBps) / 10_000);
      const entry: MerchantPayoutEntry = {
        id: randomUUID(),
        merchantId: mo.merchantId,
        merchantOrderId: mo.id,
        grossMinor: mo.subtotalMinor,
        commissionMinor,
        netPayoutMinor: mo.subtotalMinor - commissionMinor,
        status: "PENDING",
        createdAt: new Date().toISOString()
      };
      this.merchantPayouts.push(entry);
      payouts.push(entry);
    }

    const existingRider = this.riderEarnings.find((e) => e.parentOrderId === parentOrderId);
    if (existingRider) {
      return { payouts, riderEarning: existingRider };
    }

    const plan = this.dispatch.getPlanForOrder(parentOrderId);
    const distanceKm = plan ? Math.max(1, Math.round(plan.estimatedDistanceMeters / 1000)) : 2;
    const basePayMinor = 2500; // ₹25 base
    const distancePayMinor = distanceKm * 600; // ₹6/km
    const multiStopBonusMinor = order.merchantOrders.length > 1 ? (order.merchantOrders.length - 1) * 1500 : 0;

    const riderEarning: RiderEarningEntry = {
      id: randomUUID(),
      riderId,
      parentOrderId,
      basePayMinor,
      distancePayMinor,
      multiStopBonusMinor,
      totalMinor: basePayMinor + distancePayMinor + multiStopBonusMinor,
      createdAt: new Date().toISOString()
    };
    this.riderEarnings.push(riderEarning);
    return { payouts, riderEarning };
  }

  listMerchantPayouts(merchantId?: MerchantId): readonly MerchantPayoutEntry[] {
    return merchantId
      ? this.merchantPayouts.filter((p) => p.merchantId === merchantId)
      : this.merchantPayouts;
  }

  listRiderEarnings(riderId: RiderId): readonly RiderEarningEntry[] {
    return this.riderEarnings.filter((e) => e.riderId === riderId);
  }

  runReconciliation(): ReconciliationReport {
    const orders = this.orderCore.listAllOrders();
    let totalCapturedMinor = 0;
    let totalRefundedMinor = 0;
    const mismatches: Array<{ parentOrderId: ParentOrderId; issue: string }> = [];

    for (const order of orders) {
      const pi = order.paymentIntent;
      if (pi.status === "CAPTURED" || pi.status === "PARTIALLY_REFUNDED" || pi.status === "REFUNDED") {
        totalCapturedMinor += pi.amountMinor;
      }
      const orderRefunds = this.refunds
        .filter((r) => r.parentOrderId === order.id)
        .reduce((s, r) => s + r.amountMinor, 0);
      totalRefundedMinor += orderRefunds;

      if (pi.status === "REFUNDED" && orderRefunds !== pi.amountMinor) {
        mismatches.push({
          parentOrderId: order.id,
          issue: `Status is REFUNDED but refund ledger sum is ${orderRefunds} != ${pi.amountMinor}`
        });
      }
    }

    return {
      checkedOrders: orders.length,
      totalCapturedMinor,
      totalRefundedMinor,
      mismatches,
      ranAt: new Date().toISOString()
    };
  }
}

