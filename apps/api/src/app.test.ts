import { describe, expect, it } from "vitest";
import { buildApp } from "./app.js";

describe("API shell", () => {
  it("responds on /health and /v1/policies with correlation header", async () => {
    const app = buildApp();
    const healthRes = await app.inject({ method: "GET", url: "/health" });
    expect(healthRes.statusCode).toBe(200);
    expect(healthRes.headers["x-correlation-id"]).toBeTruthy();

    const policyRes = await app.inject({ method: "GET", url: "/v1/policies" });
    expect(policyRes.statusCode).toBe(200);
    const body = policyRes.json();
    expect(body.policies["instantcart.max_merchants_per_order"]).toBe(2);
    await app.close();
  });
});

