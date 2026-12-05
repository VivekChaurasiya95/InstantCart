import Fastify, { FastifyInstance } from "fastify";
import { LocalMockMapsAdapter, LocalMockPaymentAdapter } from "@instantcart/adapters";
import { CartPricingService, FallbackPreference } from "@instantcart/cart-pricing";
import { CatalogService } from "@instantcart/catalog";
import { InMemoryIdempotencyStore, InMemoryInboxStore, InMemoryOutboxStore } from "@instantcart/db";
import { DispatchRoutingService } from "@instantcart/dispatch-routing";
import { DiscoveryService } from "@instantcart/discovery";
import { IdentityService, asCustomerId } from "@instantcart/identity";
import { OrderCoreService, asMerchantOrderId, asParentOrderId } from "@instantcart/order-core";
import { InMemoryPolicyService } from "@instantcart/policy-config";
import {
  AssignmentId,
  CorrelationContext,
  CorrelationId,
  DomainError,
  MerchantId,
  RiderId,
  asId,
  newId
} from "@instantcart/shared-kernel";
import { seedDemoData } from "./seed.js";

export interface AppServices {
  readonly paymentAdapter: LocalMockPaymentAdapter;
  readonly identity: IdentityService;
  readonly catalog: CatalogService;
  readonly discovery: DiscoveryService;
  readonly cartPricing: CartPricingService;
  readonly orderCore: OrderCoreService;
  readonly dispatch: DispatchRoutingService;
}

export function buildApp(): FastifyInstance & { services: AppServices } {
  const app = Fastify({ logger: false });

  const policyService = new InMemoryPolicyService();
  const mapsAdapter = new LocalMockMapsAdapter();
  const paymentAdapter = new LocalMockPaymentAdapter(process.env.PAYMENT_WEBHOOK_SECRET);
  const outbox = new InMemoryOutboxStore();
  const inbox = new InMemoryInboxStore();
  const idempotency = new InMemoryIdempotencyStore();

  const identity = new IdentityService(mapsAdapter);
  const catalog = new CatalogService();
  const discovery = new DiscoveryService(catalog, mapsAdapter);
  const cartPricing = new CartPricingService(catalog, policyService);
  const orderCore = new OrderCoreService(cartPricing, catalog, paymentAdapter, policyService, outbox, inbox);
  const dispatch = new DispatchRoutingService(catalog, orderCore, mapsAdapter);

  seedDemoData(identity, catalog, dispatch);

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
    return identity.requestOtp(req.body.phone);
  });

  app.post<{ Body: { phone: string; otp: string; fullName?: string } }>("/v1/auth/verify", async (req) => {
    return identity.verifyOtp(req.body.phone, req.body.otp, req.body.fullName);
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
    if (order.customerId !== user.id && !user.roles.includes("OPS")) {
      throw new DomainError("FORBIDDEN", "Cannot view another customer's order", 403);
    }
    const deliveryPlan = dispatch.getPlanForOrder(order.id);
    return { order, deliveryPlan };
  });

  app.post<{ Params: { parentOrderId: string } }>("/v1/orders/:parentOrderId/reorder", async (req) => {
    const user = identity.authenticate(req.headers.authorization);
    const cart = await orderCore.reorder(asCustomerId(user.id), asParentOrderId(req.params.parentOrderId));
    return { cart };
  });

  // Signed Payment Webhook
  app.post<{
    Body: { eventId: string; providerRef: string; eventType: "payment.captured" | "payment.failed" };
  }>("/v1/payments/webhook", async (req) => {
    const sig = String(req.headers["x-webhook-signature"] ?? "");
    const rawBody = JSON.stringify(req.body);
    return orderCore.handlePaymentWebhook(rawBody, sig, req.body);
  });

  // Merchant Partner Endpoints
  app.post<{ Params: { parentOrderId: string; merchantOrderId: string } }>(
    "/v1/merchant/orders/:parentOrderId/:merchantOrderId/accept",
    async (req) => {
      const user = identity.authenticate(req.headers.authorization);
      identity.requireRole(user, ["MERCHANT", "OPS"]);
      const order = await orderCore.merchantAccept(
        asParentOrderId(req.params.parentOrderId),
        asMerchantOrderId(req.params.merchantOrderId)
      );
      return { order };
    }
  );

  app.post<{
    Params: { parentOrderId: string; merchantOrderId: string };
    Body: { status: "PREPARING" | "PACKING" | "READY_FOR_PICKUP" };
  }>("/v1/merchant/orders/:parentOrderId/:merchantOrderId/status", async (req) => {
    const user = identity.authenticate(req.headers.authorization);
    identity.requireRole(user, ["MERCHANT", "OPS"]);
    const order = await orderCore.merchantUpdateStatus(
      asParentOrderId(req.params.parentOrderId),
      asMerchantOrderId(req.params.merchantOrderId),
      req.body.status
    );
    return { order };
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

  app.post<{ Params: { assignmentId: string; merchantOrderId: string } }>(
    "/v1/rider/assignments/:assignmentId/pickup/:merchantOrderId",
    async (req) => {
      const user = identity.authenticate(req.headers.authorization);
      identity.requireRole(user, ["RIDER"]);
      return {
        plan: await dispatch.confirmPickup(
          asId<AssignmentId>(req.params.assignmentId),
          asMerchantOrderId(req.params.merchantOrderId)
        )
      };
    }
  );

  app.post<{ Params: { assignmentId: string } }>("/v1/rider/assignments/:assignmentId/deliver", async (req) => {
    const user = identity.authenticate(req.headers.authorization);
    identity.requireRole(user, ["RIDER"]);
    return dispatch.confirmDrop(asId<AssignmentId>(req.params.assignmentId));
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
    dispatch
  };
  return Object.assign(app, { services });
}
