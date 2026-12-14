import React, { useState } from "react";
import {
  CheckCircle2,
  Clock,
  IndianRupee,
  PackageCheck,
  Power,
  Store,
  UtensilsCrossed,
  XCircle
} from "lucide-react";
import { dlsTheme } from "@instantcart/dls-tokens";

export interface MerchantInboxOrder {
  readonly parentOrderId: string;
  readonly merchantOrderId: string;
  readonly merchantName: string;
  readonly status: string;
  readonly subtotalMinor: number;
  readonly items: ReadonlyArray<{ title: string; quantity: number }>;
  readonly recommendedStartAt?: string;
  readonly targetReadyAt?: string;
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

export interface MerchantDashboardProps {
  merchantName: string;
  orders: readonly MerchantInboxOrder[];
  stores: readonly MerchantStoreCatalog[];
  payouts: readonly MerchantPayoutRow[];
  onAccept: (parentOrderId: string, merchantOrderId: string) => void;
  onUpdateStatus: (
    parentOrderId: string,
    merchantOrderId: string,
    status: "PREPARING" | "READY_FOR_PICKUP"
  ) => void;
  onReject: (parentOrderId: string, merchantOrderId: string, reason: string) => void;
  onToggleStoreOpen: (merchantId: string, isOpen: boolean) => void;
  onToggleItemStock: (itemId: string, inStock: boolean) => void;
}

type PortalTab = "INBOX" | "MENU" | "PAYOUTS";

export function MerchantDashboard({
  merchantName,
  orders,
  stores,
  payouts,
  onAccept,
  onUpdateStatus,
  onReject,
  onToggleStoreOpen,
  onToggleItemStock
}: MerchantDashboardProps) {
  const [tab, setTab] = useState<PortalTab>("INBOX");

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
          alignItems: "center"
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
            <div style={{ fontSize: 12, color: dlsTheme.colors.textMed }}>Swiggy + Instant Cart Partner Console</div>
          </div>
        </div>

        <nav style={{ display: "flex", gap: 8 }}>
          {(
            [
              { id: "INBOX", label: `Orders (${orders.length})`, Icon: PackageCheck },
              { id: "MENU", label: "Menu & Store", Icon: UtensilsCrossed },
              { id: "PAYOUTS", label: `Payouts (${payouts.length})`, Icon: IndianRupee }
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
                  padding: "8px 14px",
                  borderRadius: 10,
                  border: `1.5px solid ${active ? dlsTheme.colors.primary : dlsTheme.colors.borderSecondary}`,
                  background: active ? dlsTheme.colors.primarySub : "#fff",
                  color: active ? dlsTheme.colors.primary : dlsTheme.colors.textHigh,
                  fontWeight: 700,
                  fontSize: 13
                }}
              >
                <Icon size={15} /> {label}
              </button>
            );
          })}
        </nav>
      </header>

      <main style={{ maxWidth: 960, margin: "0 auto", padding: 24 }}>
        {tab === "INBOX" && (
          <div style={{ display: "grid", gap: 12 }}>
            {orders.length === 0 ? (
              <div style={{ background: "#fff", borderRadius: 16, padding: 40, textAlign: "center", color: dlsTheme.colors.textMed }}>
                <PackageCheck size={36} color={dlsTheme.colors.textLow} style={{ marginBottom: 8 }} />
                <div style={{ fontWeight: 700 }}>No active orders yet</div>
                <div style={{ fontSize: 13, marginTop: 4 }}>Place an order in the Customer App to see it arrive live here.</div>
              </div>
            ) : (
              orders.map((o) => (
                <div
                  key={o.merchantOrderId}
                  style={{
                    background: dlsTheme.colors.bgPrimary,
                    borderRadius: dlsTheme.radii.md,
                    padding: 18,
                    border: `1px solid ${dlsTheme.colors.borderSecondary}`
                  }}
                >
                  <div style={{ display: "flex", justifyContent: "space-between", alignItems: "center", marginBottom: 10 }}>
                    <div>
                      <strong style={{ fontSize: 16 }}>{o.merchantName}</strong>{" "}
                      <span style={{ color: dlsTheme.colors.textMed, fontSize: 13 }}>
                        · #{o.merchantOrderId.slice(0, 8)} · ₹{(o.subtotalMinor / 100).toFixed(2)}
                      </span>
                    </div>
                    <span
                      style={{
                        background: dlsTheme.colors.primarySub,
                        color: dlsTheme.colors.primary,
                        padding: "4px 10px",
                        borderRadius: 999,
                        fontSize: 12,
                        fontWeight: 800
                      }}
                    >
                      {o.status}
                    </span>
                  </div>

                  {o.status === "SCHEDULED_HOLD" && o.recommendedStartAt && (
                    <div
                      style={{
                        background: dlsTheme.colors.primarySub,
                        padding: "10px 12px",
                        borderRadius: 10,
                        marginBottom: 10,
                        fontSize: 13,
                        display: "flex",
                        alignItems: "center",
                        gap: 8,
                        color: dlsTheme.colors.primary,
                        fontWeight: 700
                      }}
                    >
                      <Clock size={15} />
                      <span>
                        Instant Cart Hold · Start prep by {new Date(o.recommendedStartAt).toLocaleTimeString()}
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

                  <div style={{ display: "flex", gap: 8 }}>
                    {o.status === "AWAITING_ACCEPTANCE" && (
                      <>
                        <button
                          onClick={() => onAccept(o.parentOrderId, o.merchantOrderId)}
                          style={{
                            background: dlsTheme.colors.positive,
                            color: "#fff",
                            border: "none",
                            display: "inline-flex",
                            alignItems: "center",
                            gap: 6
                          }}
                        >
                          <CheckCircle2 size={15} /> Accept Order
                        </button>
                        <button
                          onClick={() => onReject(o.parentOrderId, o.merchantOrderId, "Item unavailable")}
                          style={{
                            color: dlsTheme.colors.negativeError,
                            borderColor: dlsTheme.colors.negativeError,
                            display: "inline-flex",
                            alignItems: "center",
                            gap: 6
                          }}
                        >
                          <XCircle size={15} /> Reject
                        </button>
                      </>
                    )}
                    {o.status === "READY_TO_PREP" && (
                      <button
                        onClick={() => onUpdateStatus(o.parentOrderId, o.merchantOrderId, "PREPARING")}
                        style={{ background: dlsTheme.colors.primary, color: "#fff", border: "none" }}
                      >
                        Start Preparing
                      </button>
                    )}
                    {o.status === "PREPARING" && (
                      <button
                        onClick={() => onUpdateStatus(o.parentOrderId, o.merchantOrderId, "READY_FOR_PICKUP")}
                        style={{ background: dlsTheme.colors.positive, color: "#fff", border: "none" }}
                      >
                        Mark Ready for Pickup
                      </button>
                    )}
                  </div>
                </div>
              ))
            )}
          </div>
        )}

        {tab === "MENU" && (
          <div style={{ display: "grid", gap: 16 }}>
            {stores.map((store) => (
              <div key={store.id} style={{ background: "#fff", borderRadius: 16, padding: 18 }}>
                <div style={{ display: "flex", justifyContent: "space-between", alignItems: "center", marginBottom: 14 }}>
                  <div>
                    <div style={{ fontWeight: 800, fontSize: 17 }}>{store.name}</div>
                    <div style={{ fontSize: 13, color: dlsTheme.colors.textMed }}>{store.area}</div>
                  </div>
                  <button
                    onClick={() => onToggleStoreOpen(store.id, !store.isOpen)}
                    style={{
                      display: "inline-flex",
                      alignItems: "center",
                      gap: 6,
                      background: store.isOpen ? dlsTheme.colors.positiveSub : dlsTheme.colors.negativeSub,
                      color: store.isOpen ? dlsTheme.colors.positive : dlsTheme.colors.negativeError,
                      border: "none"
                    }}
                  >
                    <Power size={14} /> {store.isOpen ? "Store Online" : "Store Offline"}
                  </button>
                </div>

                {store.items.map((item) => (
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
                      onClick={() => onToggleItemStock(item.id, !item.inStock)}
                      style={{
                        background: item.inStock ? "#fff" : dlsTheme.colors.negativeSub,
                        color: item.inStock ? dlsTheme.colors.positive : dlsTheme.colors.negativeError,
                        borderColor: item.inStock ? dlsTheme.colors.positive : dlsTheme.colors.negativeError
                      }}
                    >
                      {item.inStock ? "In Stock" : "Out of Stock"}
                    </button>
                  </div>
                ))}
              </div>
            ))}
          </div>
        )}

        {tab === "PAYOUTS" && (
          <div style={{ background: "#fff", borderRadius: 16, padding: 18 }}>
            <h2 style={{ marginTop: 0, fontSize: 17 }}>Settlement Ledger</h2>
            {payouts.length === 0 ? (
              <div style={{ color: dlsTheme.colors.textMed, fontSize: 14 }}>
                Payout entries appear automatically when orders are delivered.
              </div>
            ) : (
              payouts.map((p) => (
                <div
                  key={p.id}
                  style={{
                    display: "flex",
                    justifyContent: "space-between",
                    padding: "10px 0",
                    borderTop: `1px solid ${dlsTheme.colors.borderTertiary}`,
                    fontSize: 14
                  }}
                >
                  <span>Order #{p.merchantOrderId.slice(0, 8)}</span>
                  <span>Gross ₹{(p.grossMinor / 100).toFixed(2)} · Comm ₹{(p.commissionMinor / 100).toFixed(2)}</span>
                  <strong style={{ color: dlsTheme.colors.positive }}>
                    Net ₹{(p.netPayoutMinor / 100).toFixed(2)} ({p.status})
                  </strong>
                </div>
              ))
            )}
          </div>
        )}
      </main>
    </div>
  );
}
