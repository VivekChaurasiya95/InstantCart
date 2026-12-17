import { createVerify } from "node:crypto";
import { DomainError } from "@instantcart/shared-kernel";

export interface VerifiedFirebaseClaims {
  readonly uid: string;
  readonly email?: string;
  readonly emailVerified?: boolean;
  readonly name?: string;
  readonly picture?: string;
  readonly phoneNumber?: string;
  readonly signInProvider: string;
}

export type FirebaseTokenVerifier = (idToken: string) => Promise<VerifiedFirebaseClaims>;

const GOOGLE_CERTS_URL =
  "https://www.googleapis.com/robot/v1/metadata/x509/securetoken@system.gserviceaccount.com";

let cachedCerts: Record<string, string> = {};
let certsExpiresAtMs = 0;

async function getGooglePublicCerts(): Promise<Record<string, string>> {
  const now = Date.now();
  if (now < certsExpiresAtMs && Object.keys(cachedCerts).length > 0) {
    return cachedCerts;
  }

  const res = await fetch(GOOGLE_CERTS_URL);
  if (!res.ok) {
    throw new DomainError(
      "FIREBASE_CERTS_UNAVAILABLE",
      "Unable to fetch Google public certificates to verify Firebase token",
      503
    );
  }

  const cacheControl = res.headers.get("cache-control") ?? "";
  const maxAgeMatch = cacheControl.match(/max-age=(\d+)/i);
  const maxAgeSec = maxAgeMatch ? Number(maxAgeMatch[1]) : 3600;

  cachedCerts = (await res.json()) as Record<string, string>;
  certsExpiresAtMs = now + maxAgeSec * 1000;
  return cachedCerts;
}

function decodeBase64UrlJson<T>(segment: string): T {
  const json = Buffer.from(segment, "base64url").toString("utf8");
  return JSON.parse(json) as T;
}

export function createFirebaseTokenVerifier(options?: {
  projectId?: string;
  getCerts?: () => Promise<Record<string, string>>;
}): FirebaseTokenVerifier {
  return async (idToken: string): Promise<VerifiedFirebaseClaims> => {
    const projectId =
      options?.projectId ??
      process.env.FIREBASE_PROJECT_ID ??
      process.env.VITE_FIREBASE_PROJECT_ID;

    if (!projectId) {
      throw new DomainError(
        "FIREBASE_NOT_CONFIGURED",
        "Firebase authentication is not configured on the server (missing FIREBASE_PROJECT_ID)",
        503
      );
    }

    const parts = idToken.split(".");
    if (parts.length !== 3) {
      throw new DomainError("INVALID_FIREBASE_TOKEN", "Malformed Firebase ID token", 401);
    }

    const [headerB64, payloadB64, signatureB64] = parts as [string, string, string];

    let header: { alg?: string; kid?: string };
    let payload: {
      aud?: string;
      iss?: string;
      sub?: string;
      exp?: number;
      iat?: number;
      auth_time?: number;
      email?: string;
      email_verified?: boolean;
      name?: string;
      picture?: string;
      phone_number?: string;
      firebase?: { sign_in_provider?: string };
    };

    try {
      header = decodeBase64UrlJson(headerB64);
      payload = decodeBase64UrlJson(payloadB64);
    } catch {
      throw new DomainError("INVALID_FIREBASE_TOKEN", "Invalid Firebase ID token encoding", 401);
    }

    if (header.alg !== "RS256" || !header.kid) {
      throw new DomainError("INVALID_FIREBASE_TOKEN", "Unsupported Firebase token algorithm", 401);
    }

    const certs = await (options?.getCerts ? options.getCerts() : getGooglePublicCerts());
    const cert = certs[header.kid];
    if (!cert) {
      throw new DomainError("INVALID_FIREBASE_TOKEN", "Unknown Firebase token key ID", 401);
    }

    const verifier = createVerify("RSA-SHA256");
    verifier.update(`${headerB64}.${payloadB64}`);
    verifier.end();
    const signatureValid = verifier.verify(cert, Buffer.from(signatureB64, "base64url"));
    if (!signatureValid) {
      throw new DomainError("INVALID_FIREBASE_TOKEN", "Invalid Firebase token signature", 401);
    }

    const nowSec = Math.floor(Date.now() / 1000);
    if (!payload.exp || payload.exp <= nowSec) {
      throw new DomainError("FIREBASE_TOKEN_EXPIRED", "Firebase ID token has expired", 401);
    }
    if (payload.iat && payload.iat > nowSec + 300) {
      throw new DomainError("INVALID_FIREBASE_TOKEN", "Firebase ID token issued in the future", 401);
    }
    if (payload.auth_time && payload.auth_time > nowSec + 300) {
      throw new DomainError("INVALID_FIREBASE_TOKEN", "Firebase ID token auth_time in the future", 401);
    }
    if (payload.aud !== projectId) {
      throw new DomainError("INVALID_FIREBASE_TOKEN", "Firebase ID token audience mismatch", 401);
    }
    if (payload.iss !== `https://securetoken.google.com/${projectId}`) {
      throw new DomainError("INVALID_FIREBASE_TOKEN", "Firebase ID token issuer mismatch", 401);
    }
    if (!payload.sub || typeof payload.sub !== "string") {
      throw new DomainError("INVALID_FIREBASE_TOKEN", "Firebase ID token missing subject", 401);
    }

    return {
      uid: payload.sub,
      email: payload.email,
      emailVerified: payload.email_verified,
      name: payload.name,
      picture: payload.picture,
      phoneNumber: payload.phone_number,
      signInProvider: payload.firebase?.sign_in_provider ?? "firebase"
    };
  };
}

