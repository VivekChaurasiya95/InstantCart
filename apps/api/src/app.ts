import Fastify, { FastifyInstance } from "fastify";
import {
  ConsoleNotificationAdapter,
  LocalMockMapsAdapter,
  LocalMockPaymentAdapter,
  SimpleBearerOAuthProvider,
  SwiggyMcpReadOnlyImporter
} from "@instantcart/adapters";
import { CartPricingService, FallbackPreference } from "@instantcart/cart-pricing";
import { CatalogService } from "@instantcart/catalog";
import { InMemoryIdempotencyStore, InMemoryInboxStore, InMemoryOutboxStore } from "@instantcart/db";
import { DispatchRoutingService } from "@instantcart/dispatch-routing";
import { DiscoveryService } from "@instantcart/discovery";
import { IdentityService, asCustomerId } from "@instantcart/identity";
import { KitchenOrchestrationService } from "@instantcart/kitchen-orchestration";
import { OrderCoreService, asMerchantOrderId, asParentOrderId } from "@instantcart/order-core";
import { PaymentsLedgerService } from "@instantcart/payments-ledger";
import { InMemoryPolicyService } from "@instantcart/policy-config";
import { RatingsSupportService, SupportIssueType } from "@instantcart/ratings-support";
import { RecoveryService, RecoveryStrategy } from "@instantcart/recovery";
import {
  AssignmentId,
  CorrelationContext,
  CorrelationId,
  DeliveryStopId,
  DomainError,
  MerchantId,
  RiderId,
  asId,
  newId
} from "@instantcart/shared-kernel";
import { PostgresSync } from "./pg-persistence.js";
import { seedDemoData } from "./seed.js";

export interface AppServices {
  readonly paymentAdapter: LocalMockPaymentAdapter;
  readonly identity: IdentityService;
  readonly catalog: CatalogService;
  readonly discovery: DiscoveryService;
  readonly cartPricing: CartPricingService;
  readonly orderCore: OrderCoreService;
  readonly dispatch: DispatchRoutingService;
  readonly kitchenOrchestration: KitchenOrchestrationService;
  readonly ratingsSupport: RatingsSupportService;
  readonly paymentsLedger: PaymentsLedgerService;
  readonly recovery: RecoveryService;
  pgSync?: PostgresSync;
}

export function buildApp(): FastifyInstance & { services: AppServices } {
  const app = Fastify({ logger: false });

  const policyService = new InMemoryPolicyService();
  const mapsAdapter = new LocalMockMapsAdapter();
  const notificationAdapter = new ConsoleNotificationAdapter();
  const paymentAdapter = new LocalMockPaymentAdapter(process.env.PAYMENT_WEBHOOK_SECRET);
  const outbox = new InMemoryOutboxStore();
  const inbox = new InMemoryInboxStore();
  const idempotency = new InMemoryIdempotencyStore();

  const identity = new IdentityService(mapsAdapter, "dev-session-secret", notificationAdapter);
  const catalog = new CatalogService();
  const discovery = new DiscoveryService(catalog, mapsAdapter, policyService);
  const cartPricing = new CartPricingService(catalog, policyService);
  const orderCore = new OrderCoreService(cartPricing, catalog, paymentAdapter, policyService, outbox, inbox);
  const dispatch = new DispatchRoutingService(catalog, orderCore, mapsAdapter);
  const kitchenOrchestration = new KitchenOrchestrationService(catalog, orderCore, mapsAdapter, policyService);
  const ratingsSupport = new RatingsSupportService(orderCore, catalog);
  const paymentsLedger = new PaymentsLedgerService(orderCore, dispatch, paymentAdapter);
  const recovery = new RecoveryService(orderCore, dispatch, policyService);

  seedDemoData(identity, catalog, dispatch);

  const tryAutoDispatch = async (parentOrderId: ReturnType<typeof asParentOrderId>) => {
    if (!dispatch.getActiveAssignmentForOrder(parentOrderId)) {
      await dispatch.createPlanAndOffer(parentOrderId).catch(() => undefined);
    }
  };

  // Correlation ID propagation
  app.addHook("onRequest", (request, reply, done) => {
    const rawCid = request.headers["x-correlation-id"];
    const correlationId =
      typeof rawCid === "string" && rawCid.trim().length > 0
        ? asId<CorrelationId>(rawCid)
        : newId<CorrelationId>();

    reply.header("x-correlation-id", correlationId);
    CorrelationContext.run({ correlationId }, () => done());
  });

  app.setErrorHandler((error, _request, reply) => {
    if (error instanceof DomainError) {
      return reply.status(error.statusCode).send({
        error: { code: error.code, message: error.message, details: error.details }
      });
    }
    console.error("API 500 error:", error);
    return reply.status(500).send({
      error: { code: "INTERNAL_ERROR", message: error instanceof Error ? error.message : "Unknown error" }
    });
  });

  // Health & Policies
  app.get("/health", async () => ({
    status: "ok",
    service: "instantcart-api",
    timestamp: new Date().toISOString()
  }));

  app.get("/v1/policies", async () => ({ policies: await policyService.getAll() }));

  // Auth
  app.post<{ Body: { phone: string } }>("/v1/auth/otp", async (req) => {
    const digits = req.body.phone.replace(/\D/g, "");
    const normalized = digits.length === 12 && digits.startsWith("91") ? digits.slice(2) : digits;
    if (!identity.getUserByPhone(normalized) && services.pgSync) {
      const dbUser = await services.pgSync.findUserByPhone(normalized).catch(() => null);
      if (dbUser) {
        identity.seedUser({
          id: dbUser.id,
          phone: dbUser.phone,
          fullName: dbUser.fullName,
          roles: (dbUser.roles.length > 0 ? dbUser.roles : ["CUSTOMER"]) as never
        });
      }
    }
    return identity.requestOtp(req.body.phone);
  });

  app.post<{ Body: { phone: string; otp: string; fullName?: string } }>("/v1/auth/verify", async (req) => {
    const session = await identity.verifyOtp(req.body.phone, req.body.otp, req.body.fullName);
    await services.pgSync?.upsertUser(session.user).catch(() => {});
    return session;
  });

  // Addresses & Serviceability
  app.get("/v1/addresses", async (req) => {
    const user = identity.authenticate(req.headers.authorization);
    return { addresses: await identity.listAddresses(asCustomerId(user.id)) };
  });

  app.post<{
    Body: { label: "Home" | "Work" | "Other"; formattedAddress: string; lat: number; lng: number; instructions?: string };
  }>("/v1/addresses", async (req, reply) => {
    const user = identity.authenticate(req.headers.authorization);
    const address = await identity.addAddress(asCustomerId(user.id), req.body);
    await services.pgSync?.saveAddress(address).catch(() => {});
    return reply.status(201).send({ address });
  });

  app.get<{ Querystring: { lat: string; lng: string } }>("/v1/serviceability", async (req) => {
    return identity.checkServiceability({ lat: Number(req.query.lat), lng: Number(req.query.lng) });
  });

  // Discovery & Store Menu
  app.get<{
    Querystring: { lat?: string; lng?: string; q?: string; vegOnly?: string; cuisine?: string };
  }>("/v1/discovery/feed", async (req) => {
    const lat = Number(req.query.lat ?? 12.9352);
    const lng = Number(req.query.lng ?? 77.6245);
    const restaurants = await discovery.getHomeFeed({
      lat,
      lng,
      query: req.query.q,
      vegOnly: req.query.vegOnly === "true",
      cuisine: req.query.cuisine
    });
    return { restaurants };
  });

  app.get<{
    Querystring: { primaryMerchantId: string; lat?: string; lng?: string };
  }>("/v1/discovery/compatible-stores", async (req) => {
    const lat = Number(req.query.lat ?? 12.9352);
    const lng = Number(req.query.lng ?? 77.6245);
    const stores = await discovery.getCompatibleNearbyStores(
      asId<MerchantId>(req.query.primaryMerchantId),
      lat,
      lng
    );
    return { stores };
  });

  app.get<{
    Querystring: { primaryMerchantId?: string; lat?: string; lng?: string };
  }>("/v1/discovery/instant-tiers", async (req) => {
    const lat = Number(req.query.lat ?? 12.933);
    const lng = Number(req.query.lng ?? 77.625);
    const primaryId = req.query.primaryMerchantId
      ? asId<MerchantId>(req.query.primaryMerchantId)
      : undefined;
    return discovery.getInstantCartTiers(lat, lng, primaryId);
  });

  app.get<{
    Params: { merchantId: string };
    Querystring: { lat?: string; lng?: string; vegOnly?: string };
  }>("/v1/merchants/:merchantId/menu", async (req) => {
    const lat = Number(req.query.lat ?? 12.9352);
    const lng = Number(req.query.lng ?? 77.6245);
    return discovery.getStoreMenu(
      asId<MerchantId>(req.params.merchantId),
      lat,
      lng,
      req.query.vegOnly === "true"
    );
  });

  // Cart & Pricing
  app.get("/v1/cart", async (req) => {
    const user = identity.authenticate(req.headers.authorization);
    return { cart: await cartPricing.getCart(asCustomerId(user.id)) };
  });

  app.post<{
    Body: {
      catalogItemId: string;
      quantity: number;
      selections?: { variantId?: string; addonOptionIds?: string[]; cookingInstruction?: string };
      replaceCart?: boolean;
      allowMultiMerchant?: boolean;
    };
  }>("/v1/cart/items", async (req) => {
    const user = identity.authenticate(req.headers.authorization);
    const cart = await cartPricing.addItem(asCustomerId(user.id), req.body);
    return { cart };
  });

  app.patch<{
    Body: { addressId?: string; couponCode?: string | null; tipMinor?: number; fallbackPreference?: FallbackPreference };
  }>("/v1/cart/meta", async (req) => {
    const user = identity.authenticate(req.headers.authorization);
    const cart = await cartPricing.updateCartMeta(asCustomerId(user.id), req.body);
    return { cart };
  });

  app.delete("/v1/cart", async (req) => {
    const user = identity.authenticate(req.headers.authorization);
    await cartPricing.clearCart(asCustomerId(user.id));
    return { cleared: true };
  });

  // Checkout & Orders (with idempotency key)
  app.post<{
    Body: {
      paymentMethod: "UPI" | "CARD" | "WALLET" | "COD";
      addressId?: string;
      deliveryAddress?: { formattedAddress: string; lat: number; lng: number };
    };
  }>("/v1/orders/checkout", async (req, reply) => {
    const user = identity.authenticate(req.headers.authorization);
    const customerId = asCustomerId(user.id);
    const idemKey = req.headers["idempotency-key"];

    if (typeof idemKey === "string" && idemKey.length > 0) {
      const cached = await idempotency.find(user.id, "POST /v1/orders/checkout", idemKey);
      if (cached) {
        return reply.status(cached.responseStatus).send(cached.responseJson);
      }
    }

    const address = req.body.addressId
      ? await identity.getAddressById(customerId, req.body.addressId)
      : req.body.deliveryAddress;

    if (!address) {
      throw new DomainError("ADDRESS_REQUIRED", "Delivery addressId or deliveryAddress is required", 400);
    }

    const order = await orderCore.checkout(customerId, {
      paymentMethod: req.body.paymentMethod,
      deliveryAddress: {
        addressId: "id" in address ? address.id : undefined,
        formattedAddress: address.formattedAddress,
        lat: address.lat,
        lng: address.lng
      }
    });
    if (order.status === "CONFIRMED") {
      await tryAutoDispatch(order.id);
    }
    await services.pgSync?.saveParentOrder(order).catch(() => {});

    const responseJson = { order };
    if (typeof idemKey === "string" && idemKey.length > 0) {
      await idempotency.save({
        actorId: user.id,
        endpoint: "POST /v1/orders/checkout",
        idempotencyKey: idemKey,
        requestHash: JSON.stringify(req.body),
        responseStatus: 201,
        responseJson
      });
    }

    return reply.status(201).send(responseJson);
  });

  app.get("/v1/orders", async (req) => {
    const user = identity.authenticate(req.headers.authorization);
    return { orders: orderCore.listOrdersForCustomer(asCustomerId(user.id)) };
  });

  app.get<{ Params: { parentOrderId: string } }>("/v1/orders/:parentOrderId", async (req) => {
    const user = identity.authenticate(req.headers.authorization);
    const order = orderCore.getOrder(asParentOrderId(req.params.parentOrderId));
    if (order.customerId !== user.id && !user.roles.includes("OPS") && !user.roles.includes("RIDER")) {
      throw new DomainError("FORBIDDEN", "Cannot view another customer's order", 403);
    }
    await dispatch.expireTimedOutOffers();
    const deliveryPlan = dispatch.getPlanForOrder(order.id);
    const assignment = dispatch.getActiveAssignmentForOrder(order.id);
    const rider = assignment ? dispatch.getRider(assignment.riderId) : undefined;
    return { order, deliveryPlan, assignment, rider };
  });

  app.post<{ Params: { parentOrderId: string } }>("/v1/orders/:parentOrderId/reorder", async (req) => {
    const user = identity.authenticate(req.headers.authorization);
    const cart = await orderCore.reorder(asCustomerId(user.id), asParentOrderId(req.params.parentOrderId));
    return { cart };
  });

  // Dev-friendly payment capture for customer-web UPI/Card/Wallet checkout flow
  app.post<{ Params: { parentOrderId: string } }>("/v1/orders/:parentOrderId/pay-demo", async (req) => {
    const user = identity.authenticate(req.headers.authorization);
    const order = orderCore.getOrder(asParentOrderId(req.params.parentOrderId));
    if (order.customerId !== user.id) {
      throw new DomainError("FORBIDDEN", "Cannot pay for another customer's order", 403);
    }
    if (order.status !== "PAYMENT_PENDING") {
      return { order };
    }
    const payload = {
      eventId: `demo_pay_${order.id}_${Date.now()}`,
      providerRef: order.paymentIntent.providerRef,
      eventType: "payment.captured" as const
    };
    const rawBody = JSON.stringify(payload);
    const sig = paymentAdapter.signWebhookPayload(rawBody);
    const res = await orderCore.handlePaymentWebhook(rawBody, sig, payload);
    if (res.order.status === "CONFIRMED") {
      await tryAutoDispatch(res.order.id);
    }
    return { order: res.order };
  });

  // Dev-friendly pipeline stepper to preview Instant Cart kitchen hold/release & multi-stop delivery
  app.post<{ Params: { parentOrderId: string } }>("/v1/orders/:parentOrderId/simulate-step", async (req) => {
    const user = identity.authenticate(req.headers.authorization);
    const parentOrderId = asParentOrderId(req.params.parentOrderId);
    const order = orderCore.getOrder(parentOrderId);
    if (order.customerId !== user.id) {
      throw new DomainError("FORBIDDEN", "Cannot simulate another customer's order", 403);
    }

    if (order.status === "CONFIRMED") {
      for (const mo of order.merchantOrders) {
        if (mo.status === "AWAITING_ACCEPTANCE") {
          await orderCore.merchantAccept(parentOrderId, mo.id);
        }
      }
      if (order.merchantOrders.length > 1) {
        await kitchenOrchestration.computeSchedulesForOrder(parentOrderId);
      }
    } else if (order.status === "IN_FULFILLMENT") {
      const activeAssign =
        dispatch.getActiveAssignmentForOrder(parentOrderId) ??
        (await dispatch.createPlanAndOffer(parentOrderId)).assignment;
      if (activeAssign.status === "OFFERED") {
        dispatch.acceptAssignment(activeAssign.id, activeAssign.riderId);
      }

      const readyToPrep = order.merchantOrders.filter(
        (m) => m.status === "READY_TO_PREP" || m.status === "SCHEDULED_HOLD"
      );
      const preparing = order.merchantOrders.filter((m) => m.status === "PREPARING" || m.status === "PACKING");
      if (readyToPrep.length > 0) {
        for (const mo of readyToPrep) {
          await orderCore.merchantUpdateStatus(parentOrderId, mo.id, "PREPARING");
          kitchenOrchestration.onMerchantMilestone(parentOrderId, mo.id, "PREPARING");
        }
        dispatch.simulateRiderStep(activeAssign.id, activeAssign.riderId);
      } else if (preparing.length > 0) {
        for (const mo of preparing) {
          await orderCore.merchantUpdateStatus(parentOrderId, mo.id, "READY_FOR_PICKUP");
        }
        const plan = dispatch.getPlanForOrder(parentOrderId);
        const firstStop = plan?.stops.find((s) => s.stopType === "PICKUP" && s.status === "PENDING");
        if (firstStop) {
          dispatch.arriveAtStop(activeAssign.id, firstStop.id, activeAssign.riderId);
        }
      } else if (order.merchantOrders.every((m) => m.status === "READY_FOR_PICKUP")) {
        const plan = dispatch.getPlanForOrder(parentOrderId);
        const pickupStops = plan?.stops.filter((s) => s.stopType === "PICKUP") ?? [];
        for (const stop of pickupStops) {
          dispatch.arriveAtStop(activeAssign.id, stop.id, activeAssign.riderId);
          if (stop.merchantOrderId) {
            await dispatch.confirmPickup(activeAssign.id, stop.merchantOrderId);
          }
        }
      }
    } else if (order.status === "OUT_FOR_DELIVERY") {
      const activeAssign = dispatch.getActiveAssignmentForOrder(parentOrderId);
      if (activeAssign && activeAssign.status === "ACTIVE") {
        const plan = dispatch.getPlanForOrder(parentOrderId);
        const dropStop = plan?.stops.find((s) => s.stopType === "DROP");
        if (dropStop) {
          dispatch.arriveAtStop(activeAssign.id, dropStop.id, activeAssign.riderId);
        }
        const res = await dispatch.confirmDrop(activeAssign.id);
        paymentsLedger.recordSettlementForOrder(parentOrderId, activeAssign.riderId);
        services.pgSync?.saveCompletedRide(res.plan, res.assignment).catch(() => undefined);
      } else {
        for (const mo of order.merchantOrders) {
          if (mo.status === "PICKED_UP") {
            await orderCore.merchantUpdateStatus(parentOrderId, mo.id, "COMPLETED");
          }
        }
      }
    }

    return { order: orderCore.getOrder(parentOrderId), deliveryPlan: dispatch.getPlanForOrder(parentOrderId) };
  });

  // Signed Payment Webhook
  app.post<{
    Body: { eventId: string; providerRef: string; eventType: "payment.captured" | "payment.failed" };
  }>("/v1/payments/webhook", async (req) => {
    const sig = String(req.headers["x-webhook-signature"] ?? "");
    const rawBody = JSON.stringify(req.body);
    const res = await orderCore.handlePaymentWebhook(rawBody, sig, req.body);
    if (res.order.status === "CONFIRMED") {
      await tryAutoDispatch(res.order.id);
    }
    return res;
  });

  // Merchant Partner Endpoints
  app.get("/v1/merchant/orders", async (req) => {
    const user = identity.authenticate(req.headers.authorization);
    identity.requireRole(user, ["MERCHANT", "OPS"]);
    const orders = orderCore.listAllOrders().map((o) => {
      const assignment = dispatch.getActiveAssignmentForOrder(o.id);
      const rider = assignment ? dispatch.getRider(assignment.riderId) : undefined;
      const plan = dispatch.getPlanForOrder(o.id);
      return {
        ...o,
        schedules: kitchenOrchestration.getSchedulesForOrder(o.id),
        riderInfo: assignment && rider
          ? {
              riderName: rider.name,
              assignmentStatus: assignment.status,
              stops: plan?.stops.map((s) => ({
                merchantOrderId: s.merchantOrderId,
                status: s.status
              }))
            }
          : undefined
      };
    });
    return { orders };
  });

  app.post<{ Params: { parentOrderId: string; merchantOrderId: string } }>(
    "/v1/merchant/orders/:parentOrderId/:merchantOrderId/accept",
    async (req) => {
      const user = identity.authenticate(req.headers.authorization);
      identity.requireRole(user, ["MERCHANT", "OPS"]);
      const parentOrderId = asParentOrderId(req.params.parentOrderId);
      const order = await orderCore.merchantAccept(
        parentOrderId,
        asMerchantOrderId(req.params.merchantOrderId)
      );
      const schedules =
        order.merchantOrders.length > 1
          ? await kitchenOrchestration.computeSchedulesForOrder(parentOrderId)
          : [];
      return { order, schedules };
    }
  );

  app.post<{
    Params: { parentOrderId: string; merchantOrderId: string };
    Body: { status: "PREPARING" | "PACKING" | "READY_FOR_PICKUP" };
  }>("/v1/merchant/orders/:parentOrderId/:merchantOrderId/status", async (req) => {
    const user = identity.authenticate(req.headers.authorization);
    identity.requireRole(user, ["MERCHANT", "OPS"]);
    const parentOrderId = asParentOrderId(req.params.parentOrderId);
    const merchantOrderId = asMerchantOrderId(req.params.merchantOrderId);
    const order = await orderCore.merchantUpdateStatus(
      parentOrderId,
      merchantOrderId,
      req.body.status
    );
    let releasedMerchantOrderIds: string[] = [];
    if (req.body.status === "PREPARING" || req.body.status === "READY_FOR_PICKUP") {
      const res = kitchenOrchestration.onMerchantMilestone(
        parentOrderId,
        merchantOrderId,
        req.body.status
      );
      releasedMerchantOrderIds = res.releasedMerchantOrderIds;
    }
    return { order, releasedMerchantOrderIds };
  });

  app.post<{
    Params: { parentOrderId: string; merchantOrderId: string };
    Body: { reason: string };
  }>("/v1/merchant/orders/:parentOrderId/:merchantOrderId/reject", async (req) => {
    const user = identity.authenticate(req.headers.authorization);
    identity.requireRole(user, ["MERCHANT", "OPS"]);
    const parentOrderId = asParentOrderId(req.params.parentOrderId);
    const merchantOrderId = asMerchantOrderId(req.params.merchantOrderId);
    const result = await orderCore.merchantReject(parentOrderId, merchantOrderId, req.body.reason);
    const refund =
      result.refundAmountMinor > 0
        ? await paymentsLedger.issueRefund({
            parentOrderId,
            merchantOrderId,
            amountMinor: result.refundAmountMinor,
            reason: `Merchant rejection (${result.fallbackApplied}): ${req.body.reason}`
          })
        : undefined;
    return { ...result, refund };
  });

  app.post<{
    Params: { parentOrderId: string; merchantOrderId: string };
    Body: { reason: string; extraMinutes?: number };
  }>("/v1/merchant/orders/:parentOrderId/:merchantOrderId/delay", async (req) => {
    const user = identity.authenticate(req.headers.authorization);
    identity.requireRole(user, ["MERCHANT", "OPS"]);
    const parentOrderId = asParentOrderId(req.params.parentOrderId);
    const merchantOrderId = asMerchantOrderId(req.params.merchantOrderId);
    const extraSec = Math.max(60, Math.min(3600, Math.round((req.body.extraMinutes ?? 5) * 60)));
    const schedule = kitchenOrchestration.reportDelay(
      parentOrderId,
      merchantOrderId,
      req.body.reason || "Preparation taking longer than expected",
      extraSec
    );
    return { schedule };
  });

  app.post<{
    Params: { parentOrderId: string; merchantOrderId: string };
  }>("/v1/merchant/orders/:parentOrderId/:merchantOrderId/handoff", async (req) => {
    const user = identity.authenticate(req.headers.authorization);
    identity.requireRole(user, ["MERCHANT", "OPS"]);
    const parentOrderId = asParentOrderId(req.params.parentOrderId);
    const merchantOrderId = asMerchantOrderId(req.params.merchantOrderId);
    const assignment = dispatch.getActiveAssignmentForOrder(parentOrderId);
    if (!assignment) {
      throw new DomainError("NO_ASSIGNMENT", "No rider assigned to this order yet", 409);
    }
    if (assignment.status === "OFFERED") {
      dispatch.acceptAssignment(assignment.id, assignment.riderId);
    }
    const plan = await dispatch.confirmPickup(assignment.id, merchantOrderId);
    return { plan, assignment };
  });

  app.get<{ Params: { parentOrderId: string } }>("/v1/orders/:parentOrderId/schedules", async (req) => {
    identity.authenticate(req.headers.authorization);
    return {
      schedules: kitchenOrchestration.getSchedulesForOrder(asParentOrderId(req.params.parentOrderId))
    };
  });

  app.get("/v1/merchant/catalog", async (req) => {
    const user = identity.authenticate(req.headers.authorization);
    identity.requireRole(user, ["MERCHANT", "OPS"]);
    const merchants = catalog.listMerchants().map((m) => ({
      ...m,
      items: catalog.getItemsForMerchant(m.id)
    }));
    return { merchants };
  });

  app.patch<{
    Params: { merchantId: string };
    Body: { isOpen: boolean; busyPrepBoostSec?: number };
  }>("/v1/merchant/stores/:merchantId/status", async (req) => {
    const user = identity.authenticate(req.headers.authorization);
    identity.requireRole(user, ["MERCHANT", "OPS"]);
    const merchant = catalog.setMerchantOpen(
      asId<MerchantId>(req.params.merchantId),
      req.body.isOpen,
      req.body.busyPrepBoostSec ?? 0
    );
    await services.pgSync?.updateMerchantState(merchant.id, merchant.isOpen, merchant.busyPrepBoostSec).catch(() => {});
    return { merchant };
  });

  app.patch<{ Params: { itemId: string }; Body: { inStock: boolean } }>(
    "/v1/merchant/catalog/items/:itemId/stock",
    async (req) => {
      const user = identity.authenticate(req.headers.authorization);
      identity.requireRole(user, ["MERCHANT", "OPS"]);
      return { item: catalog.setItemStock(req.params.itemId, req.body.inStock) };
    }
  );

  // Rider Dispatch Endpoints
  app.get("/v1/rider/me", async (req) => {
    const user = identity.authenticate(req.headers.authorization);
    identity.requireRole(user, ["RIDER"]);
    await dispatch.expireTimedOutOffers();
    const riderId = asId<RiderId>(user.id);
    const rider = dispatch.getRider(riderId);
    const allAssignments = dispatch.getRiderAssignments(riderId).map(({ assignment, plan }) => {
      let order: ReturnType<typeof orderCore.getOrder> | undefined;
      try {
        order = orderCore.getOrder(assignment.parentOrderId);
      } catch {
        order = undefined;
      }
      return {
        assignment,
        plan,
        orderSummary: order
          ? {
              id: order.id,
              status: order.status,
              totalAmountMinor: order.totalAmountMinor,
              customerAddress: order.deliveryAddressSnapshot.formattedAddress,
              merchantCount: order.merchantOrders.length,
              merchantOrderStatuses: Object.fromEntries(
                order.merchantOrders.map((mo) => [mo.id, mo.status])
              )
            }
          : undefined
      };
    });
    const active = allAssignments.find(
      (x) =>
        x.assignment.status === "OFFERED" ||
        x.assignment.status === "ACCEPTED" ||
        x.assignment.status === "ACTIVE"
    );
    const history = allAssignments.filter(
      (x) => x.assignment.status !== "OFFERED" && x.assignment.status !== "ACCEPTED" && x.assignment.status !== "ACTIVE"
    );
    return { rider, active, history };
  });

  app.patch<{ Body: { isOnline: boolean; lat?: number; lng?: number } }>("/v1/rider/status", async (req) => {
    const user = identity.authenticate(req.headers.authorization);
    identity.requireRole(user, ["RIDER"]);
    return {
      rider: dispatch.updateRiderStatus(asId<RiderId>(user.id), req.body.isOnline, req.body.lat, req.body.lng)
    };
  });

  app.post<{ Params: { parentOrderId: string } }>("/v1/rider/dispatch/:parentOrderId/assign", async (req) => {
    const user = identity.authenticate(req.headers.authorization);
    identity.requireRole(user, ["OPS", "RIDER", "MERCHANT"]);
    return dispatch.createPlanAndOffer(asParentOrderId(req.params.parentOrderId));
  });

  app.post<{ Params: { assignmentId: string } }>("/v1/rider/assignments/:assignmentId/accept", async (req) => {
    const user = identity.authenticate(req.headers.authorization);
    identity.requireRole(user, ["RIDER"]);
    return { assignment: dispatch.acceptAssignment(asId<AssignmentId>(req.params.assignmentId), asId<RiderId>(user.id)) };
  });

  app.post<{ Params: { assignmentId: string } }>("/v1/rider/assignments/:assignmentId/decline", async (req) => {
    const user = identity.authenticate(req.headers.authorization);
    identity.requireRole(user, ["RIDER"]);
    return dispatch.declineOrTimeoutAssignment(
      asId<AssignmentId>(req.params.assignmentId),
      asId<RiderId>(user.id),
      "DECLINED"
    );
  });

  app.post<{ Params: { assignmentId: string; stopId: string } }>(
    "/v1/rider/assignments/:assignmentId/stops/:stopId/arrive",
    async (req) => {
      const user = identity.authenticate(req.headers.authorization);
      identity.requireRole(user, ["RIDER"]);
      return {
        plan: dispatch.arriveAtStop(
          asId<AssignmentId>(req.params.assignmentId),
          asId<DeliveryStopId>(req.params.stopId),
          asId<RiderId>(user.id)
        )
      };
    }
  );

  app.post<{ Params: { assignmentId: string } }>(
    "/v1/rider/assignments/:assignmentId/simulate-move",
    async (req) => {
      const user = identity.authenticate(req.headers.authorization);
      identity.requireRole(user, ["RIDER"]);
      return dispatch.simulateRiderStep(asId<AssignmentId>(req.params.assignmentId), asId<RiderId>(user.id));
    }
  );

  app.post<{ Params: { assignmentId: string; merchantOrderId: string } }>(
    "/v1/rider/assignments/:assignmentId/pickup/:merchantOrderId",
    async (req) => {
      const user = identity.authenticate(req.headers.authorization);
      identity.requireRole(user, ["RIDER"]);
      const assignmentId = asId<AssignmentId>(req.params.assignmentId);
      const merchantOrderId = asMerchantOrderId(req.params.merchantOrderId);

      // Ensure kitchen milestone reaches READY_FOR_PICKUP if rider confirms pickup first
      const myAssign = dispatch
        .getRiderAssignments(asId<RiderId>(user.id))
        .find((x) => x.assignment.id === assignmentId);
      if (myAssign) {
        const order = orderCore.getOrder(myAssign.assignment.parentOrderId);
        const mo = order.merchantOrders.find((m) => m.id === merchantOrderId);
        if (mo && mo.status === "AWAITING_ACCEPTANCE") {
          await orderCore.merchantAccept(order.id, mo.id);
        }
        const refreshed = orderCore.getOrder(order.id).merchantOrders.find((m) => m.id === merchantOrderId);
        if (refreshed && (refreshed.status === "READY_TO_PREP" || refreshed.status === "SCHEDULED_HOLD")) {
          await orderCore.merchantUpdateStatus(order.id, mo!.id, "PREPARING");
        }
        const refreshed2 = orderCore.getOrder(order.id).merchantOrders.find((m) => m.id === merchantOrderId);
        if (refreshed2 && (refreshed2.status === "PREPARING" || refreshed2.status === "PACKING")) {
          await orderCore.merchantUpdateStatus(order.id, mo!.id, "READY_FOR_PICKUP");
        }
      }

      return {
        plan: await dispatch.confirmPickup(assignmentId, merchantOrderId)
      };
    }
  );

  app.post<{ Params: { assignmentId: string } }>("/v1/rider/assignments/:assignmentId/deliver", async (req) => {
    const user = identity.authenticate(req.headers.authorization);
    identity.requireRole(user, ["RIDER"]);
    const result = await dispatch.confirmDrop(asId<AssignmentId>(req.params.assignmentId));
    const settlement = paymentsLedger.recordSettlementForOrder(
      result.plan.parentOrderId,
      asId<RiderId>(user.id)
    );
    services.pgSync?.saveCompletedRide(result.plan, result.assignment).catch(() => undefined);
    return { ...result, settlement };
  });

  // Phase 2: Ratings, Self-Serve Support, Number Masking, Partner Financials & Reconciliation
  app.post<{
    Params: { parentOrderId: string };
    Body: { merchantOrderId: string; riderId?: string; merchantScore: number; riderScore?: number; comment?: string };
  }>("/v1/orders/:parentOrderId/ratings", async (req, reply) => {
    const user = identity.authenticate(req.headers.authorization);
    const review = ratingsSupport.submitRating(asCustomerId(user.id), {
      parentOrderId: asParentOrderId(req.params.parentOrderId),
      merchantOrderId: asMerchantOrderId(req.body.merchantOrderId),
      riderId: req.body.riderId ? asId<RiderId>(req.body.riderId) : undefined,
      merchantScore: req.body.merchantScore,
      riderScore: req.body.riderScore,
      comment: req.body.comment
    });
    return reply.status(201).send({ review });
  });

  app.get<{ Params: { merchantId: string } }>("/v1/merchants/:merchantId/ratings", async (req) => {
    return ratingsSupport.getMerchantRatings(asId<MerchantId>(req.params.merchantId));
  });

  app.post<{
    Body: {
      parentOrderId: string;
      merchantOrderId?: string;
      issueType: SupportIssueType;
      description: string;
      claimedAmountMinor?: number;
    };
  }>("/v1/support/tickets", async (req, reply) => {
    const user = identity.authenticate(req.headers.authorization);
    const parentOrderId = asParentOrderId(req.body.parentOrderId);
    const ticket = ratingsSupport.createSupportTicket(asCustomerId(user.id), {
      parentOrderId,
      merchantOrderId: req.body.merchantOrderId ? asMerchantOrderId(req.body.merchantOrderId) : undefined,
      issueType: req.body.issueType,
      description: req.body.description,
      claimedAmountMinor: req.body.claimedAmountMinor
    });
    let refund = undefined;
    if (ticket.resolutionType === "INSTANT_REFUND" && ticket.refundAmountMinor > 0) {
      refund = await paymentsLedger.issueRefund({
        parentOrderId,
        merchantOrderId: ticket.merchantOrderId,
        amountMinor: ticket.refundAmountMinor,
        reason: `Self-serve support ticket ${ticket.id}: ${ticket.issueType}`
      });
    }
    return reply.status(201).send({ ticket, refund });
  });

  app.get("/v1/support/tickets", async (req) => {
    const user = identity.authenticate(req.headers.authorization);
    return { tickets: ratingsSupport.listTicketsForCustomer(asCustomerId(user.id)) };
  });

  app.post<{ Params: { parentOrderId: string } }>("/v1/orders/:parentOrderId/masked-call", async (req) => {
    const user = identity.authenticate(req.headers.authorization);
    return {
      session: ratingsSupport.createMaskedCallSession(
        asCustomerId(user.id),
        asParentOrderId(req.params.parentOrderId)
      )
    };
  });

  app.get<{ Querystring: { merchantId?: string } }>("/v1/merchant/payouts", async (req) => {
    const user = identity.authenticate(req.headers.authorization);
    identity.requireRole(user, ["MERCHANT", "OPS"]);
    return {
      payouts: paymentsLedger.listMerchantPayouts(
        req.query.merchantId ? asId<MerchantId>(req.query.merchantId) : undefined
      )
    };
  });

  app.get("/v1/rider/earnings", async (req) => {
    const user = identity.authenticate(req.headers.authorization);
    identity.requireRole(user, ["RIDER"]);
    return { earnings: paymentsLedger.listRiderEarnings(asId<RiderId>(user.id)) };
  });

  app.post("/v1/ops/reconcile", async (req) => {
    const user = identity.authenticate(req.headers.authorization);
    identity.requireRole(user, ["OPS", "ADMIN"]);
    return { report: paymentsLedger.runReconciliation() };
  });

  app.get("/v1/ops/audit-records", async (req) => {
    const user = identity.authenticate(req.headers.authorization);
    identity.requireRole(user, ["OPS", "ADMIN"]);
    return { records: ratingsSupport.listAuditRecords() };
  });

  // Sync real Swiggy restaurants & menus into our CatalogService via read-only Swiggy MCP
  app.post<{
    Body: { addressId: string; query: string; swiggyAccessToken?: string };
  }>("/v1/ops/import-swiggy-mcp", async (req) => {
    const user = identity.authenticate(req.headers.authorization);
    identity.requireRole(user, ["OPS", "ADMIN"]);

    const importer = new SwiggyMcpReadOnlyImporter({
      authProvider: req.body.swiggyAccessToken
        ? new SimpleBearerOAuthProvider(req.body.swiggyAccessToken)
        : undefined
    });

    const restaurants = await importer.searchRestaurants(req.body.addressId, req.body.query);
    const importedMerchantIds: string[] = [];

    for (const r of restaurants) {
      const merchantId = asId<MerchantId>(r.externalId);
      const menuItems = await importer.getRestaurantMenu(r.externalId);
      catalog.registerMerchant(
        {
          id: merchantId,
          ownerUserId: "merchant-user-1",
          name: r.name,
          slug: r.externalId,
          city: r.city,
          area: r.area,
          address: `${r.area}, ${r.city}`,
          lat: r.lat,
          lng: r.lng,
          cuisines: r.cuisines,
          costForTwoMinor: r.costForTwoMinor,
          isVegOnly: r.isVegOnly,
          isOpen: true,
          busyPrepBoostSec: 0,
          baselinePrepSec: 900,
          avgRating: r.avgRating,
          totalRatingsString: "Swiggy Live"
        },
        menuItems.map((m) => ({
          id: m.externalId,
          merchantId,
          categoryName: m.categoryName,
          name: m.name,
          description: m.description,
          dietaryTag: m.dietaryTag,
          basePriceMinor: m.priceMinor,
          packagingMinor: 1500,
          holdingPolicyClass: "STANDARD",
          inStock: m.inStock,
          isRecommended: true,
          variants: [],
          addonGroups: []
        }))
      );
      importedMerchantIds.push(merchantId);
    }

    return { importedCount: importedMerchantIds.length, importedMerchantIds };
  });

  // Phase 4: Dynamic Recovery, Split Delivery, Customer Consent & Ops Override Workbench
  app.post<{
    Params: { parentOrderId: string };
    Body: { delayedMerchantOrderId: string; additionalDelaySeconds: number };
  }>("/v1/recovery/evaluate/:parentOrderId", async (req) => {
    const user = identity.authenticate(req.headers.authorization);
    identity.requireRole(user, ["OPS", "ADMIN", "MERCHANT"]);
    const recoveryCase = await recovery.evaluateDelay({
      parentOrderId: asParentOrderId(req.params.parentOrderId),
      delayedMerchantOrderId: asMerchantOrderId(req.body.delayedMerchantOrderId),
      additionalDelaySeconds: req.body.additionalDelaySeconds
    });
    return { recoveryCase };
  });

  app.post<{
    Params: { caseId: string };
    Body: { chosenStrategy: RecoveryStrategy; reason: string };
  }>("/v1/recovery/cases/:caseId/override", async (req) => {
    const user = identity.authenticate(req.headers.authorization);
    identity.requireRole(user, ["OPS", "ADMIN"]);
    return {
      recoveryCase: recovery.overrideCase(
        req.params.caseId,
        user.id,
        req.body.chosenStrategy,
        req.body.reason
      )
    };
  });

  app.post<{ Params: { caseId: string } }>("/v1/recovery/cases/:caseId/execute-split", async (req) => {
    const user = identity.authenticate(req.headers.authorization);
    identity.requireRole(user, ["OPS", "ADMIN"]);
    return recovery.executeSplitDelivery(req.params.caseId);
  });

  app.post<{
    Params: { parentOrderId: string };
    Body: { decision: "ACCEPT_SPLIT" | "CONTINUE_WAIT" | "CANCEL_ALL" };
  }>("/v1/orders/:parentOrderId/consent", async (req) => {
    const user = identity.authenticate(req.headers.authorization);
    const order = orderCore.getOrder(asParentOrderId(req.params.parentOrderId));
    if (order.customerId !== user.id) {
      throw new DomainError("FORBIDDEN", "Cannot resolve consent for another customer's order", 403);
    }
    return { order: recovery.resolveCustomerConsent(order.id, req.body.decision) };
  });

  app.get("/v1/ops/recovery-cases", async (req) => {
    const user = identity.authenticate(req.headers.authorization);
    identity.requireRole(user, ["OPS", "ADMIN"]);
    return { cases: recovery.listCases(), audits: recovery.listAudits() };
  });

  // Ops Endpoints
  app.get("/v1/ops/orders", async (req) => {
    const user = identity.authenticate(req.headers.authorization);
    identity.requireRole(user, ["OPS", "ADMIN"]);
    return { orders: orderCore.listAllOrders() };
  });

  const services: AppServices = {
    paymentAdapter,
    identity,
    catalog,
    discovery,
    cartPricing,
    orderCore,
    dispatch,
    kitchenOrchestration,
    ratingsSupport,
    paymentsLedger,
    recovery
  };
  return Object.assign(app, { services });
}
