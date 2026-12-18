import { describe, expect, it } from "vitest";
import { buildApp } from "../app.js";
import { SEED_MERCHANT_1_ID, SEED_RIDER_1_ID } from "../seed.js";

describe("Phase 2 E2E: Ratings, Self-Serve Support & Refunds, Number Masking, Partner Financials & Reconciliation", () => {
  it("completes post-order ratings, masked call gating, instant refund, partner payouts, and reconciliation", async () => {
    const app = buildApp();

    // Setup customer, merchant, rider, ops tokens
    await app.inject({ method: "POST", url: "/v1/auth/otp", payload: { phone: "9876500000" } });
    const verifyRes = await app.inject({
      method: "POST",
      url: "/v1/auth/verify",
      payload: { phone: "9876500000", otp: "123456", fullName: "Phase2 Customer" }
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
    const opsHeaders = {
      authorization: `Bearer ${app.services.identity.issueToken({
        id: "ops-user-1",
        phone: "9000000003",
        fullName: "Ops",
        roles: ["OPS", "ADMIN"]
      })}`
    };

    // Place and confirm UPI order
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
        paymentMethod: "UPI",
        deliveryAddress: { formattedAddress: "Koramangala", lat: 12.933, lng: 77.625 }
      }
    });
    const order = chkRes.json().order;
    const moId = order.merchantOrders[0].id as string;

    // Capture via signed webhook
    const whBody = { eventId: "p2-wh-1", providerRef: order.paymentIntent.providerRef, eventType: "payment.captured" };
    const sig = app.services.paymentAdapter.signWebhookPayload(JSON.stringify(whBody));
    await app.inject({
      method: "POST",
      url: "/v1/payments/webhook",
      headers: { "x-webhook-signature": sig },
      payload: whBody
    });

    // Accept -> Prep -> Ready -> Assign -> Accept -> Pickup
    await app.inject({ method: "POST", url: `/v1/merchant/orders/${order.id}/${moId}/accept`, headers: merchantHeaders });
    await app.inject({
      method: "POST",
      url: `/v1/merchant/orders/${order.id}/${moId}/status`,
      headers: merchantHeaders,
      payload: { status: "PREPARING" }
    });
    await app.inject({
      method: "POST",
      url: `/v1/merchant/orders/${order.id}/${moId}/status`,
      headers: merchantHeaders,
      payload: { status: "READY_FOR_PICKUP" }
    });

    const assignRes = await app.inject({
      method: "POST",
      url: `/v1/rider/dispatch/${order.id}/assign`,
      headers: riderHeaders
    });
    const assignmentId = assignRes.json().assignment.id as string;
    await app.inject({ method: "POST", url: `/v1/rider/assignments/${assignmentId}/accept`, headers: riderHeaders });
    await app.inject({
      method: "POST",
      url: `/v1/rider/assignments/${assignmentId}/pickup/${moId}`,
      headers: riderHeaders
    });

    // Masked call works while OUT_FOR_DELIVERY
    const maskActive = await app.inject({
      method: "POST",
      url: `/v1/orders/${order.id}/masked-call`,
      headers: custHeaders
    });
    expect(maskActive.statusCode).toBe(200);
    expect(maskActive.json().session.proxyNumber).toBeTruthy();

    // Deliver order -> triggers settlement ledger entries
    const deliverRes = await app.inject({
      method: "POST",
      url: `/v1/rider/assignments/${assignmentId}/deliver`,
      headers: riderHeaders
    });
    expect(deliverRes.statusCode).toBe(200);
    expect(deliverRes.json().settlement.payouts).toHaveLength(1);
    expect(deliverRes.json().settlement.riderEarning.totalMinor).toBeGreaterThan(2500);

    // Masked call blocked after DELIVERED
    const maskClosed = await app.inject({
      method: "POST",
      url: `/v1/orders/${order.id}/masked-call`,
      headers: custHeaders
    });
    expect(maskClosed.statusCode).toBe(409);

    // Submit Rating (and verify duplicate rating is rejected)
    const rateRes = await app.inject({
      method: "POST",
      url: `/v1/orders/${order.id}/ratings`,
      headers: custHeaders,
      payload: { merchantOrderId: moId, riderId: SEED_RIDER_1_ID, merchantScore: 5, riderScore: 5, comment: "Hot & fast!" }
    });
    expect(rateRes.statusCode).toBe(201);

    const dupRateRes = await app.inject({
      method: "POST",
      url: `/v1/orders/${order.id}/ratings`,
      headers: custHeaders,
      payload: { merchantOrderId: moId, merchantScore: 4 }
    });
    expect(dupRateRes.statusCode).toBe(409);

    const merchantRatings = await app.inject({
      method: "GET",
      url: `/v1/merchants/${SEED_MERCHANT_1_ID}/ratings`
    });
    expect(merchantRatings.json().count).toBe(1);
    expect(merchantRatings.json().avgScore).toBe(5);

    // Self-serve support missing item -> instant partial refund + audit record
    const ticketRes = await app.inject({
      method: "POST",
      url: "/v1/support/tickets",
      headers: custHeaders,
      payload: {
        parentOrderId: order.id,
        merchantOrderId: moId,
        issueType: "MISSING_ITEM",
        description: "Raita was missing",
        claimedAmountMinor: 2500
      }
    });
    expect(ticketRes.statusCode).toBe(201);
    expect(ticketRes.json().ticket.resolutionType).toBe("INSTANT_REFUND");
    expect(ticketRes.json().refund.amountMinor).toBe(2500);

    // Verify Merchant payouts, Rider earnings, Audit records & Reconciliation
    const payoutsRes = await app.inject({ method: "GET", url: "/v1/merchant/payouts", headers: merchantHeaders });
    expect(payoutsRes.json().payouts).toHaveLength(1);

    const earningsRes = await app.inject({ method: "GET", url: "/v1/rider/earnings", headers: riderHeaders });
    expect(earningsRes.json().earnings).toHaveLength(1);

    const auditRes = await app.inject({ method: "GET", url: "/v1/ops/audit-records", headers: opsHeaders });
    expect(auditRes.json().records).toHaveLength(1);

    const reconcileRes = await app.inject({ method: "POST", url: "/v1/ops/reconcile", headers: opsHeaders });
    expect(reconcileRes.statusCode).toBe(200);
    expect(reconcileRes.json().report.mismatches).toHaveLength(0);
    expect(reconcileRes.json().report.totalRefundedMinor).toBe(2500);

    await app.close();
  });
});

