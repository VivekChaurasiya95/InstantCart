export class MerchantApiError extends Error {
  constructor(
    message: string,
    public readonly status: number,
    public readonly code?: string
  ) {
    super(message);
  }
}

export interface ApiParentOrder {
  id: string;
  status: string;
  createdAt?: string;
  totalAmountMinor: number;
  merchantOrders: Array<{
    id: string;
    merchantId: string;
    merchantName: string;
    status: string;
    subtotalMinor: number;
    estimatedPrepSec: number;
    items: Array<{ title: string; quantity: number }>;
  }>;
  schedules?: Array<{
    merchantOrderId: string;
    recommendedStartAt?: string;
    targetReadyAt?: string;
    holdUntilAt?: string;
    decisionReason?: string;
    delayReason?: string;
    delayedAt?: string;
  }>;
  riderInfo?: {
    riderName: string;
    assignmentStatus: string;
    stops?: Array<{ merchantOrderId?: string; status: string }>;
  };
}

export interface MerchantStoreCatalog {
  readonly id: string;
  readonly name: string;
  readonly area: string;
  readonly isOpen: boolean;
  readonly busyPrepBoostSec: number;
  readonly items: ReadonlyArray<{
    readonly id: string;
    readonly name: string;
    readonly basePriceMinor: number;
    readonly dietaryTag: string;
    readonly inStock: boolean;
  }>;
}

export interface MerchantPayoutRow {
  readonly id: string;
  readonly merchantOrderId: string;
  readonly grossMinor: number;
  readonly commissionMinor: number;
  readonly netPayoutMinor: number;
  readonly status: string;
}

async function requestJson<T>(
  path: string,
  token: string | null,
  options: RequestInit = {}
): Promise<T> {
  const res = await fetch(path, {
    ...options,
    headers: {
      ...(options.body !== undefined ? { "Content-Type": "application/json" } : {}),
      ...(token ? { Authorization: `Bearer ${token}` } : {}),
      ...(options.headers ?? {})
    }
  });
  const data = await res.json().catch(() => ({}));
  if (!res.ok) {
    throw new MerchantApiError(
      data?.error?.message ?? data?.message ?? `Request failed (${res.status})`,
      res.status,
      data?.error?.code
    );
  }
  return data as T;
}

export const merchantApi = {
  requestOtp(phone: string) {
    return requestJson<{ devOtpHint?: string; resendInSeconds?: number }>("/v1/auth/otp", null, {
      method: "POST",
      body: JSON.stringify({ phone })
    });
  },
  verifyOtp(phone: string, otp: string) {
    return requestJson<{ token: string; user: { id: string; phone: string; fullName: string; roles: string[] } }>(
      "/v1/auth/verify",
      null,
      {
        method: "POST",
        body: JSON.stringify({ phone, otp })
      }
    );
  },
  fetchOrders(token: string, signal?: AbortSignal) {
    return requestJson<{ orders: ApiParentOrder[] }>("/v1/merchant/orders", token, { signal });
  },
  fetchCatalog(token: string, signal?: AbortSignal) {
    return requestJson<{ merchants: MerchantStoreCatalog[] }>("/v1/merchant/catalog", token, { signal });
  },
  fetchPayouts(token: string, signal?: AbortSignal) {
    return requestJson<{ payouts: MerchantPayoutRow[] }>("/v1/merchant/payouts", token, { signal });
  },
  acceptOrder(token: string, parentOrderId: string, merchantOrderId: string) {
    return requestJson(`/v1/merchant/orders/${parentOrderId}/${merchantOrderId}/accept`, token, {
      method: "POST"
    });
  },
  rejectOrder(token: string, parentOrderId: string, merchantOrderId: string, reason: string) {
    return requestJson(`/v1/merchant/orders/${parentOrderId}/${merchantOrderId}/reject`, token, {
      method: "POST",
      body: JSON.stringify({ reason })
    });
  },
  updateOrderStatus(
    token: string,
    parentOrderId: string,
    merchantOrderId: string,
    status: "PREPARING" | "READY_FOR_PICKUP"
  ) {
    return requestJson(`/v1/merchant/orders/${parentOrderId}/${merchantOrderId}/status`, token, {
      method: "POST",
      body: JSON.stringify({ status })
    });
  },
  reportDelay(
    token: string,
    parentOrderId: string,
    merchantOrderId: string,
    reason: string,
    extraMinutes: number
  ) {
    return requestJson(`/v1/merchant/orders/${parentOrderId}/${merchantOrderId}/delay`, token, {
      method: "POST",
      body: JSON.stringify({ reason, extraMinutes })
    });
  },
  confirmHandoff(token: string, parentOrderId: string, merchantOrderId: string) {
    return requestJson(`/v1/merchant/orders/${parentOrderId}/${merchantOrderId}/handoff`, token, {
      method: "POST"
    });
  },
  setStoreStatus(token: string, merchantId: string, isOpen: boolean, busyPrepBoostSec = 0) {
    return requestJson(`/v1/merchant/stores/${merchantId}/status`, token, {
      method: "PATCH",
      body: JSON.stringify({ isOpen, busyPrepBoostSec })
    });
  },
  setItemStock(token: string, itemId: string, inStock: boolean) {
    return requestJson(`/v1/merchant/catalog/items/${itemId}/stock`, token, {
      method: "PATCH",
      body: JSON.stringify({ inStock })
    });
  }
};

