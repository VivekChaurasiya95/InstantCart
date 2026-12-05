import React, { useEffect, useState } from "react";
import { dlsTheme } from "@instantcart/dls-tokens";
import { LoginPage, AuthUser } from "./pages/LoginPage";
import { AddressModal, SavedAddress } from "./pages/AddressModal";
import { AccountOrdersPage, OrderHistoryItem } from "./pages/AccountOrdersPage";
import { LiveTrackingMap } from "./components/LiveTrackingMap";

interface RestaurantCard {
  id: string;
  name: string;
  area: string;
  cuisines: string[];
  avgRating: number;
  totalRatingsString: string;
  costForTwoMessage: string;
  slaString: string;
  distanceKm: number;
  isVegOnly: boolean;
  isOpen: boolean;
  offerBadgeText?: string;
  compatibilityBadge?: string;
}

interface CatalogVariant {
  id: string;
  groupName: string;
  name: string;
  priceDeltaMinor: number;
  isDefault: boolean;
}

interface CatalogAddonGroup {
  id: string;
  name: string;
  minAddons: number;
  maxAddons: number;
  options: Array<{ id: string; name: string; priceMinor: number }>;
}

interface CatalogItem {
  id: string;
  name: string;
  description: string;
  dietaryTag: "VEG" | "NON_VEG" | "EGG";
  basePriceMinor: number;
  isBestseller?: boolean;
  rating?: number;
  ratingCount?: string;
  variants: CatalogVariant[];
  addonGroups: CatalogAddonGroup[];
}

interface CartState {
  id: string;
  grandTotalMinor: number;
  couponCode?: string;
  fallbackPreference: "PROCEED_WITH_REMAINING" | "CANCEL_ALL";
  merchantGroups: Array<{
    merchantId: string;
    merchantName: string;
    items: Array<{ id: string; catalogItemId: string; name: string; quantity: number; unitPriceMinor: number }>;
  }>;
  renderingDetails: Array<{ key: string; displayText: string; formattedValue: string; isNegative: boolean }>;
}

interface OrderState {
  id: string;
  status: string;
  totalAmountMinor: number;
  merchantOrders: Array<{ id: string; merchantId?: string; merchantName: string; status: string }>;
}

type Screen = "HOME" | "MENU" | "CART" | "TRACK" | "ACCOUNT";

const DEFAULT_ADDRESS: SavedAddress = {
  id: "default-krm",
  label: "Home",
  formattedAddress: "4th Block, Koramangala, Bengaluru",
  lat: 12.933,
  lng: 77.625
};

const STORE_VISUALS: Record<string, { gradient: string; emoji: string; tag: string }> = {
  "11111111-1111-1111-1111-111111111111": {
    gradient: "linear-gradient(135deg, #b93c14 0%, #f57c20 100%)",
    emoji: "🍛",
    tag: "BEST IN BIRYANI"
  },
  "22222222-2222-2222-2222-222222222222": {
    gradient: "linear-gradient(135deg, #4b2354 0%, #b84a62 100%)",
    emoji: "🍨",
    tag: "ICONIC DESSERTS"
  }
};

const CATEGORIES = [
  { label: "Biryani", emoji: "🍛", query: "biryani" },
  { label: "Desserts", emoji: "🍨", query: "ice cream" },
  { label: "Pure Veg", emoji: "🥗", query: "" },
  { label: "All", emoji: "🍽️", query: "" }
];

function DietaryIcon({ tag }: { tag: "VEG" | "NON_VEG" | "EGG" }) {
  const color = tag === "VEG" ? dlsTheme.colors.veg : tag === "EGG" ? "#d07d00" : dlsTheme.colors.nonVeg;
  return (
    <span
      style={{
        display: "inline-flex",
        alignItems: "center",
        justifyContent: "center",
        width: 14,
        height: 14,
        border: `1.5px solid ${color}`,
        borderRadius: 3,
        flexShrink: 0
      }}
    >
      <span
        style={{
          width: 6,
          height: 6,
          borderRadius: tag === "VEG" ? "50%" : 1,
          background: color
        }}
      />
    </span>
  );
}

export function App() {
  const [token, setToken] = useState<string>(() => localStorage.getItem("ic_token") ?? "");
  const [user, setUser] = useState<AuthUser | null>(() => {
    const raw = localStorage.getItem("ic_user");
    return raw ? (JSON.parse(raw) as AuthUser) : null;
  });

  const [screen, setScreen] = useState<Screen>("HOME");
  const [query, setQuery] = useState("");
  const [vegOnly, setVegOnly] = useState(false);
  const [restaurants, setRestaurants] = useState<RestaurantCard[]>([]);
  const [compatibleStores, setCompatibleStores] = useState<RestaurantCard[]>([]);
  const [addresses, setAddresses] = useState<SavedAddress[]>([DEFAULT_ADDRESS]);
  const [selectedAddress, setSelectedAddress] = useState<SavedAddress>(DEFAULT_ADDRESS);
  const [showAddressModal, setShowAddressModal] = useState(false);
  const [selectedMenu, setSelectedMenu] = useState<{
    restaurant: RestaurantCard;
    categories: Array<{ categoryName: string; items: CatalogItem[] }>;
  } | null>(null);
  const [customizingItem, setCustomizingItem] = useState<CatalogItem | null>(null);
  const [selectedVariantId, setSelectedVariantId] = useState("");
  const [selectedAddonIds, setSelectedAddonIds] = useState<string[]>([]);
  const [cart, setCart] = useState<CartState | null>(null);
  const [couponInput, setCouponInput] = useState("WELCOME50");
  const [paymentMethod, setPaymentMethod] = useState<"UPI" | "CARD" | "WALLET" | "COD">("UPI");
  const [activeOrder, setActiveOrder] = useState<OrderState | null>(null);
  const [orderHistory, setOrderHistory] = useState<OrderHistoryItem[]>([]);
  const [toast, setToast] = useState("");

  const notify = (msg: string) => {
    setToast(msg);
    setTimeout(() => setToast(""), 2800);
  };

  function handleAuthSuccess(newToken: string, newUser: AuthUser) {
    localStorage.setItem("ic_token", newToken);
    localStorage.setItem("ic_user", JSON.stringify(newUser));
    setToken(newToken);
    setUser(newUser);
  }

  function handleLogout() {
    localStorage.removeItem("ic_token");
    localStorage.removeItem("ic_user");
    setToken("");
    setUser(null);
    setCart(null);
    setActiveOrder(null);
    setScreen("HOME");
  }

  async function api<T>(path: string, init?: RequestInit): Promise<T> {
    const res = await fetch(path, {
      ...init,
      headers: {
        ...(init?.body !== undefined ? { "Content-Type": "application/json" } : {}),
        ...(token ? { Authorization: `Bearer ${token}` } : {}),
        ...(init?.headers ?? {})
      }
    });
    const data = await res.json();
    if (res.status === 401) {
      handleLogout();
      throw new Error("Session expired. Please login again.");
    }
    if (!res.ok) throw new Error(data?.error?.message ?? "Request failed");
    return data as T;
  }

  // Load saved addresses, cart, and order history once authenticated
  useEffect(() => {
    if (!token) return;
    api<{ addresses: SavedAddress[] }>("/v1/addresses")
      .then((d) => {
        if (d.addresses.length > 0) {
          setAddresses(d.addresses);
          setSelectedAddress(d.addresses[0]!);
        }
      })
      .catch(() => {});

    api<{ cart: CartState }>("/v1/cart")
      .then((d) => setCart(d.cart))
      .catch(() => {});

    api<{ orders: OrderHistoryItem[] }>("/v1/orders")
      .then((d) => setOrderHistory(d.orders))
      .catch(() => {});
  }, [token]);

  // Discovery Feed
  useEffect(() => {
    if (!token) return;
    const params = new URLSearchParams({
      lat: String(selectedAddress.lat),
      lng: String(selectedAddress.lng),
      vegOnly: String(vegOnly)
    });
    if (query.trim()) params.set("q", query.trim());
    fetch(`/v1/discovery/feed?${params.toString()}`)
      .then((r) => r.json())
      .then((d) => setRestaurants(d.restaurants ?? []))
      .catch(() => {});
  }, [token, query, vegOnly, selectedAddress]);

  // Instant Cart Compatible Stores
  useEffect(() => {
    const primaryId = cart?.merchantGroups[0]?.merchantId;
    if (!primaryId) {
      setCompatibleStores([]);
      return;
    }
    fetch(
      `/v1/discovery/compatible-stores?primaryMerchantId=${primaryId}&lat=${selectedAddress.lat}&lng=${selectedAddress.lng}`
    )
      .then((r) => r.json())
      .then((d) => setCompatibleStores(d.stores ?? []))
      .catch(() => {});
  }, [cart, selectedAddress]);

  if (!token || !user) {
    return <LoginPage onAuthenticated={handleAuthSuccess} />;
  }

  async function addAddress(input: {
    label: "Home" | "Work" | "Other";
    formattedAddress: string;
    lat: number;
    lng: number;
    instructions?: string;
  }) {
    const res = await api<{ address: SavedAddress }>("/v1/addresses", {
      method: "POST",
      body: JSON.stringify(input)
    });
    setAddresses((prev) => [res.address, ...prev]);
    setSelectedAddress(res.address);
    setShowAddressModal(false);
    notify(`Delivering to ${res.address.label}`);
  }

  async function openRestaurant(merchantId: string) {
    const data = await api<{
      restaurant: RestaurantCard;
      categories: Array<{ categoryName: string; items: CatalogItem[] }>;
    }>(`/v1/merchants/${merchantId}/menu?lat=${selectedAddress.lat}&lng=${selectedAddress.lng}&vegOnly=${vegOnly}`);
    setSelectedMenu(data);
    setScreen("MENU");
  }

  function handleAddClick(item: CatalogItem) {
    if (item.variants.length > 0 || item.addonGroups.length > 0) {
      const def = item.variants.find((v) => v.isDefault) ?? item.variants[0];
      setSelectedVariantId(def?.id ?? "");
      setSelectedAddonIds([]);
      setCustomizingItem(item);
    } else {
      void commitAddItem(item.id);
    }
  }

  async function commitAddItem(catalogItemId: string, variantId?: string, addonOptionIds?: string[]) {
    try {
      const data = await api<{ cart: CartState }>("/v1/cart/items", {
        method: "POST",
        body: JSON.stringify({
          catalogItemId,
          quantity: 1,
          allowMultiMerchant: true,
          selections:
            variantId || (addonOptionIds && addonOptionIds.length > 0)
              ? { variantId: variantId || undefined, addonOptionIds }
              : undefined
        })
      });
      setCart(data.cart);
      setCustomizingItem(null);
      notify("Added to cart");
    } catch (e) {
      notify(e instanceof Error ? e.message : "Could not add item");
    }
  }

  async function applyCoupon(code = couponInput) {
    try {
      const data = await api<{ cart: CartState }>("/v1/cart/meta", {
        method: "PATCH",
        body: JSON.stringify({ couponCode: code })
      });
      setCart(data.cart);
      notify(`Coupon ${code} applied`);
    } catch (e) {
      notify(e instanceof Error ? e.message : "Invalid coupon");
    }
  }

  async function toggleFallback() {
    if (!cart) return;
    const next =
      cart.fallbackPreference === "PROCEED_WITH_REMAINING" ? "CANCEL_ALL" : "PROCEED_WITH_REMAINING";
    const data = await api<{ cart: CartState }>("/v1/cart/meta", {
      method: "PATCH",
      body: JSON.stringify({ fallbackPreference: next })
    });
    setCart(data.cart);
  }

  async function placeOrder() {
    try {
      const res = await api<{ order: OrderState }>("/v1/orders/checkout", {
        method: "POST",
        headers: { "idempotency-key": `web-${Date.now()}` },
        body: JSON.stringify({
          paymentMethod,
          deliveryAddress: {
            formattedAddress: selectedAddress.formattedAddress,
            lat: selectedAddress.lat,
            lng: selectedAddress.lng
          }
        })
      });
      let finalOrder = res.order;
      if (finalOrder.status === "PAYMENT_PENDING") {
        notify(`Authorizing ${paymentMethod} payment...`);
        const paid = await api<{ order: OrderState }>(`/v1/orders/${finalOrder.id}/pay-demo`, {
          method: "POST"
        });
        finalOrder = paid.order;
      }
      setActiveOrder(finalOrder);
      setCart(null);
      setScreen("TRACK");
      const hist = await api<{ orders: OrderHistoryItem[] }>("/v1/orders");
      setOrderHistory(hist.orders);
      notify("Order confirmed!");
    } catch (e) {
      notify(e instanceof Error ? e.message : "Checkout failed");
    }
  }

  async function completePendingPayment(orderId: string) {
    try {
      const paid = await api<{ order: OrderState }>(`/v1/orders/${orderId}/pay-demo`, {
        method: "POST"
      });
      setActiveOrder(paid.order);
      setScreen("TRACK");
      const hist = await api<{ orders: OrderHistoryItem[] }>("/v1/orders");
      setOrderHistory(hist.orders);
      notify("Payment captured! Order confirmed.");
    } catch (e) {
      notify(e instanceof Error ? e.message : "Payment failed");
    }
  }

  async function simulateNextStep() {
    if (!activeOrder) return;
    try {
      const res = await api<{ order: OrderState }>(`/v1/orders/${activeOrder.id}/simulate-step`, {
        method: "POST"
      });
      setActiveOrder(res.order);
      const hist = await api<{ orders: OrderHistoryItem[] }>("/v1/orders");
      setOrderHistory(hist.orders);
    } catch (e) {
      notify(e instanceof Error ? e.message : "Could not advance step");
    }
  }

  async function handleReorder(orderId: string) {
    const res = await api<{ cart: CartState }>(`/v1/orders/${orderId}/reorder`, { method: "POST" });
    setCart(res.cart);
    setScreen("CART");
    notify("Cart populated from past order");
  }

  async function handleMaskedCall() {
    if (!activeOrder) return;
    try {
      const res = await api<{ session: { proxyNumber: string } }>(
        `/v1/orders/${activeOrder.id}/masked-call`,
        { method: "POST" }
      );
      notify(`Masked Proxy: ${res.session.proxyNumber}`);
    } catch (e) {
      notify(e instanceof Error ? e.message : "Masked call unavailable");
    }
  }

  async function handleReportIssue(orderId: string) {
    try {
      const res = await api<{ ticket: { resolutionType: string; refundAmountMinor: number } }>(
        "/v1/support/tickets",
        {
          method: "POST",
          body: JSON.stringify({
            parentOrderId: orderId,
            issueType: "MISSING_ITEM",
            description: "Item missing from package",
            claimedAmountMinor: 2500
          })
        }
      );
      notify(`Support Ticket: ${res.ticket.resolutionType}`);
    } catch (e) {
      notify(e instanceof Error ? e.message : "Could not file ticket");
    }
  }

  const totalItems =
    cart?.merchantGroups.reduce((s, g) => s + g.items.reduce((a, b) => a + b.quantity, 0), 0) ?? 0;
  const isMulti = (cart?.merchantGroups.length ?? 0) > 1;
  const getItemQty = (itemId: string) =>
    cart?.merchantGroups
      .flatMap((g) => g.items)
      .filter((i) => i.catalogItemId === itemId)
      .reduce((s, i) => s + i.quantity, 0) ?? 0;

  return (
    <div
      style={{
        width: 412,
        minHeight: "100vh",
        background: "#FFFFFF",
        display: "flex",
        flexDirection: "column",
        position: "relative",
        boxShadow: "0 12px 48px rgba(0,0,0,0.45)"
      }}
    >
      {/* Swiggy Home Top Bar */}
      <header
        style={{
          background: "#FFFFFF",
          padding: "14px 16px 12px",
          position: "sticky",
          top: 0,
          zIndex: 20,
          borderBottom: screen === "HOME" ? "none" : `1px solid ${dlsTheme.colors.borderTertiary}`
        }}
      >
        <div style={{ display: "flex", justifyContent: "space-between", alignItems: "center" }}>
          <div onClick={() => setShowAddressModal(true)} style={{ cursor: "pointer" }}>
            <div style={{ display: "flex", alignItems: "center", gap: 6, fontWeight: 800, fontSize: 16 }}>
              <span style={{ color: dlsTheme.colors.primary, fontSize: 16 }}>➤</span>
              <span>{selectedAddress.label}</span>
              <span style={{ fontSize: 11, color: dlsTheme.colors.textMed }}>▼</span>
            </div>
            <div style={{ fontSize: 12, color: dlsTheme.colors.textMed, marginTop: 1 }}>
              {selectedAddress.formattedAddress}
            </div>
          </div>

          <button
            onClick={() => setScreen("ACCOUNT")}
            style={{
              width: 34,
              height: 34,
              borderRadius: "50%",
              border: "none",
              background: "#282c3f",
              color: "#fff",
              fontWeight: 700,
              fontSize: 13
            }}
          >
            {(user.fullName[0] ?? "U").toUpperCase()}
          </button>
        </div>

        {screen === "HOME" && (
          <div style={{ marginTop: 14, display: "flex", gap: 8, alignItems: "center" }}>
            <div
              style={{
                flex: 1,
                height: 46,
                borderRadius: 12,
                background: dlsTheme.colors.bgSecondary,
                display: "flex",
                alignItems: "center",
                padding: "0 14px",
                gap: 8
              }}
            >
              <span style={{ color: dlsTheme.colors.textMed, fontSize: 14 }}>🔍</span>
              <input
                value={query}
                onChange={(e) => setQuery(e.target.value)}
                placeholder="Search for 'Biryani' or 'DBC'"
                style={{
                  flex: 1,
                  border: "none",
                  background: "transparent",
                  outline: "none",
                  fontSize: 14,
                  fontWeight: 500
                }}
              />
            </div>
            <button
              onClick={() => setVegOnly((v) => !v)}
              style={{
                height: 46,
                padding: "0 12px",
                borderRadius: 12,
                border: `1.5px solid ${vegOnly ? dlsTheme.colors.veg : dlsTheme.colors.borderSecondary}`,
                background: vegOnly ? "#eefaf3" : "#fff",
                color: vegOnly ? dlsTheme.colors.veg : dlsTheme.colors.textMed,
                fontWeight: 800,
                fontSize: 11,
                letterSpacing: 0.4
              }}
            >
              PURE VEG
            </button>
          </div>
        )}
      </header>

      {toast && (
        <div
          style={{
            position: "fixed",
            top: 14,
            left: "50%",
            transform: "translateX(-50%)",
            background: "#02060c",
            color: "#fff",
            padding: "8px 16px",
            borderRadius: 999,
            fontSize: 12,
            fontWeight: 700,
            zIndex: 50
          }}
        >
          {toast}
        </div>
      )}

      {/* Main Content */}
      <main
        key={screen}
        className="anim-screen"
        style={{
          flex: 1,
          paddingBottom: 110,
          background:
            screen === "CART" || screen === "TRACK" || screen === "ACCOUNT"
              ? dlsTheme.colors.bgSecondary
              : "#FFFFFF"
        }}
      >
        {screen === "HOME" && (
          <div style={{ padding: "4px 16px 16px" }}>
            {compatibleStores.length > 0 && (
              <div
                style={{
                  background: "linear-gradient(135deg, #fff4ee 0%, #ffe6d8 100%)",
                  border: `1px solid ${dlsTheme.colors.primary}`,
                  borderRadius: 16,
                  padding: 14,
                  marginBottom: 18
                }}
              >
                <div style={{ display: "flex", justifyContent: "space-between", alignItems: "center" }}>
                  <span style={{ fontSize: 11, fontWeight: 800, color: dlsTheme.colors.primary, letterSpacing: 0.6 }}>
                    ⚡ INSTANT CART · PAIR WITH NEARBY STORE
                  </span>
                  <span style={{ fontSize: 11, fontWeight: 700, color: dlsTheme.colors.textMed }}>1 delivery</span>
                </div>
                {compatibleStores.map((s) => (
                  <div
                    key={s.id}
                    onClick={() => openRestaurant(s.id)}
                    style={{
                      background: "#fff",
                      borderRadius: 12,
                      padding: "10px 12px",
                      marginTop: 10,
                      display: "flex",
                      justifyContent: "space-between",
                      alignItems: "center",
                      cursor: "pointer",
                      boxShadow: "0 2px 8px rgba(2,6,12,0.06)"
                    }}
                  >
                    <div>
                      <div style={{ fontWeight: 800, fontSize: 14 }}>{s.name}</div>
                      <div style={{ fontSize: 12, color: dlsTheme.colors.primary, fontWeight: 600 }}>
                        {s.compatibilityBadge} · {s.slaString}
                      </div>
                    </div>
                    <span
                      style={{
                        background: dlsTheme.colors.primary,
                        color: "#fff",
                        padding: "6px 12px",
                        borderRadius: 8,
                        fontSize: 12,
                        fontWeight: 800
                      }}
                    >
                      + Add
                    </span>
                  </div>
                ))}
              </div>
            )}

            <div style={{ fontSize: 15, fontWeight: 800, marginBottom: 12 }}>What's on your mind?</div>
            <div style={{ display: "flex", gap: 16, marginBottom: 22, overflowX: "auto" }}>
              {CATEGORIES.map((c) => (
                <div
                  key={c.label}
                  onClick={() => {
                    if (c.label === "Pure Veg") setVegOnly(true);
                    else {
                      setVegOnly(false);
                      setQuery(c.query);
                    }
                  }}
                  style={{ display: "flex", flexDirection: "column", alignItems: "center", cursor: "pointer", minWidth: 68 }}
                >
                  <div
                    style={{
                      width: 64,
                      height: 64,
                      borderRadius: "50%",
                      background: dlsTheme.colors.bgSecondary,
                      display: "flex",
                      alignItems: "center",
                      justifyContent: "center",
                      fontSize: 28
                    }}
                  >
                    {c.emoji}
                  </div>
                  <span style={{ fontSize: 12, fontWeight: 600, marginTop: 6, color: dlsTheme.colors.textHigh }}>
                    {c.label}
                  </span>
                </div>
              ))}
            </div>

            <div style={{ fontSize: 17, fontWeight: 800, marginBottom: 14 }}>Restaurants to explore</div>

            {restaurants.map((r) => {
              const vis = STORE_VISUALS[r.id] ?? {
                gradient: "linear-gradient(135deg, #282c3f 0%, #4a506b 100%)",
                emoji: "🍽️",
                tag: "POPULAR"
              };
              return (
                <div
                  key={r.id}
                  className="card-press"
                  onClick={() => openRestaurant(r.id)}
                  style={{ display: "flex", gap: 14, marginBottom: 20, cursor: "pointer", alignItems: "center" }}
                >
                  <div
                    style={{
                      width: 128,
                      height: 148,
                      borderRadius: 16,
                      background: vis.gradient,
                      position: "relative",
                      flexShrink: 0,
                      display: "flex",
                      alignItems: "center",
                      justifyContent: "center",
                      fontSize: 48,
                      boxShadow: "0 6px 16px rgba(0,0,0,0.12)",
                      overflow: "hidden"
                    }}
                  >
                    <span>{vis.emoji}</span>
                    {r.offerBadgeText && (
                      <div
                        style={{
                          position: "absolute",
                          bottom: 0,
                          left: 0,
                          right: 0,
                          padding: "18px 8px 8px",
                          background: "linear-gradient(to top, rgba(2,6,12,0.88), transparent)",
                          color: "#fff",
                          fontWeight: 800,
                          fontSize: 13,
                          lineHeight: 1.15
                        }}
                      >
                        {r.offerBadgeText}
                      </div>
                    )}
                  </div>

                  <div style={{ flex: 1 }}>
                    <div style={{ fontSize: 11, fontWeight: 800, color: dlsTheme.colors.textMed, letterSpacing: 0.4 }}>
                      {vis.tag}
                    </div>
                    <div style={{ fontSize: 17, fontWeight: 800, marginTop: 2, color: dlsTheme.colors.textHighest }}>
                      {r.name}
                    </div>
                    <div style={{ display: "flex", alignItems: "center", gap: 5, marginTop: 4, fontSize: 13, fontWeight: 700 }}>
                      <span
                        style={{
                          width: 18,
                          height: 18,
                          borderRadius: "50%",
                          background: dlsTheme.colors.positive,
                          color: "#fff",
                          display: "inline-flex",
                          alignItems: "center",
                          justifyContent: "center",
                          fontSize: 10
                        }}
                      >
                        ★
                      </span>
                      <span>
                        {r.avgRating} ({r.totalRatingsString}) • {r.slaString}
                      </span>
                    </div>
                    <div style={{ fontSize: 13, color: dlsTheme.colors.textMed, marginTop: 4 }}>
                      {r.cuisines.join(", ")}
                    </div>
                    <div style={{ fontSize: 13, color: dlsTheme.colors.textMed, marginTop: 2 }}>
                      {r.area} • {r.distanceKm} km
                    </div>
                  </div>
                </div>
              );
            })}
          </div>
        )}

        {screen === "MENU" && selectedMenu && (
          <div>
            <div style={{ padding: "12px 16px", background: dlsTheme.colors.bgSecondary }}>
              <button
                onClick={() => setScreen("HOME")}
                style={{ border: "none", background: "none", padding: 0, fontWeight: 700, fontSize: 13, color: dlsTheme.colors.textHigh }}
              >
                ← Back
              </button>
              <div
                style={{
                  background: "#fff",
                  borderRadius: 20,
                  padding: 16,
                  marginTop: 10,
                  boxShadow: "0 4px 16px rgba(2,6,12,0.06)"
                }}
              >
                <div style={{ fontSize: 20, fontWeight: 800 }}>{selectedMenu.restaurant.name}</div>
                <div style={{ fontSize: 13, fontWeight: 700, marginTop: 6 }}>
                  <span style={{ color: dlsTheme.colors.positive }}>★ {selectedMenu.restaurant.avgRating}</span>{" "}
                  ({selectedMenu.restaurant.totalRatingsString}) • {selectedMenu.restaurant.costForTwoMessage}
                </div>
                <div style={{ fontSize: 13, color: dlsTheme.colors.textMed, marginTop: 4 }}>
                  {selectedMenu.restaurant.cuisines.join(", ")} · {selectedMenu.restaurant.slaString}
                </div>
              </div>
            </div>

            <div style={{ padding: 16 }}>
              {selectedMenu.categories.map((cat) => (
                <div key={cat.categoryName} style={{ marginBottom: 22 }}>
                  <div style={{ fontSize: 17, fontWeight: 800, marginBottom: 14 }}>
                    {cat.categoryName} ({cat.items.length})
                  </div>
                  {cat.items.map((item) => {
                    const qty = getItemQty(item.id);
                    return (
                      <div
                        key={item.id}
                        style={{
                          display: "flex",
                          justifyContent: "space-between",
                          gap: 14,
                          paddingBottom: 18,
                          marginBottom: 18,
                          borderBottom: `1px solid ${dlsTheme.colors.borderTertiary}`
                        }}
                      >
                        <div style={{ flex: 1 }}>
                          <div style={{ display: "flex", alignItems: "center", gap: 6 }}>
                            <DietaryIcon tag={item.dietaryTag} />
                            {item.isBestseller && (
                              <span style={{ fontSize: 11, fontWeight: 800, color: dlsTheme.colors.primary }}>
                                ★ Bestseller
                              </span>
                            )}
                          </div>
                          <div style={{ fontSize: 16, fontWeight: 700, marginTop: 4 }}>{item.name}</div>
                          <div style={{ fontSize: 15, fontWeight: 700, marginTop: 2 }}>
                            ₹{(item.basePriceMinor / 100).toFixed(0)}
                          </div>
                          {item.rating && (
                            <div style={{ fontSize: 12, fontWeight: 700, color: dlsTheme.colors.positive, marginTop: 4 }}>
                              ★ {item.rating} <span style={{ color: dlsTheme.colors.textMed }}>({item.ratingCount})</span>
                            </div>
                          )}
                          <div style={{ fontSize: 13, color: dlsTheme.colors.textMed, marginTop: 6, lineHeight: 1.35 }}>
                            {item.description}
                          </div>
                        </div>

                        <div style={{ display: "flex", flexDirection: "column", alignItems: "center", justifyContent: "center" }}>
                          <div
                            style={{
                              width: 112,
                              height: 96,
                              borderRadius: 14,
                              background: dlsTheme.colors.bgSecondary,
                              display: "flex",
                              alignItems: "center",
                              justifyContent: "center",
                              fontSize: 38
                            }}
                          >
                            {item.dietaryTag === "VEG" ? "🥗" : "🍗"}
                          </div>
                          <button
                            onClick={() => handleAddClick(item)}
                            style={{
                              marginTop: -18,
                              width: 92,
                              height: 36,
                              borderRadius: 10,
                              border: `1px solid ${dlsTheme.colors.borderSecondary}`,
                              background: "#fff",
                              color: dlsTheme.colors.positive,
                              fontWeight: 800,
                              fontSize: 14,
                              boxShadow: "0 3px 10px rgba(2,6,12,0.12)"
                            }}
                          >
                            {qty > 0 ? `ADDED (${qty})` : "ADD"}
                          </button>
                          {(item.variants.length > 0 || item.addonGroups.length > 0) && (
                            <span style={{ fontSize: 10, color: dlsTheme.colors.textLow, marginTop: 4 }}>
                              Customisable
                            </span>
                          )}
                        </div>
                      </div>
                    );
                  })}
                </div>
              ))}
            </div>
          </div>
        )}

        {screen === "CART" && (
          <div style={{ padding: 16 }}>
            <button
              onClick={() => setScreen("HOME")}
              style={{ border: "none", background: "none", padding: 0, fontWeight: 700, fontSize: 13, color: dlsTheme.colors.primary, marginBottom: 12 }}
            >
              ← Add more items
            </button>

            {!cart || cart.merchantGroups.length === 0 ? (
              <div style={{ background: "#fff", borderRadius: 16, padding: 32, textAlign: "center" }}>
                <div style={{ fontSize: 36 }}>🛒</div>
                <div style={{ fontWeight: 800, fontSize: 16, marginTop: 8 }}>Your cart is empty</div>
                <div style={{ fontSize: 13, color: dlsTheme.colors.textMed, marginTop: 4 }}>
                  Add items from a restaurant to start an order or pair with Instant Cart.
                </div>
              </div>
            ) : (
              <>
                {cart.merchantGroups.map((g, idx) => (
                  <div key={g.merchantId} style={{ background: "#fff", borderRadius: 16, padding: 14, marginBottom: 12 }}>
                    <div style={{ display: "flex", justifyContent: "space-between", alignItems: "center", marginBottom: 8 }}>
                      <span style={{ fontWeight: 800, fontSize: 15 }}>{g.merchantName}</span>
                      {isMulti && (
                        <span style={{ fontSize: 11, fontWeight: 800, color: dlsTheme.colors.primary }}>
                          STOP {idx + 1}
                        </span>
                      )}
                    </div>
                    {g.items.map((item) => (
                      <div key={item.id} style={{ display: "flex", justifyContent: "space-between", padding: "6px 0", fontSize: 14 }}>
                        <span>{item.name} × {item.quantity}</span>
                        <span style={{ fontWeight: 700 }}>₹{((item.unitPriceMinor * item.quantity) / 100).toFixed(2)}</span>
                      </div>
                    ))}
                  </div>
                ))}

                {compatibleStores.length > 0 && !isMulti && (
                  <div style={{ background: dlsTheme.colors.primarySub, borderRadius: 16, padding: 12, marginBottom: 12 }}>
                    <div style={{ fontSize: 12, fontWeight: 800, color: dlsTheme.colors.primary }}>
                      ⚡ PAIR WITH NEARBY STORE (INSTANT CART)
                    </div>
                    {compatibleStores.map((s) => (
                      <div
                        key={s.id}
                        onClick={() => openRestaurant(s.id)}
                        style={{ display: "flex", justifyContent: "space-between", alignItems: "center", marginTop: 8, cursor: "pointer" }}
                      >
                        <span style={{ fontWeight: 700, fontSize: 13 }}>{s.name} ({s.compatibilityBadge})</span>
                        <span style={{ fontWeight: 800, color: dlsTheme.colors.primary, fontSize: 13 }}>+ Add</span>
                      </div>
                    ))}
                  </div>
                )}

                {isMulti && (
                  <div style={{ background: "#fff", borderRadius: 16, padding: 14, marginBottom: 12 }}>
                    <div style={{ fontWeight: 700, fontSize: 13 }}>If one store is unavailable:</div>
                    <button
                      onClick={toggleFallback}
                      style={{
                        marginTop: 8,
                        width: "100%",
                        textAlign: "left",
                        padding: "8px 10px",
                        borderRadius: 10,
                        border: `1px solid ${dlsTheme.colors.primary}`,
                        background: dlsTheme.colors.primarySub,
                        color: dlsTheme.colors.primary,
                        fontWeight: 700,
                        fontSize: 12
                      }}
                    >
                      {cart.fallbackPreference === "PROCEED_WITH_REMAINING"
                        ? "✓ Proceed with remaining store & refund unavailable"
                        : "✓ Cancel entire order & refund"}
                    </button>
                  </div>
                )}

                <div style={{ background: "#fff", borderRadius: 16, padding: 14, marginBottom: 12, display: "flex", gap: 8 }}>
                  <input
                    value={couponInput}
                    onChange={(e) => setCouponInput(e.target.value)}
                    placeholder="Enter coupon (WELCOME50)"
                    style={{ flex: 1, padding: "8px 12px", borderRadius: 10, border: `1px solid ${dlsTheme.colors.borderSecondary}` }}
                  />
                  <button
                    onClick={() => applyCoupon()}
                    style={{
                      background: dlsTheme.colors.primary,
                      color: "#fff",
                      border: "none",
                      borderRadius: 10,
                      padding: "0 16px",
                      fontWeight: 800
                    }}
                  >
                    APPLY
                  </button>
                </div>

                <div style={{ background: "#fff", borderRadius: 16, padding: 14, marginBottom: 12 }}>
                  <div style={{ fontWeight: 800, fontSize: 14, marginBottom: 8 }}>Bill Details</div>
                  {cart.renderingDetails.map((line) => (
                    <div
                      key={line.key}
                      style={{
                        display: "flex",
                        justifyContent: "space-between",
                        padding: line.key === "grand_total" ? "10px 0 2px" : "4px 0",
                        marginTop: line.key === "grand_total" ? 6 : 0,
                        borderTop: line.key === "grand_total" ? `1px dashed ${dlsTheme.colors.borderSecondary}` : "none",
                        fontSize: line.key === "grand_total" ? 15 : 13
                      }}
                    >
                      <span style={{ color: line.key === "grand_total" ? "#02060c" : dlsTheme.colors.textMed, fontWeight: line.key === "grand_total" ? 800 : 500 }}>
                        {line.displayText}
                      </span>
                      <span style={{ color: line.isNegative ? dlsTheme.colors.positive : "#02060c", fontWeight: 700 }}>
                        {line.formattedValue}
                      </span>
                    </div>
                  ))}
                </div>

                <div style={{ background: "#fff", borderRadius: 16, padding: 14, marginBottom: 14 }}>
                  <div style={{ fontWeight: 700, fontSize: 13, marginBottom: 8 }}>
                    Pay Using {isMulti ? "· COD disabled on Instant Cart" : ""}
                  </div>
                  <div style={{ display: "flex", gap: 8 }}>
                    {(["UPI", "CARD", "WALLET", "COD"] as const).map((m) => {
                      const disabled = isMulti && m === "COD";
                      return (
                        <button
                          key={m}
                          disabled={disabled}
                          onClick={() => setPaymentMethod(m)}
                          style={{
                            flex: 1,
                            padding: "9px 0",
                            borderRadius: 10,
                            border: `1.5px solid ${paymentMethod === m ? dlsTheme.colors.primary : dlsTheme.colors.borderSecondary}`,
                            background: paymentMethod === m ? dlsTheme.colors.primarySub : "#fff",
                            opacity: disabled ? 0.35 : 1,
                            fontWeight: 800,
                            fontSize: 12
                          }}
                        >
                          {m}
                        </button>
                      );
                    })}
                  </div>
                </div>

                <button
                  onClick={placeOrder}
                  style={{
                    width: "100%",
                    padding: 15,
                    borderRadius: 14,
                    border: "none",
                    background: dlsTheme.colors.positive,
                    color: "#fff",
                    fontWeight: 800,
                    fontSize: 15
                  }}
                >
                  Proceed to Pay · ₹{(cart.grandTotalMinor / 100).toFixed(2)}
                </button>
              </>
            )}
          </div>
        )}

        {screen === "TRACK" && (
          <div style={{ padding: 16 }}>
            {!activeOrder ? (
              <div style={{ background: "#fff", borderRadius: 16, padding: 32, textAlign: "center" }}>
                No active order yet.
              </div>
            ) : (
              <div style={{ background: "#fff", borderRadius: 18, padding: 16 }}>
                <div style={{ display: "flex", alignItems: "center", gap: 8 }}>
                  <span
                    className="anim-pulse-dot"
                    style={{ width: 8, height: 8, borderRadius: "50%", background: dlsTheme.colors.primary, display: "inline-block" }}
                  />
                  <span style={{ fontSize: 12, fontWeight: 800, color: dlsTheme.colors.primary }}>LIVE ORDER TRACKING</span>
                </div>
                <div style={{ fontSize: 20, fontWeight: 800, marginTop: 4 }}>{activeOrder.status}</div>
                <div style={{ fontSize: 13, color: dlsTheme.colors.textMed, marginBottom: 14 }}>
                  Order #{activeOrder.id.slice(0, 8)} · ₹{(activeOrder.totalAmountMinor / 100).toFixed(2)}
                </div>

                {/* Free OpenStreetMap + OSRM Live Route Map */}
                <LiveTrackingMap
                  orderStatus={activeOrder.status}
                  stops={[
                    ...activeOrder.merchantOrders.map((mo) => {
                      const isCornerHouse = mo.merchantName.toLowerCase().includes("corner house");
                      return {
                        label: mo.merchantName,
                        stopType: "PICKUP" as const,
                        lat: isCornerHouse ? 12.9365 : 12.9352,
                        lng: isCornerHouse ? 77.619 : 77.6245,
                        status: mo.status
                      };
                    }),
                    {
                      label: selectedAddress.formattedAddress,
                      stopType: "DROP" as const,
                      lat: selectedAddress.lat,
                      lng: selectedAddress.lng
                    }
                  ]}
                />

                {/* 4-Stage Swiggy Order Stepper */}
                {(() => {
                  const stages = ["CONFIRMED", "IN_FULFILLMENT", "OUT_FOR_DELIVERY", "DELIVERED"];
                  const labels = ["Confirmed", "Preparing", "On the way", "Delivered"];
                  const currentIdx = stages.indexOf(activeOrder.status);
                  return (
                    <div style={{ display: "flex", justifyContent: "space-between", marginBottom: 16, gap: 4 }}>
                      {labels.map((lbl, idx) => {
                        const done = currentIdx >= idx;
                        return (
                          <div key={lbl} style={{ flex: 1, textAlign: "center" }}>
                            <div
                              style={{
                                height: 4,
                                borderRadius: 2,
                                background: done ? dlsTheme.colors.positive : dlsTheme.colors.bgSecondary,
                                marginBottom: 6
                              }}
                            />
                            <span
                              style={{
                                fontSize: 11,
                                fontWeight: done ? 800 : 500,
                                color: done ? dlsTheme.colors.positive : dlsTheme.colors.textMed
                              }}
                            >
                              {lbl}
                            </span>
                          </div>
                        );
                      })}
                    </div>
                  );
                })()}

                {activeOrder.merchantOrders.map((mo, i) => (
                  <div
                    key={mo.id}
                    style={{
                      display: "flex",
                      justifyContent: "space-between",
                      alignItems: "center",
                      padding: "10px 0",
                      borderTop: `1px solid ${dlsTheme.colors.borderTertiary}`
                    }}
                  >
                    <div>
                      <div style={{ fontSize: 11, fontWeight: 700, color: dlsTheme.colors.textMed }}>STOP {i + 1}</div>
                      <div style={{ fontWeight: 700, fontSize: 14 }}>{mo.merchantName}</div>
                    </div>
                    <span
                      style={{
                        background: dlsTheme.colors.primarySub,
                        color: dlsTheme.colors.primary,
                        padding: "4px 10px",
                        borderRadius: 999,
                        fontSize: 11,
                        fontWeight: 800
                      }}
                    >
                      {mo.status}
                    </span>
                  </div>
                ))}

                {activeOrder.status === "PAYMENT_PENDING" ? (
                  <button
                    onClick={() => completePendingPayment(activeOrder.id)}
                    style={{
                      marginTop: 14,
                      width: "100%",
                      padding: 12,
                      borderRadius: 10,
                      border: "none",
                      background: dlsTheme.colors.positive,
                      color: "#fff",
                      fontWeight: 800
                    }}
                  >
                    Complete Payment Now
                  </button>
                ) : (
                  <>
                    {activeOrder.status !== "DELIVERED" && (
                      <button
                        onClick={simulateNextStep}
                        style={{
                          marginTop: 14,
                          width: "100%",
                          padding: 12,
                          borderRadius: 10,
                          border: "none",
                          background: dlsTheme.colors.primary,
                          color: "#fff",
                          fontWeight: 800
                        }}
                      >
                        Demo: Advance Kitchen / Rider Step →
                      </button>
                    )}
                    <button
                      onClick={handleMaskedCall}
                      style={{
                        marginTop: 10,
                        width: "100%",
                        padding: 12,
                        borderRadius: 10,
                        border: `1px solid ${dlsTheme.colors.primary}`,
                        background: dlsTheme.colors.primarySub,
                        color: dlsTheme.colors.primary,
                        fontWeight: 800
                      }}
                    >
                      Call Delivery Partner (Masked)
                    </button>
                  </>
                )}
              </div>
            )}
          </div>
        )}

        {screen === "ACCOUNT" && (
          <AccountOrdersPage
            user={user}
            orders={orderHistory}
            onReorder={handleReorder}
            onTrack={(o) => {
              setActiveOrder(o);
              setScreen("TRACK");
            }}
            onPayNow={completePendingPayment}
            onReportIssue={handleReportIssue}
            onLogout={handleLogout}
          />
        )}
      </main>

      {showAddressModal && (
        <AddressModal
          addresses={addresses}
          selectedAddress={selectedAddress}
          onSelect={setSelectedAddress}
          onAddAddress={addAddress}
          onClose={() => setShowAddressModal(false)}
        />
      )}

      {/* Variant & Add-on Customization Bottom Sheet */}
      {customizingItem && (
        <div
          style={{
            position: "fixed",
            inset: 0,
            background: "rgba(2,6,12,0.55)",
            display: "flex",
            justifyContent: "center",
            alignItems: "flex-end",
            zIndex: 40
          }}
          onClick={() => setCustomizingItem(null)}
        >
          <div
            className="anim-sheet"
            onClick={(e) => e.stopPropagation()}
            style={{
              width: 412,
              background: "#fff",
              borderTopLeftRadius: 24,
              borderTopRightRadius: 24,
              padding: 20
            }}
          >
            <div style={{ fontWeight: 800, fontSize: 17 }}>{customizingItem.name}</div>
            {customizingItem.variants.length > 0 && (
              <div style={{ marginTop: 14 }}>
                <div style={{ fontWeight: 700, fontSize: 13, marginBottom: 8 }}>
                  {customizingItem.variants[0]!.groupName}
                </div>
                {customizingItem.variants.map((v) => (
                  <label
                    key={v.id}
                    style={{ display: "flex", justifyContent: "space-between", padding: "6px 0", cursor: "pointer" }}
                  >
                    <span>
                      <input
                        type="radio"
                        name="variant"
                        checked={selectedVariantId === v.id}
                        onChange={() => setSelectedVariantId(v.id)}
                      />{" "}
                      {v.name}
                    </span>
                    <span style={{ fontWeight: 700 }}>
                      +₹{(v.priceDeltaMinor / 100).toFixed(0)}
                    </span>
                  </label>
                ))}
              </div>
            )}

            {customizingItem.addonGroups.map((grp) => (
              <div key={grp.id} style={{ marginTop: 14 }}>
                <div style={{ fontWeight: 700, fontSize: 13, marginBottom: 8 }}>{grp.name}</div>
                {grp.options.map((opt) => (
                  <label
                    key={opt.id}
                    style={{ display: "flex", justifyContent: "space-between", padding: "6px 0", cursor: "pointer" }}
                  >
                    <span>
                      <input
                        type="checkbox"
                        checked={selectedAddonIds.includes(opt.id)}
                        onChange={(e) =>
                          setSelectedAddonIds((prev) =>
                            e.target.checked ? [...prev, opt.id] : prev.filter((id) => id !== opt.id)
                          )
                        }
                      />{" "}
                      {opt.name}
                    </span>
                    <span style={{ fontWeight: 700 }}>+₹{(opt.priceMinor / 100).toFixed(0)}</span>
                  </label>
                ))}
              </div>
            ))}

            <button
              onClick={() => commitAddItem(customizingItem.id, selectedVariantId, selectedAddonIds)}
              style={{
                marginTop: 18,
                width: "100%",
                padding: 14,
                borderRadius: 12,
                border: "none",
                background: dlsTheme.colors.positive,
                color: "#fff",
                fontWeight: 800,
                fontSize: 15
              }}
            >
              Add Item to Cart
            </button>
          </div>
        </div>
      )}

      {/* Floating Cart Bar */}
      {totalItems > 0 && screen !== "CART" && (
        <div
          className="anim-cart-bar"
          onClick={() => setScreen("CART")}
          style={{
            position: "fixed",
            bottom: 58,
            width: 384,
            marginLeft: 14,
            background: dlsTheme.colors.positive,
            color: "#fff",
            padding: "12px 16px",
            borderRadius: 14,
            display: "flex",
            justifyContent: "space-between",
            alignItems: "center",
            fontWeight: 800,
            fontSize: 14,
            cursor: "pointer",
            boxShadow: "0 6px 20px rgba(27,166,114,0.35)"
          }}
        >
          <span>
            {totalItems} Item{totalItems > 1 ? "s" : ""}{" "}
            {isMulti ? `· ${cart!.merchantGroups.length} Stores (Instant Cart)` : `· ₹${((cart?.grandTotalMinor ?? 0) / 100).toFixed(0)}`}
          </span>
          <span>View Cart →</span>
        </div>
      )}

      {/* Swiggy Bottom Nav */}
      <nav
        style={{
          position: "sticky",
          bottom: 0,
          background: "#fff",
          borderTop: `1px solid ${dlsTheme.colors.borderTertiary}`,
          display: "flex",
          justifyContent: "space-around",
          padding: "10px 0",
          zIndex: 20
        }}
      >
        {(
          [
            { id: "HOME", label: "Food" },
            { id: "CART", label: isMulti ? "Instant Cart" : "Cart" },
            { id: "TRACK", label: "Track" },
            { id: "ACCOUNT", label: "Orders" }
          ] as const
        ).map((tab) => (
          <button
            key={tab.id}
            onClick={() => setScreen(tab.id)}
            style={{
              border: "none",
              background: "none",
              fontSize: 12,
              fontWeight: screen === tab.id ? 800 : 600,
              color: screen === tab.id ? dlsTheme.colors.primary : dlsTheme.colors.textMed
            }}
          >
            {tab.label}
          </button>
        ))}
      </nav>
    </div>
  );
}
