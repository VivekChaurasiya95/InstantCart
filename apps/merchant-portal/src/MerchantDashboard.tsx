import React, { useEffect, useState } from "react";
import {
  AlertTriangle,
  Bike,
  CheckCircle2,
  Clock,
  ImagePlus,
  IndianRupee,
  LogOut,
  PackageCheck,
  Pencil,
  Plus,
  Power,
  RefreshCw,
  Star,
  Store,
  Timer,
  Trash2,
  UtensilsCrossed,
  X,
  XCircle
} from "lucide-react";
import { dlsTheme } from "@instantcart/dls-tokens";
import { getDishPhoto, getStoreVisual } from "./foodVisuals";
import {
  AddDishInput,
  MerchantPayoutRow,
  MerchantRiderInfo,
  MerchantStoreCatalog,
  RegisterStoreInput
} from "./api";

export type { MerchantPayoutRow, MerchantStoreCatalog };

export interface MerchantInboxOrder {
  readonly parentOrderId: string;
  readonly parentStatus?: string;
  readonly createdAt?: string;
  readonly merchantOrderId: string;
  readonly merchantId?: string;
  readonly merchantName: string;
  readonly status: string;
  readonly subtotalMinor: number;
  readonly estimatedPrepSec?: number;
  readonly items: ReadonlyArray<{ title: string; quantity: number }>;
  readonly recommendedStartAt?: string;
  readonly targetReadyAt?: string;
  readonly decisionReason?: string;
  readonly delayReason?: string;
  readonly delayedAt?: string;
  readonly riderName?: string;
  readonly riderAssignmentStatus?: string;
  readonly riderStopStatus?: string;
}

export interface MerchantDashboardProps {
  merchantName: string;
  orders: readonly MerchantInboxOrder[];
  stores: readonly MerchantStoreCatalog[];
  payouts: readonly MerchantPayoutRow[];
  riders: readonly MerchantRiderInfo[];
  loadingInitial?: boolean;
  syncError?: string | null;
  lastSyncedAt?: string | null;
  busyKey?: string | null;
  onRefresh: () => void;
  onLogout: () => void;
  onAccept: (parentOrderId: string, merchantOrderId: string) => void;
  onUpdateStatus: (
    parentOrderId: string,
    merchantOrderId: string,
    status: "PREPARING" | "READY_FOR_PICKUP"
  ) => void;
  onReject: (parentOrderId: string, merchantOrderId: string, reason: string) => void;
  onReportDelay: (
    parentOrderId: string,
    merchantOrderId: string,
    reason: string,
    extraMinutes: number
  ) => void;
  onConfirmHandoff: (parentOrderId: string, merchantOrderId: string) => void;
  onAssignRider: (parentOrderId: string, riderId?: string) => Promise<void>;
  onToggleStoreOpen: (merchantId: string, isOpen: boolean, busyPrepBoostSec?: number) => void;
  onToggleItemStock: (itemId: string, inStock: boolean) => void;
  onRegisterStore: (input: RegisterStoreInput) => Promise<void>;
  onUpdateStore: (merchantId: string, input: Partial<RegisterStoreInput>) => Promise<void>;
  onDeleteStore: (merchantId: string) => Promise<void>;
  onAddDish: (merchantId: string, input: AddDishInput) => Promise<void>;
  onUpdateDish: (merchantId: string, itemId: string, input: Partial<AddDishInput>) => Promise<void>;
  onDeleteDish: (merchantId: string, itemId: string) => Promise<void>;
}

type PortalTab = "INBOX" | "MENU" | "PAYOUTS";
type OrderFilter = "ALL_ACTIVE" | "AWAITING_ACCEPTANCE" | "SCHEDULED_HOLD" | "PREPARING" | "READY_FOR_PICKUP";
type HistoryFilter = "ALL" | "COMPLETED" | "PICKED_UP" | "REJECTED" | "CANCELLED";

const TERMINAL_STATUSES = new Set(["COMPLETED", "PICKED_UP", "REJECTED", "CANCELLED", "UNABLE_TO_FULFILL"]);

const DELAY_REASONS = [
  "Kitchen overload",
  "Ingredient unavailable",
  "Equipment issue",
  "Preparation taking longer than expected",
  "Other"
] as const;

const REJECT_REASONS = [
  "Item unavailable",
  "Kitchen overloaded",
  "Closing soon",
  "Unable to meet prep window"
] as const;

function formatCountdown(targetIso: string | undefined, nowMs: number): string | null {
  if (!targetIso) return null;
  const diffSec = Math.round((Date.parse(targetIso) - nowMs) / 1000);
  const abs = Math.abs(diffSec);
  const mins = Math.floor(abs / 60);
  const secs = abs % 60;
  const mmss = `${mins}:${secs.toString().padStart(2, "0")}`;
  return diffSec >= 0 ? `in ${mmss}` : `overdue by ${mmss}`;
}

function getStatusBadgeStyle(status: string, isDelayed: boolean): { bg: string; color: string; label: string } {
  if (isDelayed && status !== "READY_FOR_PICKUP" && !TERMINAL_STATUSES.has(status)) {
    return { bg: dlsTheme.colors.highlightSub, color: dlsTheme.colors.highlight, label: `${status.replace(/_/g, " ")} · DELAYED` };
  }
  switch (status) {
    case "AWAITING_ACCEPTANCE":
      return { bg: dlsTheme.colors.highlightSub, color: dlsTheme.colors.highlight, label: "AWAITING ACCEPTANCE" };
    case "SCHEDULED_HOLD":
      return { bg: "#eef2ff", color: "#4338ca", label: "SCHEDULED HOLD" };
    case "READY_TO_PREP":
      return { bg: dlsTheme.colors.primarySub, color: dlsTheme.colors.primary, label: "READY TO PREP" };
    case "PREPARING":
    case "PACKING":
      return { bg: dlsTheme.colors.primarySub, color: dlsTheme.colors.primary, label: status };
    case "READY_FOR_PICKUP":
    case "COMPLETED":
    case "PICKED_UP":
      return { bg: dlsTheme.colors.positiveSub, color: dlsTheme.colors.positive, label: status.replace(/_/g, " ") };
    case "REJECTED":
    case "CANCELLED":
    case "UNABLE_TO_FULFILL":
      return { bg: dlsTheme.colors.negativeSub, color: dlsTheme.colors.negativeError, label: status.replace(/_/g, " ") };
    default:
      return { bg: dlsTheme.colors.bgSecondary, color: dlsTheme.colors.textMed, label: status.replace(/_/g, " ") };
  }
}

export function MerchantDashboard({
  merchantName,
  orders,
  stores,
  payouts,
  riders,
  loadingInitial,
  syncError,
  lastSyncedAt,
  busyKey,
  onRefresh,
  onLogout,
  onAccept,
  onUpdateStatus,
  onReject,
  onReportDelay,
  onAssignRider,
  onConfirmHandoff,
  onToggleStoreOpen,
  onToggleItemStock,
  onRegisterStore,
  onUpdateStore,
  onDeleteStore,
  onAddDish,
  onUpdateDish,
  onDeleteDish
}: MerchantDashboardProps) {
  const [tab, setTab] = useState<PortalTab>("INBOX");
  const [expandedStoreId, setExpandedStoreId] = useState<string | null>(null);
  const [orderFilter, setOrderFilter] = useState<OrderFilter>("ALL_ACTIVE");
  const [storeFilter, setStoreFilter] = useState<string>("ALL");
  const [historyFilter, setHistoryFilter] = useState<HistoryFilter>("ALL");
  const [nowMs, setNowMs] = useState(() => Date.now());

  const [rejectingId, setRejectingId] = useState<string | null>(null);
  const [rejectReason, setRejectReason] = useState<string>(REJECT_REASONS[0]);

  const [delayingId, setDelayingId] = useState<string | null>(null);
  const [delayReason, setDelayReason] = useState<string>(DELAY_REASONS[0]);
  const [delayMinutes, setDelayMinutes] = useState<number>(10);

  // Register / Edit Restaurant Modal state
  const [showRegisterStore, setShowRegisterStore] = useState(false);
  const [editingStoreId, setEditingStoreId] = useState<string | null>(null);
  const [storeName, setStoreName] = useState("");
  const [storeCity, setStoreCity] = useState("Bengaluru");
  const [storeArea, setStoreArea] = useState("");
  const [storeAddress, setStoreAddress] = useState("");
  const [storeCuisines, setStoreCuisines] = useState("North Indian, Biryani");
  const [storeCostForTwo, setStoreCostForTwo] = useState("450");
  const [storePrepMinutes, setStorePrepMinutes] = useState("15");
  const [storeIsVegOnly, setStoreIsVegOnly] = useState(false);
  const [storeOfferBadge, setStoreOfferBadge] = useState("");
  const [storeImageUrl, setStoreImageUrl] = useState("");
  const [storeFormError, setStoreFormError] = useState<string | null>(null);

  // Add / Edit Dish Modal state
  const [addDishStore, setAddDishStore] = useState<MerchantStoreCatalog | null>(null);
  const [editingDishId, setEditingDishId] = useState<string | null>(null);
  const [selectedRiderByOrder, setSelectedRiderByOrder] = useState<Record<string, string>>({});
  const [dishName, setDishName] = useState("");
  const [dishPrice, setDishPrice] = useState("");
  const [dishPackaging, setDishPackaging] = useState("15");
  const [dishCategory, setDishCategory] = useState("Recommended");
  const [dishCustomCategory, setDishCustomCategory] = useState("");
  const [dishDietary, setDishDietary] = useState<"VEG" | "NON_VEG" | "EGG">("VEG");
  const [dishHolding, setDishHolding] = useState<"STANDARD" | "HIGH_HOLD" | "PREP_SENSITIVE">("STANDARD");
  const [dishDescription, setDishDescription] = useState("");
  const [dishImageUrl, setDishImageUrl] = useState("");
  const [dishRecommended, setDishRecommended] = useState(true);
  const [dishBestseller, setDishBestseller] = useState(false);
  const [dishInStock, setDishInStock] = useState(true);
  const [dishVariants, setDishVariants] = useState<Array<{ name: string; priceDeltaRupees: string }>>([]);
  const [dishAddons, setDishAddons] = useState<
    Array<{ name: string; priceRupees: string; dietaryTag: "VEG" | "NON_VEG" | "EGG" }>
  >([]);
  const [dishFormError, setDishFormError] = useState<string | null>(null);

  useEffect(() => {
    const t = setInterval(() => setNowMs(Date.now()), 1000);
    return () => clearInterval(t);
  }, []);

  const activeOrders = orders.filter((o) => !TERMINAL_STATUSES.has(o.status));
  const historyOrders = orders.filter((o) => TERMINAL_STATUSES.has(o.status));

  const awaitingCount = activeOrders.filter((o) => o.status === "AWAITING_ACCEPTANCE").length;
  const holdCount = activeOrders.filter((o) => o.status === "SCHEDULED_HOLD").length;
  const readyToPrepCount = activeOrders.filter((o) => o.status === "READY_TO_PREP").length;
  const preparingCount = activeOrders.filter((o) => o.status === "PREPARING" || o.status === "PACKING").length;
  const readyPickupCount = activeOrders.filter((o) => o.status === "READY_FOR_PICKUP").length;
  const riderArrivedCount = activeOrders.filter((o) => o.riderStopStatus === "ARRIVED").length;
  const delayedCount = activeOrders.filter((o) => Boolean(o.delayReason)).length;

  const filteredActiveOrders = activeOrders.filter((o) => {
    if (storeFilter !== "ALL" && o.merchantName !== storeFilter) return false;
    if (orderFilter === "ALL_ACTIVE") return true;
    if (orderFilter === "PREPARING") return o.status === "PREPARING" || o.status === "PACKING" || o.status === "READY_TO_PREP";
    return o.status === orderFilter;
  });

  const filteredHistoryOrders = historyOrders.filter((o) =>
    historyFilter === "ALL" ? true : o.status === historyFilter
  );

  const uniqueStoreNames = Array.from(new Set(orders.map((o) => o.merchantName)));
  const totalNetPayoutMinor = payouts.reduce((s, p) => s + p.netPayoutMinor, 0);

  const getStoreKitchenStage = (store: MerchantStoreCatalog) => {
    const storeOrders = activeOrders.filter((o) => o.merchantId === store.id || o.merchantName === store.name);
    if (storeOrders.length === 0) return null;
    if (storeOrders.some((o) => o.status === "READY_FOR_PICKUP")) {
      return {
        color: "#16a34a",
        bg: "#dcfce7",
        barBg: "linear-gradient(90deg, #16a34a 0%, #22c55e 100%)",
        label: "Ready for Dispatch / Handover",
        shortLabel: "Ready for Dispatch",
        count: storeOrders.length
      };
    }
    if (storeOrders.some((o) => o.status === "PREPARING" || o.status === "PACKING")) {
      return {
        color: "#a16207",
        bg: "#fef9c3",
        barBg: "linear-gradient(90deg, #eab308 0%, #facc15 100%)",
        label: "Preparing Food",
        shortLabel: "Preparing",
        count: storeOrders.length
      };
    }
    return {
      color: "#dc2626",
      bg: "#fee2e2",
      barBg: "linear-gradient(90deg, #dc2626 0%, #ef4444 100%)",
      label: "About to Start Prep",
      shortLabel: "About to Prep",
      count: storeOrders.length
    };
  };

  return (
    <div style={{ fontFamily: "system-ui, sans-serif", background: dlsTheme.colors.bgSecondary, minHeight: "100vh" }}>
      <style>{`
        @keyframes icBlinkDot {
          0%, 100% { opacity: 1; transform: scale(1); }
          50% { opacity: 0.25; transform: scale(0.8); }
        }
      `}</style>
      {/* Top Partner Header */}
      <header
        style={{
          background: "#fff",
          borderBottom: `1px solid ${dlsTheme.colors.borderTertiary}`,
          padding: "14px 28px",
          display: "flex",
          justifyContent: "space-between",
          alignItems: "center",
          flexWrap: "wrap",
          gap: 12
        }}
      >
        <div style={{ display: "flex", alignItems: "center", gap: 10 }}>
          <div
            style={{
              width: 36,
              height: 36,
              borderRadius: 10,
              background: dlsTheme.colors.primary,
              color: "#fff",
              display: "flex",
              alignItems: "center",
              justifyContent: "center"
            }}
          >
            <Store size={20} />
          </div>
          <div>
            <div style={{ fontWeight: 800, fontSize: 17, color: dlsTheme.colors.textHighest }}>{merchantName}</div>
            <div style={{ fontSize: 12, color: dlsTheme.colors.textMed }}>
              Instant Cart Partner Console · {stores.filter((s) => s.isOpen).length}/{stores.length} stores online
              {lastSyncedAt ? ` · Synced ${new Date(lastSyncedAt).toLocaleTimeString()}` : ""}
            </div>
          </div>
        </div>

        <nav style={{ display: "flex", gap: 8, alignItems: "center", flexWrap: "wrap" }}>
          {(
            [
              { id: "INBOX", label: `Orders (${activeOrders.length})`, Icon: PackageCheck },
              { id: "MENU", label: "Menu & Store", Icon: UtensilsCrossed },
              { id: "PAYOUTS", label: `Payouts & History (${payouts.length})`, Icon: IndianRupee }
            ] as const
          ).map(({ id, label, Icon }) => {
            const active = tab === id;
            return (
              <button
                key={id}
                onClick={() => setTab(id)}
                style={{
                  display: "inline-flex",
                  alignItems: "center",
                  gap: 6,
                  background: active ? dlsTheme.colors.primarySub : "#fff",
                  color: active ? dlsTheme.colors.primary : dlsTheme.colors.textHigh,
                  border: `1px solid ${active ? dlsTheme.colors.primary : dlsTheme.colors.borderSecondary}`,
                  borderRadius: 10,
                  padding: "8px 12px",
                  fontWeight: 700,
                  fontSize: 13,
                  cursor: "pointer"
                }}
              >
                <Icon size={15} />
                {label}
              </button>
            );
          })}
          <button
            onClick={onRefresh}
            title="Sync now"
            style={{
              background: "#fff",
              border: `1px solid ${dlsTheme.colors.borderSecondary}`,
              borderRadius: 10,
              padding: "8px 10px",
              display: "inline-flex",
              alignItems: "center",
              cursor: "pointer"
            }}
          >
            <RefreshCw size={15} />
          </button>
          <button
            onClick={onLogout}
            title="Sign out"
            style={{
              background: "#fff",
              border: `1px solid ${dlsTheme.colors.borderSecondary}`,
              borderRadius: 10,
              padding: "8px 10px",
              display: "inline-flex",
              alignItems: "center",
              cursor: "pointer"
            }}
          >
            <LogOut size={15} />
          </button>
        </nav>
      </header>

      <main style={{ maxWidth: 1080, margin: "0 auto", padding: "22px 20px" }}>
        {syncError && (
          <div
            style={{
              background: dlsTheme.colors.negativeSub,
              color: dlsTheme.colors.negativeError,
              padding: "10px 14px",
              borderRadius: 12,
              marginBottom: 16,
              fontSize: 13,
              fontWeight: 700,
              display: "flex",
              justifyContent: "space-between",
              alignItems: "center"
            }}
          >
            <span>Connectivity issue: {syncError}</span>
            <button
              onClick={onRefresh}
              style={{
                border: "none",
                background: dlsTheme.colors.negativeError,
                color: "#fff",
                padding: "5px 10px",
                borderRadius: 8,
                fontWeight: 700,
                fontSize: 12,
                cursor: "pointer"
              }}
            >
              Retry
            </button>
          </div>
        )}

        {/* Operational Overview Bar */}
        <section
          style={{
            display: "grid",
            gridTemplateColumns: "repeat(auto-fit, minmax(145px, 1fr))",
            gap: 10,
            marginBottom: 18
          }}
        >
          {[
            { label: "Awaiting Accept", value: awaitingCount, accent: dlsTheme.colors.highlight },
            { label: "Scheduled Hold", value: holdCount, accent: "#4338ca" },
            { label: "Ready to Prep", value: readyToPrepCount, accent: dlsTheme.colors.primary },
            { label: "Preparing", value: preparingCount, accent: dlsTheme.colors.primary },
            { label: "Ready for Pickup", value: readyPickupCount, accent: dlsTheme.colors.positive }
          ].map((stat) => (
            <div
              key={stat.label}
              style={{
                background: "#fff",
                borderRadius: 14,
                padding: "12px 14px",
                border: `1px solid ${dlsTheme.colors.borderTertiary}`
              }}
            >
              <div style={{ fontSize: 11.5, fontWeight: 700, color: dlsTheme.colors.textMed }}>{stat.label}</div>
              <div style={{ fontSize: 22, fontWeight: 800, color: stat.accent, marginTop: 2 }}>{stat.value}</div>
            </div>
          ))}
        </section>

        {stores.length === 0 && !loadingInitial && (
          <div
            style={{
              background: "#fff",
              borderRadius: 16,
              padding: 22,
              marginBottom: 18,
              border: `1.5px dashed ${dlsTheme.colors.primary}`,
              display: "flex",
              justifyContent: "space-between",
              alignItems: "center",
              flexWrap: "wrap",
              gap: 12
            }}
          >
            <div>
              <div style={{ fontWeight: 800, fontSize: 17 }}>Welcome! Register Your Restaurant</div>
              <div style={{ fontSize: 13.5, color: dlsTheme.colors.textMed, marginTop: 3 }}>
                You don&apos;t have a restaurant registered yet. Register your restaurant and add dishes to start receiving customer orders.
              </div>
            </div>
            <button
              type="button"
              onClick={() => {
                setEditingStoreId(null);
                setStoreFormError(null);
                setShowRegisterStore(true);
              }}
              style={{
                display: "inline-flex",
                alignItems: "center",
                gap: 6,
                background: dlsTheme.colors.primary,
                color: "#fff",
                border: "none",
                borderRadius: 10,
                padding: "10px 16px",
                fontWeight: 800,
                fontSize: 13.5,
                cursor: "pointer"
              }}
            >
              <Plus size={16} /> Register Restaurant
            </button>
          </div>
        )}

        {(riderArrivedCount > 0 || delayedCount > 0) && (
          <div
            style={{
              background: riderArrivedCount > 0 ? dlsTheme.colors.positiveSub : dlsTheme.colors.highlightSub,
              color: riderArrivedCount > 0 ? dlsTheme.colors.positive : dlsTheme.colors.highlight,
              padding: "10px 14px",
              borderRadius: 12,
              marginBottom: 16,
              fontSize: 13,
              fontWeight: 700,
              display: "flex",
              alignItems: "center",
              gap: 10
            }}
          >
            <AlertTriangle size={16} />
            <span>
              {riderArrivedCount > 0 && `${riderArrivedCount} order(s) have a rider arrived for pickup. `}
              {delayedCount > 0 && `${delayedCount} order(s) currently have a reported preparation delay.`}
            </span>
          </div>
        )}

        {tab === "INBOX" && (
          <div style={{ display: "grid", gap: 14 }}>
            {/* Filters */}
            <div style={{ display: "flex", justifyContent: "space-between", alignItems: "center", flexWrap: "wrap", gap: 10 }}>
              <div style={{ display: "flex", gap: 6, flexWrap: "wrap" }}>
                {(
                  [
                    { id: "ALL_ACTIVE", label: `All Active (${activeOrders.length})` },
                    { id: "AWAITING_ACCEPTANCE", label: `Awaiting (${awaitingCount})` },
                    { id: "SCHEDULED_HOLD", label: `Hold (${holdCount})` },
                    { id: "PREPARING", label: `Kitchen (${readyToPrepCount + preparingCount})` },
                    { id: "READY_FOR_PICKUP", label: `Ready (${readyPickupCount})` }
                  ] as const
                ).map((f) => {
                  const selected = orderFilter === f.id;
                  return (
                    <button
                      key={f.id}
                      onClick={() => setOrderFilter(f.id)}
                      style={{
                        border: `1px solid ${selected ? dlsTheme.colors.primary : dlsTheme.colors.borderSecondary}`,
                        background: selected ? dlsTheme.colors.primary : "#fff",
                        color: selected ? "#fff" : dlsTheme.colors.textHigh,
                        padding: "6px 12px",
                        borderRadius: 999,
                        fontSize: 12,
                        fontWeight: 700,
                        cursor: "pointer"
                      }}
                    >
                      {f.label}
                    </button>
                  );
                })}
              </div>

              {uniqueStoreNames.length > 1 && (
                <select
                  value={storeFilter}
                  onChange={(e) => setStoreFilter(e.target.value)}
                  style={{
                    padding: "7px 10px",
                    borderRadius: 10,
                    border: `1px solid ${dlsTheme.colors.borderSecondary}`,
                    background: "#fff",
                    fontSize: 12.5,
                    fontWeight: 700
                  }}
                >
                  <option value="ALL">All Restaurants</option>
                  {uniqueStoreNames.map((name) => (
                    <option key={name} value={name}>
                      {name}
                    </option>
                  ))}
                </select>
              )}
            </div>

            {loadingInitial && orders.length === 0 ? (
              <div style={{ background: "#fff", borderRadius: 16, padding: 36, textAlign: "center", color: dlsTheme.colors.textMed }}>
                Loading merchant orders…
              </div>
            ) : filteredActiveOrders.length === 0 ? (
              <div style={{ background: "#fff", borderRadius: 16, padding: 40, textAlign: "center", color: dlsTheme.colors.textMed }}>
                No active orders matching this filter. Orders placed on Customer Web appear here automatically.
              </div>
            ) : (
              filteredActiveOrders.map((o) => {
                const badge = getStatusBadgeStyle(o.status, Boolean(o.delayReason));
                const isBusy = busyKey === o.merchantOrderId;
                const startCountdown = formatCountdown(o.recommendedStartAt, nowMs);
                const readyCountdown = formatCountdown(o.targetReadyAt, nowMs);
                const pickupRef = o.merchantOrderId.slice(0, 6).toUpperCase();

                return (
                  <div
                    key={o.merchantOrderId}
                    style={{
                      background: dlsTheme.colors.bgPrimary,
                      borderRadius: dlsTheme.radii.md,
                      padding: 18,
                      border: `1px solid ${dlsTheme.colors.borderSecondary}`
                    }}
                  >
                    <div style={{ display: "flex", justifyContent: "space-between", alignItems: "center", marginBottom: 10, gap: 10 }}>
                      <div>
                        <strong style={{ fontSize: 16 }}>{o.merchantName}</strong>{" "}
                        <span style={{ color: dlsTheme.colors.textMed, fontSize: 12.5 }}>
                          · Merchant #{o.merchantOrderId.slice(0, 8)} · Parent #{o.parentOrderId.slice(0, 8)} · ₹
                          {(o.subtotalMinor / 100).toFixed(2)}
                        </span>
                      </div>
                      <span
                        style={{
                          background: badge.bg,
                          color: badge.color,
                          padding: "4px 10px",
                          borderRadius: 999,
                          fontSize: 11.5,
                          fontWeight: 800,
                          whiteSpace: "nowrap"
                        }}
                      >
                        {badge.label}
                      </span>
                    </div>

                    {/* Kitchen Scheduling & Countdown */}
                    {(o.recommendedStartAt || o.targetReadyAt || o.delayReason) && (
                      <div
                        style={{
                          background: o.status === "SCHEDULED_HOLD" ? "#eef2ff" : dlsTheme.colors.bgSecondary,
                          padding: "10px 12px",
                          borderRadius: 10,
                          marginBottom: 10,
                          fontSize: 12.5,
                          display: "flex",
                          flexWrap: "wrap",
                          justifyContent: "space-between",
                          gap: 8
                        }}
                      >
                        <div style={{ display: "flex", alignItems: "center", gap: 6, fontWeight: 700, color: o.status === "SCHEDULED_HOLD" ? "#4338ca" : dlsTheme.colors.textHigh }}>
                          <Clock size={14} />
                          <span>
                            {o.status === "SCHEDULED_HOLD"
                              ? `Scheduled Hold · Start prep ${startCountdown ?? ""}`
                              : `Prep Target · Ready ${readyCountdown ?? ""}`}
                          </span>
                        </div>
                        <div style={{ color: dlsTheme.colors.textMed, fontSize: 12 }}>
                          {o.recommendedStartAt && `Start: ${new Date(o.recommendedStartAt).toLocaleTimeString()} `}
                          {o.targetReadyAt && `· Target Ready: ${new Date(o.targetReadyAt).toLocaleTimeString()}`}
                        </div>
                        {o.delayReason && (
                          <div style={{ width: "100%", color: dlsTheme.colors.highlight, fontWeight: 700, fontSize: 12 }}>
                            Delay reported: {o.delayReason}
                          </div>
                        )}
                      </div>
                    )}

                    {/* Rider Coordination */}
                    {o.riderName && (
                      <div
                        style={{
                          background: o.riderStopStatus === "ARRIVED" ? dlsTheme.colors.positiveSub : dlsTheme.colors.bgSecondary,
                          color: o.riderStopStatus === "ARRIVED" ? dlsTheme.colors.positive : dlsTheme.colors.textHigh,
                          padding: "8px 12px",
                          borderRadius: 10,
                          marginBottom: 10,
                          fontSize: 12.5,
                          fontWeight: 700,
                          display: "flex",
                          justifyContent: "space-between",
                          alignItems: "center",
                          gap: 8
                        }}
                      >
                        <span style={{ display: "inline-flex", alignItems: "center", gap: 6 }}>
                          <Bike size={15} /> Rider: {o.riderName} · Pickup Ref #{pickupRef}
                        </span>
                        <span>
                          {o.riderStopStatus === "ARRIVED"
                            ? "ARRIVED FOR PICKUP"
                            : o.riderStopStatus === "COMPLETED"
                              ? "PICKED UP"
                              : o.riderAssignmentStatus}
                        </span>
                      </div>
                    )}

                    <ul style={{ margin: "0 0 14px 18px", padding: 0, fontSize: 14 }}>
                      {o.items.map((item, idx) => (
                        <li key={idx}>
                          {item.title} × {item.quantity}
                        </li>
                      ))}
                    </ul>

                    {/* Primary Actions */}
                    <div style={{ display: "flex", gap: 8, flexWrap: "wrap" }}>
                      {o.status === "AWAITING_ACCEPTANCE" && (
                        <>
                          <button
                            disabled={isBusy}
                            onClick={() => onAccept(o.parentOrderId, o.merchantOrderId)}
                            style={{
                              background: dlsTheme.colors.positive,
                              color: "#fff",
                              border: "none",
                              borderRadius: 10,
                              padding: "8px 14px",
                              fontWeight: 800,
                              display: "inline-flex",
                              alignItems: "center",
                              gap: 6,
                              cursor: "pointer"
                            }}
                          >
                            <CheckCircle2 size={15} /> {isBusy ? "Saving…" : "Accept Order"}
                          </button>
                          <button
                            disabled={isBusy}
                            onClick={() => {
                              setRejectingId(rejectingId === o.merchantOrderId ? null : o.merchantOrderId);
                              setDelayingId(null);
                            }}
                            style={{
                              background: "#fff",
                              color: dlsTheme.colors.negativeError,
                              border: `1px solid ${dlsTheme.colors.negativeError}`,
                              borderRadius: 10,
                              padding: "8px 14px",
                              fontWeight: 700,
                              display: "inline-flex",
                              alignItems: "center",
                              gap: 6,
                              cursor: "pointer"
                            }}
                          >
                            <XCircle size={15} /> Reject
                          </button>
                        </>
                      )}

                      {o.status === "READY_TO_PREP" && (
                        <button
                          disabled={isBusy}
                          onClick={() => onUpdateStatus(o.parentOrderId, o.merchantOrderId, "PREPARING")}
                          style={{
                            background: dlsTheme.colors.primary,
                            color: "#fff",
                            border: "none",
                            borderRadius: 10,
                            padding: "8px 14px",
                            fontWeight: 800,
                            cursor: "pointer"
                          }}
                        >
                          {isBusy ? "Updating…" : "Start Preparing"}
                        </button>
                      )}

                      {(o.status === "PREPARING" || o.status === "PACKING") && (
                        <button
                          disabled={isBusy}
                          onClick={() => onUpdateStatus(o.parentOrderId, o.merchantOrderId, "READY_FOR_PICKUP")}
                          style={{
                            background: dlsTheme.colors.positive,
                            color: "#fff",
                            border: "none",
                            borderRadius: 10,
                            padding: "8px 14px",
                            fontWeight: 800,
                            cursor: "pointer"
                          }}
                        >
                          {isBusy ? "Updating…" : "Mark Ready for Pickup"}
                        </button>
                      )}

                      {(o.status === "READY_TO_PREP" || o.status === "PREPARING" || o.status === "PACKING") && (
                        <button
                          disabled={isBusy}
                          onClick={() => {
                            setDelayingId(delayingId === o.merchantOrderId ? null : o.merchantOrderId);
                            setRejectingId(null);
                          }}
                          style={{
                            background: "#fff",
                            color: dlsTheme.colors.highlight,
                            border: `1px solid ${dlsTheme.colors.warning}`,
                            borderRadius: 10,
                            padding: "8px 12px",
                            fontWeight: 700,
                            display: "inline-flex",
                            alignItems: "center",
                            gap: 5,
                            cursor: "pointer"
                          }}
                        >
                          <Timer size={14} /> Report Delay
                        </button>
                      )}

                      {(o.status === "PREPARING" || o.status === "PACKING" || o.status === "READY_FOR_PICKUP") &&
                        (!o.riderAssignmentStatus ||
                          ["TIMED_OUT", "REJECTED", "EXPIRED", "CANCELLED"].includes(o.riderAssignmentStatus)) && (
                        <div style={{ display: "inline-flex", gap: 6, alignItems: "center", flexWrap: "wrap" }}>
                          <select
                            value={selectedRiderByOrder[o.parentOrderId] ?? ""}
                            onChange={(e) =>
                              setSelectedRiderByOrder((prev) => ({
                                ...prev,
                                [o.parentOrderId]: e.target.value
                              }))
                            }
                            style={{
                              padding: "7px 10px",
                              borderRadius: 10,
                              border: `1px solid ${dlsTheme.colors.borderSecondary}`,
                              fontSize: 12.5,
                              fontWeight: 700
                            }}
                          >
                            <option value="">Auto-assign nearest online rider</option>
                            {riders
                              .filter((r) => r.isOnline)
                              .map((r) => (
                                <option key={r.id} value={r.id}>
                                  {r.name} (Online)
                                </option>
                              ))}
                          </select>
                          <button
                            type="button"
                            disabled={isBusy || busyKey === `assign-${o.parentOrderId}`}
                            onClick={() =>
                              void onAssignRider(
                                o.parentOrderId,
                                selectedRiderByOrder[o.parentOrderId] || undefined
                              )
                            }
                            style={{
                              background: "#2563eb",
                              color: "#fff",
                              border: "none",
                              borderRadius: 10,
                              padding: "8px 14px",
                              fontWeight: 800,
                              display: "inline-flex",
                              alignItems: "center",
                              gap: 6,
                              cursor: "pointer"
                            }}
                          >
                            <Bike size={15} />{" "}
                            {busyKey === `assign-${o.parentOrderId}` ? "Assigning…" : "Assign Rider"}
                          </button>
                        </div>
                      )}

                      {o.status === "READY_FOR_PICKUP" && o.riderName && (
                        <button
                          disabled={isBusy}
                          onClick={() => onConfirmHandoff(o.parentOrderId, o.merchantOrderId)}
                          style={{
                            background: "#02060c",
                            color: "#fff",
                            border: "none",
                            borderRadius: 10,
                            padding: "8px 14px",
                            fontWeight: 800,
                            display: "inline-flex",
                            alignItems: "center",
                            gap: 6,
                            cursor: "pointer"
                          }}
                        >
                          <PackageCheck size={15} /> Confirm Handoff to Rider
                        </button>
                      )}
                    </div>

                    {/* Reject Reason Form */}
                    {rejectingId === o.merchantOrderId && (
                      <div
                        style={{
                          marginTop: 12,
                          padding: 12,
                          borderRadius: 10,
                          background: dlsTheme.colors.negativeSub,
                          display: "flex",
                          gap: 8,
                          alignItems: "center",
                          flexWrap: "wrap"
                        }}
                      >
                        <select
                          value={rejectReason}
                          onChange={(e) => setRejectReason(e.target.value)}
                          style={{ padding: "7px 10px", borderRadius: 8, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 12.5 }}
                        >
                          {REJECT_REASONS.map((r) => (
                            <option key={r} value={r}>
                              {r}
                            </option>
                          ))}
                        </select>
                        <button
                          disabled={isBusy}
                          onClick={() => {
                            onReject(o.parentOrderId, o.merchantOrderId, rejectReason);
                            setRejectingId(null);
                          }}
                          style={{
                            background: dlsTheme.colors.negativeError,
                            color: "#fff",
                            border: "none",
                            borderRadius: 8,
                            padding: "7px 12px",
                            fontWeight: 800,
                            fontSize: 12.5,
                            cursor: "pointer"
                          }}
                        >
                          Confirm Reject
                        </button>
                      </div>
                    )}

                    {/* Delay Reporting Form */}
                    {delayingId === o.merchantOrderId && (
                      <div
                        style={{
                          marginTop: 12,
                          padding: 12,
                          borderRadius: 10,
                          background: dlsTheme.colors.highlightSub,
                          display: "flex",
                          gap: 8,
                          alignItems: "center",
                          flexWrap: "wrap"
                        }}
                      >
                        <select
                          value={delayReason}
                          onChange={(e) => setDelayReason(e.target.value)}
                          style={{ padding: "7px 10px", borderRadius: 8, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 12.5 }}
                        >
                          {DELAY_REASONS.map((r) => (
                            <option key={r} value={r}>
                              {r}
                            </option>
                          ))}
                        </select>
                        <select
                          value={delayMinutes}
                          onChange={(e) => setDelayMinutes(Number(e.target.value))}
                          style={{ padding: "7px 10px", borderRadius: 8, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 12.5 }}
                        >
                          {[5, 10, 15, 20].map((m) => (
                            <option key={m} value={m}>
                              +{m} mins
                            </option>
                          ))}
                        </select>
                        <button
                          disabled={isBusy}
                          onClick={() => {
                            onReportDelay(o.parentOrderId, o.merchantOrderId, delayReason, delayMinutes);
                            setDelayingId(null);
                          }}
                          style={{
                            background: dlsTheme.colors.highlight,
                            color: "#fff",
                            border: "none",
                            borderRadius: 8,
                            padding: "7px 12px",
                            fontWeight: 800,
                            fontSize: 12.5,
                            cursor: "pointer"
                          }}
                        >
                          Submit Delay
                        </button>
                      </div>
                    )}
                  </div>
                );
              })
            )}
          </div>
        )}

        {tab === "MENU" && (
          <div style={{ display: "grid", gap: 16 }}>
            <div
              style={{
                background: "#fff",
                borderRadius: 16,
                padding: "16px 20px",
                display: "flex",
                justifyContent: "space-between",
                alignItems: "center",
                flexWrap: "wrap",
                gap: 12
              }}
            >
              <div>
                <div style={{ fontWeight: 800, fontSize: 17 }}>Your Restaurants & Menus</div>
                <div style={{ fontSize: 13, color: dlsTheme.colors.textMed }}>
                  Register your restaurant, manage store hours, and add dishes with photos, categories & veg/non-veg tags.
                </div>
              </div>
              <button
                type="button"
                onClick={() => {
                  setEditingStoreId(null);
                  setStoreFormError(null);
                  setShowRegisterStore(true);
                }}
                style={{
                  display: "inline-flex",
                  alignItems: "center",
                  gap: 6,
                  background: dlsTheme.colors.primary,
                  color: "#fff",
                  border: "none",
                  borderRadius: 10,
                  padding: "10px 16px",
                  fontWeight: 800,
                  fontSize: 13.5,
                  cursor: "pointer"
                }}
              >
                <Plus size={16} /> Register Restaurant
              </button>
            </div>

            {(() => {
              const selectedStore = expandedStoreId ? stores.find((s) => s.id === expandedStoreId) : undefined;
              if (!selectedStore) {
                return (
                  <div
                    style={{
                      display: "grid",
                      gridTemplateColumns: "repeat(auto-fill, minmax(280px, 1fr))",
                      gap: 14
                    }}
                  >
                    {stores.map((store) => {
                      const stage = getStoreKitchenStage(store);
                      const visual = getStoreVisual(store);
                      return (
                        <div
                          key={store.id}
                          onClick={() => setExpandedStoreId(store.id)}
                          style={{
                            background: "#fff",
                            borderRadius: 16,
                            padding: 14,
                            border: `1.5px solid ${stage ? stage.color + "55" : dlsTheme.colors.borderTertiary}`,
                            cursor: "pointer",
                            display: "flex",
                            gap: 14,
                            alignItems: "stretch",
                            boxShadow: "0 4px 14px rgba(2,6,12,0.05)"
                          }}
                        >
                          <div
                            style={{
                              width: 110,
                              height: 116,
                              borderRadius: 14,
                              background: visual.gradient,
                              position: "relative",
                              flexShrink: 0,
                              overflow: "hidden",
                              boxShadow: "0 4px 12px rgba(0,0,0,0.12)"
                            }}
                          >
                            <img
                              src={visual.photoUrl}
                              alt={store.name}
                              style={{ width: "100%", height: "100%", objectFit: "cover", display: "block" }}
                              onError={(e) => {
                                (e.currentTarget as HTMLImageElement).style.display = "none";
                              }}
                            />
                            {store.offerBadgeText && (
                              <div
                                style={{
                                  position: "absolute",
                                  bottom: 0,
                                  left: 0,
                                  right: 0,
                                  padding: "16px 6px 6px",
                                  background: "linear-gradient(to top, rgba(2,6,12,0.9), transparent)",
                                  color: "#fff",
                                  fontWeight: 800,
                                  fontSize: 10.5,
                                  lineHeight: 1.15
                                }}
                              >
                                {store.offerBadgeText}
                              </div>
                            )}
                          </div>

                          <div style={{ flex: 1, minWidth: 0, display: "flex", flexDirection: "column", justifyContent: "space-between" }}>
                            <div>
                              <div style={{ display: "flex", justifyContent: "space-between", alignItems: "flex-start", gap: 6 }}>
                                <div
                                  style={{
                                    fontWeight: 800,
                                    fontSize: 15.5,
                                    color: dlsTheme.colors.textHighest,
                                    whiteSpace: "nowrap",
                                    overflow: "hidden",
                                    textOverflow: "ellipsis"
                                  }}
                                >
                                  {store.name}
                                </div>
                                {stage ? (
                                  <span
                                    style={{
                                      display: "inline-flex",
                                      alignItems: "center",
                                      gap: 5,
                                      background: stage.bg,
                                      color: stage.color,
                                      padding: "3px 8px",
                                      borderRadius: 999,
                                      fontSize: 10.5,
                                      fontWeight: 800,
                                      flexShrink: 0
                                    }}
                                  >
                                    <span
                                      style={{
                                        width: 7,
                                        height: 7,
                                        borderRadius: "50%",
                                        background: stage.color,
                                        animation: "icBlinkDot 1s ease-in-out infinite"
                                      }}
                                    />
                                    {stage.shortLabel}
                                  </span>
                                ) : (
                                  <span
                                    style={{
                                      fontSize: 10.5,
                                      fontWeight: 800,
                                      padding: "2px 8px",
                                      borderRadius: 999,
                                      background: store.isOpen ? dlsTheme.colors.positiveSub : dlsTheme.colors.negativeSub,
                                      color: store.isOpen ? dlsTheme.colors.positive : dlsTheme.colors.negativeError,
                                      flexShrink: 0
                                    }}
                                  >
                                    {store.isOpen ? "Online" : "Offline"}
                                  </span>
                                )}
                              </div>
                              <div style={{ display: "flex", alignItems: "center", gap: 5, marginTop: 4, fontSize: 12, fontWeight: 700 }}>
                                <span
                                  style={{
                                    width: 16,
                                    height: 16,
                                    borderRadius: "50%",
                                    background: dlsTheme.colors.positive,
                                    color: "#fff",
                                    display: "inline-flex",
                                    alignItems: "center",
                                    justifyContent: "center"
                                  }}
                                >
                                  <Star size={9} fill="#fff" stroke="#fff" />
                                </span>
                                <span>
                                  4.6 • {Math.round((store.baselinePrepSec ?? 900) / 60)} mins prep
                                </span>
                              </div>
                              <div style={{ fontSize: 12, color: dlsTheme.colors.textMed, marginTop: 3, whiteSpace: "nowrap", overflow: "hidden", textOverflow: "ellipsis" }}>
                                {(store.cuisines ?? ["Indian"]).join(", ")}
                              </div>
                              <div style={{ fontSize: 11.5, color: dlsTheme.colors.textMed, marginTop: 2 }}>
                                {store.area}{store.city ? `, ${store.city}` : ""}
                              </div>
                            </div>

                            <div style={{ display: "flex", justifyContent: "space-between", alignItems: "center", marginTop: 8 }}>
                              <span style={{ color: dlsTheme.colors.textMed, fontWeight: 700, fontSize: 11.5 }}>
                                {store.items.length} {store.items.length === 1 ? "dish" : "dishes"}
                                {stage ? ` · ${stage.count} active` : ""}
                              </span>
                              <span style={{ color: dlsTheme.colors.primary, fontWeight: 800, fontSize: 11.5 }}>
                                Open Menu →
                              </span>
                            </div>
                          </div>
                        </div>
                      );
                    })}
                  </div>
                );
              }

              const store = selectedStore;
              const storeBusy = busyKey === store.id;
              const stage = getStoreKitchenStage(store);
              return (
                <div key={store.id} style={{ background: "#fff", borderRadius: 16, overflow: "hidden", border: `1px solid ${dlsTheme.colors.borderTertiary}` }}>
                  {/* Top Live Kitchen Status Bar (Red / Yellow / Green) */}
                  <div
                    style={{
                      background: stage ? stage.barBg : dlsTheme.colors.bgSecondary,
                      color: stage ? (stage.shortLabel === "Preparing" ? "#422006" : "#fff") : dlsTheme.colors.textMed,
                      padding: "10px 18px",
                      display: "flex",
                      justifyContent: "space-between",
                      alignItems: "center",
                      flexWrap: "wrap",
                      gap: 8,
                      fontWeight: 800,
                      fontSize: 13
                    }}
                  >
                    <div style={{ display: "inline-flex", alignItems: "center", gap: 8 }}>
                      {stage && (
                        <span
                          style={{
                            width: 9,
                            height: 9,
                            borderRadius: "50%",
                            background: stage.shortLabel === "Preparing" ? "#713f12" : "#fff",
                            animation: "icBlinkDot 1s ease-in-out infinite"
                          }}
                        />
                      )}
                      <span>
                        {stage ? `${stage.label} (${stage.count} active order${stage.count > 1 ? "s" : ""})` : "No Active Kitchen Orders"}
                      </span>
                    </div>
                    <div style={{ display: "flex", gap: 8, alignItems: "center" }}>
                      {stage && (
                        <button
                          type="button"
                          onClick={() => {
                            setStoreFilter(store.name);
                            setTab("INBOX");
                          }}
                          style={{
                            border: "none",
                            background: "rgba(255,255,255,0.22)",
                            color: stage.shortLabel === "Preparing" ? "#422006" : "#fff",
                            borderRadius: 8,
                            padding: "4px 10px",
                            fontSize: 11.5,
                            fontWeight: 800,
                            cursor: "pointer"
                          }}
                        >
                          Manage Orders →
                        </button>
                      )}
                      <button
                        type="button"
                        onClick={() => setExpandedStoreId(null)}
                        style={{
                          border: "none",
                          background: "rgba(0,0,0,0.16)",
                          color: stage ? (stage.shortLabel === "Preparing" ? "#422006" : "#fff") : dlsTheme.colors.textHigh,
                          borderRadius: 8,
                          padding: "4px 10px",
                          fontSize: 11.5,
                          fontWeight: 800,
                          cursor: "pointer"
                        }}
                      >
                        ← All Restaurants
                      </button>
                    </div>
                  </div>

                  <div style={{ padding: 18 }}>
                  <div
                    style={{
                      display: "flex",
                      justifyContent: "space-between",
                      alignItems: "center",
                      marginBottom: 14,
                      flexWrap: "wrap",
                      gap: 10
                    }}
                  >
                    <div style={{ display: "flex", alignItems: "center", gap: 12 }}>
                      <img
                        src={getStoreVisual(store).photoUrl}
                        alt={store.name}
                        style={{
                          width: 36,
                          height: 36,
                          borderRadius: 9,
                          objectFit: "cover",
                          flexShrink: 0,
                          border: `1px solid ${dlsTheme.colors.borderTertiary}`
                        }}
                      />
                      <div>
                        <div style={{ display: "flex", alignItems: "center", gap: 8, flexWrap: "wrap" }}>
                          <span style={{ fontWeight: 800, fontSize: 17 }}>{store.name}</span>
                          {store.isVegOnly && (
                            <span
                              style={{
                                fontSize: 11,
                                fontWeight: 800,
                                padding: "2px 8px",
                                borderRadius: 999,
                                background: dlsTheme.colors.positiveSub,
                                color: dlsTheme.colors.positive
                              }}
                            >
                              PURE VEG
                            </span>
                          )}
                          {store.offerBadgeText && (
                            <span
                              style={{
                                fontSize: 11,
                                fontWeight: 800,
                                padding: "2px 8px",
                                borderRadius: 999,
                                background: dlsTheme.colors.primarySub,
                                color: dlsTheme.colors.primary
                              }}
                            >
                              {store.offerBadgeText}
                            </span>
                          )}
                        </div>
                        <div style={{ fontSize: 13, color: dlsTheme.colors.textMed, marginTop: 2 }}>
                          {store.area}
                          {store.city ? `, ${store.city}` : ""} ·{" "}
                          {store.cuisines?.length ? `${store.cuisines.join(", ")} · ` : ""}
                          Busy prep boost: +{Math.round(store.busyPrepBoostSec / 60)}m · {store.items.length} dishes
                        </div>
                      </div>
                    </div>
                    <div style={{ display: "flex", gap: 8, alignItems: "center", flexWrap: "wrap" }}>
                      <button
                        type="button"
                        onClick={() => {
                          setEditingDishId(null);
                          setDishFormError(null);
                          setDishName("");
                          setDishPrice("");
                          setDishPackaging("15");
                          setDishCategory("Recommended");
                          setDishCustomCategory("");
                          setDishDietary(store.isVegOnly ? "VEG" : "NON_VEG");
                          setDishHolding("STANDARD");
                          setDishDescription("");
                          setDishImageUrl("");
                          setDishRecommended(true);
                          setDishBestseller(false);
                          setDishInStock(true);
                          setDishVariants([]);
                          setDishAddons([]);
                          setAddDishStore(store);
                        }}
                        style={{
                          display: "inline-flex",
                          alignItems: "center",
                          gap: 5,
                          background: dlsTheme.colors.primarySub,
                          color: dlsTheme.colors.primary,
                          border: `1px solid ${dlsTheme.colors.primary}`,
                          borderRadius: 10,
                          padding: "7px 12px",
                          fontWeight: 800,
                          fontSize: 12.5,
                          cursor: "pointer"
                        }}
                      >
                        <Plus size={14} /> Add Dish
                      </button>
                      <button
                        type="button"
                        onClick={() => {
                          setEditingStoreId(store.id);
                          setStoreName(store.name);
                          setStoreCity(store.city ?? "Bengaluru");
                          setStoreArea(store.area);
                          setStoreAddress(store.address ?? "");
                          setStoreCuisines((store.cuisines ?? []).join(", "));
                          setStoreCostForTwo(String(Math.round((store.costForTwoMinor ?? 40000) / 100)));
                          setStorePrepMinutes(String(Math.round((store.baselinePrepSec ?? 900) / 60)));
                          setStoreIsVegOnly(Boolean(store.isVegOnly));
                          setStoreOfferBadge(store.offerBadgeText ?? "");
                          setStoreImageUrl(store.imageUrl ?? "");
                          setStoreFormError(null);
                          setShowRegisterStore(true);
                        }}
                        style={{
                          display: "inline-flex",
                          alignItems: "center",
                          gap: 4,
                          background: "#fff",
                          color: dlsTheme.colors.textHigh,
                          border: `1px solid ${dlsTheme.colors.borderSecondary}`,
                          borderRadius: 10,
                          padding: "7px 10px",
                          fontWeight: 700,
                          fontSize: 12.5,
                          cursor: "pointer"
                        }}
                        title="Edit restaurant"
                      >
                        <Pencil size={13} /> Edit
                      </button>
                      <button
                        type="button"
                        disabled={storeBusy}
                        onClick={() => {
                          if (window.confirm(`Delete restaurant "${store.name}" and all its dishes?`)) {
                            void onDeleteStore(store.id);
                          }
                        }}
                        style={{
                          display: "inline-flex",
                          alignItems: "center",
                          gap: 4,
                          background: "#fff",
                          color: dlsTheme.colors.negativeError,
                          border: `1px solid ${dlsTheme.colors.negativeError}`,
                          borderRadius: 10,
                          padding: "7px 10px",
                          fontWeight: 700,
                          fontSize: 12.5,
                          cursor: "pointer"
                        }}
                        title="Delete restaurant"
                      >
                        <Trash2 size={13} />
                      </button>
                      <select
                        disabled={storeBusy}
                        value={store.busyPrepBoostSec}
                        onChange={(e) => onToggleStoreOpen(store.id, store.isOpen, Number(e.target.value))}
                        style={{
                          padding: "7px 10px",
                          borderRadius: 10,
                          border: `1px solid ${dlsTheme.colors.borderSecondary}`,
                          fontSize: 12.5,
                          fontWeight: 700
                        }}
                      >
                        <option value={0}>Normal Prep (+0m)</option>
                        <option value={300}>Busy (+5m)</option>
                        <option value={600}>Very Busy (+10m)</option>
                        <option value={900}>Peak Load (+15m)</option>
                      </select>
                      <button
                        disabled={storeBusy}
                        onClick={() => onToggleStoreOpen(store.id, !store.isOpen, store.busyPrepBoostSec)}
                        style={{
                          display: "inline-flex",
                          alignItems: "center",
                          gap: 6,
                          background: store.isOpen ? dlsTheme.colors.positiveSub : dlsTheme.colors.negativeSub,
                          color: store.isOpen ? dlsTheme.colors.positive : dlsTheme.colors.negativeError,
                          border: "none",
                          borderRadius: 10,
                          padding: "8px 12px",
                          fontWeight: 800,
                          fontSize: 12.5,
                          cursor: "pointer"
                        }}
                      >
                        <Power size={14} /> {store.isOpen ? "Store Online" : "Store Offline"}
                      </button>
                    </div>
                  </div>

                  {store.items.length === 0 ? (
                    <div
                      style={{
                        padding: "18px 14px",
                        borderRadius: 12,
                        background: dlsTheme.colors.bgSecondary,
                        color: dlsTheme.colors.textMed,
                        fontSize: 13.5,
                        display: "flex",
                        justifyContent: "space-between",
                        alignItems: "center"
                      }}
                    >
                      <span>No dishes added yet. Add your first dish to start receiving orders.</span>
                    </div>
                  ) : (
                    store.items.map((item) => {
                      const itemBusy = busyKey === item.id;
                      const dotColor =
                        item.dietaryTag === "VEG"
                          ? "#16a34a"
                          : item.dietaryTag === "EGG"
                            ? "#ca8a04"
                            : "#dc2626";
                      return (
                        <div
                          key={item.id}
                          style={{
                            display: "flex",
                            justifyContent: "space-between",
                            alignItems: "center",
                            gap: 12,
                            padding: "12px 0",
                            borderTop: `1px solid ${dlsTheme.colors.borderTertiary}`
                          }}
                        >
                          <div style={{ display: "flex", alignItems: "center", gap: 12, minWidth: 0 }}>
                            <div
                              style={{
                                width: 52,
                                height: 52,
                                borderRadius: 10,
                                background: dlsTheme.colors.bgSecondary,
                                overflow: "hidden",
                                flexShrink: 0,
                                display: "flex",
                                alignItems: "center",
                                justifyContent: "center"
                              }}
                            >
                              {<img
                                src={getDishPhoto(item)}
                                alt={item.name}
                                onError={(e) => {
                                  e.currentTarget.style.display = "none";
                                }}
                                style={{ width: "100%", height: "100%", objectFit: "cover", display: "block" }}
                              />}
                            </div>
                            <div style={{ minWidth: 0 }}>
                              <div style={{ display: "flex", alignItems: "center", gap: 6, flexWrap: "wrap" }}>
                                <span
                                  style={{
                                    width: 12,
                                    height: 12,
                                    borderRadius: 3,
                                    border: `1.5px solid ${dotColor}`,
                                    display: "inline-flex",
                                    alignItems: "center",
                                    justifyContent: "center",
                                    flexShrink: 0
                                  }}
                                >
                                  <span
                                    style={{
                                      width: 6,
                                      height: 6,
                                      borderRadius: 99,
                                      background: dotColor
                                    }}
                                  />
                                </span>
                                <span style={{ fontWeight: 700, fontSize: 14 }}>{item.name}</span>
                                {item.categoryName && (
                                  <span
                                    style={{
                                      fontSize: 11,
                                      fontWeight: 700,
                                      padding: "2px 7px",
                                      borderRadius: 6,
                                      background: dlsTheme.colors.bgSecondary,
                                      color: dlsTheme.colors.textMed
                                    }}
                                  >
                                    {item.categoryName}
                                  </span>
                                )}
                                {item.isBestseller && (
                                  <span
                                    style={{
                                      fontSize: 10.5,
                                      fontWeight: 800,
                                      padding: "2px 6px",
                                      borderRadius: 6,
                                      background: dlsTheme.colors.primarySub,
                                      color: dlsTheme.colors.primary
                                    }}
                                  >
                                    Bestseller
                                  </span>
                                )}
                              </div>
                              <div style={{ fontSize: 12.5, color: dlsTheme.colors.textMed, marginTop: 2 }}>
                                ₹{(item.basePriceMinor / 100).toFixed(0)}
                                {item.packagingMinor ? ` (+₹${(item.packagingMinor / 100).toFixed(0)} pkg)` : ""}
                                {" · "}
                                {item.dietaryTag.replace("_", "-")}
                                {item.description ? ` · ${item.description}` : ""}
                              </div>
                            </div>
                          </div>
                          <div style={{ display: "flex", gap: 6, alignItems: "center", flexShrink: 0 }}>
                            <button
                              type="button"
                              onClick={() => {
                                setEditingDishId(item.id);
                                setDishFormError(null);
                                setDishName(item.name);
                                setDishPrice(String(item.basePriceMinor / 100));
                                setDishPackaging(String((item.packagingMinor ?? 0) / 100));
                                const presetCats = ["Recommended", "Starters", "Main Course", "Biryani", "Breads", "Desserts", "Beverages"];
                                const cat = item.categoryName ?? "Recommended";
                                if (presetCats.includes(cat)) {
                                  setDishCategory(cat);
                                  setDishCustomCategory("");
                                } else {
                                  setDishCategory("__CUSTOM__");
                                  setDishCustomCategory(cat);
                                }
                                setDishDietary((item.dietaryTag as "VEG" | "NON_VEG" | "EGG") ?? "VEG");
                                setDishHolding((item.holdingPolicyClass as "STANDARD" | "HIGH_HOLD" | "PREP_SENSITIVE") ?? "STANDARD");
                                setDishDescription(item.description ?? "");
                                setDishImageUrl(item.imageUrl ?? "");
                                setDishRecommended(Boolean(item.isRecommended));
                                setDishBestseller(Boolean(item.isBestseller));
                                setDishInStock(item.inStock);
                                setDishVariants([]);
                                setDishAddons([]);
                                setAddDishStore(store);
                              }}
                              style={{
                                background: "#fff",
                                color: dlsTheme.colors.textHigh,
                                border: `1px solid ${dlsTheme.colors.borderSecondary}`,
                                borderRadius: 8,
                                padding: "6px 8px",
                                cursor: "pointer"
                              }}
                              title="Edit dish"
                            >
                              <Pencil size={13} />
                            </button>
                            <button
                              type="button"
                              disabled={itemBusy}
                              onClick={() => {
                                if (window.confirm(`Delete dish "${item.name}"?`)) {
                                  void onDeleteDish(store.id, item.id);
                                }
                              }}
                              style={{
                                background: "#fff",
                                color: dlsTheme.colors.negativeError,
                                border: `1px solid ${dlsTheme.colors.negativeError}`,
                                borderRadius: 8,
                                padding: "6px 8px",
                                cursor: "pointer"
                              }}
                              title="Delete dish"
                            >
                              <Trash2 size={13} />
                            </button>
                            <button
                              disabled={itemBusy}
                              onClick={() => onToggleItemStock(item.id, !item.inStock)}
                              style={{
                                background: item.inStock ? "#fff" : dlsTheme.colors.negativeSub,
                                color: item.inStock ? dlsTheme.colors.positive : dlsTheme.colors.negativeError,
                                border: `1px solid ${item.inStock ? dlsTheme.colors.positive : dlsTheme.colors.negativeError}`,
                                borderRadius: 8,
                                padding: "6px 12px",
                                fontWeight: 700,
                                fontSize: 12.5,
                                cursor: "pointer",
                                flexShrink: 0
                              }}
                            >
                              {item.inStock ? "In Stock" : "Out of Stock"}
                            </button>
                          </div>
                        </div>
                      );
                    })
                  )}
                  </div>
                </div>
              );
            })()}
          </div>
        )}

        {tab === "PAYOUTS" && (
          <div style={{ display: "grid", gap: 16 }}>
            <div style={{ background: "#fff", borderRadius: 16, padding: 18 }}>
              <div style={{ display: "flex", justifyContent: "space-between", alignItems: "center", marginBottom: 12 }}>
                <h3 style={{ margin: 0 }}>Merchant Payout Settlements</h3>
                <div style={{ fontWeight: 800, fontSize: 16, color: dlsTheme.colors.positive }}>
                  Net Settled: ₹{(totalNetPayoutMinor / 100).toFixed(2)}
                </div>
              </div>
              {payouts.length === 0 ? (
                <div style={{ color: dlsTheme.colors.textMed, fontSize: 14 }}>
                  No settled orders yet. Complete a delivery to see net merchant payouts.
                </div>
              ) : (
                <table style={{ width: "100%", borderCollapse: "collapse", fontSize: 14 }}>
                  <thead>
                    <tr style={{ textAlign: "left", color: dlsTheme.colors.textMed }}>
                      <th style={{ padding: "8px 0" }}>Merchant Order</th>
                      <th>Gross</th>
                      <th>Commission</th>
                      <th>Net Payout</th>
                      <th>Status</th>
                    </tr>
                  </thead>
                  <tbody>
                    {payouts.map((p) => (
                      <tr key={p.id} style={{ borderTop: `1px solid ${dlsTheme.colors.borderTertiary}` }}>
                        <td style={{ padding: "10px 0" }}>#{p.merchantOrderId.slice(0, 8)}</td>
                        <td>₹{(p.grossMinor / 100).toFixed(2)}</td>
                        <td>-₹{(p.commissionMinor / 100).toFixed(2)}</td>
                        <td style={{ fontWeight: 800, color: dlsTheme.colors.positive }}>
                          ₹{(p.netPayoutMinor / 100).toFixed(2)}
                        </td>
                        <td>{p.status}</td>
                      </tr>
                    ))}
                  </tbody>
                </table>
              )}
            </div>

            <div style={{ background: "#fff", borderRadius: 16, padding: 18 }}>
              <div style={{ display: "flex", justifyContent: "space-between", alignItems: "center", marginBottom: 12, flexWrap: "wrap", gap: 8 }}>
                <h3 style={{ margin: 0 }}>Order History ({filteredHistoryOrders.length})</h3>
                <div style={{ display: "flex", gap: 6, flexWrap: "wrap" }}>
                  {(["ALL", "COMPLETED", "PICKED_UP", "REJECTED", "CANCELLED"] as const).map((hf) => (
                    <button
                      key={hf}
                      onClick={() => setHistoryFilter(hf)}
                      style={{
                        border: `1px solid ${historyFilter === hf ? dlsTheme.colors.primary : dlsTheme.colors.borderSecondary}`,
                        background: historyFilter === hf ? dlsTheme.colors.primary : "#fff",
                        color: historyFilter === hf ? "#fff" : dlsTheme.colors.textHigh,
                        padding: "5px 10px",
                        borderRadius: 999,
                        fontSize: 11.5,
                        fontWeight: 700,
                        cursor: "pointer"
                      }}
                    >
                      {hf.replace(/_/g, " ")}
                    </button>
                  ))}
                </div>
              </div>
              {filteredHistoryOrders.length === 0 ? (
                <div style={{ color: dlsTheme.colors.textMed, fontSize: 14 }}>No historical orders matching this filter.</div>
              ) : (
                filteredHistoryOrders.map((o) => {
                  const badge = getStatusBadgeStyle(o.status, false);
                  return (
                    <div
                      key={o.merchantOrderId}
                      style={{
                        display: "flex",
                        justifyContent: "space-between",
                        alignItems: "center",
                        padding: "10px 0",
                        borderTop: `1px solid ${dlsTheme.colors.borderTertiary}`
                      }}
                    >
                      <div>
                        <div style={{ fontWeight: 700, fontSize: 14 }}>
                          {o.merchantName} · #{o.merchantOrderId.slice(0, 8)}
                        </div>
                        <div style={{ fontSize: 12, color: dlsTheme.colors.textMed }}>
                          {o.items.map((i) => `${i.title} × ${i.quantity}`).join(", ")} · ₹{(o.subtotalMinor / 100).toFixed(2)}
                        </div>
                      </div>
                      <span
                        style={{
                          background: badge.bg,
                          color: badge.color,
                          padding: "4px 10px",
                          borderRadius: 999,
                          fontSize: 11,
                          fontWeight: 800
                        }}
                      >
                        {badge.label}
                      </span>
                    </div>
                  );
                })
              )}
            </div>
          </div>
        )}
      </main>

      {/* Register Restaurant Modal */}
      {showRegisterStore && (
        <div
          style={{
            position: "fixed",
            inset: 0,
            background: "rgba(2, 6, 12, 0.55)",
            display: "flex",
            alignItems: "center",
            justifyContent: "center",
            padding: 16,
            zIndex: 1000
          }}
        >
          <div
            style={{
              width: "100%",
              maxWidth: 520,
              maxHeight: "90vh",
              overflowY: "auto",
              background: "#fff",
              borderRadius: 18,
              padding: 24,
              boxShadow: "0 20px 48px rgba(0,0,0,0.25)"
            }}
          >
            <div style={{ display: "flex", justifyContent: "space-between", alignItems: "center", marginBottom: 16 }}>
              <div>
                <h2 style={{ margin: 0, fontSize: 19, fontWeight: 800 }}>
                  {editingStoreId ? "Edit Restaurant" : "Register Your Restaurant"}
                </h2>
                <div style={{ fontSize: 12.5, color: dlsTheme.colors.textMed, marginTop: 2 }}>
                  Your restaurant will immediately appear in Customer discovery and accept orders.
                </div>
              </div>
              <button
                type="button"
                onClick={() => setShowRegisterStore(false)}
                style={{ border: "none", background: "none", cursor: "pointer", padding: 4 }}
              >
                <X size={20} color={dlsTheme.colors.textMed} />
              </button>
            </div>

            {storeFormError && (
              <div
                style={{
                  background: dlsTheme.colors.negativeSub,
                  color: dlsTheme.colors.negativeError,
                  padding: "10px 12px",
                  borderRadius: 10,
                  fontSize: 12.5,
                  fontWeight: 700,
                  marginBottom: 12
                }}
              >
                {storeFormError}
              </div>
            )}

            <form
              onSubmit={async (e) => {
                e.preventDefault();
                if (!storeName.trim() || !storeArea.trim() || !storeAddress.trim()) {
                  setStoreFormError("Restaurant name, area, and address are required.");
                  return;
                }
                setStoreFormError(null);
                const payload: RegisterStoreInput = {
                  name: storeName.trim(),
                  city: storeCity.trim() || "Bengaluru",
                  area: storeArea.trim(),
                  address: storeAddress.trim(),
                  cuisines: storeCuisines
                    .split(",")
                    .map((c) => c.trim())
                    .filter(Boolean),
                  costForTwoRupees: Math.max(50, Number(storeCostForTwo) || 400),
                  baselinePrepMinutes: Math.max(5, Number(storePrepMinutes) || 15),
                  isVegOnly: storeIsVegOnly,
                  offerBadgeText: storeOfferBadge.trim() || undefined,
                  imageUrl: storeImageUrl.trim() || undefined
                };
                if (editingStoreId) {
                  await onUpdateStore(editingStoreId, payload);
                } else {
                  await onRegisterStore(payload);
                }
                setShowRegisterStore(false);
                setEditingStoreId(null);
                setStoreName("");
                setStoreArea("");
                setStoreAddress("");
                setStoreOfferBadge("");
                setStoreImageUrl("");
              }}
              style={{ display: "grid", gap: 12 }}
            >
              <div>
                <label style={{ display: "block", fontSize: 11.5, fontWeight: 800, color: dlsTheme.colors.textMed, marginBottom: 4 }}>
                  RESTAURANT NAME *
                </label>
                <input
                  required
                  value={storeName}
                  onChange={(e) => setStoreName(e.target.value)}
                  placeholder="e.g. Spice Garden Kitchen"
                  style={{ width: "100%", padding: "10px 12px", borderRadius: 10, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 14, boxSizing: "border-box" }}
                />
              </div>

              <div style={{ display: "grid", gridTemplateColumns: "1fr 1fr", gap: 10 }}>
                <div>
                  <label style={{ display: "block", fontSize: 11.5, fontWeight: 800, color: dlsTheme.colors.textMed, marginBottom: 4 }}>
                    AREA / LOCALITY *
                  </label>
                  <input
                    required
                    value={storeArea}
                    onChange={(e) => setStoreArea(e.target.value)}
                    placeholder="e.g. Indiranagar"
                    style={{ width: "100%", padding: "10px 12px", borderRadius: 10, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 14, boxSizing: "border-box" }}
                  />
                </div>
                <div>
                  <label style={{ display: "block", fontSize: 11.5, fontWeight: 800, color: dlsTheme.colors.textMed, marginBottom: 4 }}>
                    CITY
                  </label>
                  <input
                    value={storeCity}
                    onChange={(e) => setStoreCity(e.target.value)}
                    placeholder="Bengaluru"
                    style={{ width: "100%", padding: "10px 12px", borderRadius: 10, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 14, boxSizing: "border-box" }}
                  />
                </div>
              </div>

              <div>
                <label style={{ display: "block", fontSize: 11.5, fontWeight: 800, color: dlsTheme.colors.textMed, marginBottom: 4 }}>
                  FULL ADDRESS *
                </label>
                <input
                  required
                  value={storeAddress}
                  onChange={(e) => setStoreAddress(e.target.value)}
                  placeholder="100 Feet Road, Indiranagar, Bengaluru"
                  style={{ width: "100%", padding: "10px 12px", borderRadius: 10, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 14, boxSizing: "border-box" }}
                />
              </div>

              <div>
                <label style={{ display: "block", fontSize: 11.5, fontWeight: 800, color: dlsTheme.colors.textMed, marginBottom: 4 }}>
                  CUISINES (COMMA SEPARATED)
                </label>
                <input
                  value={storeCuisines}
                  onChange={(e) => setStoreCuisines(e.target.value)}
                  placeholder="North Indian, Biryani, Chinese"
                  style={{ width: "100%", padding: "10px 12px", borderRadius: 10, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 14, boxSizing: "border-box" }}
                />
              </div>

              <div style={{ display: "grid", gridTemplateColumns: "1fr 1fr", gap: 10 }}>
                <div>
                  <label style={{ display: "block", fontSize: 11.5, fontWeight: 800, color: dlsTheme.colors.textMed, marginBottom: 4 }}>
                    COST FOR TWO (₹)
                  </label>
                  <input
                    type="number"
                    min={50}
                    value={storeCostForTwo}
                    onChange={(e) => setStoreCostForTwo(e.target.value)}
                    style={{ width: "100%", padding: "10px 12px", borderRadius: 10, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 14, boxSizing: "border-box" }}
                  />
                </div>
                <div>
                  <label style={{ display: "block", fontSize: 11.5, fontWeight: 800, color: dlsTheme.colors.textMed, marginBottom: 4 }}>
                    AVG PREP TIME (MIN)
                  </label>
                  <input
                    type="number"
                    min={5}
                    max={90}
                    value={storePrepMinutes}
                    onChange={(e) => setStorePrepMinutes(e.target.value)}
                    style={{ width: "100%", padding: "10px 12px", borderRadius: 10, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 14, boxSizing: "border-box" }}
                  />
                </div>
              </div>

              <div style={{ display: "grid", gridTemplateColumns: "1fr 1fr", gap: 10 }}>
                <div>
                  <label style={{ display: "block", fontSize: 11.5, fontWeight: 800, color: dlsTheme.colors.textMed, marginBottom: 4 }}>
                    OFFER BADGE (OPTIONAL)
                  </label>
                  <input
                    value={storeOfferBadge}
                    onChange={(e) => setStoreOfferBadge(e.target.value)}
                    placeholder="e.g. 20% OFF UPTO ₹80"
                    style={{ width: "100%", padding: "10px 12px", borderRadius: 10, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 14, boxSizing: "border-box" }}
                  />
                </div>
                <div>
                  <label style={{ display: "block", fontSize: 11.5, fontWeight: 800, color: dlsTheme.colors.textMed, marginBottom: 4 }}>
                    COVER IMAGE URL (OPTIONAL)
                  </label>
                  <input
                    value={storeImageUrl}
                    onChange={(e) => setStoreImageUrl(e.target.value)}
                    placeholder="https://..."
                    style={{ width: "100%", padding: "10px 12px", borderRadius: 10, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 14, boxSizing: "border-box" }}
                  />
                </div>
              </div>

              <label style={{ display: "flex", alignItems: "center", gap: 8, fontSize: 13.5, fontWeight: 700, cursor: "pointer" }}>
                <input
                  type="checkbox"
                  checked={storeIsVegOnly}
                  onChange={(e) => setStoreIsVegOnly(e.target.checked)}
                />
                Pure Veg Restaurant
              </label>

              <div style={{ display: "flex", justifyContent: "flex-end", gap: 10, marginTop: 8 }}>
                <button
                  type="button"
                  onClick={() => setShowRegisterStore(false)}
                  style={{
                    padding: "10px 16px",
                    borderRadius: 10,
                    border: `1px solid ${dlsTheme.colors.borderSecondary}`,
                    background: "#fff",
                    fontWeight: 700,
                    cursor: "pointer"
                  }}
                >
                  Cancel
                </button>
                <button
                  type="submit"
                  disabled={busyKey === "register-store"}
                  style={{
                    padding: "10px 18px",
                    borderRadius: 10,
                    border: "none",
                    background: dlsTheme.colors.primary,
                    color: "#fff",
                    fontWeight: 800,
                    cursor: "pointer"
                  }}
                >
                  {busyKey === "register-store" || (editingStoreId && busyKey === `edit-store-${editingStoreId}`)
                    ? "Saving..."
                    : editingStoreId
                      ? "Save Restaurant Changes"
                      : "Register Restaurant"}
                </button>
              </div>
            </form>
          </div>
        </div>
      )}

      {/* Add Dish Modal */}
      {addDishStore && (
        <div
          style={{
            position: "fixed",
            inset: 0,
            background: "rgba(2, 6, 12, 0.55)",
            display: "flex",
            alignItems: "center",
            justifyContent: "center",
            padding: 16,
            zIndex: 1000
          }}
        >
          <div
            style={{
              width: "100%",
              maxWidth: 560,
              maxHeight: "90vh",
              overflowY: "auto",
              background: "#fff",
              borderRadius: 18,
              padding: 24,
              boxShadow: "0 20px 48px rgba(0,0,0,0.25)"
            }}
          >
            <div style={{ display: "flex", justifyContent: "space-between", alignItems: "center", marginBottom: 16 }}>
              <div>
                <h2 style={{ margin: 0, fontSize: 19, fontWeight: 800 }}>
                  {editingDishId ? `Edit Dish in ${addDishStore.name}` : `Add Dish to ${addDishStore.name}`}
                </h2>
                <div style={{ fontSize: 12.5, color: dlsTheme.colors.textMed, marginTop: 2 }}>
                  Configure price, category, dietary type, photo, portions & add-ons.
                </div>
              </div>
              <button
                type="button"
                onClick={() => setAddDishStore(null)}
                style={{ border: "none", background: "none", cursor: "pointer", padding: 4 }}
              >
                <X size={20} color={dlsTheme.colors.textMed} />
              </button>
            </div>

            {dishFormError && (
              <div
                style={{
                  background: dlsTheme.colors.negativeSub,
                  color: dlsTheme.colors.negativeError,
                  padding: "10px 12px",
                  borderRadius: 10,
                  fontSize: 12.5,
                  fontWeight: 700,
                  marginBottom: 12
                }}
              >
                {dishFormError}
              </div>
            )}

            <form
              onSubmit={async (e) => {
                e.preventDefault();
                const priceNum = Number(dishPrice);
                const resolvedCategory =
                  dishCategory === "__CUSTOM__" ? dishCustomCategory.trim() : dishCategory;
                if (!dishName.trim() || !Number.isFinite(priceNum) || priceNum <= 0 || !resolvedCategory) {
                  setDishFormError("Dish name, positive price, and category are required.");
                  return;
                }
                setDishFormError(null);
                const validVariants = dishVariants
                  .filter((v) => v.name.trim())
                  .map((v, idx) => ({
                    groupName: "Portion",
                    name: v.name.trim(),
                    priceDeltaRupees: Number(v.priceDeltaRupees) || 0,
                    isDefault: idx === 0
                  }));
                const validAddons = dishAddons.filter((a) => a.name.trim());
                const dishPayload: AddDishInput = {
                  name: dishName.trim(),
                  description: dishDescription.trim(),
                  categoryName: resolvedCategory,
                  priceRupees: priceNum,
                  packagingRupees: Math.max(0, Number(dishPackaging) || 0),
                  dietaryTag: dishDietary,
                  holdingPolicyClass: dishHolding,
                  imageUrl: dishImageUrl.trim() || undefined,
                  isRecommended: dishRecommended,
                  isBestseller: dishBestseller,
                  inStock: dishInStock,
                  variants: validVariants.length > 0 ? validVariants : undefined,
                  addonGroups:
                    validAddons.length > 0
                      ? [
                          {
                            name: "Add-ons",
                            minAddons: 0,
                            maxAddons: validAddons.length,
                            options: validAddons.map((a) => ({
                              name: a.name.trim(),
                              priceRupees: Math.max(0, Number(a.priceRupees) || 0),
                              dietaryTag: a.dietaryTag
                            }))
                          }
                        ]
                      : undefined
                };
                if (editingDishId) {
                  await onUpdateDish(addDishStore.id, editingDishId, dishPayload);
                } else {
                  await onAddDish(addDishStore.id, dishPayload);
                }
                setEditingDishId(null);
                setAddDishStore(null);
              }}
              style={{ display: "grid", gap: 12 }}
            >
              <div>
                <label style={{ display: "block", fontSize: 11.5, fontWeight: 800, color: dlsTheme.colors.textMed, marginBottom: 4 }}>
                  DISH NAME *
                </label>
                <input
                  required
                  value={dishName}
                  onChange={(e) => setDishName(e.target.value)}
                  placeholder="e.g. Paneer Butter Masala"
                  style={{ width: "100%", padding: "10px 12px", borderRadius: 10, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 14, boxSizing: "border-box" }}
                />
              </div>

              <div style={{ display: "grid", gridTemplateColumns: "1fr 1fr 1fr", gap: 10 }}>
                <div>
                  <label style={{ display: "block", fontSize: 11.5, fontWeight: 800, color: dlsTheme.colors.textMed, marginBottom: 4 }}>
                    PRICE (₹) *
                  </label>
                  <input
                    required
                    type="number"
                    min={1}
                    step="0.01"
                    value={dishPrice}
                    onChange={(e) => setDishPrice(e.target.value)}
                    placeholder="249"
                    style={{ width: "100%", padding: "10px 12px", borderRadius: 10, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 14, boxSizing: "border-box" }}
                  />
                </div>
                <div>
                  <label style={{ display: "block", fontSize: 11.5, fontWeight: 800, color: dlsTheme.colors.textMed, marginBottom: 4 }}>
                    PACKAGING (₹)
                  </label>
                  <input
                    type="number"
                    min={0}
                    value={dishPackaging}
                    onChange={(e) => setDishPackaging(e.target.value)}
                    style={{ width: "100%", padding: "10px 12px", borderRadius: 10, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 14, boxSizing: "border-box" }}
                  />
                </div>
                <div>
                  <label style={{ display: "block", fontSize: 11.5, fontWeight: 800, color: dlsTheme.colors.textMed, marginBottom: 4 }}>
                    CATEGORY *
                  </label>
                  <select
                    value={dishCategory}
                    onChange={(e) => setDishCategory(e.target.value)}
                    style={{ width: "100%", padding: "10px 10px", borderRadius: 10, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 13.5, boxSizing: "border-box" }}
                  >
                    <option value="Recommended">Recommended</option>
                    <option value="Starters">Starters</option>
                    <option value="Main Course">Main Course</option>
                    <option value="Biryani">Biryani</option>
                    <option value="Breads">Breads</option>
                    <option value="Desserts">Desserts</option>
                    <option value="Beverages">Beverages</option>
                    <option value="__CUSTOM__">+ Custom Category</option>
                  </select>
                </div>
              </div>

              {dishCategory === "__CUSTOM__" && (
                <div>
                  <label style={{ display: "block", fontSize: 11.5, fontWeight: 800, color: dlsTheme.colors.textMed, marginBottom: 4 }}>
                    CUSTOM CATEGORY NAME *
                  </label>
                  <input
                    required
                    value={dishCustomCategory}
                    onChange={(e) => setDishCustomCategory(e.target.value)}
                    placeholder="e.g. Combos & Thalis"
                    style={{ width: "100%", padding: "10px 12px", borderRadius: 10, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 14, boxSizing: "border-box" }}
                  />
                </div>
              )}

              <div style={{ display: "grid", gridTemplateColumns: "1fr 1fr", gap: 10 }}>
                <div>
                  <label style={{ display: "block", fontSize: 11.5, fontWeight: 800, color: dlsTheme.colors.textMed, marginBottom: 4 }}>
                    DIETARY TYPE *
                  </label>
                  <div style={{ display: "flex", gap: 6 }}>
                    {(["VEG", "NON_VEG", "EGG"] as const).map((tag) => {
                      const active = dishDietary === tag;
                      const color = tag === "VEG" ? "#16a34a" : tag === "EGG" ? "#ca8a04" : "#dc2626";
                      return (
                        <button
                          key={tag}
                          type="button"
                          onClick={() => setDishDietary(tag)}
                          style={{
                            flex: 1,
                            padding: "9px 6px",
                            borderRadius: 10,
                            border: `1.5px solid ${active ? color : dlsTheme.colors.borderSecondary}`,
                            background: active ? `${color}15` : "#fff",
                            color: active ? color : dlsTheme.colors.textMed,
                            fontWeight: 800,
                            fontSize: 12,
                            cursor: "pointer"
                          }}
                        >
                          {tag.replace("_", "-")}
                        </button>
                      );
                    })}
                  </div>
                </div>
                <div>
                  <label style={{ display: "block", fontSize: 11.5, fontWeight: 800, color: dlsTheme.colors.textMed, marginBottom: 4 }}>
                    HOLDING POLICY
                  </label>
                  <select
                    value={dishHolding}
                    onChange={(e) => setDishHolding(e.target.value as "STANDARD" | "HIGH_HOLD" | "PREP_SENSITIVE")}
                    style={{ width: "100%", padding: "10px 10px", borderRadius: 10, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 13.5, boxSizing: "border-box" }}
                  >
                    <option value="STANDARD">Standard Hold</option>
                    <option value="HIGH_HOLD">High Hold (Biryani / Curry)</option>
                    <option value="PREP_SENSITIVE">Prep Sensitive (Ice Cream / Fries)</option>
                  </select>
                </div>
              </div>

              <div>
                <label style={{ display: "block", fontSize: 11.5, fontWeight: 800, color: dlsTheme.colors.textMed, marginBottom: 4 }}>
                  DISH IMAGE (URL OR UPLOAD)
                </label>
                <div style={{ display: "flex", gap: 8, alignItems: "center" }}>
                  <input
                    value={dishImageUrl}
                    onChange={(e) => setDishImageUrl(e.target.value)}
                    placeholder="https://example.com/dish.jpg"
                    style={{ flex: 1, padding: "10px 12px", borderRadius: 10, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 13.5 }}
                  />
                  <label
                    style={{
                      display: "inline-flex",
                      alignItems: "center",
                      gap: 5,
                      padding: "9px 12px",
                      borderRadius: 10,
                      border: `1px solid ${dlsTheme.colors.borderSecondary}`,
                      background: dlsTheme.colors.bgSecondary,
                      fontSize: 12.5,
                      fontWeight: 700,
                      cursor: "pointer",
                      whiteSpace: "nowrap"
                    }}
                  >
                    <ImagePlus size={15} /> Upload
                    <input
                      type="file"
                      accept="image/*"
                      style={{ display: "none" }}
                      onChange={(e) => {
                        const file = e.target.files?.[0];
                        if (!file) return;
                        const reader = new FileReader();
                        reader.onload = () => {
                          if (typeof reader.result === "string") {
                            setDishImageUrl(reader.result);
                          }
                        };
                        reader.readAsDataURL(file);
                      }}
                    />
                  </label>
                </div>
                {dishImageUrl && (
                  <img
                    src={dishImageUrl}
                    alt="Dish preview"
                    style={{ marginTop: 8, width: 96, height: 72, objectFit: "cover", borderRadius: 10, border: `1px solid ${dlsTheme.colors.borderTertiary}` }}
                  />
                )}
              </div>

              <div>
                <label style={{ display: "block", fontSize: 11.5, fontWeight: 800, color: dlsTheme.colors.textMed, marginBottom: 4 }}>
                  DESCRIPTION
                </label>
                <textarea
                  rows={2}
                  value={dishDescription}
                  onChange={(e) => setDishDescription(e.target.value)}
                  placeholder="Rich creamy tomato gravy cooked with cottage cheese cubes and aromatic spices."
                  style={{ width: "100%", padding: "9px 12px", borderRadius: 10, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 13.5, boxSizing: "border-box", resize: "vertical" }}
                />
              </div>

              <div style={{ display: "flex", gap: 16, flexWrap: "wrap" }}>
                <label style={{ display: "flex", alignItems: "center", gap: 6, fontSize: 13, fontWeight: 700, cursor: "pointer" }}>
                  <input type="checkbox" checked={dishRecommended} onChange={(e) => setDishRecommended(e.target.checked)} />
                  Recommended
                </label>
                <label style={{ display: "flex", alignItems: "center", gap: 6, fontSize: 13, fontWeight: 700, cursor: "pointer" }}>
                  <input type="checkbox" checked={dishBestseller} onChange={(e) => setDishBestseller(e.target.checked)} />
                  Bestseller
                </label>
                <label style={{ display: "flex", alignItems: "center", gap: 6, fontSize: 13, fontWeight: 700, cursor: "pointer" }}>
                  <input type="checkbox" checked={dishInStock} onChange={(e) => setDishInStock(e.target.checked)} />
                  In Stock Immediately
                </label>
              </div>

              {/* Optional Portion Variants */}
              <div style={{ borderTop: `1px solid ${dlsTheme.colors.borderTertiary}`, paddingTop: 10 }}>
                <div style={{ display: "flex", justifyContent: "space-between", alignItems: "center", marginBottom: 6 }}>
                  <span style={{ fontSize: 12, fontWeight: 800, color: dlsTheme.colors.textMed }}>
                    PORTION VARIANTS (OPTIONAL)
                  </span>
                  <button
                    type="button"
                    onClick={() => setDishVariants([...dishVariants, { name: "", priceDeltaRupees: "0" }])}
                    style={{ border: "none", background: "none", color: dlsTheme.colors.primary, fontWeight: 800, fontSize: 12, cursor: "pointer" }}
                  >
                    + Add Variant
                  </button>
                </div>
                {dishVariants.map((v, idx) => (
                  <div key={idx} style={{ display: "flex", gap: 8, marginBottom: 6 }}>
                    <input
                      value={v.name}
                      onChange={(e) => {
                        const next = [...dishVariants];
                        next[idx] = { ...next[idx]!, name: e.target.value };
                        setDishVariants(next);
                      }}
                      placeholder="e.g. Half / Full / Jumbo"
                      style={{ flex: 1, padding: "7px 10px", borderRadius: 8, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 13 }}
                    />
                    <input
                      type="number"
                      value={v.priceDeltaRupees}
                      onChange={(e) => {
                        const next = [...dishVariants];
                        next[idx] = { ...next[idx]!, priceDeltaRupees: e.target.value };
                        setDishVariants(next);
                      }}
                      placeholder="+₹"
                      style={{ width: 90, padding: "7px 10px", borderRadius: 8, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 13 }}
                    />
                    <button
                      type="button"
                      onClick={() => setDishVariants(dishVariants.filter((_, i) => i !== idx))}
                      style={{ border: "none", background: "none", cursor: "pointer", color: dlsTheme.colors.negativeError }}
                    >
                      <Trash2 size={15} />
                    </button>
                  </div>
                ))}
              </div>

              {/* Optional Add-ons */}
              <div style={{ borderTop: `1px solid ${dlsTheme.colors.borderTertiary}`, paddingTop: 10 }}>
                <div style={{ display: "flex", justifyContent: "space-between", alignItems: "center", marginBottom: 6 }}>
                  <span style={{ fontSize: 12, fontWeight: 800, color: dlsTheme.colors.textMed }}>
                    ADD-ONS / EXTRAS (OPTIONAL)
                  </span>
                  <button
                    type="button"
                    onClick={() =>
                      setDishAddons([...dishAddons, { name: "", priceRupees: "30", dietaryTag: "VEG" }])
                    }
                    style={{ border: "none", background: "none", color: dlsTheme.colors.primary, fontWeight: 800, fontSize: 12, cursor: "pointer" }}
                  >
                    + Add Extra
                  </button>
                </div>
                {dishAddons.map((a, idx) => (
                  <div key={idx} style={{ display: "flex", gap: 8, marginBottom: 6 }}>
                    <input
                      value={a.name}
                      onChange={(e) => {
                        const next = [...dishAddons];
                        next[idx] = { ...next[idx]!, name: e.target.value };
                        setDishAddons(next);
                      }}
                      placeholder="e.g. Extra Cheese / Raita"
                      style={{ flex: 1, padding: "7px 10px", borderRadius: 8, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 13 }}
                    />
                    <input
                      type="number"
                      min={0}
                      value={a.priceRupees}
                      onChange={(e) => {
                        const next = [...dishAddons];
                        next[idx] = { ...next[idx]!, priceRupees: e.target.value };
                        setDishAddons(next);
                      }}
                      placeholder="₹"
                      style={{ width: 80, padding: "7px 10px", borderRadius: 8, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 13 }}
                    />
                    <select
                      value={a.dietaryTag}
                      onChange={(e) => {
                        const next = [...dishAddons];
                        next[idx] = { ...next[idx]!, dietaryTag: e.target.value as "VEG" | "NON_VEG" | "EGG" };
                        setDishAddons(next);
                      }}
                      style={{ padding: "7px 8px", borderRadius: 8, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 12 }}
                    >
                      <option value="VEG">Veg</option>
                      <option value="NON_VEG">Non-Veg</option>
                      <option value="EGG">Egg</option>
                    </select>
                    <button
                      type="button"
                      onClick={() => setDishAddons(dishAddons.filter((_, i) => i !== idx))}
                      style={{ border: "none", background: "none", cursor: "pointer", color: dlsTheme.colors.negativeError }}
                    >
                      <Trash2 size={15} />
                    </button>
                  </div>
                ))}
              </div>

              <div style={{ display: "flex", justifyContent: "flex-end", gap: 10, marginTop: 8 }}>
                <button
                  type="button"
                  onClick={() => setAddDishStore(null)}
                  style={{
                    padding: "10px 16px",
                    borderRadius: 10,
                    border: `1px solid ${dlsTheme.colors.borderSecondary}`,
                    background: "#fff",
                    fontWeight: 700,
                    cursor: "pointer"
                  }}
                >
                  Cancel
                </button>
                <button
                  type="submit"
                  disabled={busyKey === `add-dish-${addDishStore.id}`}
                  style={{
                    padding: "10px 18px",
                    borderRadius: 10,
                    border: "none",
                    background: dlsTheme.colors.primary,
                    color: "#fff",
                    fontWeight: 800,
                    cursor: "pointer"
                  }}
                >
                  {busyKey === `add-dish-${addDishStore.id}` || (editingDishId && busyKey === `edit-dish-${editingDishId}`)
                    ? "Saving..."
                    : editingDishId
                      ? "Save Dish Changes"
                      : "Add Dish to Menu"}
                </button>
              </div>
            </form>
          </div>
        </div>
      )}
    </div>
  );
}
