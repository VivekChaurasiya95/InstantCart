import React from "react";
import { CreditCard, Eye, HelpCircle, LogOut, Package, RotateCcw } from "lucide-react";
import { dlsTheme } from "@instantcart/dls-tokens";
import { AuthUser } from "./LoginPage";

export interface OrderHistoryItem {
  id: string;
  status: string;
  totalAmountMinor: number;
  createdAt: string;
  merchantOrders: Array<{
    id: string;
    merchantName: string;
    status: string;
    items: Array<{ title: string; quantity: number }>;
  }>;
}

interface AccountOrdersPageProps {
  user: AuthUser;
  orders: readonly OrderHistoryItem[];
  onReorder: (orderId: string) => void;
  onTrack: (order: OrderHistoryItem) => void;
  onPayNow: (orderId: string) => void;
  onReportIssue: (orderId: string) => void;
  onLogout: () => void;
}

export function AccountOrdersPage({
  user,
  orders,
  onReorder,
  onTrack,
  onPayNow,
  onReportIssue,
  onLogout
}: AccountOrdersPageProps) {
  return (
    <div style={{ padding: 16 }}>
      <div
        style={{
          background: "#fff",
          borderRadius: 16,
          padding: 16,
          marginBottom: 14,
          display: "flex",
          justifyContent: "space-between",
          alignItems: "center"
        }}
      >
        <div>
          <div style={{ fontWeight: 800, fontSize: 17 }}>{user.fullName}</div>
          <div style={{ fontSize: 13, color: dlsTheme.colors.textMed }}>+91 {user.phone}</div>
        </div>
        <button
          onClick={onLogout}
          style={{
            padding: "8px 14px",
            borderRadius: 10,
            border: `1px solid ${dlsTheme.colors.negativeError}`,
            background: dlsTheme.colors.negativeSub,
            color: dlsTheme.colors.negativeError,
            fontWeight: 800,
            fontSize: 12,
            display: "inline-flex",
            alignItems: "center",
            gap: 6
          }}
        >
          <LogOut size={14} /> Logout
        </button>
      </div>

      <div style={{ fontWeight: 800, fontSize: 16, marginBottom: 10 }}>
        Your Orders ({orders.length})
      </div>

      {orders.length === 0 ? (
        <div
          style={{
            background: "#fff",
            borderRadius: 16,
            padding: 32,
            textAlign: "center",
            color: dlsTheme.colors.textMed
          }}
        >
          <Package size={32} color={dlsTheme.colors.textLow} style={{ marginBottom: 8 }} />
          <div>You haven't placed any orders yet.</div>
        </div>
      ) : (
        orders.map((order) => (
          <div
            key={order.id}
            style={{
              background: "#fff",
              borderRadius: 16,
              padding: 14,
              marginBottom: 12,
              border: `1px solid ${dlsTheme.colors.borderTertiary}`
            }}
          >
            <div style={{ display: "flex", justifyContent: "space-between", alignItems: "center" }}>
              <span style={{ fontWeight: 800, fontSize: 14 }}>
                {order.merchantOrders.map((m) => m.merchantName).join(" + ")}
              </span>
              <span
                style={{
                  fontSize: 11,
                  fontWeight: 800,
                  color: dlsTheme.colors.primary,
                  background: dlsTheme.colors.primarySub,
                  padding: "3px 8px",
                  borderRadius: 999
                }}
              >
                {order.status}
              </span>
            </div>

            <div style={{ fontSize: 12, color: dlsTheme.colors.textMed, marginTop: 4 }}>
              ₹{(order.totalAmountMinor / 100).toFixed(2)} ·{" "}
              {order.merchantOrders
                .flatMap((m) => m.items)
                .map((i) => `${i.title} × ${i.quantity}`)
                .join(", ")}
            </div>

            <div style={{ display: "flex", gap: 8, marginTop: 12 }}>
              <button
                onClick={() => onTrack(order)}
                style={{
                  flex: 1,
                  padding: "8px 0",
                  borderRadius: 8,
                  border: `1px solid ${dlsTheme.colors.borderSecondary}`,
                  background: "#fff",
                  fontWeight: 700,
                  fontSize: 12,
                  display: "inline-flex",
                  alignItems: "center",
                  justifyContent: "center",
                  gap: 5
                }}
              >
                <Eye size={13} /> Status
              </button>
              <button
                onClick={() => onReorder(order.id)}
                style={{
                  flex: 1,
                  padding: "8px 0",
                  borderRadius: 8,
                  border: "none",
                  background: dlsTheme.colors.primary,
                  color: "#fff",
                  fontWeight: 800,
                  fontSize: 12,
                  display: "inline-flex",
                  alignItems: "center",
                  justifyContent: "center",
                  gap: 5
                }}
              >
                <RotateCcw size={13} /> Reorder
              </button>
              {order.status === "PAYMENT_PENDING" ? (
                <button
                  onClick={() => onPayNow(order.id)}
                  style={{
                    padding: "8px 10px",
                    borderRadius: 8,
                    border: "none",
                    background: dlsTheme.colors.positive,
                    color: "#fff",
                    fontWeight: 800,
                    fontSize: 12,
                    display: "inline-flex",
                    alignItems: "center",
                    gap: 4
                  }}
                >
                  <CreditCard size={13} /> Pay
                </button>
              ) : (
                <button
                  onClick={() => onReportIssue(order.id)}
                  style={{
                    padding: "8px 10px",
                    borderRadius: 8,
                    border: `1px solid ${dlsTheme.colors.borderSecondary}`,
                    background: "#fff",
                    fontWeight: 700,
                    fontSize: 12,
                    display: "inline-flex",
                    alignItems: "center",
                    gap: 4
                  }}
                >
                  <HelpCircle size={13} /> Help
                </button>
              )}
            </div>
          </div>
        ))
      )}
    </div>
  );
}
