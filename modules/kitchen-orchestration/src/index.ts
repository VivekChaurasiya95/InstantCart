import { randomUUID } from "node:crypto";
import { MapsAdapter } from "@instantcart/adapters";
import { CatalogService } from "@instantcart/catalog";
import { OrderCoreService, ParentOrder } from "@instantcart/order-core";
import { PolicyService } from "@instantcart/policy-config";
import {
  MERCHANT_ORDER_TRANSITIONS,
  MerchantOrderId,
  ParentOrderId,
  assertTransition
} from "@instantcart/shared-kernel";

export interface PreparationSchedule {
  readonly id: string;
  readonly parentOrderId: ParentOrderId;
  readonly merchantOrderId: MerchantOrderId;
  readonly scheduleVersion: number;
  readonly targetReadyAt: string;
  readonly recommendedStartAt: string;
  readonly holdUntilAt?: string;
  readonly decisionReason: string;
  readonly delayReason?: string;
  readonly delayedAt?: string;
  isActive: boolean;
}

export interface MilestoneEventRecord {
  readonly id: string;
  readonly merchantOrderId: MerchantOrderId;
  readonly milestoneType: "PREPARING" | "NEAR_READY" | "READY_FOR_PICKUP" | "HYBRID_TIMEOUT_CHECK";
  readonly occurredAt: string;
}

export class KitchenOrchestrationService {
  private readonly schedules = new Map<MerchantOrderId, PreparationSchedule>();
  private readonly milestones: MilestoneEventRecord[] = [];

  constructor(
    private readonly catalog: CatalogService,
    private readonly orderCore: OrderCoreService,
    private readonly maps: MapsAdapter,
    private readonly policies: PolicyService
  ) {}

  async computeSchedulesForOrder(parentOrderId: ParentOrderId, nowMs = Date.now()): Promise<PreparationSchedule[]> {
    const order = this.orderCore.getOrder(parentOrderId);
    const bufferSec = await this.policies.get("kitchen.prep_buffer_seconds");
    const maxPrepSec = Math.max(...order.merchantOrders.map((m) => m.estimatedPrepSec));

    const results: PreparationSchedule[] = [];
    for (let i = 0; i < order.merchantOrders.length; i++) {
      const mo = order.merchantOrders[i]!;
      const prevMo = i > 0 ? order.merchantOrders[i - 1]! : undefined;
      let legTravelSec = 0;
      if (prevMo) {
        const mPrev = this.catalog.getMerchant(prevMo.merchantId);
        const mCurr = this.catalog.getMerchant(mo.merchantId);
        const leg = await this.maps.estimateRoute(
          { lat: mPrev.lat, lng: mPrev.lng },
          { lat: mCurr.lat, lng: mCurr.lng }
        );
        legTravelSec = leg.durationSeconds;
      }

      const targetReadyMs = nowMs + (maxPrepSec + legTravelSec + bufferSec) * 1000;
      const startMs = Math.max(nowMs, targetReadyMs - mo.estimatedPrepSec * 1000);
      const isHeld = mo.status === "SCHEDULED_HOLD" && startMs > nowMs;

      const schedule: PreparationSchedule = {
        id: randomUUID(),
        parentOrderId: order.id,
        merchantOrderId: mo.id,
        scheduleVersion: 1,
        targetReadyAt: new Date(targetReadyMs).toISOString(),
        recommendedStartAt: new Date(startMs).toISOString(),
        holdUntilAt: isHeld ? new Date(startMs).toISOString() : undefined,
        decisionReason: isHeld
          ? `Held to align with longer-prep anchor (${maxPrepSec}s) + ${legTravelSec}s leg travel`
          : "Immediate prep start (anchor merchant or N=1)",
        isActive: true
      };
      this.schedules.set(mo.id, schedule);
      results.push(schedule);
    }

    return results;
  }

  /**
   * Milestone-triggered release: when an anchor merchant emits PREPARING or READY_FOR_PICKUP,
   * any sibling MerchantOrder in SCHEDULED_HOLD is evaluated and released to READY_TO_PREP.
   */
  onMerchantMilestone(
    parentOrderId: ParentOrderId,
    merchantOrderId: MerchantOrderId,
    milestoneType: MilestoneEventRecord["milestoneType"]
  ): { order: ParentOrder; releasedMerchantOrderIds: MerchantOrderId[] } {
    this.milestones.push({
      id: randomUUID(),
      merchantOrderId,
      milestoneType,
      occurredAt: new Date().toISOString()
    });

    const order = this.orderCore.getOrder(parentOrderId);
    const released: MerchantOrderId[] = [];

    if (milestoneType === "PREPARING" || milestoneType === "NEAR_READY" || milestoneType === "READY_FOR_PICKUP") {
      for (const mo of order.merchantOrders) {
        if (mo.id !== merchantOrderId && mo.status === "SCHEDULED_HOLD") {
          assertTransition("MerchantOrder", MERCHANT_ORDER_TRANSITIONS, mo.status, "READY_TO_PREP");
          mo.status = "READY_TO_PREP";
          mo.version += 1;
          released.push(mo.id);
        }
      }
    }

    return { order, releasedMerchantOrderIds: released };
  }

  /**
   * Safe hybrid timeout evaluator: releases held orders only if the order is still active
   * and not cancelled/failed.
   */
  async evaluateHybridTimeouts(parentOrderId: ParentOrderId, nowMs = Date.now()): Promise<MerchantOrderId[]> {
    const order = this.orderCore.getOrder(parentOrderId);
    if (order.status === "CANCELLED" || order.status === "FAILED") {
      return [];
    }

    const graceSec = await this.policies.get("kitchen.hybrid_timeout_grace_seconds");
    const released: MerchantOrderId[] = [];

    for (const mo of order.merchantOrders) {
      if (mo.status !== "SCHEDULED_HOLD") continue;
      const sched = this.schedules.get(mo.id);
      if (!sched?.holdUntilAt) continue;

      const deadlineMs = Date.parse(sched.holdUntilAt) + graceSec * 1000;
      if (nowMs >= deadlineMs) {
        assertTransition("MerchantOrder", MERCHANT_ORDER_TRANSITIONS, mo.status, "READY_TO_PREP");
        mo.status = "READY_TO_PREP";
        mo.version += 1;
        released.push(mo.id);
        this.milestones.push({
          id: randomUUID(),
          merchantOrderId: mo.id,
          milestoneType: "HYBRID_TIMEOUT_CHECK",
          occurredAt: new Date(nowMs).toISOString()
        });
      }
    }

    return released;
  }

  reportDelay(
    parentOrderId: ParentOrderId,
    merchantOrderId: MerchantOrderId,
    reason: string,
    extraSeconds = 300
  ): PreparationSchedule {
    const order = this.orderCore.getOrder(parentOrderId);
    const mo = order.merchantOrders.find((m) => m.id === merchantOrderId);
    const nowMs = Date.now();
    const existing = this.schedules.get(merchantOrderId);
    const baseReadyMs = existing ? Date.parse(existing.targetReadyAt) : nowMs + (mo?.estimatedPrepSec ?? 600) * 1000;
    const updatedReadyAt = new Date(Math.max(baseReadyMs, nowMs) + extraSeconds * 1000).toISOString();

    const updated: PreparationSchedule = {
      id: existing?.id ?? randomUUID(),
      parentOrderId,
      merchantOrderId,
      scheduleVersion: (existing?.scheduleVersion ?? 0) + 1,
      targetReadyAt: updatedReadyAt,
      recommendedStartAt: existing?.recommendedStartAt ?? new Date(nowMs).toISOString(),
      holdUntilAt: existing?.holdUntilAt,
      decisionReason: `Delay reported: ${reason}`,
      delayReason: reason,
      delayedAt: new Date(nowMs).toISOString(),
      isActive: true
    };
    this.schedules.set(merchantOrderId, updated);
    return updated;
  }

  getSchedulesForOrder(parentOrderId: ParentOrderId): readonly PreparationSchedule[] {
    return Array.from(this.schedules.values()).filter((s) => s.parentOrderId === parentOrderId);
  }
}

