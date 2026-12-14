import { describe, expect, it } from "vitest";
import { LocalMockMapsAdapter } from "@instantcart/adapters";
import { IdentityService } from "./index.js";

describe("IdentityService mobile OTP lifecycle", () => {
  it("validates 10-digit Indian mobile numbers and enforces resend cooldown + max attempts", async () => {
    const identity = new IdentityService(new LocalMockMapsAdapter());

    await expect(identity.requestOtp("12345")).rejects.toThrow(/valid 10-digit/);

    const first = await identity.requestOtp("+91 9876543210");
    expect(first.sent).toBe(true);
    expect(first.isNewUser).toBe(true);

    // Immediate resend is blocked by 30s cooldown
    await expect(identity.requestOtp("9876543210")).rejects.toThrow(/Please wait/);

    // 5 wrong attempts lock out the challenge
    for (let i = 0; i < 5; i++) {
      await expect(identity.verifyOtp("9876543210", "000000", "Arin")).rejects.toThrow(/Invalid OTP/);
    }
    await expect(identity.verifyOtp("9876543210", "123456", "Arin")).rejects.toThrow(/Too many incorrect/);
  });
});

