import { describe, expect, it } from "vitest";
import { buildApp } from "../app.js";
import { SEED_MERCHANT_1_ID, SEED_MERCHANT_2_ID, SEED_RIDER_1_ID } from "../seed.js";

describe("Phase 1 E2E: Swiggy-parity single-merchant (N = 1) ordering loop", () => {
  it("completes Auth -> Address -> Discovery -> Menu -> Cart + Coupon -> Checkout -> Signed Webhook -> Merchant -> Rider -> Reorder", async () => {
    const app = buildApp();

    // 1. Customer OTP Auth
    const otpRes = await app.inject({
      method: "POST",
      url: "/v1/auth/otp",
      payload: { phone: "9876543210" }
    });
    expect(otpRes.statusCode).toBe(200);

    const verifyRes = await app.inject({
      method: "POST",
      url: "/v1/auth/verify",
      payload: { phone: "9876543210", otp: "123456", fullName: "Arin" }
    });
    expect(verifyRes.statusCode).toBe(200);
    const customerToken = verifyRes.json().token as string;
    const customerHeaders = { authorization: `Bearer ${customerToken}` };

    // 2. Save Address & Check Serviceability
    const addrRes = await app.inject({
      method: "POST",
      url: "/v1/addresses",
      headers: customerHeaders,
      payload: {
        label: "Home",
        formattedAddress: "4th Block, Koramangala, Bengaluru",
        lat: 12.933,
        lng: 77.625,
        instructions: "Leave at gate"
      }
    });
    expect(addrRes.statusCode).toBe(201);
    const addressId = addrRes.json().address.id as string;

    // 3. Discovery Feed & Store Menu
    const feedRes = await app.inject({
      method: "GET",
      url: "/v1/discovery/feed?lat=12.933&lng=77.625&q=biryani"
    });
    expect(feedRes.statusCode).toBe(200);
    expect(feedRes.json().restaurants).toHaveLength(1);
    expect(feedRes.json().restaurants[0].id).toBe(SEED_MERCHANT_1_ID);

    const menuRes = await app.inject({
      method: "GET",
      url: `/v1/merchants/${SEED_MERCHANT_1_ID}/menu?lat=12.933&lng=77.625`
    });
    expect(menuRes.statusCode).toBe(200);
    expect(menuRes.json().categories.length).toBeGreaterThanOrEqual(2);

    // 4. Add Item with Variant + Addon & Apply Coupon WELCOME50
    const addRes = await app.inject({
      method: "POST",
      url: "/v1/cart/items",
      headers: customerHeaders,
      payload: {
        catalogItemId: "item-biryani-1",
        quantity: 1,
        selections: { variantId: "var-reg", addonOptionIds: ["add-raita"] }
      }
    });
    expect(addRes.statusCode).toBe(200);
    expect(addRes.json().cart.itemTotalMinor).toBe(33500); // 31000 + 2500

    // Adding from a 2nd merchant in Phase 1 (N=1) without replaceCart -> 409 conflict
    const conflictRes = await app.inject({
      method: "POST",
      url: "/v1/cart/items",
      headers: customerHeaders,
      payload: { catalogItemId: "item-dbc-1", quantity: 1 }
    });
    expect(conflictRes.statusCode).toBe(409);
    expect(conflictRes.json().error.code).toBe("CART_MERCHANT_CONFLICT");
    expect(conflictRes.json().error.details.newMerchantId).toBe(SEED_MERCHANT_2_ID);

    const couponRes = await app.inject({
      method: "PATCH",
      url: "/v1/cart/meta",
      headers: customerHeaders,
      payload: { couponCode: "WELCOME50", tipMinor: 2000 }
    });
    expect(couponRes.statusCode).toBe(200);
    expect(couponRes.json().cart.discountMinor).toBe(10000); // capped at ₹100

    // 5. Idempotent Checkout (UPI)
    const checkoutPayload = { paymentMethod: "UPI", addressId };
    const checkoutRes = await app.inject({
      method: "POST",
      url: "/v1/orders/checkout",
      headers: { ...customerHeaders, "idempotency-key": "chk-001" },
      payload: checkoutPayload
    });
    expect(checkoutRes.statusCode).toBe(201);
    const parentOrder = checkoutRes.json().order;
    const merchantOrderId = parentOrder.merchantOrders[0].id as string;
    const providerRef = parentOrder.paymentIntent.providerRef as string;
    expect(parentOrder.status).toBe("PAYMENT_PENDING");

    // Duplicate idempotency-key returns same order without creating a second one
    const dupCheckoutRes = await app.inject({
      method: "POST",
      url: "/v1/orders/checkout",
      headers: { ...customerHeaders, "idempotency-key": "chk-001" },
      payload: checkoutPayload
    });
    expect(dupCheckoutRes.statusCode).toBe(201);
    expect(dupCheckoutRes.json().order.id).toBe(parentOrder.id);

    // 6. Signed Payment Webhook (plus duplicate replay deduplication)
    const webhookBody = {
      eventId: "wh-evt-1",
      providerRef,
      eventType: "payment.captured" as const
    };
    const sig = app.services.paymentAdapter.signWebhookPayload(JSON.stringify(webhookBody));

    const whRes = await app.inject({
      method: "POST",
      url: "/v1/payments/webhook",
      headers: { "x-webhook-signature": sig },
      payload: webhookBody
    });
    expect(whRes.statusCode).toBe(200);
    expect(whRes.json().deduplicated).toBe(false);
    expect(whRes.json().order.status).toBe("CONFIRMED");
    expect(whRes.json().order.paymentIntent.status).toBe("CAPTURED");

    const whReplayRes = await app.inject({
      method: "POST",
      url: "/v1/payments/webhook",
      headers: { "x-webhook-signature": sig },
      payload: webhookBody
    });
    expect(whReplayRes.statusCode).toBe(200);
    expect(whReplayRes.json().deduplicated).toBe(true);

    // 7. Merchant Accept (bypasses SCHEDULED_HOLD -> READY_TO_PREP for N=1) & Prep -> Ready
    const merchantToken = app.services.identity.issueToken({
      id: "merchant-user-1",
      phone: "9000000001",
      fullName: "Meghana Partner",
      roles: ["MERCHANT"]
    });
    const merchantHeaders = { authorization: `Bearer ${merchantToken}` };

    const acceptRes = await app.inject({
      method: "POST",
      url: `/v1/merchant/orders/${parentOrder.id}/${merchantOrderId}/accept`,
      headers: merchantHeaders
    });
    expect(acceptRes.statusCode).toBe(200);
    expect(acceptRes.json().order.merchantOrders[0].status).toBe("READY_TO_PREP");

    await app.inject({
      method: "POST",
      url: `/v1/merchant/orders/${parentOrder.id}/${merchantOrderId}/status`,
      headers: merchantHeaders,
      payload: { status: "PREPARING" }
    });
    await app.inject({
      method: "POST",
      url: `/v1/merchant/orders/${parentOrder.id}/${merchantOrderId}/status`,
      headers: merchantHeaders,
      payload: { status: "READY_FOR_PICKUP" }
    });

    // 8. Rider Dispatch, Accept, Pickup & Deliver
    const riderToken = app.services.identity.issueToken({
      id: SEED_RIDER_1_ID,
      phone: "9000000002",
      fullName: "Ravi Rider",
      roles: ["RIDER"]
    });
    const riderHeaders = { authorization: `Bearer ${riderToken}` };

    const assignRes = await app.inject({
      method: "POST",
      url: `/v1/rider/dispatch/${parentOrder.id}/assign`,
      headers: riderHeaders
    });
    expect(assignRes.statusCode).toBe(200);
    const assignmentId = assignRes.json().assignment.id as string;

    await app.inject({
      method: "POST",
      url: `/v1/rider/assignments/${assignmentId}/accept`,
      headers: riderHeaders
    });
    await app.inject({
      method: "POST",
      url: `/v1/rider/assignments/${assignmentId}/pickup/${merchantOrderId}`,
      headers: riderHeaders
    });
    const deliverRes = await app.inject({
      method: "POST",
      url: `/v1/rider/assignments/${assignmentId}/deliver`,
      headers: riderHeaders
    });
    expect(deliverRes.statusCode).toBe(200);
    expect(deliverRes.json().assignment.status).toBe("COMPLETED");

    // 9. Verify Final Order Status & 1-Tap Reorder
    const finalRes = await app.inject({
      method: "GET",
      url: `/v1/orders/${parentOrder.id}`,
      headers: customerHeaders
    });
    expect(finalRes.statusCode).toBe(200);
    expect(finalRes.json().order.status).toBe("DELIVERED");
    expect(finalRes.json().order.merchantOrders[0].status).toBe("COMPLETED");

    const reorderRes = await app.inject({
      method: "POST",
      url: `/v1/orders/${parentOrder.id}/reorder`,
      headers: customerHeaders
    });
    expect(reorderRes.statusCode).toBe(200);
    expect(reorderRes.json().cart.merchantGroups[0].items[0].catalogItemId).toBe("item-biryani-1");

    await app.close();
  });
});

