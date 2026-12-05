import { randomUUID } from "node:crypto";
import { PaymentAdapter } from "@instantcart/adapters";
import { CartPricingService, FallbackPreference, PricedCart } from "@instantcart/cart-pricing";
import { CatalogService } from "@instantcart/catalog";
import { InboxStore, OutboxStore } from "@instantcart/db";
import { PolicyService } from "@instantcart/policy-config";
import {
  CorrelationContext,
  CustomerId,
  DomainError,
  MERCHANT_ORDER_TRANSITIONS,
  MerchantId,
  MerchantOrderId,
  MerchantOrderStatus,
  Money,
  PARENT_ORDER_TRANSITIONS,
  PAYMENT_INTENT_TRANSITIONS,
  ParentOrderId,
  ParentOrderStatus,
  PaymentIntentId,
  PaymentIntentStatus,
  asId,
  assertMerchantPickupAllowed,
  assertTransition,
  newId,
  resolvePostAcceptanceMerchantStatus
} from "@instantcart/shared-kernel";

export interface OrderItemSnapshot {
  readonly id: string;
  readonly catalogItemId: string;
  readonly title: string;
  readonly quantity: number;
  readonly unitPriceMinor: number;
  readonly totalMinor: number;
}

export interface MerchantOrder {
  readonly id: MerchantOrderId;
  readonly parentOrderId: ParentOrderId;
  readonly merchantId: MerchantId;
  readonly merchantName: string;
  status: MerchantOrderStatus;
  readonly subtotalMinor: number;
  readonly estimatedPrepSec: number;
  readonly items: readonly OrderItemSnapshot[];
  version: number;
}

export interface PaymentIntentRecord {
  readonly id: PaymentIntentId;
  readonly parentOrderId: ParentOrderId;
  readonly provider: string;
  readonly providerRef: string;
  readonly methodType: "UPI" | "CARD" | "WALLET" | "COD";
  status: PaymentIntentStatus;
  readonly amountMinor: number;
  readonly currency: string;
  version: number;
}

export interface ParentOrder {
  readonly id: ParentOrderId;
  readonly customerId: CustomerId;
  readonly deliveryAddressSnapshot: {
    readonly addressId?: string;
    readonly formattedAddress: string;
    readonly lat: number;
    readonly lng: number;
  };
  status: ParentOrderStatus;
  readonly fallbackPreference: FallbackPreference;
  readonly totalAmountMinor: number;
  readonly currency: string;
  readonly merchantOrders: MerchantOrder[];
  readonly paymentIntent: PaymentIntentRecord;
  readonly createdAt: string;
  version: number;
}

export class OrderCoreService {
  private readonly orders = new Map<ParentOrderId, ParentOrder>();
  private readonly ordersByProviderRef = new Map<string, ParentOrderId>();

  constructor(
    private readonly cartPricing: CartPricingService,
    private readonly catalog: CatalogService,
    private readonly payments: PaymentAdapter,
    private readonly policies: PolicyService,
    private readonly outbox: OutboxStore,
    private readonly inbox: InboxStore
  ) {}

  async checkout(
    customerId: CustomerId,
    input: {
      paymentMethod: "UPI" | "CARD" | "WALLET" | "COD";
      deliveryAddress: { addressId?: string; formattedAddress: string; lat: number; lng: number };
    }
  ): Promise<ParentOrder> {
    const cart: PricedCart = await this.cartPricing.getCart(customerId);
    if (cart.merchantGroups.length === 0) {
      throw new DomainError("EMPTY_CART", "Cannot checkout with an empty cart", 400);
    }

    if (cart.merchantGroups.length > 1 && input.paymentMethod === "COD") {
      const codAllowed = await this.policies.get("instantcart.cod_allowed_on_multi_merchant");
      if (!codAllowed) {
        throw new DomainError(
          "COD_NOT_ALLOWED",
          "Cash on Delivery is disabled for multi-merchant Instant Cart orders",
          400
        );
      }
    }

    const parentOrderId = newId<ParentOrderId>();
    const merchantOrders: MerchantOrder[] = cart.merchantGroups.map((group) => {
      const m = this.catalog.getMerchant(group.merchantId);
      const subtotalMinor = group.items.reduce((s, i) => s + i.unitPriceMinor * i.quantity, 0);
      return {
        id: newId<MerchantOrderId>(),
        parentOrderId,
        merchantId: group.merchantId,
        merchantName: group.merchantName,
        status: "RESERVED",
        subtotalMinor,
        estimatedPrepSec: m.baselinePrepSec + m.busyPrepBoostSec,
        items: group.items.map((i) => ({
          id: randomUUID(),
          catalogItemId: i.catalogItemId,
          title: i.name,
          quantity: i.quantity,
          unitPriceMinor: i.unitPriceMinor,
          totalMinor: i.unitPriceMinor * i.quantity
        })),
        version: 1
      };
    });

    const intent = await this.payments.createIntent(
      parentOrderId,
      Money.of(cart.grandTotalMinor, cart.currency)
    );

    const paymentIntent: PaymentIntentRecord = {
      id: newId<PaymentIntentId>(),
      parentOrderId,
      provider: this.payments.providerName,
      providerRef: intent.providerRef,
      methodType: input.paymentMethod,
      status: input.paymentMethod === "COD" ? "AUTHORIZED" : "INITIATED",
      amountMinor: cart.grandTotalMinor,
      currency: cart.currency,
      version: 1
    };

    const initialStatus: ParentOrderStatus =
      input.paymentMethod === "COD" ? "CONFIRMED" : "PAYMENT_PENDING";

    if (input.paymentMethod === "COD") {
      for (const mo of merchantOrders) {
        assertTransition("MerchantOrder", MERCHANT_ORDER_TRANSITIONS, mo.status, "AWAITING_ACCEPTANCE");
        mo.status = "AWAITING_ACCEPTANCE";
        mo.version += 1;
      }
    }

    const parentOrder: ParentOrder = {
      id: parentOrderId,
      customerId,
      deliveryAddressSnapshot: input.deliveryAddress,
      status: initialStatus,
      fallbackPreference: cart.fallbackPreference,
      totalAmountMinor: cart.grandTotalMinor,
      currency: cart.currency,
      merchantOrders,
      paymentIntent,
      createdAt: new Date().toISOString(),
      version: 1
    };

    this.orders.set(parentOrderId, parentOrder);
    this.ordersByProviderRef.set(intent.providerRef, parentOrderId);
    await this.cartPricing.clearCart(customerId);

    await this.outbox.enqueue({
      eventType: "ParentOrderCreated",
      schemaVersion: 1,
      aggregateType: "ParentOrder",
      aggregateId: parentOrderId,
      aggregateVersion: parentOrder.version,
      correlationId: CorrelationContext.getOrCreateCorrelationId(),
      payload: { status: parentOrder.status, merchantCount: merchantOrders.length }
    });

    return parentOrder;
  }

  async handlePaymentWebhook(
    rawBody: string,
    signature: string,
    payload: { eventId: string; providerRef: string; eventType: "payment.captured" | "payment.failed" }
  ): Promise<{ deduplicated: boolean; order: ParentOrder }> {
    if (!this.payments.verifyWebhookSignature(rawBody, signature)) {
      throw new DomainError("INVALID_WEBHOOK_SIGNATURE", "Invalid payment webhook signature", 401);
    }

    const parentOrderId = this.ordersByProviderRef.get(payload.providerRef);
    if (!parentOrderId) {
      throw new DomainError("ORDER_NOT_FOUND", "ParentOrder not found for providerRef", 404);
    }
    const order = this.getOrder(parentOrderId);

    const claimed = await this.inbox.tryClaim("payment-webhook", payload.eventId);
    if (!claimed) {
      return { deduplicated: true, order };
    }

    if (payload.eventType === "payment.captured") {
      assertTransition("PaymentIntent", PAYMENT_INTENT_TRANSITIONS, order.paymentIntent.status, "CAPTURED");
      order.paymentIntent.status = "CAPTURED";
      order.paymentIntent.version += 1;

      assertTransition("ParentOrder", PARENT_ORDER_TRANSITIONS, order.status, "CONFIRMED");
      order.status = "CONFIRMED";
      order.version += 1;

      for (const mo of order.merchantOrders) {
        assertTransition("MerchantOrder", MERCHANT_ORDER_TRANSITIONS, mo.status, "AWAITING_ACCEPTANCE");
        mo.status = "AWAITING_ACCEPTANCE";
        mo.version += 1;
      }

      await this.outbox.enqueue({
        eventType: "ParentOrderConfirmed",
        schemaVersion: 1,
        aggregateType: "ParentOrder",
        aggregateId: order.id,
        aggregateVersion: order.version,
        correlationId: CorrelationContext.getOrCreateCorrelationId(),
        payload: { providerRef: payload.providerRef }
      });
    } else {
      assertTransition("PaymentIntent", PAYMENT_INTENT_TRANSITIONS, order.paymentIntent.status, "FAILED");
      order.paymentIntent.status = "FAILED";
      order.paymentIntent.version += 1;

      assertTransition("ParentOrder", PARENT_ORDER_TRANSITIONS, order.status, "FAILED");
      order.status = "FAILED";
      order.version += 1;
    }

    return { deduplicated: false, order };
  }

  async merchantAccept(parentOrderId: ParentOrderId, merchantOrderId: MerchantOrderId): Promise<ParentOrder> {
    const order = this.getOrder(parentOrderId);
    const mo = this.getMerchantOrder(order, merchantOrderId);

    const maxPrepSec = Math.max(...order.merchantOrders.map((m) => m.estimatedPrepSec));
    const isAnchor = order.merchantOrders.length === 1 || mo.estimatedPrepSec === maxPrepSec;
    const targetStatus = isAnchor
      ? "READY_TO_PREP"
      : resolvePostAcceptanceMerchantStatus(order.merchantOrders.length);

    assertTransition("MerchantOrder", MERCHANT_ORDER_TRANSITIONS, mo.status, targetStatus);
    mo.status = targetStatus;
    mo.version += 1;

    if (order.status === "CONFIRMED") {
      assertTransition("ParentOrder", PARENT_ORDER_TRANSITIONS, order.status, "IN_FULFILLMENT");
      order.status = "IN_FULFILLMENT";
      order.version += 1;
    }

    await this.outbox.enqueue({
      eventType: "MerchantOrderAccepted",
      schemaVersion: 1,
      aggregateType: "MerchantOrder",
      aggregateId: mo.id,
      aggregateVersion: mo.version,
      correlationId: CorrelationContext.getOrCreateCorrelationId(),
      payload: { parentOrderId: order.id, nextStatus: targetStatus }
    });

    return order;
  }

  async merchantReject(
    parentOrderId: ParentOrderId,
    merchantOrderId: MerchantOrderId,
    reason: string
  ): Promise<{ order: ParentOrder; fallbackApplied: FallbackPreference; refundAmountMinor: number }> {
    const order = this.getOrder(parentOrderId);
    const mo = this.getMerchantOrder(order, merchantOrderId);

    assertTransition("MerchantOrder", MERCHANT_ORDER_TRANSITIONS, mo.status, "REJECTED");
    mo.status = "REJECTED";
    mo.version += 1;

    const remaining = order.merchantOrders.filter(
      (m) => m.status !== "REJECTED" && m.status !== "CANCELLED"
    );

    let refundAmountMinor = 0;
    if (remaining.length === 0 || order.fallbackPreference === "CANCEL_ALL") {
      for (const rem of remaining) {
        assertTransition("MerchantOrder", MERCHANT_ORDER_TRANSITIONS, rem.status, "CANCELLED");
        rem.status = "CANCELLED";
        rem.version += 1;
      }
      assertTransition("ParentOrder", PARENT_ORDER_TRANSITIONS, order.status, "CANCELLED");
      order.status = "CANCELLED";
      order.version += 1;
      refundAmountMinor = order.paymentIntent.amountMinor;
    } else {
      // PROCEED_WITH_REMAINING: refund rejected merchant subtotal + 5% GST
      refundAmountMinor = Math.min(
        order.paymentIntent.amountMinor,
        mo.subtotalMinor + Math.round(mo.subtotalMinor * 0.05)
      );
      if (order.status === "CONFIRMED") {
        assertTransition("ParentOrder", PARENT_ORDER_TRANSITIONS, order.status, "IN_FULFILLMENT");
        order.status = "IN_FULFILLMENT";
        order.version += 1;
      }
    }

    await this.outbox.enqueue({
      eventType: "MerchantOrderRejected",
      schemaVersion: 1,
      aggregateType: "MerchantOrder",
      aggregateId: mo.id,
      aggregateVersion: mo.version,
      correlationId: CorrelationContext.getOrCreateCorrelationId(),
      payload: { parentOrderId: order.id, reason, fallbackApplied: order.fallbackPreference, refundAmountMinor }
    });

    return { order, fallbackApplied: order.fallbackPreference, refundAmountMinor };
  }

  async merchantUpdateStatus(
    parentOrderId: ParentOrderId,
    merchantOrderId: MerchantOrderId,
    nextStatus: "PREPARING" | "PACKING" | "READY_FOR_PICKUP" | "PICKED_UP" | "COMPLETED",
    hasAuditedOpsOverride = false
  ): Promise<ParentOrder> {
    const order = this.getOrder(parentOrderId);
    const mo = this.getMerchantOrder(order, merchantOrderId);

    if (nextStatus === "PICKED_UP") {
      assertMerchantPickupAllowed(mo.status, hasAuditedOpsOverride);
    }

    assertTransition("MerchantOrder", MERCHANT_ORDER_TRANSITIONS, mo.status, nextStatus);
    mo.status = nextStatus;
    mo.version += 1;

    if (nextStatus === "PICKED_UP" && order.status === "IN_FULFILLMENT") {
      assertTransition("ParentOrder", PARENT_ORDER_TRANSITIONS, order.status, "OUT_FOR_DELIVERY");
      order.status = "OUT_FOR_DELIVERY";
      order.version += 1;
    }

    if (
      nextStatus === "COMPLETED" &&
      order.merchantOrders
        .filter((m) => m.status !== "REJECTED" && m.status !== "CANCELLED")
        .every((m) => m.status === "COMPLETED") &&
      order.status === "OUT_FOR_DELIVERY"
    ) {
      const hasRejected = order.merchantOrders.some((m) => m.status === "REJECTED");
      const finalParentStatus = hasRejected ? "PARTIALLY_FULFILLED" : "DELIVERED";
      assertTransition("ParentOrder", PARENT_ORDER_TRANSITIONS, order.status, finalParentStatus);
      order.status = finalParentStatus;
      order.version += 1;
    }

    return order;
  }

  getOrder(parentOrderId: ParentOrderId): ParentOrder {
    const order = this.orders.get(parentOrderId);
    if (!order) {
      throw new DomainError("ORDER_NOT_FOUND", `ParentOrder ${parentOrderId} not found`, 404);
    }
    return order;
  }

  listOrdersForCustomer(customerId: CustomerId): readonly ParentOrder[] {
    return Array.from(this.orders.values())
      .filter((o) => o.customerId === customerId)
      .sort((a, b) => b.createdAt.localeCompare(a.createdAt));
  }

  listAllOrders(): readonly ParentOrder[] {
    return Array.from(this.orders.values());
  }

  async reorder(customerId: CustomerId, parentOrderId: ParentOrderId): Promise<PricedCart> {
    const order = this.getOrder(parentOrderId);
    if (order.customerId !== customerId) {
      throw new DomainError("FORBIDDEN", "Cannot reorder another customer's order", 403);
    }
    await this.cartPricing.clearCart(customerId);
    for (const mo of order.merchantOrders) {
      for (const item of mo.items) {
        await this.cartPricing.addItem(customerId, {
          catalogItemId: item.catalogItemId,
          quantity: item.quantity,
          allowMultiMerchant: order.merchantOrders.length > 1
        });
      }
    }
    return this.cartPricing.getCart(customerId);
  }

  private getMerchantOrder(order: ParentOrder, merchantOrderId: MerchantOrderId): MerchantOrder {
    const mo = order.merchantOrders.find((m) => m.id === merchantOrderId);
    if (!mo) {
      throw new DomainError("MERCHANT_ORDER_NOT_FOUND", `MerchantOrder ${merchantOrderId} not found`, 404);
    }
    return mo;
  }
}

export function asParentOrderId(id: string): ParentOrderId {
  return asId<ParentOrderId>(id);
}

export function asMerchantOrderId(id: string): MerchantOrderId {
  return asId<MerchantOrderId>(id);
}

