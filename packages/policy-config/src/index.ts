export type PolicyScopeType = "GLOBAL" | "CITY" | "MERCHANT";

export interface InstantCartPolicyMap {
  "instantcart.max_merchants_per_order": number;
  "instantcart.max_detour_seconds": number;
  "instantcart.max_combined_eta_seconds": number;
  "instantcart.max_food_holding_seconds": number;
  "instantcart.cod_allowed_on_multi_merchant": boolean;
  "kitchen.prep_buffer_seconds": number;
  "kitchen.hybrid_timeout_grace_seconds": number;
  "pricing.platform_fee_minor": number;
  "pricing.default_currency": string;
}

export const DEFAULT_POLICIES: InstantCartPolicyMap = {
  "instantcart.max_merchants_per_order": 2,
  "instantcart.max_detour_seconds": 360,
  "instantcart.max_combined_eta_seconds": 2700,
  "instantcart.max_food_holding_seconds": 900,
  "instantcart.cod_allowed_on_multi_merchant": false,
  "kitchen.prep_buffer_seconds": 120,
  "kitchen.hybrid_timeout_grace_seconds": 180,
  "pricing.platform_fee_minor": 500, // ₹5.00
  "pricing.default_currency": "INR"
};

export interface PolicyScope {
  readonly scopeType: PolicyScopeType;
  readonly scopeId?: string;
}

export interface PolicyService {
  get<K extends keyof InstantCartPolicyMap>(
    key: K,
    scopes?: readonly PolicyScope[]
  ): Promise<InstantCartPolicyMap[K]>;
  getAll(scopes?: readonly PolicyScope[]): Promise<InstantCartPolicyMap>;
}

/**
 * In-memory configurable policy store with scope precedence:
 * MERCHANT > CITY > GLOBAL > DEFAULT_POLICIES.
 */
export class InMemoryPolicyService implements PolicyService {
  private readonly overrides = new Map<string, unknown>();

  private makeKey(key: keyof InstantCartPolicyMap, scope: PolicyScope): string {
    return `${key}::${scope.scopeType}::${scope.scopeId ?? "*"}`;
  }

  set<K extends keyof InstantCartPolicyMap>(
    key: K,
    value: InstantCartPolicyMap[K],
    scope: PolicyScope = { scopeType: "GLOBAL" }
  ): void {
    this.overrides.set(this.makeKey(key, scope), value);
  }

  async get<K extends keyof InstantCartPolicyMap>(
    key: K,
    scopes: readonly PolicyScope[] = [{ scopeType: "GLOBAL" }]
  ): Promise<InstantCartPolicyMap[K]> {
    for (const scope of scopes) {
      const val = this.overrides.get(this.makeKey(key, scope));
      if (val !== undefined) {
        return val as InstantCartPolicyMap[K];
      }
    }
    const globalVal = this.overrides.get(this.makeKey(key, { scopeType: "GLOBAL" }));
    if (globalVal !== undefined) {
      return globalVal as InstantCartPolicyMap[K];
    }
    return DEFAULT_POLICIES[key];
  }

  async getAll(scopes: readonly PolicyScope[] = [{ scopeType: "GLOBAL" }]): Promise<InstantCartPolicyMap> {
    const result = { ...DEFAULT_POLICIES };
    const keys = Object.keys(DEFAULT_POLICIES) as Array<keyof InstantCartPolicyMap>;
    for (const key of keys) {
      (result as Record<string, unknown>)[key] = await this.get(key, scopes);
    }
    return result;
  }
}

