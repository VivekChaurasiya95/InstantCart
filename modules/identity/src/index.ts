import { createHmac, randomUUID } from "node:crypto";
import { GeoPoint, MapsAdapter } from "@instantcart/adapters";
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
}

export class IdentityService {
  private readonly usersByPhone = new Map<string, User>();
  private readonly usersById = new Map<string, User>();
  private readonly otpChallenges = new Map<string, string>();
  private readonly sessions = new Map<string, User>();
  private readonly addresses = new Map<string, CustomerAddress[]>();
  private readonly tokenSecret: string;

  constructor(
    private readonly maps: MapsAdapter,
    tokenSecret = "dev-session-secret"
  ) {
    this.tokenSecret = tokenSecret;
  }

  seedUser(user: User): void {
    this.usersByPhone.set(user.phone, user);
    this.usersById.set(user.id, user);
  }

  async requestOtp(phone: string): Promise<{ sent: boolean; devOtpHint: string }> {
    const normalized = phone.trim();
    if (normalized.length < 10) {
      throw new DomainError("INVALID_PHONE", "Phone number must be at least 10 digits", 400);
    }
    const otp = "123456"; // Deterministic dev OTP
    this.otpChallenges.set(normalized, otp);
    return { sent: true, devOtpHint: otp };
  }

  async verifyOtp(phone: string, otp: string, fullName?: string): Promise<AuthSession> {
    const normalized = phone.trim();
    const expected = this.otpChallenges.get(normalized);
    if (!expected || expected !== otp) {
      throw new DomainError("INVALID_OTP", "Invalid or expired OTP", 401);
    }
    this.otpChallenges.delete(normalized);

    let user = this.usersByPhone.get(normalized);
    if (!user) {
      user = {
        id: randomUUID(),
        phone: normalized,
        fullName: fullName ?? "Swiggy User",
        roles: ["CUSTOMER"]
      };
      this.seedUser(user);
    }

    const token = this.issueToken(user);
    return { token, user };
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
        const user = JSON.parse(Buffer.from(payloadB64, "base64url").toString("utf8")) as User;
        this.seedUser(user);
        this.sessions.set(token, user);
        return user;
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

