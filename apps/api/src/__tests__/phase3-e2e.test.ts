import { describe, expect, it } from "vitest";
import { buildApp } from "../app.js";
import { SEED_MERCHANT_1_ID, SEED_MERCHANT_2_ID, SEED_RIDER_1_ID } from "../seed.js";

describe("Phase 3 E2E: Native Instant Cart V1 (N > 1)", () => {
  it("coordinates 2 compatible merchants with readiness hold/release, COD gate, and 2-stop dispatch", async () => {
    const app = buildApp();

    await app.inject({ method: "POST", url: "/v1/auth/otp", payload: { phone: "9876511111" } });
    const verifyRes = await app.inject({
      method: "POST",
      url: "/v1/auth/verify",
      payload: { phone: "9876511111", otp: "123456", fullName: "InstantCart User" }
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
    const riderHeaders = {
      authorization: `Bearer ${app.services.identity.issueToken({
        id: SEED_RIDER_1_ID,
        phone: "9000000002",
        fullName: "Ravi",
        roles: ["RIDER"]
      })}`
    };

    // 1. Add Merchant 1 (Meghana Foods, 900s prep) -> check compatible nearby stores
    await app.inject({
      method: "POST",
      url: "/v1/cart/items",
      headers: custHeaders,
      payload: { catalogItemId: "item-biryani-1", quantity: 1 }
    });

    const compatRes = await app.inject({
      method: "GET",
      url: `/v1/discovery/compatible-stores?primaryMerchantId=${SEED_MERCHANT_1_ID}&lat=12.933&lng=77.625`
    });
    expect(compatRes.statusCode).toBe(200);
    const compatStores = compatRes.json().stores as Array<{ id: string }>;
    expect(compatStores.length).toBeGreaterThanOrEqual(1);
    expect(compatStores.some((s) => s.id === SEED_MERCHANT_2_ID)).toBe(true);

    // 2. Add Merchant 2 (Corner House DBC, 300s prep) with allowMultiMerchant: true
    const cartRes = await app.inject({
      method: "POST",
      url: "/v1/cart/items",
      headers: custHeaders,
      payload: { catalogItemId: "item-dbc-1", quantity: 1, allowMultiMerchant: true }
    });
    expect(cartRes.statusCode).toBe(200);
    expect(cartRes.json().cart.merchantGroups).toHaveLength(2);

    // 3. COD is blocked on N > 1 orders by policy
    const codRes = await app.inject({
      method: "POST",
      url: "/v1/orders/checkout",
      headers: custHeaders,
      payload: {
        paymentMethod: "COD",
        deliveryAddress: { formattedAddress: "Koramangala", lat: 12.933, lng: 77.625 }
      }
    });
    expect(codRes.statusCode).toBe(400);
    expect(codRes.json().error.code).toBe("COD_NOT_ALLOWED");

    // 4. UPI Checkout + Signed Webhook
    const chkRes = await app.inject({
      method: "POST",
      url: "/v1/orders/checkout",
      headers: custHeaders,
      payload: {
        paymentMethod: "UPI",
        deliveryAddress: { formattedAddress: "Koramangala", lat: 12.933, lng: 77.625 }
      }
    });
    expect(chkRes.statusCode).toBe(201);
    const order = chkRes.json().order;
    const [mo1, mo2] = order.merchantOrders;

    const whBody = { eventId: "p3-wh-1", providerRef: order.paymentIntent.providerRef, eventType: "payment.captured" };
    const sig = app.services.paymentAdapter.signWebhookPayload(JSON.stringify(whBody));
    await app.inject({
      method: "POST",
      url: "/v1/payments/webhook",
      headers: { "x-webhook-signature": sig },
      payload: whBody
    });

    // 5. Both merchants accept: Anchor (900s) -> READY_TO_PREP; Shorter prep (300s) -> SCHEDULED_HOLD
    const acc1 = await app.inject({
      method: "POST",
      url: `/v1/merchant/orders/${order.id}/${mo1.id}/accept`,
      headers: merchantHeaders
    });
    expect(acc1.json().order.merchantOrders[0].status).toBe("READY_TO_PREP");
    expect(acc1.json().schedules).toHaveLength(2);

    const acc2 = await app.inject({
      method: "POST",
      url: `/v1/merchant/orders/${order.id}/${mo2.id}/accept`,
      headers: merchantHeaders
    });
    expect(acc2.json().order.merchantOrders[1].status).toBe("SCHEDULED_HOLD");

    // 6. Anchor emits PREPARING -> automatically releases sibling from SCHEDULED_HOLD -> READY_TO_PREP!
    const prep1 = await app.inject({
      method: "POST",
      url: `/v1/merchant/orders/${order.id}/${mo1.id}/status`,
      headers: merchantHeaders,
      payload: { status: "PREPARING" }
    });
    expect(prep1.json().releasedMerchantOrderIds).toEqual([mo2.id]);
    expect(prep1.json().order.merchantOrders[1].status).toBe("READY_TO_PREP");

    // Both mark READY_FOR_PICKUP
    await app.inject({
      method: "POST",
      url: `/v1/merchant/orders/${order.id}/${mo1.id}/status`,
      headers: merchantHeaders,
      payload: { status: "READY_FOR_PICKUP" }
    });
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

    // 7. 2-Stop Dispatch (2 PICKUP + 1 DROP), Rider Pickups & Deliver with multi-stop bonus
    const assignRes = await app.inject({
      method: "POST",
      url: `/v1/rider/dispatch/${order.id}/assign`,
      headers: riderHeaders
    });
    expect(assignRes.json().plan.stops).toHaveLength(3);
    const assignmentId = assignRes.json().assignment.id as string;

    await app.inject({ method: "POST", url: `/v1/rider/assignments/${assignmentId}/accept`, headers: riderHeaders });
    await app.inject({ method: "POST", url: `/v1/rider/assignments/${assignmentId}/pickup/${mo1.id}`, headers: riderHeaders });
    await app.inject({ method: "POST", url: `/v1/rider/assignments/${assignmentId}/pickup/${mo2.id}`, headers: riderHeaders });

    const deliverRes = await app.inject({
      method: "POST",
      url: `/v1/rider/assignments/${assignmentId}/deliver`,
      headers: riderHeaders
    });
    expect(deliverRes.statusCode).toBe(200);
    expect(deliverRes.json().settlement.payouts).toHaveLength(2);
    expect(deliverRes.json().settlement.riderEarning.multiStopBonusMinor).toBe(1500);

    const finalOrder = await app.inject({ method: "GET", url: `/v1/orders/${order.id}`, headers: custHeaders });
    expect(finalOrder.json().order.status).toBe("DELIVERED");

    await app.close();
  });

  it("handles pre-prep partial merchant rejection with PROCEED_WITH_REMAINING and automatic partial refund", async () => {
    const app = buildApp();

    await app.inject({ method: "POST", url: "/v1/auth/otp", payload: { phone: "9876522222" } });
    const verifyRes = await app.inject({
      method: "POST",
      url: "/v1/auth/verify",
      payload: { phone: "9876522222", otp: "123456", fullName: "Fallback User" }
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
    const riderHeaders = {
      authorization: `Bearer ${app.services.identity.issueToken({
        id: SEED_RIDER_1_ID,
        phone: "9000000002",
        fullName: "Ravi",
        roles: ["RIDER"]
      })}`
    };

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
    await app.inject({
      method: "PATCH",
      url: "/v1/cart/meta",
      headers: custHeaders,
      payload: { fallbackPreference: "PROCEED_WITH_REMAINING" }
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

    const whBody = { eventId: "p3-wh-2", providerRef: order.paymentIntent.providerRef, eventType: "payment.captured" };
    const sig = app.services.paymentAdapter.signWebhookPayload(JSON.stringify(whBody));
    await app.inject({
      method: "POST",
      url: "/v1/payments/webhook",
      headers: { "x-webhook-signature": sig },
      payload: whBody
    });

    // Merchant 2 rejects -> partial refund issued automatically; Merchant 1 proceeds
    const rejectRes = await app.inject({
      method: "POST",
      url: `/v1/merchant/orders/${order.id}/${mo2.id}/reject`,
      headers: merchantHeaders,
      payload: { reason: "Freezer down" }
    });
    expect(rejectRes.statusCode).toBe(200);
    expect(rejectRes.json().fallbackApplied).toBe("PROCEED_WITH_REMAINING");
    expect(rejectRes.json().refund.amountMinor).toBeGreaterThan(0);

    await app.inject({ method: "POST", url: `/v1/merchant/orders/${order.id}/${mo1.id}/accept`, headers: merchantHeaders });
    await app.inject({
      method: "POST",
      url: `/v1/merchant/orders/${order.id}/${mo1.id}/status`,
      headers: merchantHeaders,
      payload: { status: "PREPARING" }
    });
    await app.inject({
      method: "POST",
      url: `/v1/merchant/orders/${order.id}/${mo1.id}/status`,
      headers: merchantHeaders,
      payload: { status: "READY_FOR_PICKUP" }
    });

    // DeliveryPlan degrades cleanly to 1-pickup + 1-drop (2 stops)
    const assignRes = await app.inject({
      method: "POST",
      url: `/v1/rider/dispatch/${order.id}/assign`,
      headers: riderHeaders
    });
    expect(assignRes.json().plan.stops).toHaveLength(2);
    const assignmentId = assignRes.json().assignment.id as string;

    await app.inject({ method: "POST", url: `/v1/rider/assignments/${assignmentId}/accept`, headers: riderHeaders });
    await app.inject({ method: "POST", url: `/v1/rider/assignments/${assignmentId}/pickup/${mo1.id}`, headers: riderHeaders });
    await app.inject({ method: "POST", url: `/v1/rider/assignments/${assignmentId}/deliver`, headers: riderHeaders });

    const finalOrder = await app.inject({ method: "GET", url: `/v1/orders/${order.id}`, headers: custHeaders });
    expect(finalOrder.json().order.status).toBe("PARTIALLY_FULFILLED");

    await app.close();
  });
});

