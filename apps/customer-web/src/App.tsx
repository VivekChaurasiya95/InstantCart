import React, { useEffect, useState } from "react";
import {
  AlertTriangle,
  ChevronDown,
  ChevronLeft,
  Flame,
  Home,
  IceCreamBowl,
  Layers,
  Leaf,
  Navigation,
  Phone,
  Receipt,
  Search,
  ShoppingBag,
  Sparkles,
  Star,
  Tag,
  UtensilsCrossed,
  Zap
} from "lucide-react";
import { dlsTheme } from "@instantcart/dls-tokens";
import { LoginPage, AuthUser } from "./pages/LoginPage";
import { AddressModal, SavedAddress } from "./pages/AddressModal";
import { AccountOrdersPage, OrderHistoryItem } from "./pages/AccountOrdersPage";
import { LiveTrackingMap, MapStopPoint } from "./components/LiveTrackingMap";
import { PaymentModal } from "./components/PaymentModal";

interface RestaurantCard {
  id: string;
  name: string;
  area: string;
  lat?: number;
  lng?: number;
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
  imageUrl?: string;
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
  formattedAddress: "Set your Home address",
  lat: 12.933,
  lng: 77.625
};

const STORE_VISUALS: Record<string, { photoUrl: string; gradient: string; tag: string; lat: number; lng: number }> = {
  "11111111-1111-1111-1111-111111111111": {
    photoUrl: "https://images.unsplash.com/photo-1563379091339-03b21ab4a4f8?auto=format&fit=crop&w=420&q=80",
    gradient: "linear-gradient(135deg, #b93c14 0%, #f57c20 100%)",
    tag: "BEST IN BIRYANI",
    lat: 12.9352,
    lng: 77.6245
  },
  "22222222-2222-2222-2222-222222222222": {
    photoUrl: "https://images.unsplash.com/photo-1563805042-7684c019e1cb?auto=format&fit=crop&w=420&q=80",
    gradient: "linear-gradient(135deg, #4b2354 0%, #b84a62 100%)",
    tag: "ICONIC DESSERTS",
    lat: 12.9365,
    lng: 77.619
  },
  "33333333-3333-3333-3333-333333333333": {
    photoUrl: "https://images.unsplash.com/photo-1568901346375-23c9450c58cd?auto=format&fit=crop&w=420&q=80",
    gradient: "linear-gradient(135deg, #2b2d42 0%, #8d99ae 100%)",
    tag: "BURGERS & CAFE",
    lat: 12.9345,
    lng: 77.6265
  },
  "44444444-4444-4444-4444-444444444444": {
    photoUrl: "https://images.unsplash.com/photo-1509042239860-f550ce710b93?auto=format&fit=crop&w=420&q=80",
    gradient: "linear-gradient(135deg, #3c2a21 0%, #85586f 100%)",
    tag: "SPECIALTY COFFEE",
    lat: 12.9382,
    lng: 77.6218
  },
  "55555555-5555-5555-5555-555555555555": {
    photoUrl: "https://images.unsplash.com/photo-1630383249896-424e482df921?auto=format&fit=crop&w=420&q=80",
    gradient: "linear-gradient(135deg, #1b4332 0%, #40916c 100%)",
    tag: "PURE VEG TIFFIN",
    lat: 12.9142,
    lng: 77.6387
  },
  "66666666-6666-6666-6666-666666666666": {
    photoUrl: "https://images.unsplash.com/photo-1527477396000-e27163b481c2?auto=format&fit=crop&w=420&q=80",
    gradient: "linear-gradient(135deg, #7f1d1d 0%, #ef4444 100%)",
    tag: "WINGS & GRILL",
    lat: 12.9784,
    lng: 77.6408
  }
};

const DISH_PHOTOS: Record<string, string> = {
  "item-biryani-1": "https://images.unsplash.com/photo-1563379091339-03b21ab4a4f8?auto=format&fit=crop&w=320&q=80",
  "item-paneer-1": "https://images.unsplash.com/photo-1589302168068-964664d93dc0?auto=format&fit=crop&w=320&q=80",
  "item-dbc-1": "https://images.unsplash.com/photo-1563805042-7684c019e1cb?auto=format&fit=crop&w=320&q=80",
  "item-brownie-1": "https://images.unsplash.com/photo-1551024601-bec78aea704b?auto=format&fit=crop&w=320&q=80",
  "item-truffles-1": "https://images.unsplash.com/photo-1568901346375-23c9450c58cd?auto=format&fit=crop&w=320&q=80",
  "item-truffles-2": "https://images.unsplash.com/photo-1572490122747-3968b75cc699?auto=format&fit=crop&w=320&q=80",
  "item-twc-1": "https://images.unsplash.com/photo-1461023058943-07fcbe16d735?auto=format&fit=crop&w=320&q=80",
  "item-twc-2": "https://images.unsplash.com/photo-1555507036-ab1f4038808a?auto=format&fit=crop&w=320&q=80",
  "item-a2b-1": "https://images.unsplash.com/photo-1630383249896-424e482df921?auto=format&fit=crop&w=320&q=80",
  "item-leons-1": "https://images.unsplash.com/photo-1527477396000-e27163b481c2?auto=format&fit=crop&w=320&q=80"
};

const FOOD_IMAGE_BUFFER: ReadonlyArray<{ keywords: RegExp; url: string }> = [
  {
    keywords: /biryani|pulao|dum/i,
    url: "https://images.unsplash.com/photo-1563379091339-03b21ab4a4f8?auto=format&fit=crop&w=320&q=80"
  },
  {
    keywords: /paneer|tikka|makhani|kadai|masala|curry|dal|thali|gravy|roti|naan/i,
    url: "https://images.unsplash.com/photo-1589302168068-964664d93dc0?auto=format&fit=crop&w=320&q=80"
  },
  {
    keywords: /burger|patty|whopper/i,
    url: "https://images.unsplash.com/photo-1568901346375-23c9450c58cd?auto=format&fit=crop&w=320&q=80"
  },
  {
    keywords: /pizza|margherita|pepperoni|farmhouse/i,
    url: "https://images.unsplash.com/photo-1565299624946-b28f40a0ae38?auto=format&fit=crop&w=320&q=80"
  },
  {
    keywords: /fries|peri|nugget|wings|chicken|crispy|tandoori|kebab/i,
    url: "https://images.unsplash.com/photo-1527477396000-e27163b481c2?auto=format&fit=crop&w=320&q=80"
  },
  {
    keywords: /coffee|cappuccino|latte|espresso|mocha|americano|chai|tea/i,
    url: "https://images.unsplash.com/photo-1461023058943-07fcbe16d735?auto=format&fit=crop&w=320&q=80"
  },
  {
    keywords: /shake|milkshake|smoothie|cold|mojito|juice|lassi|beverage/i,
    url: "https://images.unsplash.com/photo-1572490122747-3968b75cc699?auto=format&fit=crop&w=320&q=80"
  },
  {
    keywords: /croissant|bakery|bread|bun|puff|muffin|donut/i,
    url: "https://images.unsplash.com/photo-1555507036-ab1f4038808a?auto=format&fit=crop&w=320&q=80"
  },
  {
    keywords: /ice cream|gelato|fudge|sundae|brownie|cake|chocolate|dessert|sweet|gulab|jamun/i,
    url: "https://images.unsplash.com/photo-1563805042-7684c019e1cb?auto=format&fit=crop&w=320&q=80"
  },
  {
    keywords: /dosa|idli|vada|uttapam|sambar/i,
    url: "https://images.unsplash.com/photo-1630383249896-424e482df921?auto=format&fit=crop&w=320&q=80"
  },
  {
    keywords: /noodle|hakka|chowmein|manchurian|momos|fried rice|pasta/i,
    url: "https://images.unsplash.com/photo-1585032226651-759b368d7246?auto=format&fit=crop&w=320&q=80"
  },
  {
    keywords: /sandwich|wrap|roll|shawarma|frankie|sub/i,
    url: "https://images.unsplash.com/photo-1528735602780-2552fd46c7af?auto=format&fit=crop&w=320&q=80"
  }
];

function getFoodImageForDish(item: { id: string; name: string; imageUrl?: string }): string {
  if (item.imageUrl?.trim()) return item.imageUrl;
  if (DISH_PHOTOS[item.id]) return DISH_PHOTOS[item.id]!;
  const matched = FOOD_IMAGE_BUFFER.find((entry) => entry.keywords.test(item.name));
  if (matched) return matched.url;
  let hash = 0;
  for (let i = 0; i < item.name.length; i++) {
    hash = (hash * 31 + item.name.charCodeAt(i)) >>> 0;
  }
  return FOOD_IMAGE_BUFFER[hash % FOOD_IMAGE_BUFFER.length]!.url;
}

const CATEGORIES = [
  { label: "Biryani", Icon: Flame, query: "biryani" },
  { label: "Desserts", Icon: IceCreamBowl, query: "ice cream" },
  { label: "Pure Veg", Icon: Leaf, query: "" },
  { label: "All Food", Icon: UtensilsCrossed, query: "" }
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
    try {
      const raw = localStorage.getItem("ic_user");
      return raw ? (JSON.parse(raw) as AuthUser) : null;
    } catch {
      localStorage.removeItem("ic_user");
      return null;
    }
  });

  const [screen, setScreen] = useState<Screen>("HOME");
  const [query, setQuery] = useState("");
  const [vegOnly, setVegOnly] = useState(false);
  const [restaurants, setRestaurants] = useState<RestaurantCard[]>([]);
  const [compatibleStores, setCompatibleStores] = useState<RestaurantCard[]>([]);
  const [instantTiers, setInstantTiers] = useState<{
    recommendedNearby: RestaurantCard[];
    moderateDistance: RestaurantCard[];
    extendedRange: RestaurantCard[];
  }>({ recommendedNearby: [], moderateDistance: [], extendedRange: [] });
  const [showPaymentModal, setShowPaymentModal] = useState(false);
  const [addresses, setAddresses] = useState<SavedAddress[]>([]);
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
  const [selectedDistanceTier, setSelectedDistanceTier] = useState<"NEARBY" | "MODERATE" | "EXTENDED">("NEARBY");
  const [billExpanded, setBillExpanded] = useState(false);
  const [paymentMethod, setPaymentMethod] = useState<"UPI" | "CARD" | "WALLET" | "COD">("UPI");
  const [activeOrder, setActiveOrder] = useState<OrderState | null>(null);
  const [activeRider, setActiveRider] = useState<{ name: string; lat: number; lng: number } | null>(null);
  const [activeMerchantLocations, setActiveMerchantLocations] = useState<
    Record<string, { lat: number; lng: number; name: string }>
  >({});
  const [orderHistory, setOrderHistory] = useState<OrderHistoryItem[]>([]);
  const [toast, setToast] = useState("");
  const [loadingRestaurants, setLoadingRestaurants] = useState(false);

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
    setActiveRider(null);
    setActiveMerchantLocations({});
    setScreen("HOME");
  }

  useEffect(() => {
    if (!token || screen !== "TRACK" || !activeOrder || activeOrder.status === "DELIVERED") return;
    let cancelled = false;
    const pollOrder = async () => {
      try {
        const res = await api<{
          order: OrderState;
          rider?: { name: string; lat: number; lng: number };
          merchantLocations?: Record<string, { lat: number; lng: number; name: string }>;
        }>(`/v1/orders/${activeOrder.id}`);
        if (cancelled) return;
        setActiveOrder(res.order);
        setActiveRider(res.rider ? { name: res.rider.name, lat: res.rider.lat, lng: res.rider.lng } : null);
        if (res.merchantLocations) {
          setActiveMerchantLocations(res.merchantLocations);
        }
      } catch (err) {
        if (err instanceof Error && /not found/i.test(err.message)) {
          cancelled = true;
          clearInterval(timer);
          setActiveOrder(null);
          setActiveRider(null);
        }
      }
    };
    pollOrder();
    const timer = setInterval(pollOrder, 3000);
    return () => {
      cancelled = true;
      clearInterval(timer);
    };
  }, [token, screen, activeOrder?.id, activeOrder?.status]);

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

  useEffect(() => {
    if (!token) return;
    let watchId: number | null = null;
    let bestAcc = Infinity;
    let cancelled = false;

    const startLiveGpsWatch = () => {
      if (typeof navigator === "undefined" || !navigator.geolocation || watchId !== null) return;
      watchId = navigator.geolocation.watchPosition(
        (pos) => {
          if (cancelled) return;
          const acc = pos.coords.accuracy ?? Infinity;
          if (acc > bestAcc && bestAcc <= 500) return;
          bestAcc = acc;
          const lat = Number(pos.coords.latitude.toFixed(6));
          const lng = Number(pos.coords.longitude.toFixed(6));
          setSelectedAddress((prev) =>
            prev.id !== "default-krm" && prev.id !== "live-gps"
              ? prev
              : {
                  id: "live-gps",
                  label: "Home",
                  formattedAddress: `Current Location (${lat.toFixed(4)}, ${lng.toFixed(4)})`,
                  lat,
                  lng
                }
          );
          fetch(`https://nominatim.openstreetmap.org/reverse?format=json&lat=${lat}&lon=${lng}`)
            .then((r) => r.json())
            .then((geo) => {
              if (cancelled || !geo?.display_name) return;
              const shortAddr = String(geo.display_name).split(",").slice(0, 3).join(", ");
              setSelectedAddress((prev) =>
                prev.id === "live-gps" ? { ...prev, formattedAddress: shortAddr } : prev
              );
            })
            .catch(() => {});
        },
        () => {
          // Wait silently if GPS is currently off; watchPosition / permissions listener will pick it up when turned on
        },
        { enableHighAccuracy: true, timeout: 15000, maximumAge: 0 }
      );
    };

    api<{ addresses: SavedAddress[] }>("/v1/addresses")
      .then((d) => {
        if (cancelled) return;
        if (d.addresses.length > 0) {
          setAddresses(d.addresses);
          setSelectedAddress(d.addresses[0]!);
        } else {
          startLiveGpsWatch();
        }
      })
      .catch(() => {});

    api<{ cart: CartState }>("/v1/cart")
      .then((d) => setCart(d.cart))
      .catch(() => {});

    api<{ orders: OrderHistoryItem[] }>("/v1/orders")
      .then((d) => setOrderHistory(d.orders))
      .catch(() => {});

    return () => {
      cancelled = true;
      if (watchId !== null && typeof navigator !== "undefined" && navigator.geolocation) {
        navigator.geolocation.clearWatch(watchId);
      }
    };
  }, [token]);

  useEffect(() => {
    if (!token) return;
    const controller = new AbortController();
    setLoadingRestaurants(true);
    const params = new URLSearchParams({
      lat: String(selectedAddress.lat),
      lng: String(selectedAddress.lng),
      vegOnly: String(vegOnly)
    });
    if (query.trim()) params.set("q", query.trim());
    fetch(`/v1/discovery/feed?${params.toString()}`, { signal: controller.signal })
      .then((r) => r.json())
      .then((d) => setRestaurants(d.restaurants ?? []))
      .catch((err) => {
        if (err?.name !== "AbortError") setRestaurants([]);
      })
      .finally(() => {
        if (!controller.signal.aborted) setLoadingRestaurants(false);
      });
    return () => controller.abort();
  }, [token, query, vegOnly, selectedAddress]);

  useEffect(() => {
    if (!token) return;
    const primaryId = cart?.merchantGroups[0]?.merchantId;
    const tierParams = new URLSearchParams({
      lat: String(selectedAddress.lat),
      lng: String(selectedAddress.lng)
    });
    if (primaryId) tierParams.set("primaryMerchantId", primaryId);

    fetch(`/v1/discovery/instant-tiers?${tierParams.toString()}`)
      .then((r) => r.json())
      .then((d) =>
        setInstantTiers({
          recommendedNearby: d.recommendedNearby ?? [],
          moderateDistance: d.moderateDistance ?? [],
          extendedRange: d.extendedRange ?? []
        })
      )
      .catch(() => {});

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
  }, [token, cart, selectedAddress]);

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
    try {
      const data = await api<{
        restaurant: RestaurantCard;
        categories: Array<{ categoryName: string; items: CatalogItem[] }>;
      }>(`/v1/merchants/${merchantId}/menu?lat=${selectedAddress.lat}&lng=${selectedAddress.lng}&vegOnly=${vegOnly}`);
      setSelectedMenu(data);
      setScreen("MENU");
    } catch (err) {
      notify(err instanceof Error ? err.message : "Restaurant is currently unavailable");
    }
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
      const count = data.cart.merchantGroups.length;
      notify(
        count > 1
          ? `Added! ${count} restaurants in cart — extra stop charges (+₹15/stop) & longer delivery time apply.`
          : "Added to cart"
      );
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
      const paid = await api<{ order: OrderState }>(`/v1/orders/${finalOrder.id}/pay-demo`, {
        method: "POST"
      });
      finalOrder = paid.order;
    }
    setActiveOrder(finalOrder);
    setCart(null);
    const hist = await api<{ orders: OrderHistoryItem[] }>("/v1/orders");
    setOrderHistory(hist.orders);
    setTimeout(() => {
      setShowPaymentModal(false);
      setScreen("TRACK");
      notify("Order confirmed!");
    }, 650);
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
        width: "100%",
        maxWidth: 430,
        minHeight: "100vh",
        background: "#FFFFFF",
        display: "flex",
        flexDirection: "column",
        position: "relative",
        overflowX: "hidden",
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
              <Navigation size={15} color={dlsTheme.colors.primary} fill={dlsTheme.colors.primary} />
              <span>{selectedAddress.label}</span>
              <ChevronDown size={14} color={dlsTheme.colors.textMed} />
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
              <Search size={16} color={dlsTheme.colors.textMed} />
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
                letterSpacing: 0.4,
                display: "inline-flex",
                alignItems: "center",
                gap: 5
              }}
            >
              <Leaf size={13} /> VEG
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
          paddingBottom: "calc(132px + env(safe-area-inset-bottom, 0px))",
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
                  <span style={{ fontSize: 11, fontWeight: 800, color: dlsTheme.colors.primary, letterSpacing: 0.6, display: "inline-flex", alignItems: "center", gap: 5 }}>
                    <Zap size={13} fill={dlsTheme.colors.primary} /> INSTANT CART · PAIR WITH NEARBY STORE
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
            <div style={{ display: "flex", gap: 14, marginBottom: 22, overflowX: "auto" }}>
              {CATEGORIES.map(({ label, Icon, query: catQuery }) => (
                <div
                  key={label}
                  onClick={() => {
                    if (label === "Pure Veg") setVegOnly(true);
                    else {
                      setVegOnly(false);
                      setQuery(catQuery);
                    }
                  }}
                  style={{ display: "flex", flexDirection: "column", alignItems: "center", cursor: "pointer", minWidth: 72 }}
                >
                  <div
                    style={{
                      width: 60,
                      height: 60,
                      borderRadius: "50%",
                      background: dlsTheme.colors.bgSecondary,
                      display: "flex",
                      alignItems: "center",
                      justifyContent: "center"
                    }}
                  >
                    <Icon size={24} color={dlsTheme.colors.primary} />
                  </div>
                  <span style={{ fontSize: 12, fontWeight: 600, marginTop: 6, color: dlsTheme.colors.textHigh }}>
                    {label}
                  </span>
                </div>
              ))}
            </div>

            <div style={{ display: "flex", alignItems: "center", justifyContent: "space-between", marginBottom: 14 }}>
              <div style={{ fontSize: 17, fontWeight: 800 }}>Restaurants to explore</div>
              {loadingRestaurants && (
                <span style={{ fontSize: 11.5, fontWeight: 700, color: dlsTheme.colors.primary }}>
                  Updating for {selectedAddress.label}...
                </span>
              )}
            </div>

            {loadingRestaurants && restaurants.length === 0 && (
              <div style={{ padding: "24px 12px", textAlign: "center", fontSize: 13, color: dlsTheme.colors.textMed }}>
                Finding nearby restaurants &amp; cafes...
              </div>
            )}

            {!loadingRestaurants && restaurants.length === 0 && (
              <div style={{ padding: "24px 12px", textAlign: "center", fontSize: 13, color: dlsTheme.colors.textMed }}>
                No restaurants found for this location or filter.
              </div>
            )}

            {restaurants.map((r) => {
              const vis = STORE_VISUALS[r.id] ?? {
                photoUrl: "",
                gradient: "linear-gradient(135deg, #282c3f 0%, #4a506b 100%)",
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
                      boxShadow: "0 6px 16px rgba(0,0,0,0.12)",
                      overflow: "hidden"
                    }}
                  >
                    {vis.photoUrl && (
                      <img
                        src={vis.photoUrl}
                        alt={r.name}
                        style={{ width: "100%", height: "100%", objectFit: "cover", display: "block" }}
                        onError={(e) => {
                          (e.currentTarget as HTMLImageElement).style.display = "none";
                        }}
                      />
                    )}
                    {r.offerBadgeText && (
                      <div
                        style={{
                          position: "absolute",
                          bottom: 0,
                          left: 0,
                          right: 0,
                          padding: "22px 8px 8px",
                          background: "linear-gradient(to top, rgba(2,6,12,0.9), transparent)",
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
                          justifyContent: "center"
                        }}
                      >
                        <Star size={10} fill="#fff" stroke="#fff" />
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
                style={{ border: "none", background: "none", padding: 0, fontWeight: 700, fontSize: 13, color: dlsTheme.colors.textHigh, display: "inline-flex", alignItems: "center", gap: 4 }}
              >
                <ChevronLeft size={16} /> Back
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
                <div style={{ fontSize: 13, fontWeight: 700, marginTop: 6, display: "flex", alignItems: "center", gap: 5 }}>
                  <Star size={13} color={dlsTheme.colors.positive} fill={dlsTheme.colors.positive} />
                  <span style={{ color: dlsTheme.colors.positive }}>{selectedMenu.restaurant.avgRating}</span>
                  <span>({selectedMenu.restaurant.totalRatingsString}) • {selectedMenu.restaurant.costForTwoMessage}</span>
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
                    const dishPhoto = getFoodImageForDish(item);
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
                              <span style={{ fontSize: 11, fontWeight: 800, color: dlsTheme.colors.primary, display: "inline-flex", alignItems: "center", gap: 3 }}>
                                <Sparkles size={11} /> Bestseller
                              </span>
                            )}
                          </div>
                          <div style={{ fontSize: 16, fontWeight: 700, marginTop: 4 }}>{item.name}</div>
                          <div style={{ fontSize: 15, fontWeight: 700, marginTop: 2 }}>
                            ₹{(item.basePriceMinor / 100).toFixed(0)}
                          </div>
                          {item.rating && (
                            <div style={{ fontSize: 12, fontWeight: 700, color: dlsTheme.colors.positive, marginTop: 4, display: "inline-flex", alignItems: "center", gap: 3 }}>
                              <Star size={11} fill={dlsTheme.colors.positive} /> {item.rating}{" "}
                              <span style={{ color: dlsTheme.colors.textMed }}>({item.ratingCount})</span>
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
                              overflow: "hidden"
                            }}
                          >
                            {dishPhoto ? (
                              <img
                                src={dishPhoto}
                                alt={item.name}
                                style={{ width: "100%", height: "100%", objectFit: "cover" }}
                                onError={(e) => {
                                  (e.currentTarget as HTMLImageElement).style.display = "none";
                                }}
                              />
                            ) : (
                              <UtensilsCrossed size={28} color={dlsTheme.colors.textLow} />
                            )}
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
            <div style={{ display: "flex", justifyContent: "space-between", alignItems: "center", marginBottom: 12 }}>
              <button
                onClick={() => setScreen("HOME")}
                style={{ border: "none", background: "none", padding: 0, fontWeight: 700, fontSize: 13, color: dlsTheme.colors.primary, display: "inline-flex", alignItems: "center", gap: 4 }}
              >
                <ChevronLeft size={16} /> Back to Food
              </button>
              <span style={{ fontSize: 11, fontWeight: 800, color: dlsTheme.colors.primary, background: dlsTheme.colors.primarySub, padding: "4px 10px", borderRadius: 999 }}>
                INSTANT CART PLANNER
              </span>
            </div>

            {(isMulti || (cart && cart.merchantGroups.some((g) => instantTiers.extendedRange.some((e) => e.id === g.merchantId)))) && (
              <div
                style={{
                  background: dlsTheme.colors.highlightSub,
                  border: `1px solid ${dlsTheme.colors.warning}`,
                  borderRadius: 14,
                  padding: 12,
                  marginBottom: 12,
                  display: "flex",
                  gap: 10,
                  alignItems: "flex-start"
                }}
              >
                <AlertTriangle size={18} color={dlsTheme.colors.highlight} style={{ flexShrink: 0, marginTop: 2 }} />
                <div style={{ fontSize: 12, color: dlsTheme.colors.textHighest, lineHeight: 1.4 }}>
                  <strong>Instant Cart Advisory:</strong>{" "}
                  {isMulti
                    ? `Pairing ${cart!.merchantGroups.length} stores adds route stops — delivery charges increase (+₹15/extra stop) and earlier-picked items may cool slightly.`
                    : "Selected store is beyond recommended distance — delivery charges may increase and food may arrive slightly cooler."}
                </div>
              </div>
            )}

            {cart && cart.merchantGroups.length > 0 && (
              <>
                {/* Unified Cart Items + Fallback Card */}
                <div style={{ background: "#fff", borderRadius: 16, padding: "12px 14px", marginBottom: 10 }}>
                  {cart.merchantGroups.map((g, idx) => (
                    <div
                      key={g.merchantId}
                      style={{
                        paddingTop: idx > 0 ? 8 : 0,
                        marginTop: idx > 0 ? 8 : 0,
                        borderTop: idx > 0 ? `1px dashed ${dlsTheme.colors.borderTertiary}` : "none"
                      }}
                    >
                      <div style={{ display: "flex", justifyContent: "space-between", alignItems: "center", marginBottom: 4 }}>
                        <span style={{ fontWeight: 800, fontSize: 14 }}>{g.merchantName}</span>
                        {isMulti && (
                          <span style={{ fontSize: 10.5, fontWeight: 800, color: dlsTheme.colors.primary, background: dlsTheme.colors.primarySub, padding: "2px 7px", borderRadius: 999 }}>
                            STOP {idx + 1}
                          </span>
                        )}
                      </div>
                      {g.items.map((item) => (
                        <div key={item.id} style={{ display: "flex", justifyContent: "space-between", padding: "3px 0", fontSize: 13 }}>
                          <span style={{ color: dlsTheme.colors.textHigh }}>{item.name} × {item.quantity}</span>
                          <span style={{ fontWeight: 700 }}>₹{((item.unitPriceMinor * item.quantity) / 100).toFixed(2)}</span>
                        </div>
                      ))}
                    </div>
                  ))}

                  {isMulti && (
                    <div
                      style={{
                        marginTop: 10,
                        paddingTop: 8,
                        borderTop: `1px solid ${dlsTheme.colors.borderTertiary}`,
                        display: "flex",
                        justifyContent: "space-between",
                        alignItems: "center",
                        gap: 8
                      }}
                    >
                      <span style={{ fontSize: 11.5, fontWeight: 700, color: dlsTheme.colors.textMed }}>If a store is unavailable:</span>
                      <button
                        onClick={toggleFallback}
                        style={{
                          padding: "4px 9px",
                          borderRadius: 8,
                          border: `1px solid ${dlsTheme.colors.primary}`,
                          background: dlsTheme.colors.primarySub,
                          color: dlsTheme.colors.primary,
                          fontWeight: 700,
                          fontSize: 11
                        }}
                      >
                        {cart.fallbackPreference === "PROCEED_WITH_REMAINING" ? "Proceed w/ remaining" : "Cancel & refund"}
                      </button>
                    </div>
                  )}
                </div>

                {/* Unified Coupon + Compact Bill + Payment Card */}
                <div style={{ background: "#fff", borderRadius: 16, padding: "12px 14px", marginBottom: 10 }}>
                  <div style={{ display: "flex", gap: 6, alignItems: "center", marginBottom: 10 }}>
                    <Tag size={15} color={dlsTheme.colors.primary} style={{ flexShrink: 0 }} />
                    <input
                      value={couponInput}
                      onChange={(e) => setCouponInput(e.target.value)}
                      placeholder="Coupon (WELCOME50)"
                      style={{ flex: 1, minWidth: 0, padding: "6px 10px", borderRadius: 8, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 12.5 }}
                    />
                    <button
                      onClick={() => applyCoupon()}
                      style={{
                        background: dlsTheme.colors.primary,
                        color: "#fff",
                        border: "none",
                        borderRadius: 8,
                        padding: "7px 12px",
                        fontWeight: 800,
                        fontSize: 12
                      }}
                    >
                      APPLY
                    </button>
                  </div>

                  <div
                    onClick={() => setBillExpanded((b) => !b)}
                    style={{
                      display: "flex",
                      justifyContent: "space-between",
                      alignItems: "center",
                      padding: "6px 0",
                      borderTop: `1px solid ${dlsTheme.colors.borderTertiary}`,
                      cursor: "pointer",
                      fontSize: 13
                    }}
                  >
                    <span style={{ fontWeight: 800 }}>
                      To Pay · ₹{(cart.grandTotalMinor / 100).toFixed(2)}
                    </span>
                    <span style={{ fontSize: 11.5, fontWeight: 700, color: dlsTheme.colors.primary, display: "inline-flex", alignItems: "center", gap: 2 }}>
                      {billExpanded ? "Hide Bill" : "Bill Details"} <ChevronDown size={14} style={{ transform: billExpanded ? "rotate(180deg)" : "none" }} />
                    </span>
                  </div>

                  {billExpanded && (
                    <div style={{ paddingTop: 4, paddingBottom: 6 }}>
                      {cart.renderingDetails.map((line) => (
                        <div
                          key={line.key}
                          style={{
                            display: "flex",
                            justifyContent: "space-between",
                            padding: line.key === "grand_total" ? "6px 0 2px" : "2px 0",
                            marginTop: line.key === "grand_total" ? 4 : 0,
                            borderTop: line.key === "grand_total" ? `1px dashed ${dlsTheme.colors.borderSecondary}` : "none",
                            fontSize: line.key === "grand_total" ? 13.5 : 12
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
                  )}

                  <div style={{ display: "flex", gap: 6, marginTop: 8, paddingTop: 8, borderTop: `1px solid ${dlsTheme.colors.borderTertiary}` }}>
                    {(["UPI", "CARD", "WALLET", "COD"] as const).map((m) => {
                      const disabled = isMulti && m === "COD";
                      return (
                        <button
                          key={m}
                          disabled={disabled}
                          onClick={() => setPaymentMethod(m)}
                          style={{
                            flex: 1,
                            padding: "7px 0",
                            borderRadius: 8,
                            border: `1.5px solid ${paymentMethod === m ? dlsTheme.colors.primary : dlsTheme.colors.borderSecondary}`,
                            background: paymentMethod === m ? dlsTheme.colors.primarySub : "#fff",
                            opacity: disabled ? 0.35 : 1,
                            fontWeight: 800,
                            fontSize: 11.5
                          }}
                        >
                          {m}
                        </button>
                      );
                    })}
                  </div>
                </div>

                <button
                  onClick={() => setShowPaymentModal(true)}
                  style={{
                    width: "100%",
                    padding: "13px 16px",
                    borderRadius: 12,
                    border: "none",
                    background: dlsTheme.colors.positive,
                    color: "#fff",
                    fontWeight: 800,
                    fontSize: 14.5,
                    marginBottom: 14
                  }}
                >
                  Proceed to Pay · ₹{(cart.grandTotalMinor / 100).toFixed(2)}
                </button>
              </>
            )}

            <div style={{ fontWeight: 800, fontSize: 14, marginBottom: 8 }}>
              {cart && cart.merchantGroups.length > 0
                ? "Add More Stores by Distance"
                : "Build an Instant Cart by Distance"}
            </div>

            {(() => {
              const tiers = [
                {
                  key: "NEARBY" as const,
                  shortTitle: "Nearby ≤1.5km",
                  subtitle: "Best freshness & lowest delivery fee",
                  badgeColor: dlsTheme.colors.positive,
                  badgeBg: dlsTheme.colors.positiveSub,
                  stores: instantTiers.recommendedNearby,
                  warn: false
                },
                {
                  key: "MODERATE" as const,
                  shortTitle: "1.5 – 3.5 km",
                  subtitle: "Slight detour; moderate delivery fee",
                  badgeColor: dlsTheme.colors.primary,
                  badgeBg: dlsTheme.colors.primarySub,
                  stores: instantTiers.moderateDistance,
                  warn: false
                },
                {
                  key: "EXTENDED" as const,
                  shortTitle: "> 3.5 km",
                  subtitle: "Higher fee & food may cool slightly",
                  badgeColor: dlsTheme.colors.negativeError,
                  badgeBg: dlsTheme.colors.negativeSub,
                  stores: instantTiers.extendedRange,
                  warn: true
                }
              ];
              const activeTier = tiers.find((t) => t.key === selectedDistanceTier) ?? tiers[0]!;
              return (
                <div style={{ background: "#fff", borderRadius: 16, padding: 12 }}>
                  <div style={{ display: "grid", gridTemplateColumns: "repeat(3, minmax(0, 1fr))", gap: 6, marginBottom: 10 }}>
                    {tiers.map((t) => {
                      const selected = t.key === activeTier.key;
                      return (
                        <button
                          key={t.key}
                          onClick={() => setSelectedDistanceTier(t.key)}
                          style={{
                            border: `1.5px solid ${selected ? t.badgeColor : dlsTheme.colors.borderSecondary}`,
                            background: selected ? t.badgeBg : "#fff",
                            color: selected ? t.badgeColor : dlsTheme.colors.textMed,
                            borderRadius: 10,
                            padding: "6px 4px",
                            fontSize: 11,
                            fontWeight: 800,
                            textAlign: "center"
                          }}
                        >
                          <div>{t.shortTitle}</div>
                          <div style={{ fontSize: 10, opacity: 0.85 }}>{t.stores.length} stores</div>
                        </button>
                      );
                    })}
                  </div>

                  <div style={{ fontSize: 11.5, color: activeTier.warn ? dlsTheme.colors.negativeError : dlsTheme.colors.textMed, fontWeight: activeTier.warn ? 700 : 500, marginBottom: 8 }}>
                    {activeTier.subtitle}
                  </div>

                  {activeTier.stores.length === 0 ? (
                    <div style={{ fontSize: 12, color: dlsTheme.colors.textLow, padding: "8px 0" }}>
                      No stores in this range for current location.
                    </div>
                  ) : (
                    <div style={{ display: "flex", gap: 10, overflowX: "auto", paddingBottom: 4 }}>
                      {activeTier.stores.map((s) => {
                        const vis = STORE_VISUALS[s.id] ?? {
                          photoUrl: "",
                          gradient: "linear-gradient(135deg, #282c3f 0%, #4a506b 100%)"
                        };
                        return (
                          <div
                            key={s.id}
                            onClick={() => openRestaurant(s.id)}
                            style={{
                              position: "relative",
                              overflow: "hidden",
                              borderRadius: 12,
                              padding: "10px 12px",
                              minWidth: 215,
                              maxWidth: 215,
                              flexShrink: 0,
                              background: vis.gradient,
                              cursor: "pointer"
                            }}
                          >
                            {vis.photoUrl && (
                              <img
                                src={vis.photoUrl}
                                alt=""
                                aria-hidden="true"
                                style={{
                                  position: "absolute",
                                  inset: 0,
                                  width: "100%",
                                  height: "100%",
                                  objectFit: "cover",
                                  opacity: 0.72,
                                  pointerEvents: "none"
                                }}
                                onError={(e) => {
                                  (e.currentTarget as HTMLImageElement).style.display = "none";
                                }}
                              />
                            )}
                            <div
                              aria-hidden="true"
                              style={{
                                position: "absolute",
                                inset: 0,
                                background:
                                  "linear-gradient(125deg, rgba(14, 18, 28, 0.90) 0%, rgba(14, 18, 28, 0.70) 60%, rgba(14, 18, 28, 0.45) 100%)",
                                pointerEvents: "none"
                              }}
                            />
                            <div style={{ position: "relative", zIndex: 1 }}>
                              <div style={{ fontWeight: 800, fontSize: 13.5, color: "#fff", whiteSpace: "nowrap", overflow: "hidden", textOverflow: "ellipsis" }}>
                                {s.name}
                              </div>
                              <div style={{ fontSize: 11, color: "rgba(255,255,255,0.84)", marginTop: 2 }}>
                                {s.distanceKm} km · {s.slaString}
                              </div>
                              <div style={{ marginTop: 8, display: "flex", justifyContent: "space-between", alignItems: "center" }}>
                                <span style={{ fontSize: 10.5, color: "rgba(255,255,255,0.75)" }}>{s.area}</span>
                                <span
                                  style={{
                                    background: activeTier.badgeBg,
                                    color: activeTier.badgeColor,
                                    padding: "3px 8px",
                                    borderRadius: 6,
                                    fontSize: 11,
                                    fontWeight: 800
                                  }}
                                >
                                  Browse →
                                </span>
                              </div>
                            </div>
                          </div>
                        );
                      })}
                    </div>
                  )}
                </div>
              );
            })()}
          </div>
        )}

        {screen === "TRACK" && (
          <div style={{ padding: 16 }}>
            {!activeOrder ? (
              <div
                style={{
                  background: "#fff",
                  borderRadius: 18,
                  padding: "36px 24px",
                  textAlign: "center",
                  display: "flex",
                  flexDirection: "column",
                  alignItems: "center",
                  boxShadow: "0 4px 16px rgba(2,6,12,0.05)"
                }}
              >
                <div
                  style={{
                    width: 56,
                    height: 56,
                    borderRadius: "50%",
                    background: dlsTheme.colors.primarySub,
                    color: dlsTheme.colors.primary,
                    display: "flex",
                    alignItems: "center",
                    justifyContent: "center",
                    marginBottom: 12
                  }}
                >
                  <Navigation size={26} />
                </div>
                <div style={{ fontWeight: 800, fontSize: 16, color: dlsTheme.colors.textHighest }}>
                  No active order to track
                </div>
                <div style={{ fontSize: 13, color: dlsTheme.colors.textMed, marginTop: 6, maxWidth: 260, lineHeight: 1.45 }}>
                  Place an order or select one from Orders to track live progress.
                </div>
                <div style={{ display: "flex", gap: 10, marginTop: 18 }}>
                  <button
                    onClick={() => setScreen("HOME")}
                    style={{
                      border: "none",
                      borderRadius: 10,
                      padding: "10px 16px",
                      background: dlsTheme.colors.primary,
                      color: "#fff",
                      fontWeight: 800,
                      fontSize: 13,
                      cursor: "pointer"
                    }}
                  >
                    Browse Food
                  </button>
                  <button
                    onClick={() => setScreen("ACCOUNT")}
                    style={{
                      border: `1px solid ${dlsTheme.colors.borderSecondary}`,
                      borderRadius: 10,
                      padding: "10px 16px",
                      background: "#fff",
                      color: dlsTheme.colors.textHigh,
                      fontWeight: 700,
                      fontSize: 13,
                      cursor: "pointer"
                    }}
                  >
                    View Orders
                  </button>
                </div>
              </div>
            ) : (
              <div
                style={{
                  background: "#fff",
                  borderRadius: 18,
                  padding: 16,
                  boxShadow: "0 4px 16px rgba(2,6,12,0.05)"
                }}
              >
                {(() => {
                  const statusTitles: Record<string, string> = {
                    PAYMENT_PENDING: "Payment Pending",
                    CONFIRMED: "Order Confirmed",
                    IN_FULFILLMENT: "Preparing Your Order",
                    OUT_FOR_DELIVERY: "Out for Delivery",
                    DELIVERED: "Order Delivered"
                  };
                  const isDelivered = activeOrder.status === "DELIVERED";
                  const isPendingPay = activeOrder.status === "PAYMENT_PENDING";
                  return (
                    <div
                      style={{
                        display: "flex",
                        justifyContent: "space-between",
                        alignItems: "flex-start",
                        gap: 12,
                        marginBottom: 14
                      }}
                    >
                      <div style={{ minWidth: 0 }}>
                        <div style={{ display: "inline-flex", alignItems: "center", gap: 7 }}>
                          <span
                            className={isDelivered ? undefined : "anim-pulse-dot"}
                            style={{
                              width: 8,
                              height: 8,
                              borderRadius: "50%",
                              background: isDelivered
                                ? dlsTheme.colors.positive
                                : isPendingPay
                                  ? dlsTheme.colors.warning
                                  : dlsTheme.colors.primary,
                              display: "inline-block",
                              flexShrink: 0
                            }}
                          />
                          <span
                            style={{
                              fontSize: 11,
                              fontWeight: 800,
                              letterSpacing: 0.5,
                              color: isDelivered ? dlsTheme.colors.positive : dlsTheme.colors.primary
                            }}
                          >
                            {isDelivered ? "ORDER COMPLETED" : "LIVE ORDER TRACKING"}
                          </span>
                        </div>
                        <div
                          style={{
                            fontSize: 19,
                            fontWeight: 800,
                            marginTop: 4,
                            color: dlsTheme.colors.textHighest,
                            lineHeight: 1.25
                          }}
                        >
                          {statusTitles[activeOrder.status] ?? activeOrder.status.replace(/_/g, " ")}
                        </div>
                        <div style={{ fontSize: 12.5, color: dlsTheme.colors.textMed, marginTop: 3 }}>
                          Order #{activeOrder.id.slice(0, 8)} · {activeOrder.merchantOrders.length}{" "}
                          {activeOrder.merchantOrders.length === 1 ? "store" : "stores"}
                          {activeRider ? ` · Rider: ${activeRider.name}` : ""}
                        </div>
                      </div>
                      <div
                        style={{
                          background: dlsTheme.colors.bgSecondary,
                          padding: "6px 10px",
                          borderRadius: 10,
                          textAlign: "right",
                          flexShrink: 0
                        }}
                      >
                        <div style={{ fontSize: 10, fontWeight: 700, color: dlsTheme.colors.textMed }}>TOTAL</div>
                        <div style={{ fontSize: 14, fontWeight: 800, color: dlsTheme.colors.textHighest }}>
                          ₹{(activeOrder.totalAmountMinor / 100).toFixed(2)}
                        </div>
                      </div>
                    </div>
                  );
                })()}

                <LiveTrackingMap
                  orderStatus={activeOrder.status}
                  riderLocation={activeRider}
                  stops={[
                    ...activeOrder.merchantOrders.map((mo, idx) => {
                      const serverLoc = mo.merchantId ? activeMerchantLocations[mo.merchantId] : undefined;
                      const matchedStore = restaurants.find(
                        (r) =>
                          r.id === mo.merchantId ||
                          r.name.toLowerCase() === mo.merchantName.toLowerCase()
                      );
                      const coords = matchedStore ? STORE_VISUALS[matchedStore.id] : undefined;
                      const fallbackLat = selectedAddress.lat + ((idx % 3) - 1) * 0.0025;
                      const fallbackLng = selectedAddress.lng + (Math.floor(idx / 3) - 0.5) * 0.0025;
                      return {
                        label: mo.merchantName,
                        stopType: "PICKUP" as const,
                        lat: serverLoc?.lat ?? matchedStore?.lat ?? coords?.lat ?? fallbackLat,
                        lng: serverLoc?.lng ?? matchedStore?.lng ?? coords?.lng ?? fallbackLng,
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

                {(() => {
                  const stages = ["CONFIRMED", "IN_FULFILLMENT", "OUT_FOR_DELIVERY", "DELIVERED"];
                  const labels = ["Confirmed", "Preparing", "On the way", "Delivered"];
                  const currentIdx = stages.indexOf(activeOrder.status);
                  return (
                    <div
                      style={{
                        display: "grid",
                        gridTemplateColumns: "repeat(4, minmax(0, 1fr))",
                        gap: 6,
                        marginBottom: 16
                      }}
                    >
                      {labels.map((lbl, idx) => {
                        const completed = currentIdx > idx || (currentIdx === 3 && idx === 3);
                        const active = currentIdx === idx && currentIdx < 3;
                        const barColor = completed
                          ? dlsTheme.colors.positive
                          : active
                            ? dlsTheme.colors.primary
                            : dlsTheme.colors.bgSecondary;
                        const textColor = completed
                          ? dlsTheme.colors.positive
                          : active
                            ? dlsTheme.colors.primary
                            : dlsTheme.colors.textMed;
                        return (
                          <div key={lbl} style={{ textAlign: "center" }}>
                            <div
                              style={{
                                height: 5,
                                borderRadius: 999,
                                background: barColor,
                                marginBottom: 6
                              }}
                            />
                            <span
                              style={{
                                display: "block",
                                fontSize: 11,
                                fontWeight: completed || active ? 800 : 500,
                                color: textColor,
                                whiteSpace: "nowrap",
                                overflow: "hidden",
                                textOverflow: "ellipsis"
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

                <div
                  style={{
                    borderTop: `1px solid ${dlsTheme.colors.borderTertiary}`,
                    paddingTop: 12
                  }}
                >
                  <div
                    style={{
                      fontSize: 11,
                      fontWeight: 800,
                      letterSpacing: 0.4,
                      color: dlsTheme.colors.textMed,
                      marginBottom: 6
                    }}
                  >
                    ROUTE STOPS
                  </div>

                  {activeOrder.merchantOrders.map((mo, i) => (
                    <div
                      key={mo.id}
                      style={{
                        display: "flex",
                        justifyContent: "space-between",
                        alignItems: "center",
                        gap: 10,
                        padding: "9px 0",
                        borderBottom: `1px solid ${dlsTheme.colors.borderTertiary}`
                      }}
                    >
                      <div style={{ display: "flex", alignItems: "center", gap: 10, minWidth: 0, flex: 1 }}>
                        <span
                          style={{
                            width: 28,
                            height: 24,
                            borderRadius: 999,
                            background: dlsTheme.colors.primary,
                            color: "#fff",
                            fontSize: 11,
                            fontWeight: 800,
                            display: "inline-flex",
                            alignItems: "center",
                            justifyContent: "center",
                            flexShrink: 0
                          }}
                        >
                          S{i + 1}
                        </span>
                        <div style={{ minWidth: 0 }}>
                          <div style={{ fontSize: 10.5, fontWeight: 700, color: dlsTheme.colors.textMed }}>
                            STOP {i + 1} · PICKUP
                          </div>
                          <div
                            style={{
                              fontWeight: 700,
                              fontSize: 13.5,
                              color: dlsTheme.colors.textHighest,
                              whiteSpace: "nowrap",
                              overflow: "hidden",
                              textOverflow: "ellipsis"
                            }}
                          >
                            {mo.merchantName}
                          </div>
                        </div>
                      </div>
                      <span
                        style={{
                          background: dlsTheme.colors.primarySub,
                          color: dlsTheme.colors.primary,
                          padding: "4px 10px",
                          borderRadius: 999,
                          fontSize: 10.5,
                          fontWeight: 800,
                          whiteSpace: "nowrap",
                          flexShrink: 0
                        }}
                      >
                        {mo.status.replace(/_/g, " ")}
                      </span>
                    </div>
                  ))}

                  <div
                    style={{
                      display: "flex",
                      justifyContent: "space-between",
                      alignItems: "center",
                      gap: 10,
                      padding: "9px 0 2px"
                    }}
                  >
                    <div style={{ display: "flex", alignItems: "center", gap: 10, minWidth: 0, flex: 1 }}>
                      <span
                        style={{
                          width: 28,
                          height: 28,
                          borderRadius: "50%",
                          background: dlsTheme.colors.positive,
                          color: "#fff",
                          display: "inline-flex",
                          alignItems: "center",
                          justifyContent: "center",
                          flexShrink: 0
                        }}
                      >
                        <Home size={14} />
                      </span>
                      <div style={{ minWidth: 0 }}>
                        <div style={{ fontSize: 10.5, fontWeight: 700, color: dlsTheme.colors.positive }}>
                          DROP-OFF · {selectedAddress.label.toUpperCase()}
                        </div>
                        <div
                          style={{
                            fontWeight: 600,
                            fontSize: 12.5,
                            color: dlsTheme.colors.textHigh,
                            whiteSpace: "nowrap",
                            overflow: "hidden",
                            textOverflow: "ellipsis"
                          }}
                        >
                          {selectedAddress.formattedAddress}
                        </div>
                      </div>
                    </div>
                  </div>
                </div>

                {activeOrder.status === "PAYMENT_PENDING" ? (
                  <button
                    onClick={() => completePendingPayment(activeOrder.id)}
                    style={{
                      marginTop: 14,
                      width: "100%",
                      padding: "12px 14px",
                      borderRadius: 12,
                      border: "none",
                      background: dlsTheme.colors.positive,
                      color: "#fff",
                      fontWeight: 800,
                      fontSize: 13.5,
                      cursor: "pointer"
                    }}
                  >
                    Complete Payment Now
                  </button>
                ) : (
                  <div style={{ display: "flex", flexDirection: "column", gap: 10, marginTop: 14 }}>
                    {activeOrder.status !== "DELIVERED" && (
                      <button
                        onClick={simulateNextStep}
                        style={{
                          width: "100%",
                          padding: "12px 14px",
                          borderRadius: 12,
                          border: "none",
                          background: dlsTheme.colors.primary,
                          color: "#fff",
                          fontWeight: 800,
                          fontSize: 13.5,
                          cursor: "pointer"
                        }}
                      >
                        Demo: Advance Kitchen / Rider Step →
                      </button>
                    )}
                    <button
                      onClick={handleMaskedCall}
                      style={{
                        width: "100%",
                        padding: "12px 14px",
                        borderRadius: 12,
                        border: `1px solid ${dlsTheme.colors.primary}`,
                        background: dlsTheme.colors.primarySub,
                        color: dlsTheme.colors.primary,
                        fontWeight: 800,
                        fontSize: 13.5,
                        display: "inline-flex",
                        alignItems: "center",
                        justifyContent: "center",
                        gap: 8,
                        cursor: "pointer"
                      }}
                    >
                      <Phone size={15} /> Call Delivery Partner (Masked)
                    </button>
                  </div>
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

      {showPaymentModal && cart && (
        <PaymentModal
          amountMinor={cart.grandTotalMinor}
          paymentMethod={paymentMethod}
          onConfirmAndPay={placeOrder}
          onClose={() => setShowPaymentModal(false)}
        />
      )}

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
              width: "100%",
              maxWidth: 430,
              background: "#fff",
              borderTopLeftRadius: 24,
              borderTopRightRadius: 24,
              padding: 20,
              paddingBottom: "calc(20px + env(safe-area-inset-bottom, 0px))"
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
                    <span style={{ fontWeight: 700 }}>+₹{(v.priceDeltaMinor / 100).toFixed(0)}</span>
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

      {totalItems > 0 && screen !== "CART" && (
        <div
          className="anim-cart-bar"
          onClick={() => setScreen("CART")}
          style={{
            position: "fixed",
            bottom: "calc(64px + env(safe-area-inset-bottom, 0px))",
            left: "50%",
            transform: "translateX(-50%)",
            width: "calc(100% - 28px)",
            maxWidth: 402,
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

      {/* Structured Bottom Navigation Bar fixed at bottom on screen */}
      <nav
        style={{
          position: "fixed",
          bottom: 0,
          left: "50%",
          transform: "translateX(-50%)",
          width: "100%",
          maxWidth: 430,
          background: "#fff",
          borderTop: `1px solid ${dlsTheme.colors.borderTertiary}`,
          display: "flex",
          justifyContent: "space-around",
          padding: "8px 0",
          paddingBottom: "calc(10px + env(safe-area-inset-bottom, 0px))",
          zIndex: 30,
          boxShadow: "0 -4px 16px rgba(2,6,12,0.06)"
        }}
      >
        {(
          [
            { id: "HOME", label: "Home", Icon: Home },
            { id: "CART", label: "Instant Cart", Icon: Layers, badge: totalItems > 0 ? totalItems : undefined },
            { id: "TRACK", label: "Track", Icon: Navigation, live: Boolean(activeOrder && activeOrder.status !== "DELIVERED") },
            { id: "ACCOUNT", label: "Orders", Icon: Receipt }
          ] as const
        ).map(({ id, label, Icon, ...meta }) => {
          const active = screen === id || (id === "HOME" && screen === "MENU");
          return (
            <button
              key={id}
              onClick={() => setScreen(id)}
              style={{
                border: "none",
                background: "none",
                display: "flex",
                flexDirection: "column",
                alignItems: "center",
                gap: 3,
                position: "relative",
                fontSize: 11,
                fontWeight: active ? 800 : 600,
                color: active ? dlsTheme.colors.primary : dlsTheme.colors.textMed
              }}
            >
              <div style={{ position: "relative", display: "inline-flex" }}>
                <Icon size={20} strokeWidth={active ? 2.4 : 1.9} />
                {"badge" in meta && meta.badge !== undefined && (
                  <span
                    style={{
                      position: "absolute",
                      top: -5,
                      right: -9,
                      background: dlsTheme.colors.primary,
                      color: "#fff",
                      fontSize: 9,
                      fontWeight: 800,
                      minWidth: 16,
                      height: 16,
                      borderRadius: 999,
                      display: "flex",
                      alignItems: "center",
                      justifyContent: "center",
                      padding: "0 4px"
                    }}
                  >
                    {meta.badge}
                  </span>
                )}
                {"live" in meta && meta.live && (
                  <span
                    className="anim-pulse-dot"
                    style={{
                      position: "absolute",
                      top: -2,
                      right: -4,
                      width: 7,
                      height: 7,
                      borderRadius: "50%",
                      background: dlsTheme.colors.positive
                    }}
                  />
                )}
              </div>
              <span>{label}</span>
            </button>
          );
        })}
      </nav>
    </div>
  );
}
