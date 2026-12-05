import { CorrelationId } from "./ids.js";

export interface EventEnvelope<TPayload = Record<string, unknown>> {
  readonly id: string;
  readonly eventType: string;
  readonly schemaVersion: number;
  readonly aggregateType: string;
  readonly aggregateId: string;
  readonly aggregateVersion: number;
  readonly correlationId: CorrelationId;
  readonly occurredAt: string;
  readonly payload: TPayload;
}

