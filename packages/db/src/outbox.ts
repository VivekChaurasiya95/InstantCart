import { randomUUID } from "node:crypto";
import { EventEnvelope } from "@instantcart/shared-kernel";
import { Queryable } from "./db.js";

export interface OutboxStore {
  enqueue(event: Omit<EventEnvelope, "id" | "occurredAt">, db?: Queryable): Promise<EventEnvelope>;
  fetchUnpublished(limit?: number, db?: Queryable): Promise<EventEnvelope[]>;
  markPublished(eventId: string, db?: Queryable): Promise<void>;
}

export interface InboxStore {
  /**
   * Returns true if this consumer has NOT processed `eventId` yet (and records it atomically).
   * Returns false if `eventId` was already processed (idempotent skip).
   */
  tryClaim(consumerName: string, eventId: string, db?: Queryable): Promise<boolean>;
}

export interface IdempotencyRecord {
  readonly actorId: string;
  readonly endpoint: string;
  readonly idempotencyKey: string;
  readonly requestHash: string;
  readonly responseStatus: number;
  readonly responseJson: unknown;
}

export interface IdempotencyStore {
  find(actorId: string, endpoint: string, key: string): Promise<IdempotencyRecord | null>;
  save(record: IdempotencyRecord, ttlSeconds?: number): Promise<void>;
}

export class PostgresOutboxStore implements OutboxStore {
  constructor(private readonly defaultDb: Queryable) {}

  async enqueue(
    event: Omit<EventEnvelope, "id" | "occurredAt">,
    db: Queryable = this.defaultDb
  ): Promise<EventEnvelope> {
    const id = randomUUID();
    const occurredAt = new Date().toISOString();
    await db.query(
      `INSERT INTO outbox_events (id, event_type, schema_version, aggregate_type, aggregate_id, aggregate_version, correlation_id, occurred_at, payload_json)
       VALUES ($1, $2, $3, $4, $5, $6, $7, $8, $9)`,
      [
        id,
        event.eventType,
        event.schemaVersion,
        event.aggregateType,
        event.aggregateId,
        event.aggregateVersion,
        event.correlationId,
        occurredAt,
        JSON.stringify(event.payload)
      ]
    );
    return { ...event, id, occurredAt };
  }

  async fetchUnpublished(limit = 50, db: Queryable = this.defaultDb): Promise<EventEnvelope[]> {
    const res = await db.query<{
      id: string;
      event_type: string;
      schema_version: number;
      aggregate_type: string;
      aggregate_id: string;
      aggregate_version: number;
      correlation_id: string;
      occurred_at: Date;
      payload_json: Record<string, unknown>;
    }>(
      `SELECT id, event_type, schema_version, aggregate_type, aggregate_id, aggregate_version, correlation_id, occurred_at, payload_json
       FROM outbox_events
       WHERE published_at IS NULL
       ORDER BY occurred_at ASC
       LIMIT $1`,
      [limit]
    );
    return res.rows.map((row) => ({
      id: row.id,
      eventType: row.event_type,
      schemaVersion: row.schema_version,
      aggregateType: row.aggregate_type,
      aggregateId: row.aggregate_id,
      aggregateVersion: row.aggregate_version,
      correlationId: row.correlation_id as EventEnvelope["correlationId"],
      occurredAt: row.occurred_at.toISOString(),
      payload: row.payload_json
    }));
  }

  async markPublished(eventId: string, db: Queryable = this.defaultDb): Promise<void> {
    await db.query(`UPDATE outbox_events SET published_at = NOW() WHERE id = $1`, [eventId]);
  }
}

export class PostgresInboxStore implements InboxStore {
  constructor(private readonly defaultDb: Queryable) {}

  async tryClaim(
    consumerName: string,
    eventId: string,
    db: Queryable = this.defaultDb
  ): Promise<boolean> {
    const res = await db.query(
      `INSERT INTO inbox_processed (consumer_name, event_id)
       VALUES ($1, $2)
       ON CONFLICT (consumer_name, event_id) DO NOTHING`,
      [consumerName, eventId]
    );
    return (res.rowCount ?? 0) > 0;
  }
}

export class InMemoryOutboxStore implements OutboxStore {
  private readonly events: Array<EventEnvelope & { publishedAt?: string }> = [];

  async enqueue(event: Omit<EventEnvelope, "id" | "occurredAt">): Promise<EventEnvelope> {
    const full: EventEnvelope = {
      ...event,
      id: randomUUID(),
      occurredAt: new Date().toISOString()
    };
    this.events.push({ ...full });
    return full;
  }

  async fetchUnpublished(limit = 50): Promise<EventEnvelope[]> {
    return this.events.filter((e) => !e.publishedAt).slice(0, limit);
  }

  async markPublished(eventId: string): Promise<void> {
    const item = this.events.find((e) => e.id === eventId);
    if (item) {
      item.publishedAt = new Date().toISOString();
    }
  }
}

export class InMemoryInboxStore implements InboxStore {
  private readonly seen = new Set<string>();

  async tryClaim(consumerName: string, eventId: string): Promise<boolean> {
    const key = `${consumerName}::${eventId}`;
    if (this.seen.has(key)) {
      return false;
    }
    this.seen.add(key);
    return true;
  }
}

export class InMemoryIdempotencyStore implements IdempotencyStore {
  private readonly store = new Map<string, IdempotencyRecord>();

  private key(actorId: string, endpoint: string, key: string): string {
    return `${actorId}::${endpoint}::${key}`;
  }

  async find(actorId: string, endpoint: string, key: string): Promise<IdempotencyRecord | null> {
    return this.store.get(this.key(actorId, endpoint, key)) ?? null;
  }

  async save(record: IdempotencyRecord): Promise<void> {
    this.store.set(this.key(record.actorId, record.endpoint, record.idempotencyKey), record);
  }
}

