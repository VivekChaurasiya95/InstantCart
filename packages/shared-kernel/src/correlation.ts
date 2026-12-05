import { AsyncLocalStorage } from "node:async_hooks";
import { CorrelationId, newId } from "./ids.js";

export interface RequestContext {
  readonly correlationId: CorrelationId;
  readonly actorId?: string;
  readonly actorType?: "CUSTOMER" | "MERCHANT" | "RIDER" | "OPS" | "SYSTEM";
}

const storage = new AsyncLocalStorage<RequestContext>();

export const CorrelationContext = {
  run<T>(ctx: RequestContext, fn: () => T): T {
    return storage.run(ctx, fn);
  },

  get(): RequestContext | undefined {
    return storage.getStore();
  },

  getOrCreateCorrelationId(): CorrelationId {
    return storage.getStore()?.correlationId ?? newId<CorrelationId>();
  }
};

