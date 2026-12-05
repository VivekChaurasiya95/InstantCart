import React from "react";
import { dlsTheme } from "@instantcart/dls-tokens";

export interface MerchantInboxOrder {
  readonly parentOrderId: string;
  readonly merchantOrderId: string;
  readonly status: string;
  readonly items: ReadonlyArray<{ title: string; quantity: number }>;
  readonly recommendedStartAt?: string;
  readonly targetReadyAt?: string;
}

export interface MerchantDashboardProps {
  merchantName: string;
  orders: readonly MerchantInboxOrder[];
  onAccept: (parentOrderId: string, merchantOrderId: string) => void;
  onUpdateStatus: (
    parentOrderId: string,
    merchantOrderId: string,
    status: "PREPARING" | "READY_FOR_PICKUP"
  ) => void;
  onReject: (parentOrderId: string, merchantOrderId: string, reason: string) => void;
}

export function MerchantDashboard({
  merchantName,
  orders,
  onAccept,
  onUpdateStatus,
  onReject
}: MerchantDashboardProps) {
  return (
    <div style={{ fontFamily: "system-ui, sans-serif", background: dlsTheme.colors.bgSecondary, minHeight: "100vh", padding: 24 }}>
      <header style={{ display: "flex", justifyContent: "space-between", alignItems: "center", marginBottom: 20 }}>
        <h1 style={{ margin: 0, color: dlsTheme.colors.primary }}>{merchantName} · Partner Inbox</h1>
        <span style={{ fontSize: 13, color: dlsTheme.colors.textMed }}>{orders.length} active orders</span>
      </header>

      <div style={{ display: "grid", gap: 12 }}>
        {orders.map((o) => (
          <div
            key={o.merchantOrderId}
            style={{
              background: dlsTheme.colors.bgPrimary,
              borderRadius: dlsTheme.radii.md,
              padding: 16,
              border: `1px solid ${dlsTheme.colors.borderSecondary}`
            }}
          >
            <div style={{ display: "flex", justifyContent: "space-between", marginBottom: 8 }}>
              <strong>Order #{o.merchantOrderId.slice(0, 8)}</strong>
              <span style={{ color: dlsTheme.colors.primary, fontWeight: 700 }}>{o.status}</span>
            </div>

            {o.status === "SCHEDULED_HOLD" && o.recommendedStartAt && (
              <div style={{ background: dlsTheme.colors.primarySub, padding: 8, borderRadius: 8, marginBottom: 8, fontSize: 13 }}>
                Instant Cart Hold · Start prep by {new Date(o.recommendedStartAt).toLocaleTimeString()}
              </div>
            )}

            <ul style={{ margin: "0 0 12px 16px", padding: 0 }}>
              {o.items.map((item, idx) => (
                <li key={idx}>
                  {item.title} × {item.quantity}
                </li>
              ))}
            </ul>

            <div style={{ display: "flex", gap: 8 }}>
              {o.status === "AWAITING_ACCEPTANCE" && (
                <>
                  <button onClick={() => onAccept(o.parentOrderId, o.merchantOrderId)}>Accept</button>
                  <button onClick={() => onReject(o.parentOrderId, o.merchantOrderId, "Item unavailable")}>
                    Reject
                  </button>
                </>
              )}
              {o.status === "READY_TO_PREP" && (
                <button onClick={() => onUpdateStatus(o.parentOrderId, o.merchantOrderId, "PREPARING")}>
                  Start Preparing
                </button>
              )}
              {o.status === "PREPARING" && (
                <button onClick={() => onUpdateStatus(o.parentOrderId, o.merchantOrderId, "READY_FOR_PICKUP")}>
                  Mark Ready for Pickup
                </button>
              )}
            </div>
          </div>
        ))}
      </div>
    </div>
  );
}

