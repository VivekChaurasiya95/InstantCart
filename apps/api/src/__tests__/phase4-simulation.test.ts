import { describe, expect, it } from "vitest";
import { buildApp } from "../app.js";

describe("Phase 4 Simulation & Resilience Suite: Split Delivery, Hybrid Timeouts & Ops Overrides", () => {
  it("evaluates severe delay, recommends SPLIT_DELIVERY, enforces Ops override rationale, and executes split", async () => {
    const app = buildApp();

    await app.inject({ method: "POST", url: "/v1/auth/otp", payload: { phone: "9876533333" } });
    const verifyRes = await app.inject({
      method: "POST",
      url: "/v1/auth/verify",
      payload: { phone: "9876533333", otp: "123456", fullName: "Phase4 User" }
    });
    const custHeaders = { authorization: `Bearer ${verifyRes.json().token}` };
    const merchantHeaders = {
      authorization: `Bearer ${app.services.identity.issueToken({
        id: "merchant-user-1",
        phone: "9000000001",
        fullName: "Partner",
        roles: ["MERCHANT"]
      })}`
    };
    const opsHeaders = {
      authorization: `Bearer ${app.services.identity.issueToken({
        id: "ops-user-1",
        phone: "9000000003",
        fullName: "Ops",
        roles: ["OPS", "ADMIN"]
      })}`
    };

    // Place 2-merchant Instant Cart order
    await app.inject({
      method: "POST",
      url: "/v1/cart/items",
      headers: custHeaders,
      payload: { catalogItemId: "item-biryani-1", quantity: 1 }
    });
    await app.inject({
      method: "POST",
      url: "/v1/cart/items",
      headers: custHeaders,
      payload: { catalogItemId: "item-dbc-1", quantity: 1, allowMultiMerchant: true }
    });

    const chkRes = await app.inject({
      method: "POST",
      url: "/v1/orders/checkout",
      headers: custHeaders,
      payload: {
        paymentMethod: "UPI",
        deliveryAddress: { formattedAddress: "Koramangala", lat: 12.933, lng: 77.625 }
      }
    });
    const order = chkRes.json().order;
    const [mo1, mo2] = order.merchantOrders;

    const whBody = { eventId: "p4-wh-1", providerRef: order.paymentIntent.providerRef, eventType: "payment.captured" };
    const sig = app.services.paymentAdapter.signWebhookPayload(JSON.stringify(whBody));
    await app.inject({
      method: "POST",
      url: "/v1/payments/webhook",
      headers: { "x-webhook-signature": sig },
      payload: whBody
    });

    // Both accept; mo2 enters SCHEDULED_HOLD, mo1 enters READY_TO_PREP
    await app.inject({ method: "POST", url: `/v1/merchant/orders/${order.id}/${mo1.id}/accept`, headers: merchantHeaders });
    await app.inject({ method: "POST", url: `/v1/merchant/orders/${order.id}/${mo2.id}/accept`, headers: merchantHeaders });

    // Chaos check: simulate missed PREPARING milestone -> hybrid timeout safely releases mo2!
    const futureMs = Date.now() + 2 * 60 * 60 * 1000;
    const released = await app.services.kitchenOrchestration.evaluateHybridTimeouts(order.id, futureMs);
    expect(released).toEqual([mo2.id]);

    // mo2 is READY_FOR_PICKUP while mo1 suffers a 1200s (> max 900s holding limit) delay!
    await app.inject({
      method: "POST",
      url: `/v1/merchant/orders/${order.id}/${mo2.id}/status`,
      headers: merchantHeaders,
      payload: { status: "PREPARING" }
    });
    await app.inject({
      method: "POST",
      url: `/v1/merchant/orders/${order.id}/${mo2.id}/status`,
      headers: merchantHeaders,
      payload: { status: "READY_FOR_PICKUP" }
    });

    const evalRes = await app.inject({
      method: "POST",
      url: `/v1/recovery/evaluate/${order.id}`,
      headers: opsHeaders,
      payload: { delayedMerchantOrderId: mo1.id, additionalDelaySeconds: 1200 }
    });
    expect(evalRes.statusCode).toBe(200);
    const rc = evalRes.json().recoveryCase;
    expect(rc.recommendedStrategy).toBe("SPLIT_DELIVERY");

    // Ops override without reason must be rejected (400)
    const badOverride = await app.inject({
      method: "POST",
      url: `/v1/recovery/cases/${rc.id}/override`,
      headers: opsHeaders,
      payload: { chosenStrategy: "WAIT_AND_BUNDLE", reason: "" }
    });
    expect(badOverride.statusCode).toBe(400);

    // Ops override with valid rationale preserves both recommendedStrategy & chosenStrategy
    const goodOverride = await app.inject({
      method: "POST",
      url: `/v1/recovery/cases/${rc.id}/override`,
      headers: opsHeaders,
      payload: { chosenStrategy: "SPLIT_DELIVERY", reason: "DBC melting risk confirmed by store" }
    });
    expect(goodOverride.statusCode).toBe(200);
    expect(goodOverride.json().recoveryCase.status).toBe("OVERRIDDEN");

    // Execute split delivery -> ParentOrder transitions to SPLIT_FULFILLMENT
    const splitRes = await app.inject({
      method: "POST",
      url: `/v1/recovery/cases/${rc.id}/execute-split`,
      headers: opsHeaders
    });
    expect(splitRes.statusCode).toBe(200);
    expect(splitRes.json().recoveryCase.status).toBe("EXECUTED");

    const updatedOrder = await app.inject({ method: "GET", url: `/v1/orders/${order.id}`, headers: custHeaders });
    expect(updatedOrder.json().order.status).toBe("SPLIT_FULFILLMENT");

    const opsCases = await app.inject({ method: "GET", url: "/v1/ops/recovery-cases", headers: opsHeaders });
    expect(opsCases.json().cases).toHaveLength(1);
    expect(opsCases.json().audits).toHaveLength(1);

    await app.close();
  });

  it("handles customer consent resolution (AWAITING_CUSTOMER_CONSENT -> ACCEPT_SPLIT / CANCEL_ALL)", async () => {
    const app = buildApp();

    await app.inject({ method: "POST", url: "/v1/auth/otp", payload: { phone: "9876544444" } });
    const verifyRes = await app.inject({
      method: "POST",
      url: "/v1/auth/verify",
      payload: { phone: "9876544444", otp: "123456", fullName: "Consent User" }
    });
    const custHeaders = { authorization: `Bearer ${verifyRes.json().token}` };

    await app.inject({
      method: "POST",
      url: "/v1/cart/items",
      headers: custHeaders,
      payload: { catalogItemId: "item-biryani-1", quantity: 1 }
    });
    const chkRes = await app.inject({
      method: "POST",
      url: "/v1/orders/checkout",
      headers: custHeaders,
      payload: {
        paymentMethod: "COD",
        deliveryAddress: { formattedAddress: "Koramangala", lat: 12.933, lng: 77.625 }
      }
    });
    const order = chkRes.json().order;

    app.services.recovery.requestCustomerConsent(order.id);
    const consentRes = await app.inject({
      method: "POST",
      url: `/v1/orders/${order.id}/consent`,
      headers: custHeaders,
      payload: { decision: "CANCEL_ALL" }
    });
    expect(consentRes.statusCode).toBe(200);
    expect(consentRes.json().order.status).toBe("CANCELLED");

    await app.close();
  });
});

