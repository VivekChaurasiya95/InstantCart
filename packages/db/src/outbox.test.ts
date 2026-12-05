import { describe, expect, it } from "vitest";
import { asId, CorrelationId } from "@instantcart/shared-kernel";
import {
  InMemoryIdempotencyStore,
  InMemoryInboxStore,
  InMemoryOutboxStore,
  OptimisticLockError,
  assertOptimisticUpdate
} from "./index.js";

describe("Phase 0 reliability primitives", () => {
  it("enqueues, fetches unpublished, and marks outbox events published", async () => {
    const outbox = new InMemoryOutboxStore();
    const evt = await outbox.enqueue({
      eventType: "ParentOrderConfirmed",
      schemaVersion: 1,
      aggregateType: "ParentOrder",
      aggregateId: "po-1",
      aggregateVersion: 1,
      correlationId: asId<CorrelationId>("corr-1"),
      payload: { totalMinor: 25000 }
    });

    const pending = await outbox.fetchUnpublished(10);
    expect(pending).toHaveLength(1);
    expect(pending[0]?.id).toBe(evt.id);

    await outbox.markPublished(evt.id);
    expect(await outbox.fetchUnpublished(10)).toHaveLength(0);
  });

  it("deduplicates repeated event delivery via inbox tryClaim", async () => {
    const inbox = new InMemoryInboxStore();
    expect(await inbox.tryClaim("kitchen-orchestration", "evt-123")).toBe(true);
    expect(await inbox.tryClaim("kitchen-orchestration", "evt-123")).toBe(false);
    expect(await inbox.tryClaim("dispatch-routing", "evt-123")).toBe(true);
  });

  it("throws OptimisticLockError when rowCount is 0", () => {
    expect(() => assertOptimisticUpdate(0, "ParentOrder", "po-1", 3)).toThrow(OptimisticLockError);
    expect(() => assertOptimisticUpdate(1, "ParentOrder", "po-1", 3)).not.toThrow();
  });

  it("stores and retrieves idempotency records", async () => {
    const store = new InMemoryIdempotencyStore();
    await store.save({
      actorId: "cust-1",
      endpoint: "POST /v1/orders",
      idempotencyKey: "idem-1",
      requestHash: "abc123",
      responseStatus: 201,
      responseJson: { orderId: "po-1" }
    });
    const found = await store.find("cust-1", "POST /v1/orders", "idem-1");
    expect(found?.responseStatus).toBe(201);
  });
});

