import { randomUUID } from "node:crypto";

declare const brand: unique symbol;
export type Brand<T, Name extends string> = T & { readonly [brand]: Name };

export type CustomerId = Brand<string, "CustomerId">;
export type MerchantId = Brand<string, "MerchantId">;
export type RiderId = Brand<string, "RiderId">;
export type CartId = Brand<string, "CartId">;
export type ParentOrderId = Brand<string, "ParentOrderId">;
export type MerchantOrderId = Brand<string, "MerchantOrderId">;
export type DeliveryPlanId = Brand<string, "DeliveryPlanId">;
export type DeliveryStopId = Brand<string, "DeliveryStopId">;
export type AssignmentId = Brand<string, "AssignmentId">;
export type PaymentIntentId = Brand<string, "PaymentIntentId">;
export type CorrelationId = Brand<string, "CorrelationId">;

export function asId<T extends Brand<string, string>>(raw: string): T {
  if (!raw || raw.trim().length === 0) {
    throw new Error("ID cannot be empty");
  }
  return raw as T;
}

export function newId<T extends Brand<string, string>>(): T {
  return randomUUID() as T;
}

