import { createHash, createHmac, randomInt, randomUUID } from "node:crypto";
import { GeoPoint, MapsAdapter, NotificationAdapter } from "@instantcart/adapters";
import { CustomerId, DomainError, asId } from "@instantcart/shared-kernel";

export type UserRole = "CUSTOMER" | "MERCHANT" | "RIDER" | "OPS" | "ADMIN";

export interface User {
  readonly id: string;
  readonly phone: string;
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
  private readonly usersById = new Map<string, User>();
  private readonly otpChallenges = new Map<string, OtpChallenge>();
  private readonly sessions = new Map<string, User>();
  private readonly addresses = new Map<string, CustomerAddress[]>();
  private readonly tokenSecret: string;

  constructor(
    private readonly maps: MapsAdapter,
    tokenSecret = "dev-session-secret",
    private readonly notifications?: NotificationAdapter
  ) {
    this.tokenSecret = tokenSecret;
  }

  seedUser(user: User): void {
    const normalized = this.normalizePhone(user.phone, false);
    const record = { ...user, phone: normalized };
    this.usersByPhone.set(normalized, record);
    this.usersById.set(record.id, record);
  }

  getUserByPhone(phone: string): User | undefined {
    return this.usersByPhone.get(this.normalizePhone(phone, false));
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
    const otp = isTestEnv ? "123456" : String(randomInt(100000, 999999));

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

  async verifyOtp(phone: string, otp: string, fullName?: string): Promise<AuthSession> {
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
        fullName: cleanName || "Swiggy User",
        roles: ["CUSTOMER"]
      };
      this.seedUser(user);
    }

    const token = this.issueToken(user);
    return { token, user, isNewUser };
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
