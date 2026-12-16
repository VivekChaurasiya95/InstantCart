import React, { useEffect, useState } from "react";
import {
  AlertTriangle,
  Bike,
  CheckCircle2,
  Clock,
  IndianRupee,
  LogOut,
  PackageCheck,
  Power,
  RefreshCw,
  Store,
  Timer,
  UtensilsCrossed,
  XCircle
} from "lucide-react";
import { dlsTheme } from "@instantcart/dls-tokens";
import { MerchantPayoutRow, MerchantStoreCatalog } from "./api";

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
  onToggleStoreOpen: (merchantId: string, isOpen: boolean, busyPrepBoostSec?: number) => void;
  onToggleItemStock: (itemId: string, inStock: boolean) => void;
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
  onConfirmHandoff,
  onToggleStoreOpen,
  onToggleItemStock
}: MerchantDashboardProps) {
  const [tab, setTab] = useState<PortalTab>("INBOX");
  const [orderFilter, setOrderFilter] = useState<OrderFilter>("ALL_ACTIVE");
  const [storeFilter, setStoreFilter] = useState<string>("ALL");
  const [historyFilter, setHistoryFilter] = useState<HistoryFilter>("ALL");
  const [nowMs, setNowMs] = useState(() => Date.now());

  const [rejectingId, setRejectingId] = useState<string | null>(null);
  const [rejectReason, setRejectReason] = useState<string>(REJECT_REASONS[0]);

  const [delayingId, setDelayingId] = useState<string | null>(null);
  const [delayReason, setDelayReason] = useState<string>(DELAY_REASONS[0]);
  const [delayMinutes, setDelayMinutes] = useState<number>(10);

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

  return (
    <div style={{ fontFamily: "system-ui, sans-serif", background: dlsTheme.colors.bgSecondary, minHeight: "100vh" }}>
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
            {stores.map((store) => {
              const storeBusy = busyKey === store.id;
              return (
                <div key={store.id} style={{ background: "#fff", borderRadius: 16, padding: 18 }}>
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
                    <div>
                      <div style={{ fontWeight: 800, fontSize: 17 }}>{store.name}</div>
                      <div style={{ fontSize: 13, color: dlsTheme.colors.textMed }}>
                        {store.area} · Busy prep boost: +{Math.round(store.busyPrepBoostSec / 60)}m
                      </div>
                    </div>
                    <div style={{ display: "flex", gap: 8, alignItems: "center" }}>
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

                  {store.items.map((item) => {
                    const itemBusy = busyKey === item.id;
                    return (
                      <div
                        key={item.id}
                        style={{
                          display: "flex",
                          justifyContent: "space-between",
                          alignItems: "center",
                          padding: "10px 0",
                          borderTop: `1px solid ${dlsTheme.colors.borderTertiary}`
                        }}
                      >
                        <div>
                          <div style={{ fontWeight: 700, fontSize: 14 }}>{item.name}</div>
                          <div style={{ fontSize: 12, color: dlsTheme.colors.textMed }}>
                            ₹{(item.basePriceMinor / 100).toFixed(0)} · {item.dietaryTag}
                          </div>
                        </div>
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
                            cursor: "pointer"
                          }}
                        >
                          {item.inStock ? "In Stock" : "Out of Stock"}
                        </button>
                      </div>
                    );
                  })}
                </div>
              );
            })}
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
    </div>
  );
}
