import { generateKeyPairSync, sign } from "node:crypto";
import { describe, expect, it } from "vitest";
import { LocalMockMapsAdapter } from "@instantcart/adapters";
import { IdentityService, createFirebaseTokenVerifier } from "./index.js";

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

describe("IdentityService Firebase authentication", () => {
  it("verifies RS256 Firebase ID tokens and rejects tampered or mismatched tokens", async () => {
    const { privateKey, publicKey } = generateKeyPairSync("rsa", {
      modulusLength: 2048,
      publicKeyEncoding: { type: "spki", format: "pem" },
      privateKeyEncoding: { type: "pkcs8", format: "pem" }
    });

    const projectId = "instantcart-test-project";
    const verifier = createFirebaseTokenVerifier({
      projectId,
      getCerts: async () => ({ "test-kid-1": publicKey })
    });

    const nowSec = Math.floor(Date.now() / 1000);
    const makeJwt = (payloadOverrides: Record<string, unknown>) => {
      const header = Buffer.from(JSON.stringify({ alg: "RS256", kid: "test-kid-1" })).toString("base64url");
      const payload = Buffer.from(
        JSON.stringify({
          aud: projectId,
          iss: `https://securetoken.google.com/${projectId}`,
          sub: "firebase-uid-123",
          email: "user@example.com",
          name: "Test User",
          iat: nowSec - 10,
          auth_time: nowSec - 10,
          exp: nowSec + 3600,
          firebase: { sign_in_provider: "google.com" },
          ...payloadOverrides
        })
      ).toString("base64url");
      const signature = sign("RSA-SHA256", Buffer.from(`${header}.${payload}`), privateKey).toString("base64url");
      return `${header}.${payload}.${signature}`;
    };

    const validClaims = await verifier(makeJwt({}));
    expect(validClaims.uid).toBe("firebase-uid-123");
    expect(validClaims.email).toBe("user@example.com");
    expect(validClaims.signInProvider).toBe("google.com");

    await expect(verifier(makeJwt({ aud: "wrong-project" }))).rejects.toThrow(/audience mismatch/);
    await expect(verifier(makeJwt({ exp: nowSec - 60 }))).rejects.toThrow(/expired/);
  });

  it("creates and merges Google and Phone Firebase users across CUSTOMER, MERCHANT, and RIDER roles", async () => {
    const identity = new IdentityService(
      new LocalMockMapsAdapter(),
      "dev-session-secret",
      undefined,
      async (token) => {
        if (token === "google-token") {
          return {
            uid: "uid-google-1",
            email: "alice@example.com",
            name: "Alice Google",
            signInProvider: "google.com"
          };
        }
        return {
          uid: "uid-phone-1",
          phoneNumber: "+919811122233",
          signInProvider: "phone"
        };
      }
    );

    const googleSession = await identity.authenticateWithFirebase({
      idToken: "google-token",
      appRole: "CUSTOMER"
    });
    expect(googleSession.isNewUser).toBe(true);
    expect(googleSession.user.email).toBe("alice@example.com");
    expect(googleSession.user.roles).toEqual(["CUSTOMER"]);
    expect(googleSession.user.authProvider).toBe("FIREBASE_GOOGLE");

    // Same Google user logging into Merchant portal gains MERCHANT role without losing CUSTOMER
    const merchantSession = await identity.authenticateWithFirebase({
      idToken: "google-token",
      appRole: "MERCHANT"
    });
    expect(merchantSession.isNewUser).toBe(false);
    expect(merchantSession.user.id).toBe(googleSession.user.id);
    expect(merchantSession.user.roles).toEqual(["CUSTOMER", "MERCHANT"]);

    // Phone Firebase user signing into Rider app
    const riderSession = await identity.authenticateWithFirebase({
      idToken: "phone-token",
      appRole: "RIDER"
    });
    expect(riderSession.isNewUser).toBe(true);
    expect(riderSession.user.phone).toBe("9811122233");
    expect(riderSession.user.roles).toEqual(["RIDER"]);
    expect(riderSession.user.authProvider).toBe("FIREBASE_PHONE");
  });
});

