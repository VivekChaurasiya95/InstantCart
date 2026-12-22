import { createHash, createHmac, randomInt, randomUUID } from "node:crypto";
import { GeoPoint, MapsAdapter, NotificationAdapter } from "@instantcart/adapters";
import { CustomerId, DomainError, asId } from "@instantcart/shared-kernel";
import {
  FirebaseTokenVerifier,
  VerifiedFirebaseClaims,
  createFirebaseTokenVerifier
} from "./firebaseVerifier.js";

export type { FirebaseTokenVerifier, VerifiedFirebaseClaims };
export { createFirebaseTokenVerifier };

export type UserRole = "CUSTOMER" | "MERCHANT" | "RIDER" | "OPS" | "ADMIN";
export type SelfSignupRole = "CUSTOMER" | "MERCHANT" | "RIDER";
export type AuthProvider = "OTP" | "FIREBASE_PHONE" | "FIREBASE_GOOGLE";

export interface User {
  readonly id: string;
  readonly phone: string;
  readonly email?: string;
  readonly firebaseUid?: string;
  readonly authProvider?: AuthProvider;
  readonly fullName: string;
  readonly roles: readonly UserRole[];
}

export interface CustomerAddress {
  readonly id: string;
  readonly customerId: CustomerId;
  readonly label: "Home" | "Work" | "Other";
  readonly formattedAddress: string;
  readonly lat: number;
  readonly lng: number;
  readonly instructions?: string;
  readonly isDefault: boolean;
}

export interface AuthSession {
  readonly token: string;
  readonly user: User;
  readonly isNewUser: boolean;
}

interface OtpChallenge {
  readonly otpHash: string;
  readonly expiresAtMs: number;
  readonly resendAvailableAtMs: number;
  attemptsRemaining: number;
}

const OTP_TTL_MS = 5 * 60 * 1000; // 5 minutes
const RESEND_COOLDOWN_MS = 30 * 1000; // 30 seconds
const MAX_OTP_ATTEMPTS = 5;

export class IdentityService {
  private readonly usersByPhone = new Map<string, User>();
  private readonly usersByEmail = new Map<string, User>();
  private readonly usersByFirebaseUid = new Map<string, User>();
  private readonly usersById = new Map<string, User>();
  private readonly otpChallenges = new Map<string, OtpChallenge>();
  private readonly sessions = new Map<string, User>();
  private readonly addresses = new Map<string, CustomerAddress[]>();
  private readonly tokenSecret: string;
  private readonly firebaseVerifier: FirebaseTokenVerifier;

  constructor(
    private readonly maps: MapsAdapter,
    tokenSecret = "dev-session-secret",
    private readonly notifications?: NotificationAdapter,
    firebaseVerifier?: FirebaseTokenVerifier
  ) {
    this.tokenSecret = tokenSecret;
    this.firebaseVerifier = firebaseVerifier ?? createFirebaseTokenVerifier();
  }

  seedUser(user: User): void {
    const normalizedPhone = user.phone?.trim() ? this.normalizePhone(user.phone, false) : "";
    const normalizedEmail = user.email?.trim().toLowerCase();
    const record: User = {
      ...user,
      phone: normalizedPhone,
      ...(normalizedEmail ? { email: normalizedEmail } : {})
    };
    if (normalizedPhone) {
      this.usersByPhone.set(normalizedPhone, record);
    }
    if (normalizedEmail) {
      this.usersByEmail.set(normalizedEmail, record);
    }
    if (record.firebaseUid) {
      this.usersByFirebaseUid.set(record.firebaseUid, record);
    }
    this.usersById.set(record.id, record);
  }

  getUserByPhone(phone: string): User | undefined {
    const normalized = this.normalizePhone(phone, false);
    return normalized ? this.usersByPhone.get(normalized) : undefined;
  }

  getUserByEmail(email: string): User | undefined {
    const normalized = email.trim().toLowerCase();
    return normalized ? this.usersByEmail.get(normalized) : undefined;
  }

  listUsers(): readonly User[] {
    return Array.from(this.usersById.values());
  }

  private normalizePhone(raw: string, strict = true): string {
    const digits = raw.replace(/\D/g, "");
    const tenDigits = digits.length === 12 && digits.startsWith("91") ? digits.slice(2) : digits;
    if (strict && !/^[6-9]\d{9}$/.test(tenDigits)) {
      throw new DomainError(
        "INVALID_PHONE",
        "Enter a valid 10-digit Indian mobile number starting with 6–9",
        400
      );
    }
    return tenDigits;
  }

  private hashOtp(phone: string, otp: string): string {
    return createHash("sha256").update(`${phone}:${otp}:${this.tokenSecret}`).digest("hex");
  }

  async requestOtp(phone: string): Promise<{
    sent: boolean;
    isNewUser: boolean;
    resendInSeconds: number;
    expiresInSeconds: number;
    devOtpHint?: string;
  }> {
    const normalized = this.normalizePhone(phone, true);
    const now = Date.now();
    const existing = this.otpChallenges.get(normalized);
    if (existing && now < existing.resendAvailableAtMs) {
      const waitSec = Math.ceil((existing.resendAvailableAtMs - now) / 1000);
      throw new DomainError(
        "OTP_RESEND_COOLDOWN",
        `Please wait ${waitSec}s before requesting another OTP`,
        429,
        { retryAfterSeconds: waitSec }
      );
    }

    // Use deterministic OTP in Vitest runs so automated suites remain reproducible;
    // generate cryptographic random 6-digit OTP in live dev/prod environments.
    const isTestEnv = process.env.VITEST === "true" || process.env.NODE_ENV === "test";
    const otp = isTestEnv ? "123456" : String(randomInt(100000, 1000000));

    this.otpChallenges.set(normalized, {
      otpHash: this.hashOtp(normalized, otp),
      expiresAtMs: now + OTP_TTL_MS,
      resendAvailableAtMs: now + RESEND_COOLDOWN_MS,
      attemptsRemaining: MAX_OTP_ATTEMPTS
    });

    if (this.notifications) {
      await this.notifications.send(
        normalized,
        "SMS",
        "InstantCart Login OTP",
        `Your verification code is ${otp}. Valid for 5 minutes.`
      );
    }

    const isNewUser = !this.usersByPhone.has(normalized);
    const isProd = process.env.NODE_ENV === "production";

    return {
      sent: true,
      isNewUser,
      resendInSeconds: Math.round(RESEND_COOLDOWN_MS / 1000),
      expiresInSeconds: Math.round(OTP_TTL_MS / 1000),
      ...(isProd ? {} : { devOtpHint: otp })
    };
  }

  async verifyOtp(
    phone: string,
    otp: string,
    fullName?: string,
    appRole: SelfSignupRole = "CUSTOMER"
  ): Promise<AuthSession> {
    const normalized = this.normalizePhone(phone, true);
    const challenge = this.otpChallenges.get(normalized);
    if (!challenge) {
      throw new DomainError("OTP_NOT_REQUESTED", "Please request an OTP first", 400);
    }
    if (Date.now() > challenge.expiresAtMs) {
      this.otpChallenges.delete(normalized);
      throw new DomainError("OTP_EXPIRED", "OTP has expired. Please request a new one", 401);
    }
    if (challenge.attemptsRemaining <= 0) {
      this.otpChallenges.delete(normalized);
      throw new DomainError(
        "OTP_ATTEMPTS_EXCEEDED",
        "Too many incorrect attempts. Please request a new OTP",
        429
      );
    }

    const submittedHash = this.hashOtp(normalized, otp.trim());
    if (submittedHash !== challenge.otpHash) {
      challenge.attemptsRemaining -= 1;
      throw new DomainError(
        "INVALID_OTP",
        `Invalid OTP (${challenge.attemptsRemaining} attempts remaining)`,
        401,
        { attemptsRemaining: challenge.attemptsRemaining }
      );
    }

    this.otpChallenges.delete(normalized);

    let user = this.usersByPhone.get(normalized);
    const isNewUser = !user;
    if (!user) {
      const cleanName = fullName?.trim();
      if (cleanName && cleanName.length < 2) {
        throw new DomainError("INVALID_NAME", "Please enter your full name", 400);
      }
      user = {
        id: randomUUID(),
        phone: normalized,
        authProvider: "OTP",
        fullName: cleanName || "Swiggy User",
        roles: [appRole]
      };
      this.seedUser(user);
    } else if (!user.roles.includes(appRole)) {
      user = {
        ...user,
        roles: [...user.roles, appRole]
      };
      this.seedUser(user);
    }

    const token = this.issueToken(user);
    return { token, user, isNewUser };
  }

  async authenticateWithFirebase(input: {
    idToken: string;
    appRole?: SelfSignupRole;
    fullName?: string;
    phone?: string;
  }): Promise<AuthSession> {
    if (!input.idToken?.trim()) {
      throw new DomainError("INVALID_FIREBASE_TOKEN", "Missing Firebase ID token", 400);
    }

    const claims = await this.firebaseVerifier(input.idToken.trim());
    const allowedRoles: readonly SelfSignupRole[] = ["CUSTOMER", "MERCHANT", "RIDER"];
    const requestedRole: SelfSignupRole = allowedRoles.includes(input.appRole as SelfSignupRole)
      ? (input.appRole as SelfSignupRole)
      : "CUSTOMER";

    const rawPhone = claims.phoneNumber ?? input.phone;
    const normalizedPhone = rawPhone?.trim() ? this.normalizePhone(rawPhone, false) : "";
    const normalizedEmail = claims.email?.trim().toLowerCase();
    const provider: AuthProvider =
      claims.signInProvider === "phone" ? "FIREBASE_PHONE" : "FIREBASE_GOOGLE";

    let existing =
      this.usersByFirebaseUid.get(claims.uid) ??
      (normalizedPhone ? this.usersByPhone.get(normalizedPhone) : undefined) ??
      (normalizedEmail ? this.usersByEmail.get(normalizedEmail) : undefined);

    const isNewUser = !existing;
    const fallbackName =
      requestedRole === "RIDER"
        ? "InstantCart Rider"
        : requestedRole === "MERCHANT"
          ? "Merchant Partner"
          : "InstantCart User";

    if (!existing) {
      const resolvedName =
        input.fullName?.trim() ||
        claims.name?.trim() ||
        (normalizedEmail ? normalizedEmail.split("@")[0] : undefined) ||
        fallbackName;

      const newUser: User = {
        id: randomUUID(),
        phone: normalizedPhone,
        ...(normalizedEmail ? { email: normalizedEmail } : {}),
        firebaseUid: claims.uid,
        authProvider: provider,
        fullName: resolvedName,
        roles: [requestedRole]
      };
      this.seedUser(newUser);
      existing = this.usersById.get(newUser.id)!;
    } else {
      const mergedRoles = existing.roles.includes(requestedRole)
        ? existing.roles
        : ([...existing.roles, requestedRole] as const);

      const updatedUser: User = {
        ...existing,
        phone: existing.phone || normalizedPhone,
        email: existing.email ?? normalizedEmail,
        firebaseUid: existing.firebaseUid ?? claims.uid,
        authProvider: provider,
        fullName: existing.fullName || input.fullName?.trim() || claims.name?.trim() || fallbackName,
        roles: mergedRoles
      };
      this.seedUser(updatedUser);
      existing = this.usersById.get(updatedUser.id)!;
    }

    const token = this.issueToken(existing);
    return { token, user: existing, isNewUser };
  }

  issueToken(user: User): string {
    const payloadB64 = Buffer.from(JSON.stringify(user), "utf8").toString("base64url");
    const sig = createHmac("sha256", this.tokenSecret).update(payloadB64).digest("hex").slice(0, 16);
    const token = `${payloadB64}.${sig}`;
    this.sessions.set(token, user);
    return token;
  }

  authenticate(authHeader?: string): User {
    if (!authHeader?.startsWith("Bearer ")) {
      throw new DomainError("UNAUTHORIZED", "Missing Bearer token", 401);
    }
    const token = authHeader.slice("Bearer ".length).trim();
    const cached = this.sessions.get(token);
    if (cached) return cached;

    const parts = token.split(".");
    if (parts.length === 2) {
      const [payloadB64, sig] = parts as [string, string];
      const expectedSig = createHmac("sha256", this.tokenSecret)
        .update(payloadB64)
        .digest("hex")
        .slice(0, 16);
      if (sig === expectedSig) {
        try {
          const user = JSON.parse(Buffer.from(payloadB64, "base64url").toString("utf8")) as User;
          if (user && typeof user.id === "string") {
            this.seedUser(user);
            this.sessions.set(token, user);
            return user;
          }
        } catch {
          // Old-format or non-JSON token -> fall through to 401 UNAUTHORIZED
        }
      }
    }

    throw new DomainError("UNAUTHORIZED", "Invalid or expired session token", 401);
  }

  requireRole(user: User, allowed: readonly UserRole[]): void {
    if (!user.roles.some((r) => allowed.includes(r))) {
      throw new DomainError("FORBIDDEN", "Insufficient role permissions", 403);
    }
  }

  async addAddress(
    customerId: CustomerId,
    input: {
      label: "Home" | "Work" | "Other";
      formattedAddress: string;
      lat: number;
      lng: number;
      instructions?: string;
      isDefault?: boolean;
    }
  ): Promise<CustomerAddress> {
    const list = this.addresses.get(customerId) ?? [];
    const isDefault = input.isDefault ?? list.length === 0;
    const updatedList = isDefault ? list.map((a) => ({ ...a, isDefault: false })) : [...list];

    const addr: CustomerAddress = {
      id: randomUUID(),
      customerId,
      label: input.label,
      formattedAddress: input.formattedAddress,
      lat: input.lat,
      lng: input.lng,
      instructions: input.instructions,
      isDefault
    };
    updatedList.push(addr);
    this.addresses.set(customerId, updatedList);
    return addr;
  }

  async listAddresses(customerId: CustomerId): Promise<readonly CustomerAddress[]> {
    return this.addresses.get(customerId) ?? [];
  }

  async getAddressById(customerId: CustomerId, addressId: string): Promise<CustomerAddress> {
    const list = this.addresses.get(customerId) ?? [];
    const found = list.find((a) => a.id === addressId);
    if (!found) {
      throw new DomainError("ADDRESS_NOT_FOUND", "Delivery address not found", 404);
    }
    return found;
  }

  async checkServiceability(
    dropPoint: GeoPoint,
    hubPoint: GeoPoint = { lat: 12.9716, lng: 77.5946 },
    maxRadiusMeters = 15_000
  ): Promise<{ serviceable: boolean; distanceMeters: number }> {
    const route = await this.maps.estimateRoute(hubPoint, dropPoint);
    return {
      serviceable: route.distanceMeters <= maxRadiusMeters,
      distanceMeters: route.distanceMeters
    };
  }
}

export function asCustomerId(userId: string): CustomerId {
  return asId<CustomerId>(userId);
}
