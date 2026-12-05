import { randomUUID } from "node:crypto";
import { CatalogService } from "@instantcart/catalog";
import { OrderCoreService } from "@instantcart/order-core";
import {
  CorrelationContext,
  CustomerId,
  DomainError,
  MerchantId,
  MerchantOrderId,
  ParentOrderId,
  RiderId
} from "@instantcart/shared-kernel";

export interface RatingReview {
  readonly id: string;
  readonly parentOrderId: ParentOrderId;
  readonly merchantOrderId: MerchantOrderId;
  readonly merchantId: MerchantId;
  readonly riderId?: RiderId;
  readonly customerId: CustomerId;
  readonly merchantScore: number;
  readonly riderScore?: number;
  readonly comment?: string;
  readonly createdAt: string;
}

export type SupportIssueType =
  | "MISSING_ITEM"
  | "WRONG_ITEM"
  | "DAMAGED_ITEM"
  | "LATE_DELIVERY";

export interface SupportTicket {
  readonly id: string;
  readonly parentOrderId: ParentOrderId;
  readonly merchantOrderId?: MerchantOrderId;
  readonly customerId: CustomerId;
  readonly issueType: SupportIssueType;
  readonly description: string;
  readonly resolutionType: "INSTANT_REFUND" | "MANUAL_REVIEW";
  readonly refundAmountMinor: number;
  readonly status: "RESOLVED" | "OPEN";
  readonly createdAt: string;
}

export interface AuditRecord {
  readonly id: string;
  readonly actorType: string;
  readonly actorId: string;
  readonly action: string;
  readonly entityType: string;
  readonly entityId: string;
  readonly reason: string;
  readonly correlationId: string;
  readonly createdAt: string;
}

export interface MaskedCallSession {
  readonly sessionId: string;
  readonly proxyNumber: string;
  readonly expiresAt: string;
}

export class RatingsSupportService {
  private readonly ratings: RatingReview[] = [];
  private readonly tickets: SupportTicket[] = [];
  private readonly audits: AuditRecord[] = [];

  constructor(
    private readonly orderCore: OrderCoreService,
    private readonly catalog: CatalogService
  ) {}

  submitRating(
    customerId: CustomerId,
    input: {
      parentOrderId: ParentOrderId;
      merchantOrderId: MerchantOrderId;
      riderId?: RiderId;
      merchantScore: number;
      riderScore?: number;
      comment?: string;
    }
  ): RatingReview {
    if (input.merchantScore < 1 || input.merchantScore > 5) {
      throw new DomainError("INVALID_SCORE", "Merchant score must be between 1 and 5", 400);
    }
    if (input.riderScore !== undefined && (input.riderScore < 1 || input.riderScore > 5)) {
      throw new DomainError("INVALID_SCORE", "Rider score must be between 1 and 5", 400);
    }

    const order = this.orderCore.getOrder(input.parentOrderId);
    if (order.customerId !== customerId) {
      throw new DomainError("FORBIDDEN", "Cannot rate another customer's order", 403);
    }
    if (order.status !== "DELIVERED" && order.status !== "PARTIALLY_FULFILLED") {
      throw new DomainError("ORDER_NOT_DELIVERED", "Can only rate delivered orders", 409);
    }

    const mo = order.merchantOrders.find((m) => m.id === input.merchantOrderId);
    if (!mo) {
      throw new DomainError("MERCHANT_ORDER_NOT_FOUND", "MerchantOrder not found in ParentOrder", 404);
    }

    const duplicate = this.ratings.find(
      (r) => r.merchantOrderId === input.merchantOrderId && r.customerId === customerId
    );
    if (duplicate) {
      throw new DomainError("DUPLICATE_RATING", "This merchant order has already been rated", 409);
    }

    const review: RatingReview = {
      id: randomUUID(),
      parentOrderId: input.parentOrderId,
      merchantOrderId: input.merchantOrderId,
      merchantId: mo.merchantId,
      riderId: input.riderId,
      customerId,
      merchantScore: input.merchantScore,
      riderScore: input.riderScore,
      comment: input.comment,
      createdAt: new Date().toISOString()
    };
    this.ratings.push(review);
    return review;
  }

  getMerchantRatings(merchantId: MerchantId): {
    avgScore: number;
    count: number;
    reviews: readonly RatingReview[];
  } {
    const m = this.catalog.getMerchant(merchantId);
    const reviews = this.ratings.filter((r) => r.merchantId === merchantId);
    if (reviews.length === 0) {
      return { avgScore: m.avgRating, count: 0, reviews: [] };
    }
    const sum = reviews.reduce((s, r) => s + r.merchantScore, 0);
    return {
      avgScore: Number((sum / reviews.length).toFixed(2)),
      count: reviews.length,
      reviews
    };
  }

  createSupportTicket(
    customerId: CustomerId,
    input: {
      parentOrderId: ParentOrderId;
      merchantOrderId?: MerchantOrderId;
      issueType: SupportIssueType;
      description: string;
      claimedAmountMinor?: number;
    }
  ): SupportTicket {
    const order = this.orderCore.getOrder(input.parentOrderId);
    if (order.customerId !== customerId) {
      throw new DomainError("FORBIDDEN", "Cannot open ticket for another customer's order", 403);
    }

    // Policy: self-serve instant refund for item issues up to ₹500 (50000 minor)
    const requested = input.claimedAmountMinor ?? 0;
    const isAutoEligible =
      (input.issueType === "MISSING_ITEM" ||
        input.issueType === "WRONG_ITEM" ||
        input.issueType === "DAMAGED_ITEM") &&
      requested > 0 &&
      requested <= 50000 &&
      requested <= order.totalAmountMinor;

    const ticket: SupportTicket = {
      id: randomUUID(),
      parentOrderId: input.parentOrderId,
      merchantOrderId: input.merchantOrderId,
      customerId,
      issueType: input.issueType,
      description: input.description,
      resolutionType: isAutoEligible ? "INSTANT_REFUND" : "MANUAL_REVIEW",
      refundAmountMinor: isAutoEligible ? requested : 0,
      status: isAutoEligible ? "RESOLVED" : "OPEN",
      createdAt: new Date().toISOString()
    };
    this.tickets.push(ticket);

    this.audits.push({
      id: randomUUID(),
      actorType: "CUSTOMER",
      actorId: customerId,
      action: isAutoEligible ? "SUPPORT_INSTANT_REFUND" : "SUPPORT_TICKET_OPENED",
      entityType: "SupportTicket",
      entityId: ticket.id,
      reason: `${input.issueType}: ${input.description}`,
      correlationId: CorrelationContext.getOrCreateCorrelationId(),
      createdAt: new Date().toISOString()
    });

    return ticket;
  }

  listTicketsForCustomer(customerId: CustomerId): readonly SupportTicket[] {
    return this.tickets.filter((t) => t.customerId === customerId);
  }

  listAuditRecords(): readonly AuditRecord[] {
    return this.audits;
  }

  createMaskedCallSession(customerId: CustomerId, parentOrderId: ParentOrderId): MaskedCallSession {
    const order = this.orderCore.getOrder(parentOrderId);
    if (order.customerId !== customerId) {
      throw new DomainError("FORBIDDEN", "Cannot initiate masked call for another customer's order", 403);
    }
    if (order.status === "DELIVERED" || order.status === "CANCELLED" || order.status === "FAILED") {
      throw new DomainError(
        "MASKED_CALL_CLOSED",
        `Number masking session is closed because order is ${order.status}`,
        409
      );
    }
    return {
      sessionId: `mask_${randomUUID().slice(0, 8)}`,
      proxyNumber: "+91-80-4999-0100",
      expiresAt: new Date(Date.now() + 15 * 60_000).toISOString()
    };
  }
}

