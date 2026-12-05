import { createHmac, timingSafeEqual } from "node:crypto";
import { Money } from "@instantcart/shared-kernel";

export interface GeoPoint {
  readonly lat: number;
  readonly lng: number;
}

export interface RouteEstimate {
  readonly distanceMeters: number;
  readonly durationSeconds: number;
}

export interface MapsAdapter {
  estimateRoute(origin: GeoPoint, destination: GeoPoint): Promise<RouteEstimate>;
}

/**
 * Local deterministic Haversine + urban speed estimator (for dev/CI/simulation).
 * India production adapters (Google Maps / Mappls) implement the same MapsAdapter interface.
 */
export class LocalMockMapsAdapter implements MapsAdapter {
  private readonly averageSpeedMps: number;

  constructor(averageSpeedKmph = 24) {
    this.averageSpeedMps = (averageSpeedKmph * 1000) / 3600;
  }

  async estimateRoute(origin: GeoPoint, destination: GeoPoint): Promise<RouteEstimate> {
    const R = 6_371_000;
    const toRad = (deg: number) => (deg * Math.PI) / 180;
    const dLat = toRad(destination.lat - origin.lat);
    const dLng = toRad(destination.lng - origin.lng);
    const a =
      Math.sin(dLat / 2) ** 2 +
      Math.cos(toRad(origin.lat)) * Math.cos(toRad(destination.lat)) * Math.sin(dLng / 2) ** 2;
    const straightMeters = 2 * R * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
    // Road detour factor ~1.3x
    const distanceMeters = Math.round(straightMeters * 1.3);
    const durationSeconds = Math.max(60, Math.round(distanceMeters / this.averageSpeedMps));
    return { distanceMeters, durationSeconds };
  }
}

export interface PaymentAuthResult {
  readonly providerRef: string;
  readonly status: "AUTHORIZED" | "CAPTURED" | "FAILED";
}

export interface PaymentRefundResult {
  readonly refundRef: string;
  readonly status: "REFUND_PENDING" | "REFUNDED";
}

export interface PaymentAdapter {
  readonly providerName: string;
  createIntent(orderId: string, amount: Money): Promise<{ providerRef: string }>;
  capture(providerRef: string, amount: Money): Promise<PaymentAuthResult>;
  refund(providerRef: string, amount: Money, reason: string): Promise<PaymentRefundResult>;
  verifyWebhookSignature(rawBody: string, signature: string): boolean;
}

export class LocalMockPaymentAdapter implements PaymentAdapter {
  readonly providerName = "local-mock";
  private readonly webhookSecret: string;

  constructor(webhookSecret = "dev-webhook-secret-change-me") {
    this.webhookSecret = webhookSecret;
  }

  async createIntent(orderId: string): Promise<{ providerRef: string }> {
    return { providerRef: `mock_pi_${orderId}` };
  }

  async capture(providerRef: string): Promise<PaymentAuthResult> {
    return { providerRef, status: "CAPTURED" };
  }

  async refund(providerRef: string): Promise<PaymentRefundResult> {
    return { refundRef: `mock_rf_${providerRef}_${Date.now()}`, status: "REFUNDED" };
  }

  signWebhookPayload(rawBody: string): string {
    return createHmac("sha256", this.webhookSecret).update(rawBody).digest("hex");
  }

  verifyWebhookSignature(rawBody: string, signature: string): boolean {
    const expected = this.signWebhookPayload(rawBody);
    const a = Buffer.from(expected, "utf8");
    const b = Buffer.from(signature, "utf8");
    return a.length === b.length && timingSafeEqual(a, b);
  }
}

export interface NotificationAdapter {
  send(recipientId: string, channel: "PUSH" | "SMS", title: string, body: string): Promise<void>;
}

export class ConsoleNotificationAdapter implements NotificationAdapter {
  async send(recipientId: string, channel: "PUSH" | "SMS", title: string, body: string): Promise<void> {
    console.info(`[Notification:${channel}] -> ${recipientId}: ${title} | ${body}`);
  }
}

export * from "./swiggy-mcp-importer.js";

