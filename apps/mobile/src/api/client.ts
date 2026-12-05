export interface RestaurantCard {
  readonly id: string;
  readonly name: string;
  readonly area: string;
  readonly cuisines: readonly string[];
  readonly avgRating: number;
  readonly totalRatingsString: string;
  readonly costForTwoMessage: string;
  readonly slaString: string;
  readonly distanceKm: number;
  readonly isVegOnly: boolean;
  readonly isOpen: boolean;
  readonly offerBadgeText?: string;
}

export interface BillLine {
  readonly key: string;
  readonly displayText: string;
  readonly formattedValue: string;
  readonly isNegative: boolean;
}

export interface CartResponse {
  readonly id: string;
  readonly grandTotalMinor: number;
  readonly couponCode?: string;
  readonly merchantGroups: ReadonlyArray<{
    readonly merchantId: string;
    readonly merchantName: string;
    readonly items: ReadonlyArray<{
      readonly id: string;
      readonly catalogItemId: string;
      readonly name: string;
      readonly quantity: number;
      readonly unitPriceMinor: number;
    }>;
  }>;
  readonly renderingDetails: readonly BillLine[];
}

export class InstantCartApiClient {
  private token?: string;

  constructor(private readonly baseUrl = "http://localhost:3000") {}

  setToken(token: string): void {
    this.token = token;
  }

  private async request<T>(path: string, init?: RequestInit): Promise<T> {
    const headers: Record<string, string> = {
      ...(init?.body !== undefined ? { "Content-Type": "application/json" } : {}),
      ...(this.token ? { Authorization: `Bearer ${this.token}` } : {})
    };
    const res = await fetch(`${this.baseUrl}${path}`, {
      ...init,
      headers: { ...headers, ...(init?.headers as Record<string, string> | undefined) }
    });
    const data = (await res.json()) as T & { error?: { message: string } };
    if (!res.ok) {
      throw new Error(data.error?.message ?? `Request failed: ${res.status}`);
    }
    return data;
  }

  async getHomeFeed(lat: number, lng: number, q?: string, vegOnly = false) {
    const params = new URLSearchParams({ lat: String(lat), lng: String(lng), vegOnly: String(vegOnly) });
    if (q) params.set("q", q);
    return this.request<{ restaurants: RestaurantCard[] }>(`/v1/discovery/feed?${params.toString()}`);
  }

  async getStoreMenu(merchantId: string, lat: number, lng: number, vegOnly = false) {
    const params = new URLSearchParams({ lat: String(lat), lng: String(lng), vegOnly: String(vegOnly) });
    return this.request(`/v1/merchants/${merchantId}/menu?${params.toString()}`);
  }

  async getCompatibleStores(primaryMerchantId: string, lat: number, lng: number) {
    const params = new URLSearchParams({ primaryMerchantId, lat: String(lat), lng: String(lng) });
    return this.request<{ stores: Array<RestaurantCard & { detourSeconds: number; combinedEtaMinutes: number; compatibilityBadge: string }> }>(
      `/v1/discovery/compatible-stores?${params.toString()}`
    );
  }

  async addToCart(catalogItemId: string, quantity: number, replaceCart = false, allowMultiMerchant = false) {
    return this.request<{ cart: CartResponse }>("/v1/cart/items", {
      method: "POST",
      body: JSON.stringify({ catalogItemId, quantity, replaceCart, allowMultiMerchant })
    });
  }

  async applyCoupon(couponCode: string | null) {
    return this.request<{ cart: CartResponse }>("/v1/cart/meta", {
      method: "PATCH",
      body: JSON.stringify({ couponCode })
    });
  }

  async checkout(
    paymentMethod: "UPI" | "CARD" | "WALLET" | "COD",
    deliveryAddress: { formattedAddress: string; lat: number; lng: number },
    idempotencyKey: string
  ) {
    return this.request("/v1/orders/checkout", {
      method: "POST",
      headers: { "idempotency-key": idempotencyKey },
      body: JSON.stringify({ paymentMethod, deliveryAddress })
    });
  }

  async submitRating(
    parentOrderId: string,
    payload: { merchantOrderId: string; merchantScore: number; riderScore?: number; comment?: string }
  ) {
    return this.request(`/v1/orders/${parentOrderId}/ratings`, {
      method: "POST",
      body: JSON.stringify(payload)
    });
  }

  async createSupportTicket(payload: {
    parentOrderId: string;
    merchantOrderId?: string;
    issueType: "MISSING_ITEM" | "WRONG_ITEM" | "DAMAGED_ITEM" | "LATE_DELIVERY";
    description: string;
    claimedAmountMinor?: number;
  }) {
    return this.request("/v1/support/tickets", {
      method: "POST",
      body: JSON.stringify(payload)
    });
  }

  async requestMaskedCall(parentOrderId: string) {
    return this.request(`/v1/orders/${parentOrderId}/masked-call`, {
      method: "POST"
    });
  }
}

