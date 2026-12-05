import { describe, expect, it } from "vitest";
import {
  ASSIGNMENT_TRANSITIONS,
  MERCHANT_ORDER_TRANSITIONS,
  Money,
  PARENT_ORDER_TRANSITIONS,
  PAYMENT_INTENT_TRANSITIONS,
  assertMerchantPickupAllowed,
  assertTransition,
  resolvePostAcceptanceMerchantStatus
} from "./index.js";

describe("Money value object", () => {
  it("adds, subtracts, and allocates without losing paise", () => {
    const total = Money.of(1000, "INR"); // ₹10.00
    const shares = total.allocate([1, 1, 1]);
    expect(shares.map((s) => s.minor)).toEqual([334, 333, 333]);
    expect(shares.reduce((sum, s) => sum + s.minor, 0)).toBe(1000);
    expect(total.format()).toBe("₹10.00");
  });

  it("rejects currency mismatch", () => {
    expect(() => Money.of(100, "INR").add(Money.of(100, "USD"))).toThrow(/Currency mismatch/);
  });
});

describe("Decoupled state machines & domain invariants", () => {
  it("enforces valid ParentOrder transitions and rejects invalid ones", () => {
    expect(() =>
      assertTransition("ParentOrder", PARENT_ORDER_TRANSITIONS, "CREATED", "VALIDATED")
    ).not.toThrow();

    expect(() =>
      assertTransition("ParentOrder", PARENT_ORDER_TRANSITIONS, "CREATED", "DELIVERED")
    ).toThrow(/cannot transition/);
  });

  it("bypasses SCHEDULED_HOLD when N = 1 and uses SCHEDULED_HOLD when N > 1", () => {
    expect(resolvePostAcceptanceMerchantStatus(1)).toBe("READY_TO_PREP");
    expect(resolvePostAcceptanceMerchantStatus(2)).toBe("SCHEDULED_HOLD");
  });

  it("blocks PICKED_UP unless READY_FOR_PICKUP or audited Ops override", () => {
    expect(() => assertMerchantPickupAllowed("PREPARING", false)).toThrow(
      /Cannot mark PICKED_UP from PREPARING/
    );
    expect(() => assertMerchantPickupAllowed("PREPARING", true)).not.toThrow();
    expect(() => assertMerchantPickupAllowed("READY_FOR_PICKUP", false)).not.toThrow();
  });

  it("enforces PaymentIntent and Assignment terminal states", () => {
    expect(() =>
      assertTransition("PaymentIntent", PAYMENT_INTENT_TRANSITIONS, "REFUNDED", "CAPTURED")
    ).toThrow(/cannot transition/);

    expect(() =>
      assertTransition("Assignment", ASSIGNMENT_TRANSITIONS, "COMPLETED", "ACTIVE")
    ).toThrow(/cannot transition/);

    expect(() =>
      assertTransition("MerchantOrder", MERCHANT_ORDER_TRANSITIONS, "READY_FOR_PICKUP", "PICKED_UP")
    ).not.toThrow();
  });
});

