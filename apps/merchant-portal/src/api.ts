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
  readonly city?: string;
  readonly address?: string;
  readonly cuisines?: readonly string[];
  readonly costForTwoMinor?: number;
  readonly isVegOnly?: boolean;
  readonly baselinePrepSec?: number;
  readonly offerBadgeText?: string;
  readonly imageUrl?: string;
  readonly isOpen: boolean;
  readonly busyPrepBoostSec: number;
  readonly items: ReadonlyArray<{
    readonly id: string;
    readonly name: string;
    readonly description?: string;
    readonly categoryName?: string;
    readonly basePriceMinor: number;
    readonly packagingMinor?: number;
    readonly dietaryTag: string;
    readonly holdingPolicyClass?: string;
    readonly imageUrl?: string;
    readonly isRecommended?: boolean;
    readonly isBestseller?: boolean;
    readonly inStock: boolean;
  }>;
}

export interface RegisterStoreInput {
  name: string;
  city?: string;
  area: string;
  address: string;
  cuisines: string[];
  costForTwoRupees: number;
  isVegOnly: boolean;
  baselinePrepMinutes: number;
  offerBadgeText?: string;
  imageUrl?: string;
}

export interface AddDishInput {
  name: string;
  description?: string;
  categoryName: string;
  priceRupees: number;
  packagingRupees?: number;
  dietaryTag: "VEG" | "NON_VEG" | "EGG";
  holdingPolicyClass?: "HIGH_HOLD" | "STANDARD" | "PREP_SENSITIVE";
  imageUrl?: string;
  isRecommended?: boolean;
  isBestseller?: boolean;
  inStock?: boolean;
  variants?: Array<{
    groupName?: string;
    name: string;
    priceDeltaRupees: number;
    isDefault?: boolean;
  }>;
  addonGroups?: Array<{
    name: string;
    minAddons?: number;
    maxAddons?: number;
    options: Array<{
      name: string;
      priceRupees: number;
      dietaryTag: "VEG" | "NON_VEG" | "EGG";
    }>;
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

export interface MerchantRiderInfo {
  readonly id: string;
  readonly name: string;
  readonly isOnline: boolean;
  readonly lat: number;
  readonly lng: number;
}

export interface AdminOverviewResponse {
  readonly users: ReadonlyArray<{
    readonly id: string;
    readonly phone: string;
    readonly email?: string;
    readonly authProvider?: string;
    readonly fullName: string;
    readonly roles: readonly string[];
  }>;
  readonly merchants: ReadonlyArray<{
    readonly id: string;
    readonly ownerUserId: string;
    readonly ownerName?: string;
    readonly name: string;
    readonly area: string;
    readonly city: string;
    readonly address?: string;
    readonly cuisines?: readonly string[];
    readonly costForTwoMinor?: number;
    readonly baselinePrepSec?: number;
    readonly offerBadgeText?: string;
    readonly imageUrl?: string;
    readonly isOpen: boolean;
    readonly isVegOnly: boolean;
    readonly itemCount: number;
    readonly items: ReadonlyArray<{
      readonly id: string;
      readonly name: string;
      readonly description?: string;
      readonly categoryName?: string;
      readonly basePriceMinor: number;
      readonly packagingMinor?: number;
      readonly dietaryTag: string;
      readonly holdingPolicyClass?: string;
      readonly imageUrl?: string;
      readonly isRecommended?: boolean;
      readonly isBestseller?: boolean;
      readonly inStock: boolean;
    }>;
  }>;
  readonly riders: ReadonlyArray<{
    readonly id: string;
    readonly name: string;
    readonly isOnline: boolean;
    readonly lat: number;
    readonly lng: number;
    readonly activeOrderId?: string;
    readonly activeAssignmentStatus?: string;
  }>;
  readonly orders: ReadonlyArray<{
    readonly id: string;
    readonly customerId: string;
    readonly customerName?: string;
    readonly customerPhone?: string;
    readonly deliveryAddress?: string;
    readonly paymentMethod?: string;
    readonly status: string;
    readonly totalAmountMinor: number;
    readonly createdAt: string;
    readonly riderId?: string;
    readonly riderName?: string;
    readonly assignmentId?: string;
    readonly assignmentStatus?: string;
    readonly merchantOrders: ReadonlyArray<{
      readonly id: string;
      readonly merchantId: string;
      readonly merchantName: string;
      readonly status: string;
      readonly subtotalMinor: number;
      readonly items: ReadonlyArray<{ readonly title: string; readonly quantity: number }>;
    }>;
  }>;
  readonly payouts: ReadonlyArray<MerchantPayoutRow>;
  readonly reconciliation?: {
    readonly totalOrdersSettled: number;
    readonly totalGrossMinor: number;
    readonly totalCommissionMinor: number;
    readonly totalMerchantPayoutMinor: number;
    readonly totalRiderEarningMinor: number;
  };
  readonly stats: {
    readonly totalUsers: number;
    readonly totalMerchants: number;
    readonly onlineMerchants: number;
    readonly totalDishes: number;
    readonly totalRiders: number;
    readonly onlineRiders: number;
    readonly totalOrders: number;
  };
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
        body: JSON.stringify({ phone, otp, appRole: "MERCHANT" })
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
  fetchRiders(token: string, signal?: AbortSignal) {
    return requestJson<{ riders: MerchantRiderInfo[] }>("/v1/merchant/riders", token, { signal });
  },
  assignRider(token: string, parentOrderId: string, riderId?: string) {
    return requestJson(`/v1/merchant/orders/${parentOrderId}/assign-rider`, token, {
      method: "POST",
      body: JSON.stringify(riderId ? { riderId } : {})
    });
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
  },
  registerStore(token: string, input: RegisterStoreInput) {
    return requestJson<{ merchant: MerchantStoreCatalog }>("/v1/merchant/stores", token, {
      method: "POST",
      body: JSON.stringify(input)
    });
  },
  updateStore(token: string, merchantId: string, input: Partial<RegisterStoreInput>) {
    return requestJson<{ merchant: MerchantStoreCatalog }>(`/v1/merchant/stores/${merchantId}`, token, {
      method: "PATCH",
      body: JSON.stringify(input)
    });
  },
  deleteStore(token: string, merchantId: string) {
    return requestJson(`/v1/merchant/stores/${merchantId}`, token, {
      method: "DELETE"
    });
  },
  addDish(token: string, merchantId: string, input: AddDishInput) {
    return requestJson(`/v1/merchant/stores/${merchantId}/items`, token, {
      method: "POST",
      body: JSON.stringify(input)
    });
  },
  updateDish(token: string, merchantId: string, itemId: string, input: Partial<AddDishInput>) {
    return requestJson(`/v1/merchant/stores/${merchantId}/items/${itemId}`, token, {
      method: "PATCH",
      body: JSON.stringify(input)
    });
  },
  deleteDish(token: string, merchantId: string, itemId: string) {
    return requestJson(`/v1/merchant/stores/${merchantId}/items/${itemId}`, token, {
      method: "DELETE"
    });
  },
  unlockAdmin(password: string) {
    return requestJson<{ token: string; user: { id: string; fullName: string; roles: string[] } }>(
      "/v1/admin/unlock",
      null,
      {
        method: "POST",
        body: JSON.stringify({ password })
      }
    );
  },
  fetchAdminOverview(adminToken: string) {
    return requestJson<AdminOverviewResponse>("/v1/admin/overview", adminToken);
  },
  adminToggleRiderStatus(adminToken: string, riderId: string, isOnline: boolean) {
    return requestJson(`/v1/admin/riders/${riderId}/status`, adminToken, {
      method: "POST",
      body: JSON.stringify({ isOnline })
    });
  },
  adminDeleteStore(adminToken: string, merchantId: string) {
    return requestJson(`/v1/admin/stores/${merchantId}`, adminToken, {
      method: "DELETE"
    });
  },
  adminCreateUser(
    adminToken: string,
    input: { fullName: string; phone?: string; email?: string; roles: string[] }
  ) {
    return requestJson(`/v1/admin/users`, adminToken, {
      method: "POST",
      body: JSON.stringify(input)
    });
  },
  adminUpdateUserRoles(adminToken: string, userId: string, roles: string[]) {
    return requestJson(`/v1/admin/users/${userId}/roles`, adminToken, {
      method: "PATCH",
      body: JSON.stringify({ roles })
    });
  },
  adminCreateRider(adminToken: string, input: { name: string; phone: string }) {
    return requestJson(`/v1/admin/riders`, adminToken, {
      method: "POST",
      body: JSON.stringify(input)
    });
  },
  adminPlaceOrder(
    adminToken: string,
    input: {
      customerId?: string;
      items: Array<{ catalogItemId: string; quantity: number }>;
      paymentMethod: "UPI" | "CARD" | "WALLET" | "COD";
      formattedAddress: string;
    }
  ) {
    return requestJson(`/v1/admin/orders`, adminToken, {
      method: "POST",
      body: JSON.stringify(input)
    });
  },
  adminRiderAction(adminToken: string, parentOrderId: string, action: "ACCEPT" | "PICKUP" | "DELIVER") {
    return requestJson(`/v1/admin/orders/${parentOrderId}/rider-action`, adminToken, {
      method: "POST",
      body: JSON.stringify({ action })
    });
  }
};

