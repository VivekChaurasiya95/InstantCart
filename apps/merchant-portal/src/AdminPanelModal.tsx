import React, { useCallback, useEffect, useState } from "react";
import {
  Bike,
  CheckCircle2,
  ImagePlus,
  IndianRupee,
  Lock,
  Pencil,
  Plus,
  RefreshCw,
  ShieldCheck,
  ShoppingBag,
  Star,
  Store,
  Trash2,
  Users,
  X
} from "lucide-react";
import { dlsTheme } from "@instantcart/dls-tokens";
import { getDishPhoto, getStoreVisual } from "./foodVisuals";
import { AdminOverviewResponse, merchantApi } from "./api";

interface AdminPanelModalProps {
  open: boolean;
  adminToken: string;
  onUnlock: (token: string) => void;
  onClose: () => void;
  onLock: () => void;
}

type AdminTab = "ORDERS" | "MERCHANTS" | "RIDERS" | "USERS" | "FINANCE";

export function AdminPanelModal({
  open,
  adminToken,
  onUnlock,
  onClose,
  onLock
}: AdminPanelModalProps) {
  const [password, setPassword] = useState("");
  const [unlockError, setUnlockError] = useState<string | null>(null);
  const [unlocking, setUnlocking] = useState(false);

  const [tab, setTab] = useState<AdminTab>("ORDERS");
  const [selectedStoreId, setSelectedStoreId] = useState<string | null>(null);
  const [overview, setOverview] = useState<AdminOverviewResponse | null>(null);
  const [loading, setLoading] = useState(false);
  const [actionMsg, setActionMsg] = useState<{ text: string; isError?: boolean } | null>(null);

  // Admin: Place Order as Customer
  const [showPlaceOrder, setShowPlaceOrder] = useState(false);
  const [orderCustomerId, setOrderCustomerId] = useState("");
  const [orderDishId, setOrderDishId] = useState("");
  const [orderQty, setOrderQty] = useState("1");
  const [orderPayment, setOrderPayment] = useState<"COD" | "UPI" | "CARD" | "WALLET">("COD");
  const [orderAddress, setOrderAddress] = useState("Koramangala 4th Block, Bengaluru");
  const [riderChoiceByOrder, setRiderChoiceByOrder] = useState<Record<string, string>>({});

  // Admin: Register / Edit Restaurant
  const [showStoreForm, setShowStoreForm] = useState(false);
  const [editingStoreId, setEditingStoreId] = useState<string | null>(null);
  const [storeOwnerId, setStoreOwnerId] = useState("");
  const [storeName, setStoreName] = useState("");
  const [storeArea, setStoreArea] = useState("");
  const [storeCity, setStoreCity] = useState("Bengaluru");
  const [storeAddress, setStoreAddress] = useState("");
  const [storeCuisines, setStoreCuisines] = useState("North Indian, Biryani");
  const [storeCostForTwo, setStoreCostForTwo] = useState("450");
  const [storePrepMins, setStorePrepMins] = useState("15");
  const [storeVegOnly, setStoreVegOnly] = useState(false);
  const [storeOfferBadge, setStoreOfferBadge] = useState("");
  const [storeImageUrl, setStoreImageUrl] = useState("");

  // Admin: Add / Edit Dish
  const [dishTargetStoreId, setDishTargetStoreId] = useState<string | null>(null);
  const [editingDishId, setEditingDishId] = useState<string | null>(null);
  const [dishName, setDishName] = useState("");
  const [dishPrice, setDishPrice] = useState("");
  const [dishPackaging, setDishPackaging] = useState("15");
  const [dishCategory, setDishCategory] = useState("Recommended");
  const [dishDietary, setDishDietary] = useState<"VEG" | "NON_VEG" | "EGG">("VEG");
  const [dishDesc, setDishDesc] = useState("");
  const [dishImageUrl, setDishImageUrl] = useState("");
  const [dishBestseller, setDishBestseller] = useState(false);

  // Admin: Register Rider
  const [riderName, setRiderName] = useState("");
  const [riderPhone, setRiderPhone] = useState("");

  // Admin: Create User
  const [newUserName, setNewUserName] = useState("");
  const [newUserPhone, setNewUserPhone] = useState("");
  const [newUserEmail, setNewUserEmail] = useState("");
  const [newUserRole, setNewUserRole] = useState<"CUSTOMER" | "MERCHANT" | "RIDER" | "OPS">("CUSTOMER");

  function notify(text: string, isError = false) {
    setActionMsg({ text, isError });
    setTimeout(() => setActionMsg(null), 3500);
  }

  const refresh = useCallback(async () => {
    if (!adminToken) return;
    try {
      const data = await merchantApi.fetchAdminOverview(adminToken);
      setOverview(data);
    } catch {
      // Ignore transient poll errors
    } finally {
      setLoading(false);
    }
  }, [adminToken]);

  useEffect(() => {
    if (!open || !adminToken) return;
    setLoading(true);
    void refresh();
    const id = setInterval(() => void refresh(), 2500);
    return () => clearInterval(id);
  }, [open, adminToken, refresh]);

  async function runAdminAction(fn: () => Promise<unknown>, successText: string) {
    try {
      await fn();
      notify(successText);
      await refresh();
    } catch (err) {
      notify(err instanceof Error ? err.message : "Action failed", true);
    }
  }

  if (!open) return null;

  if (!adminToken) {
    return (
      <div
        style={{
          position: "fixed",
          inset: 0,
          background: "rgba(2, 6, 12, 0.72)",
          display: "flex",
          alignItems: "center",
          justifyContent: "center",
          padding: 16,
          zIndex: 2000
        }}
      >
        <div
          style={{
            width: "100%",
            maxWidth: 380,
            background: "#fff",
            borderRadius: 18,
            padding: 24,
            boxShadow: "0 24px 54px rgba(0,0,0,0.35)"
          }}
        >
          <div style={{ display: "flex", justifyContent: "space-between", alignItems: "center", marginBottom: 14 }}>
            <div style={{ display: "flex", alignItems: "center", gap: 8 }}>
              <Lock size={18} color={dlsTheme.colors.primary} />
              <span style={{ fontWeight: 800, fontSize: 17 }}>Admin Access</span>
            </div>
            <button type="button" onClick={onClose} style={{ border: "none", background: "none", cursor: "pointer" }}>
              <X size={18} color={dlsTheme.colors.textMed} />
            </button>
          </div>
          <p style={{ margin: "0 0 14px", fontSize: 13, color: dlsTheme.colors.textMed }}>
            Enter the admin passcode to access full platform controls for Users, Merchants, Riders & Orders.
          </p>
          {unlockError && (
            <div
              style={{
                background: dlsTheme.colors.negativeSub,
                color: dlsTheme.colors.negativeError,
                padding: "9px 12px",
                borderRadius: 10,
                fontSize: 12.5,
                fontWeight: 700,
                marginBottom: 12
              }}
            >
              {unlockError}
            </div>
          )}
          <form
            onSubmit={async (e) => {
              e.preventDefault();
              setUnlockError(null);
              setUnlocking(true);
              try {
                const res = await merchantApi.unlockAdmin(password.trim());
                setPassword("");
                onUnlock(res.token);
              } catch (err) {
                setUnlockError(err instanceof Error ? err.message : "Invalid password");
              } finally {
                setUnlocking(false);
              }
            }}
            style={{ display: "grid", gap: 12 }}
          >
            <input
              type="password"
              autoFocus
              value={password}
              onChange={(e) => setPassword(e.target.value)}
              placeholder="Enter admin password"
              style={{
                padding: "11px 13px",
                borderRadius: 10,
                border: `1px solid ${dlsTheme.colors.borderSecondary}`,
                fontSize: 14
              }}
            />
            <button
              type="submit"
              disabled={unlocking || !password.trim()}
              style={{
                padding: "11px 16px",
                borderRadius: 10,
                border: "none",
                background: "#02060c",
                color: "#fff",
                fontWeight: 800,
                fontSize: 14,
                cursor: "pointer"
              }}
            >
              {unlocking ? "Verifying..." : "Unlock Admin Panel"}
            </button>
          </form>
        </div>
      </div>
    );
  }

  const allDishes =
    overview?.merchants.flatMap((m) =>
      m.items.map((it) => ({
        id: it.id,
        label: `${m.name} — ${it.name} (₹${(it.basePriceMinor / 100).toFixed(0)})`
      }))
    ) ?? [];

  return (
    <div
      style={{
        position: "fixed",
        inset: 0,
        background: "rgba(2, 6, 12, 0.72)",
        display: "flex",
        alignItems: "center",
        justifyContent: "center",
        padding: 14,
        zIndex: 2000
      }}
    >
      <div
        style={{
          width: "100%",
          maxWidth: 1180,
          maxHeight: "94vh",
          background: "#f4f6f8",
          borderRadius: 20,
          display: "flex",
          flexDirection: "column",
          overflow: "hidden",
          boxShadow: "0 24px 60px rgba(0,0,0,0.35)"
        }}
      >
        <div
          style={{
            background: "#02060c",
            color: "#fff",
            padding: "14px 20px",
            display: "flex",
            justifyContent: "space-between",
            alignItems: "center",
            flexWrap: "wrap",
            gap: 12
          }}
        >
          <div style={{ display: "flex", alignItems: "center", gap: 10 }}>
            <ShieldCheck size={20} color={dlsTheme.colors.primary} />
            <div>
              <div style={{ fontWeight: 800, fontSize: 16 }}>InstantCart Admin Control Center</div>
              <div style={{ fontSize: 12, color: "#9ca3af" }}>
                Full control over Customers, Merchants, Menus, Riders & Live Orders · Synced every 2.5s
              </div>
            </div>
          </div>

          <div style={{ display: "flex", gap: 8, alignItems: "center" }}>
            <button
              type="button"
              onClick={() => void refresh()}
              style={{
                display: "inline-flex",
                alignItems: "center",
                gap: 5,
                padding: "7px 12px",
                borderRadius: 8,
                border: "1px solid #374151",
                background: "transparent",
                color: "#fff",
                fontSize: 12,
                fontWeight: 700,
                cursor: "pointer"
              }}
            >
              <RefreshCw size={13} /> Sync Now
            </button>
            <button
              type="button"
              onClick={onLock}
              style={{
                padding: "7px 12px",
                borderRadius: 8,
                border: "1px solid #374151",
                background: "transparent",
                color: "#fca5a5",
                fontSize: 12,
                fontWeight: 700,
                cursor: "pointer"
              }}
            >
              Lock
            </button>
            <button
              type="button"
              onClick={onClose}
              style={{ border: "none", background: "none", color: "#fff", cursor: "pointer", padding: 4 }}
            >
              <X size={20} />
            </button>
          </div>
        </div>

        <div style={{ padding: 18, overflowY: "auto", flex: 1 }}>
          {actionMsg && (
            <div
              style={{
                marginBottom: 12,
                padding: "9px 14px",
                borderRadius: 10,
                background: actionMsg.isError ? dlsTheme.colors.negativeSub : dlsTheme.colors.positiveSub,
                color: actionMsg.isError ? dlsTheme.colors.negativeError : dlsTheme.colors.positive,
                fontSize: 13,
                fontWeight: 700
              }}
            >
              {actionMsg.text}
            </div>
          )}

          {overview && (
            <div
              style={{
                display: "grid",
                gridTemplateColumns: "repeat(auto-fit, minmax(150px, 1fr))",
                gap: 10,
                marginBottom: 16
              }}
            >
              <div style={{ background: "#fff", borderRadius: 12, padding: 12 }}>
                <div style={{ fontSize: 11, fontWeight: 700, color: dlsTheme.colors.textMed }}>USERS</div>
                <div style={{ fontSize: 20, fontWeight: 800, marginTop: 3 }}>{overview.stats.totalUsers}</div>
              </div>
              <div style={{ background: "#fff", borderRadius: 12, padding: 12 }}>
                <div style={{ fontSize: 11, fontWeight: 700, color: dlsTheme.colors.textMed }}>RESTAURANTS</div>
                <div style={{ fontSize: 20, fontWeight: 800, marginTop: 3 }}>
                  {overview.stats.onlineMerchants}/{overview.stats.totalMerchants} online
                </div>
              </div>
              <div style={{ background: "#fff", borderRadius: 12, padding: 12 }}>
                <div style={{ fontSize: 11, fontWeight: 700, color: dlsTheme.colors.textMed }}>TOTAL DISHES</div>
                <div style={{ fontSize: 20, fontWeight: 800, marginTop: 3 }}>{overview.stats.totalDishes}</div>
              </div>
              <div style={{ background: "#fff", borderRadius: 12, padding: 12 }}>
                <div style={{ fontSize: 11, fontWeight: 700, color: dlsTheme.colors.textMed }}>RIDERS</div>
                <div style={{ fontSize: 20, fontWeight: 800, marginTop: 3 }}>
                  {overview.stats.onlineRiders}/{overview.stats.totalRiders} online
                </div>
              </div>
              <div style={{ background: "#fff", borderRadius: 12, padding: 12 }}>
                <div style={{ fontSize: 11, fontWeight: 700, color: dlsTheme.colors.textMed }}>ORDERS</div>
                <div style={{ fontSize: 20, fontWeight: 800, marginTop: 3 }}>{overview.stats.totalOrders}</div>
              </div>
            </div>
          )}

          <div style={{ display: "flex", gap: 8, marginBottom: 14, flexWrap: "wrap" }}>
            {(
              [
                { id: "ORDERS", label: `Orders & Dispatch (${overview?.orders.length ?? 0})`, Icon: ShoppingBag },
                { id: "MERCHANTS", label: `Restaurants & Dishes (${overview?.merchants.length ?? 0})`, Icon: Store },
                { id: "RIDERS", label: `Riders (${overview?.riders.length ?? 0})`, Icon: Bike },
                { id: "USERS", label: `Users & Roles (${overview?.users.length ?? 0})`, Icon: Users },
                { id: "FINANCE", label: `Payouts (${overview?.payouts.length ?? 0})`, Icon: IndianRupee }
              ] as const
            ).map(({ id, label, Icon }) => {
              const active = tab === id;
              return (
                <button
                  key={id}
                  type="button"
                  onClick={() => setTab(id)}
                  style={{
                    display: "inline-flex",
                    alignItems: "center",
                    gap: 6,
                    padding: "8px 14px",
                    borderRadius: 10,
                    border: "none",
                    background: active ? dlsTheme.colors.primary : "#fff",
                    color: active ? "#fff" : dlsTheme.colors.textHigh,
                    fontWeight: 800,
                    fontSize: 13,
                    cursor: "pointer"
                  }}
                >
                  <Icon size={14} /> {label}
                </button>
              );
            })}
          </div>

          {loading && !overview ? (
            <div style={{ background: "#fff", borderRadius: 14, padding: 24, textAlign: "center", color: dlsTheme.colors.textMed }}>
              Loading admin overview...
            </div>
          ) : !overview ? null : (
            <>
              {/* ORDERS & DISPATCH TAB */}
              {tab === "ORDERS" && (
                <div style={{ display: "grid", gap: 12 }}>
                  <div style={{ background: "#fff", borderRadius: 14, padding: 14 }}>
                    <div style={{ display: "flex", justifyContent: "space-between", alignItems: "center", flexWrap: "wrap", gap: 10 }}>
                      <div style={{ fontWeight: 800, fontSize: 15 }}>Live Order Lifecycle Control</div>
                      <button
                        type="button"
                        onClick={() => setShowPlaceOrder((v) => !v)}
                        style={{
                          display: "inline-flex",
                          alignItems: "center",
                          gap: 5,
                          padding: "7px 12px",
                          borderRadius: 9,
                          border: "none",
                          background: dlsTheme.colors.primary,
                          color: "#fff",
                          fontWeight: 800,
                          fontSize: 12.5,
                          cursor: "pointer"
                        }}
                      >
                        <Plus size={14} /> {showPlaceOrder ? "Hide Order Form" : "Place Order (as Customer)"}
                      </button>
                    </div>

                    {showPlaceOrder && (
                      <form
                        onSubmit={async (e) => {
                          e.preventDefault();
                          const dishId = orderDishId || allDishes[0]?.id;
                          if (!dishId) {
                            notify("No dishes available to order", true);
                            return;
                          }
                          await runAdminAction(
                            () =>
                              merchantApi.adminPlaceOrder(adminToken, {
                                customerId: orderCustomerId || undefined,
                                items: [{ catalogItemId: dishId, quantity: Math.max(1, Number(orderQty) || 1) }],
                                paymentMethod: orderPayment,
                                formattedAddress: orderAddress
                              }),
                            "Order placed successfully!"
                          );
                          setShowPlaceOrder(false);
                        }}
                        style={{
                          marginTop: 12,
                          paddingTop: 12,
                          borderTop: `1px solid ${dlsTheme.colors.borderTertiary}`,
                          display: "grid",
                          gridTemplateColumns: "repeat(auto-fit, minmax(180px, 1fr))",
                          gap: 10
                        }}
                      >
                        <select
                          value={orderCustomerId}
                          onChange={(e) => setOrderCustomerId(e.target.value)}
                          style={{ padding: "8px 10px", borderRadius: 8, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 12.5 }}
                        >
                          <option value="">Default Admin Customer</option>
                          {overview.users.map((u) => (
                            <option key={u.id} value={u.id}>
                              {u.fullName} ({u.phone || u.email || u.id.slice(0, 6)})
                            </option>
                          ))}
                        </select>
                        <select
                          value={orderDishId || allDishes[0]?.id || ""}
                          onChange={(e) => setOrderDishId(e.target.value)}
                          style={{ padding: "8px 10px", borderRadius: 8, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 12.5 }}
                        >
                          {allDishes.map((d) => (
                            <option key={d.id} value={d.id}>
                              {d.label}
                            </option>
                          ))}
                        </select>
                        <input
                          type="number"
                          min={1}
                          value={orderQty}
                          onChange={(e) => setOrderQty(e.target.value)}
                          placeholder="Qty"
                          style={{ padding: "8px 10px", borderRadius: 8, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 12.5 }}
                        />
                        <select
                          value={orderPayment}
                          onChange={(e) => setOrderPayment(e.target.value as "COD" | "UPI" | "CARD" | "WALLET")}
                          style={{ padding: "8px 10px", borderRadius: 8, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 12.5 }}
                        >
                          <option value="COD">COD</option>
                          <option value="UPI">UPI</option>
                          <option value="CARD">CARD</option>
                          <option value="WALLET">WALLET</option>
                        </select>
                        <input
                          value={orderAddress}
                          onChange={(e) => setOrderAddress(e.target.value)}
                          placeholder="Delivery address"
                          style={{ padding: "8px 10px", borderRadius: 8, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 12.5 }}
                        />
                        <button
                          type="submit"
                          style={{
                            padding: "8px 14px",
                            borderRadius: 8,
                            border: "none",
                            background: dlsTheme.colors.positive,
                            color: "#fff",
                            fontWeight: 800,
                            fontSize: 12.5,
                            cursor: "pointer"
                          }}
                        >
                          Submit Order
                        </button>
                      </form>
                    )}
                  </div>

                  {overview.orders.length === 0 ? (
                    <div style={{ background: "#fff", borderRadius: 14, padding: 20, color: dlsTheme.colors.textMed, fontSize: 14 }}>
                      No orders placed yet. Place an order from Customer Web or use &ldquo;Place Order (as Customer)&rdquo; above.
                    </div>
                  ) : (
                    overview.orders.map((o) => (
                      <div key={o.id} style={{ background: "#fff", borderRadius: 14, padding: 14 }}>
                        <div style={{ display: "flex", justifyContent: "space-between", alignItems: "flex-start", flexWrap: "wrap", gap: 10 }}>
                          <div>
                            <div style={{ fontWeight: 800, fontSize: 15 }}>
                              Order #{o.id.slice(0, 8)} · ₹{(o.totalAmountMinor / 100).toFixed(0)} ·{" "}
                              <span style={{ color: dlsTheme.colors.primary }}>{o.status}</span>
                            </div>
                            <div style={{ fontSize: 12.5, color: dlsTheme.colors.textMed, marginTop: 2 }}>
                              Customer: <strong>{o.customerName}</strong> {o.customerPhone ? `(${o.customerPhone})` : ""} ·{" "}
                              {o.paymentMethod ?? "ONLINE"} · {o.deliveryAddress}
                            </div>
                            <div style={{ fontSize: 12.5, color: dlsTheme.colors.textHigh, marginTop: 4 }}>
                              Rider: <strong>{o.riderName ? `${o.riderName} (${o.assignmentStatus})` : "Not assigned yet"}</strong>
                            </div>
                          </div>

                          <div style={{ display: "flex", gap: 6, flexWrap: "wrap", alignItems: "center" }}>
                            {(!o.assignmentStatus ||
                              ["TIMED_OUT", "REJECTED", "EXPIRED", "CANCELLED"].includes(o.assignmentStatus)) &&
                              o.status !== "DELIVERED" &&
                              o.status !== "CANCELLED" && (
                              <>
                                <select
                                  value={riderChoiceByOrder[o.id] ?? ""}
                                  onChange={(e) =>
                                    setRiderChoiceByOrder((p) => ({ ...p, [o.id]: e.target.value }))
                                  }
                                  style={{ padding: "6px 8px", borderRadius: 8, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 12 }}
                                >
                                  <option value="">Auto-assign nearest rider</option>
                                  {overview.riders
                                    .filter((r) => r.isOnline)
                                    .map((r) => (
                                      <option key={r.id} value={r.id}>
                                        {r.name}
                                      </option>
                                    ))}
                                </select>
                                <button
                                  type="button"
                                  onClick={() =>
                                    void runAdminAction(
                                      () => merchantApi.assignRider(adminToken, o.id, riderChoiceByOrder[o.id] || undefined),
                                      `Rider assigned to order #${o.id.slice(0, 8)}`
                                    )
                                  }
                                  style={{
                                    padding: "7px 11px",
                                    borderRadius: 8,
                                    border: "none",
                                    background: "#2563eb",
                                    color: "#fff",
                                    fontWeight: 800,
                                    fontSize: 12,
                                    cursor: "pointer"
                                  }}
                                >
                                  Assign Rider
                                </button>
                              </>
                            )}
                            {o.assignmentStatus === "OFFERED" && (
                              <button
                                type="button"
                                onClick={() =>
                                  void runAdminAction(
                                    () => merchantApi.adminRiderAction(adminToken, o.id, "ACCEPT"),
                                    "Rider accepted dispatch"
                                  )
                                }
                                style={{ padding: "7px 11px", borderRadius: 8, border: "none", background: dlsTheme.colors.primary, color: "#fff", fontWeight: 800, fontSize: 12, cursor: "pointer" }}
                              >
                                Rider Accept
                              </button>
                            )}
                            {(o.assignmentStatus === "OFFERED" || o.assignmentStatus === "ACCEPTED") && (
                              <button
                                type="button"
                                onClick={() =>
                                  void runAdminAction(
                                    () => merchantApi.adminRiderAction(adminToken, o.id, "PICKUP"),
                                    "Rider picked up order"
                                  )
                                }
                                style={{ padding: "7px 11px", borderRadius: 8, border: "none", background: "#02060c", color: "#fff", fontWeight: 800, fontSize: 12, cursor: "pointer" }}
                              >
                                Rider Pickup
                              </button>
                            )}
                            {o.assignmentStatus === "ACTIVE" && o.status !== "DELIVERED" && (
                              <button
                                type="button"
                                onClick={() =>
                                  void runAdminAction(
                                    () => merchantApi.adminRiderAction(adminToken, o.id, "DELIVER"),
                                    "Order marked delivered & settled!"
                                  )
                                }
                                style={{ padding: "7px 11px", borderRadius: 8, border: "none", background: dlsTheme.colors.positive, color: "#fff", fontWeight: 800, fontSize: 12, cursor: "pointer" }}
                              >
                                Rider Deliver
                              </button>
                            )}
                          </div>
                        </div>

                        <div style={{ marginTop: 10, display: "grid", gap: 6 }}>
                          {o.merchantOrders.map((mo) => (
                            <div
                              key={mo.id}
                              style={{
                                background: dlsTheme.colors.bgSecondary,
                                borderRadius: 10,
                                padding: "8px 12px",
                                display: "flex",
                                justifyContent: "space-between",
                                alignItems: "center",
                                flexWrap: "wrap",
                                gap: 8
                              }}
                            >
                              <div style={{ fontSize: 12.5 }}>
                                <strong>{mo.merchantName}</strong> · {mo.status} ·{" "}
                                {mo.items.map((i) => `${i.title}×${i.quantity}`).join(", ")}
                              </div>
                              <div style={{ display: "flex", gap: 6 }}>
                                {mo.status === "AWAITING_ACCEPTANCE" && (
                                  <button
                                    type="button"
                                    onClick={() =>
                                      void runAdminAction(
                                        () => merchantApi.acceptOrder(adminToken, o.id, mo.id),
                                        `${mo.merchantName} accepted`
                                      )
                                    }
                                    style={{ padding: "4px 9px", borderRadius: 6, border: "none", background: dlsTheme.colors.positive, color: "#fff", fontSize: 11.5, fontWeight: 800, cursor: "pointer" }}
                                  >
                                    Accept
                                  </button>
                                )}
                                {(mo.status === "READY_TO_PREP" || mo.status === "SCHEDULED_HOLD") && (
                                  <button
                                    type="button"
                                    onClick={() =>
                                      void runAdminAction(
                                        () => merchantApi.updateOrderStatus(adminToken, o.id, mo.id, "PREPARING"),
                                        `${mo.merchantName} preparing`
                                      )
                                    }
                                    style={{ padding: "4px 9px", borderRadius: 6, border: "none", background: dlsTheme.colors.primary, color: "#fff", fontSize: 11.5, fontWeight: 800, cursor: "pointer" }}
                                  >
                                    Prepare
                                  </button>
                                )}
                                {(mo.status === "PREPARING" || mo.status === "PACKING") && (
                                  <button
                                    type="button"
                                    onClick={() =>
                                      void runAdminAction(
                                        () => merchantApi.updateOrderStatus(adminToken, o.id, mo.id, "READY_FOR_PICKUP"),
                                        `${mo.merchantName} ready for pickup`
                                      )
                                    }
                                    style={{ padding: "4px 9px", borderRadius: 6, border: "none", background: dlsTheme.colors.positive, color: "#fff", fontSize: 11.5, fontWeight: 800, cursor: "pointer" }}
                                  >
                                    Mark Ready
                                  </button>
                                )}
                              </div>
                            </div>
                          ))}
                        </div>
                      </div>
                    ))
                  )}
                </div>
              )}

              {/* RESTAURANTS & DISHES TAB */}
              {tab === "MERCHANTS" && (
                <div style={{ display: "grid", gap: 14 }}>
                  <div style={{ background: "#fff", borderRadius: 14, padding: 14 }}>
                    <div style={{ display: "flex", justifyContent: "space-between", alignItems: "center", flexWrap: "wrap", gap: 10 }}>
                      <div style={{ fontWeight: 800, fontSize: 15 }}>Manage All Restaurants & Menus</div>
                      <button
                        type="button"
                        onClick={() => {
                          setEditingStoreId(null);
                          setStoreOwnerId("");
                          setStoreName("");
                          setStoreArea("");
                          setStoreAddress("");
                          setStoreOfferBadge("");
                          setStoreImageUrl("");
                          setShowStoreForm((v) => !v);
                        }}
                        style={{
                          display: "inline-flex",
                          alignItems: "center",
                          gap: 5,
                          padding: "8px 14px",
                          borderRadius: 9,
                          border: "none",
                          background: dlsTheme.colors.primary,
                          color: "#fff",
                          fontWeight: 800,
                          fontSize: 12.5,
                          cursor: "pointer"
                        }}
                      >
                        <Plus size={14} /> {showStoreForm ? "Close Form" : "Add Restaurant"}
                      </button>
                    </div>

                    {showStoreForm && (
                      <form
                        onSubmit={async (e) => {
                          e.preventDefault();
                          const payload = {
                            name: storeName.trim(),
                            city: storeCity.trim() || "Bengaluru",
                            area: storeArea.trim(),
                            address: storeAddress.trim(),
                            cuisines: storeCuisines.split(",").map((s) => s.trim()).filter(Boolean),
                            costForTwoRupees: Math.max(50, Number(storeCostForTwo) || 400),
                            baselinePrepMinutes: Math.max(5, Number(storePrepMins) || 15),
                            isVegOnly: storeVegOnly,
                            offerBadgeText: storeOfferBadge.trim() || undefined,
                            imageUrl: storeImageUrl.trim() || undefined,
                            ...(storeOwnerId ? { ownerUserId: storeOwnerId } : {})
                          };
                          await runAdminAction(
                            () =>
                              editingStoreId
                                ? merchantApi.updateStore(adminToken, editingStoreId, payload)
                                : merchantApi.registerStore(adminToken, payload),
                            editingStoreId ? "Restaurant updated!" : "Restaurant registered!"
                          );
                          setShowStoreForm(false);
                          setEditingStoreId(null);
                        }}
                        style={{
                          marginTop: 12,
                          paddingTop: 12,
                          borderTop: `1px solid ${dlsTheme.colors.borderTertiary}`,
                          display: "grid",
                          gridTemplateColumns: "repeat(auto-fit, minmax(190px, 1fr))",
                          gap: 10
                        }}
                      >
                        <input
                          required
                          value={storeName}
                          onChange={(e) => setStoreName(e.target.value)}
                          placeholder="Restaurant Name *"
                          style={{ padding: "8px 10px", borderRadius: 8, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 13 }}
                        />
                        <input
                          required
                          value={storeArea}
                          onChange={(e) => setStoreArea(e.target.value)}
                          placeholder="Area (e.g. Indiranagar) *"
                          style={{ padding: "8px 10px", borderRadius: 8, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 13 }}
                        />
                        <input
                          value={storeCity}
                          onChange={(e) => setStoreCity(e.target.value)}
                          placeholder="City"
                          style={{ padding: "8px 10px", borderRadius: 8, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 13 }}
                        />
                        <input
                          required
                          value={storeAddress}
                          onChange={(e) => setStoreAddress(e.target.value)}
                          placeholder="Full Address *"
                          style={{ padding: "8px 10px", borderRadius: 8, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 13 }}
                        />
                        <input
                          value={storeCuisines}
                          onChange={(e) => setStoreCuisines(e.target.value)}
                          placeholder="Cuisines (comma separated)"
                          style={{ padding: "8px 10px", borderRadius: 8, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 13 }}
                        />
                        <input
                          type="number"
                          value={storeCostForTwo}
                          onChange={(e) => setStoreCostForTwo(e.target.value)}
                          placeholder="Cost for two (₹)"
                          style={{ padding: "8px 10px", borderRadius: 8, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 13 }}
                        />
                        <input
                          type="number"
                          value={storePrepMins}
                          onChange={(e) => setStorePrepMins(e.target.value)}
                          placeholder="Prep mins"
                          style={{ padding: "8px 10px", borderRadius: 8, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 13 }}
                        />
                        <input
                          value={storeOfferBadge}
                          onChange={(e) => setStoreOfferBadge(e.target.value)}
                          placeholder="Offer Badge (optional)"
                          style={{ padding: "8px 10px", borderRadius: 8, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 13 }}
                        />
                        <input
                          value={storeImageUrl}
                          onChange={(e) => setStoreImageUrl(e.target.value)}
                          placeholder="Cover Image URL (optional)"
                          style={{ padding: "8px 10px", borderRadius: 8, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 13 }}
                        />
                        {!editingStoreId && (
                          <select
                            value={storeOwnerId}
                            onChange={(e) => setStoreOwnerId(e.target.value)}
                            style={{ padding: "8px 10px", borderRadius: 8, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 13 }}
                          >
                            <option value="">Assign Owner: Admin</option>
                            {overview.users.map((u) => (
                              <option key={u.id} value={u.id}>
                                Owner: {u.fullName}
                              </option>
                            ))}
                          </select>
                        )}
                        <label style={{ display: "flex", alignItems: "center", gap: 6, fontSize: 13, fontWeight: 700 }}>
                          <input type="checkbox" checked={storeVegOnly} onChange={(e) => setStoreVegOnly(e.target.checked)} />
                          Pure Veg Only
                        </label>
                        <button
                          type="submit"
                          style={{
                            padding: "8px 14px",
                            borderRadius: 8,
                            border: "none",
                            background: dlsTheme.colors.positive,
                            color: "#fff",
                            fontWeight: 800,
                            fontSize: 13,
                            cursor: "pointer"
                          }}
                        >
                          {editingStoreId ? "Save Restaurant" : "Create Restaurant"}
                        </button>
                      </form>
                    )}
                  </div>

                  <style>{`
                    @keyframes icAdminBlinkDot {
                      0%, 100% { opacity: 1; transform: scale(1); }
                      50% { opacity: 0.25; transform: scale(0.8); }
                    }
                  `}</style>
                  {(() => {
                    const getMerchantStage = (merchantId: string, merchantName: string) => {
                      const activeMos = overview.orders.flatMap((o) =>
                        o.merchantOrders.filter(
                          (mo) =>
                            (mo.merchantId === merchantId || mo.merchantName === merchantName) &&
                            !["COMPLETED", "PICKED_UP", "REJECTED", "CANCELLED", "UNABLE_TO_FULFILL"].includes(mo.status)
                        )
                      );
                      if (activeMos.length === 0) return null;
                      if (activeMos.some((mo) => mo.status === "READY_FOR_PICKUP")) {
                        return {
                          color: "#16a34a",
                          bg: "#dcfce7",
                          barBg: "linear-gradient(90deg, #16a34a 0%, #22c55e 100%)",
                          label: "Ready for Dispatch / Handover",
                          shortLabel: "Ready for Dispatch",
                          count: activeMos.length
                        };
                      }
                      if (activeMos.some((mo) => mo.status === "PREPARING" || mo.status === "PACKING")) {
                        return {
                          color: "#a16207",
                          bg: "#fef9c3",
                          barBg: "linear-gradient(90deg, #eab308 0%, #facc15 100%)",
                          label: "Preparing Food",
                          shortLabel: "Preparing",
                          count: activeMos.length
                        };
                      }
                      return {
                        color: "#dc2626",
                        bg: "#fee2e2",
                        barBg: "linear-gradient(90deg, #dc2626 0%, #ef4444 100%)",
                        label: "About to Start Prep",
                        shortLabel: "About to Prep",
                        count: activeMos.length
                      };
                    };

                    const activeStore = selectedStoreId
                      ? overview.merchants.find((x) => x.id === selectedStoreId)
                      : undefined;

                    if (!activeStore) {
                      return (
                        <div
                          style={{
                            display: "grid",
                            gridTemplateColumns: "repeat(auto-fill, minmax(340px, 1fr))",
                            gap: 14
                          }}
                        >
                          {overview.merchants.map((m) => {
                            const stage = getMerchantStage(m.id, m.name);
                            const vis = getStoreVisual(m);
                            const photo = vis.photoUrl;
                            return (
                              <div
                                key={m.id}
                                onClick={() => setSelectedStoreId(m.id)}
                                style={{
                                  background: "#fff",
                                  borderRadius: 16,
                                  padding: 14,
                                  border: `1.5px solid ${stage ? stage.color + "55" : dlsTheme.colors.borderTertiary}`,
                                  display: "flex",
                                  gap: 14,
                                  alignItems: "stretch",
                                  cursor: "pointer",
                                  boxShadow: "0 4px 14px rgba(2,6,12,0.05)"
                                }}
                              >
                                <div
                                  style={{
                                    width: 112,
                                    height: 118,
                                    borderRadius: 14,
                                    background: vis.gradient,
                                    position: "relative",
                                    flexShrink: 0,
                                    overflow: "hidden",
                                    boxShadow: "0 4px 12px rgba(0,0,0,0.12)"
                                  }}
                                >
                                  {photo && (
                                    <img
                                      src={photo}
                                      alt={m.name}
                                      style={{ width: "100%", height: "100%", objectFit: "cover", display: "block" }}
                                      onError={(e) => {
                                        (e.currentTarget as HTMLImageElement).style.display = "none";
                                      }}
                                    />
                                  )}
                                  {m.offerBadgeText && (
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
                                      {m.offerBadgeText}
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
                                        {m.name}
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
                                              animation: "icAdminBlinkDot 1s ease-in-out infinite"
                                            }}
                                          />
                                          {stage.shortLabel}
                                        </span>
                                      ) : (
                                        <span
                                          style={{
                                            padding: "2px 8px",
                                            borderRadius: 999,
                                            fontSize: 10.5,
                                            fontWeight: 800,
                                            background: m.isOpen ? dlsTheme.colors.positiveSub : dlsTheme.colors.negativeSub,
                                            color: m.isOpen ? dlsTheme.colors.positive : dlsTheme.colors.negativeError,
                                            flexShrink: 0
                                          }}
                                        >
                                          {m.isOpen ? "Online" : "Offline"}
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
                                        4.6 • {Math.round((m.baselinePrepSec ?? 900) / 60)} mins prep
                                      </span>
                                    </div>

                                    <div style={{ fontSize: 12, color: dlsTheme.colors.textMed, marginTop: 3, whiteSpace: "nowrap", overflow: "hidden", textOverflow: "ellipsis" }}>
                                      {(m.cuisines ?? ["Indian"]).join(", ")}
                                    </div>
                                    <div style={{ fontSize: 11.5, color: dlsTheme.colors.textMed, marginTop: 2 }}>
                                      {m.area}, {m.city} · Owner: {m.ownerName}
                                    </div>
                                  </div>

                                  <div style={{ display: "flex", justifyContent: "space-between", alignItems: "center", marginTop: 8 }}>
                                    <span style={{ fontSize: 11.5, fontWeight: 700, color: dlsTheme.colors.textMed }}>
                                      {m.itemCount} {m.itemCount === 1 ? "dish" : "dishes"}
                                      {stage ? ` · ${stage.count} active` : ""}
                                    </span>
                                    <span style={{ fontSize: 11.5, fontWeight: 800, color: dlsTheme.colors.primary }}>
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

                    const m = activeStore;
                    const stage = getMerchantStage(m.id, m.name);
                    return (
                      <div key={m.id} style={{ background: "#fff", borderRadius: 14, overflow: "hidden", border: `1px solid ${dlsTheme.colors.borderTertiary}` }}>
                        {/* Top Kitchen Status Bar (Red / Yellow / Green) */}
                        <div
                          style={{
                            background: stage ? stage.barBg : dlsTheme.colors.bgSecondary,
                            color: stage ? (stage.shortLabel === "Preparing" ? "#422006" : "#fff") : dlsTheme.colors.textMed,
                            padding: "10px 16px",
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
                                  animation: "icAdminBlinkDot 1s ease-in-out infinite"
                                }}
                              />
                            )}
                            <span>
                              {stage
                                ? `${stage.label} (${stage.count} active order${stage.count > 1 ? "s" : ""})`
                                : "No Active Kitchen Orders"}
                            </span>
                          </div>
                          <button
                            type="button"
                            onClick={() => setSelectedStoreId(null)}
                            style={{
                              border: "none",
                              background: "rgba(0,0,0,0.16)",
                              color: stage ? (stage.shortLabel === "Preparing" ? "#422006" : "#fff") : dlsTheme.colors.textHigh,
                              borderRadius: 8,
                              padding: "5px 10px",
                              fontSize: 11.5,
                              fontWeight: 800,
                              cursor: "pointer"
                            }}
                          >
                            ← All Restaurants
                          </button>
                        </div>

                        <div style={{ padding: 16 }}>
                          <div style={{ display: "flex", justifyContent: "space-between", alignItems: "center", flexWrap: "wrap", gap: 10 }}>
                            <div style={{ display: "flex", alignItems: "center", gap: 10 }}>
                              <img
                                src={getStoreVisual(m).photoUrl}
                                alt={m.name}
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
                                <div style={{ fontWeight: 800, fontSize: 16 }}>
                                  {m.name} {m.isVegOnly ? "(Pure Veg)" : ""}
                                </div>
                                <div style={{ fontSize: 12.5, color: dlsTheme.colors.textMed }}>
                                  {m.area}, {m.city} · Owner: <strong>{m.ownerName}</strong> · {m.itemCount} dishes
                                </div>
                              </div>
                            </div>
                        <div style={{ display: "flex", gap: 6, flexWrap: "wrap" }}>
                          <button
                            type="button"
                            onClick={() => {
                              setDishTargetStoreId(dishTargetStoreId === m.id && !editingDishId ? null : m.id);
                              setEditingDishId(null);
                              setDishName("");
                              setDishPrice("");
                              setDishPackaging("15");
                              setDishCategory("Recommended");
                              setDishDietary(m.isVegOnly ? "VEG" : "NON_VEG");
                              setDishDesc("");
                              setDishImageUrl("");
                              setDishBestseller(false);
                            }}
                            style={{
                              display: "inline-flex",
                              alignItems: "center",
                              gap: 4,
                              padding: "6px 10px",
                              borderRadius: 8,
                              border: `1px solid ${dlsTheme.colors.primary}`,
                              background: dlsTheme.colors.primarySub,
                              color: dlsTheme.colors.primary,
                              fontWeight: 800,
                              fontSize: 12,
                              cursor: "pointer"
                            }}
                          >
                            <Plus size={13} /> Add Dish
                          </button>
                          <button
                            type="button"
                            onClick={() => {
                              setEditingStoreId(m.id);
                              setStoreName(m.name);
                              setStoreArea(m.area);
                              setStoreCity(m.city);
                              setStoreAddress(m.address ?? "");
                              setStoreCuisines((m.cuisines ?? []).join(", "));
                              setStoreCostForTwo(String(Math.round((m.costForTwoMinor ?? 40000) / 100)));
                              setStorePrepMins(String(Math.round((m.baselinePrepSec ?? 900) / 60)));
                              setStoreVegOnly(m.isVegOnly);
                              setStoreOfferBadge(m.offerBadgeText ?? "");
                              setStoreImageUrl(m.imageUrl ?? "");
                              setShowStoreForm(true);
                            }}
                            style={{ padding: "6px 10px", borderRadius: 8, border: `1px solid ${dlsTheme.colors.borderSecondary}`, background: "#fff", fontWeight: 700, fontSize: 12, cursor: "pointer" }}
                          >
                            <Pencil size={12} /> Edit
                          </button>
                          <button
                            type="button"
                            onClick={() =>
                              void runAdminAction(
                                () => merchantApi.setStoreStatus(adminToken, m.id, !m.isOpen, 0),
                                `${m.name} is now ${!m.isOpen ? "Online" : "Offline"}`
                              )
                            }
                            style={{
                              padding: "6px 12px",
                              borderRadius: 8,
                              border: "none",
                              background: m.isOpen ? dlsTheme.colors.positiveSub : dlsTheme.colors.negativeSub,
                              color: m.isOpen ? dlsTheme.colors.positive : dlsTheme.colors.negativeError,
                              fontWeight: 800,
                              fontSize: 12,
                              cursor: "pointer"
                            }}
                          >
                            {m.isOpen ? "Online" : "Offline"}
                          </button>
                          <button
                            type="button"
                            onClick={() => {
                              if (window.confirm(`Delete restaurant "${m.name}"?`)) {
                                void runAdminAction(
                                  () => merchantApi.adminDeleteStore(adminToken, m.id),
                                  `Deleted ${m.name}`
                                );
                              }
                            }}
                            style={{
                              padding: "6px 10px",
                              borderRadius: 8,
                              border: `1px solid ${dlsTheme.colors.negativeError}`,
                              background: "#fff",
                              color: dlsTheme.colors.negativeError,
                              cursor: "pointer"
                            }}
                          >
                            <Trash2 size={13} />
                          </button>
                        </div>
                      </div>

                      {dishTargetStoreId === m.id && (
                        <form
                          onSubmit={async (e) => {
                            e.preventDefault();
                            const payload = {
                              name: dishName.trim(),
                              description: dishDesc.trim(),
                              categoryName: dishCategory.trim() || "Recommended",
                              priceRupees: Number(dishPrice),
                              packagingRupees: Math.max(0, Number(dishPackaging) || 0),
                              dietaryTag: dishDietary,
                              imageUrl: dishImageUrl.trim() || undefined,
                              isBestseller: dishBestseller,
                              isRecommended: true,
                              inStock: true
                            };
                            await runAdminAction(
                              () =>
                                editingDishId
                                  ? merchantApi.updateDish(adminToken, m.id, editingDishId, payload)
                                  : merchantApi.addDish(adminToken, m.id, payload),
                              editingDishId ? "Dish updated!" : `Dish added to ${m.name}!`
                            );
                            setDishTargetStoreId(null);
                            setEditingDishId(null);
                          }}
                          style={{
                            marginTop: 12,
                            padding: 12,
                            borderRadius: 10,
                            background: dlsTheme.colors.bgSecondary,
                            display: "grid",
                            gridTemplateColumns: "repeat(auto-fit, minmax(160px, 1fr))",
                            gap: 8
                          }}
                        >
                          <input
                            required
                            value={dishName}
                            onChange={(e) => setDishName(e.target.value)}
                            placeholder="Dish Name *"
                            style={{ padding: "7px 10px", borderRadius: 8, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 12.5 }}
                          />
                          <input
                            required
                            type="number"
                            min={1}
                            value={dishPrice}
                            onChange={(e) => setDishPrice(e.target.value)}
                            placeholder="Price (₹) *"
                            style={{ padding: "7px 10px", borderRadius: 8, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 12.5 }}
                          />
                          <input
                            value={dishCategory}
                            onChange={(e) => setDishCategory(e.target.value)}
                            placeholder="Category (e.g. Main Course)"
                            style={{ padding: "7px 10px", borderRadius: 8, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 12.5 }}
                          />
                          <select
                            value={dishDietary}
                            onChange={(e) => setDishDietary(e.target.value as "VEG" | "NON_VEG" | "EGG")}
                            style={{ padding: "7px 10px", borderRadius: 8, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 12.5 }}
                          >
                            <option value="VEG">Veg</option>
                            <option value="NON_VEG">Non-Veg</option>
                            <option value="EGG">Egg</option>
                          </select>
                          <input
                            value={dishImageUrl}
                            onChange={(e) => setDishImageUrl(e.target.value)}
                            placeholder="Image URL (optional)"
                            style={{ padding: "7px 10px", borderRadius: 8, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 12.5 }}
                          />
                          <label style={{ display: "inline-flex", alignItems: "center", gap: 5, padding: "7px 10px", borderRadius: 8, border: `1px solid ${dlsTheme.colors.borderSecondary}`, background: "#fff", fontSize: 12, fontWeight: 700, cursor: "pointer" }}>
                            <ImagePlus size={14} /> Upload Photo
                            <input
                              type="file"
                              accept="image/*"
                              style={{ display: "none" }}
                              onChange={(e) => {
                                const f = e.target.files?.[0];
                                if (!f) return;
                                const r = new FileReader();
                                r.onload = () => {
                                  if (typeof r.result === "string") setDishImageUrl(r.result);
                                };
                                r.readAsDataURL(f);
                              }}
                            />
                          </label>
                          <input
                            value={dishDesc}
                            onChange={(e) => setDishDesc(e.target.value)}
                            placeholder="Description"
                            style={{ padding: "7px 10px", borderRadius: 8, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 12.5 }}
                          />
                          <label style={{ display: "flex", alignItems: "center", gap: 6, fontSize: 12, fontWeight: 700 }}>
                            <input type="checkbox" checked={dishBestseller} onChange={(e) => setDishBestseller(e.target.checked)} />
                            Bestseller
                          </label>
                          <button
                            type="submit"
                            style={{ padding: "7px 12px", borderRadius: 8, border: "none", background: dlsTheme.colors.positive, color: "#fff", fontWeight: 800, fontSize: 12.5, cursor: "pointer" }}
                          >
                            {editingDishId ? "Save Dish" : "Save New Dish"}
                          </button>
                        </form>
                      )}

                      {m.items.length > 0 && (
                        <div style={{ marginTop: 10, display: "grid", gap: 6 }}>
                          {m.items.map((item) => (
                            <div
                              key={item.id}
                              style={{
                                display: "flex",
                                justifyContent: "space-between",
                                alignItems: "center",
                                gap: 10,
                                padding: "8px 10px",
                                borderRadius: 10,
                                border: `1px solid ${dlsTheme.colors.borderTertiary}`
                              }}
                            >
                              <div style={{ display: "flex", alignItems: "center", gap: 10 }}>
                                <div style={{ width: 38, height: 38, borderRadius: 8, background: dlsTheme.colors.bgSecondary, overflow: "hidden", display: "flex", alignItems: "center", justifyContent: "center" }}>
                                  <img
                                    src={getDishPhoto(item)}
                                    alt={item.name}
                                    onError={(e) => {
                                      e.currentTarget.style.display = "none";
                                    }}
                                    style={{ width: "100%", height: "100%", objectFit: "cover", display: "block" }}
                                  />
                                </div>
                                <div>
                                  <div style={{ fontWeight: 700, fontSize: 13 }}>
                                    {item.name} · ₹{(item.basePriceMinor / 100).toFixed(0)}
                                  </div>
                                  <div style={{ fontSize: 11.5, color: dlsTheme.colors.textMed }}>
                                    {item.categoryName} · {item.dietaryTag}
                                  </div>
                                </div>
                              </div>
                              <div style={{ display: "flex", gap: 6 }}>
                                <button
                                  type="button"
                                  onClick={() => {
                                    setDishTargetStoreId(m.id);
                                    setEditingDishId(item.id);
                                    setDishName(item.name);
                                    setDishPrice(String(item.basePriceMinor / 100));
                                    setDishPackaging(String((item.packagingMinor ?? 0) / 100));
                                    setDishCategory(item.categoryName ?? "Recommended");
                                    setDishDietary((item.dietaryTag as "VEG" | "NON_VEG" | "EGG") ?? "VEG");
                                    setDishDesc(item.description ?? "");
                                    setDishImageUrl(item.imageUrl ?? "");
                                    setDishBestseller(Boolean(item.isBestseller));
                                  }}
                                  style={{ padding: "5px 8px", borderRadius: 7, border: `1px solid ${dlsTheme.colors.borderSecondary}`, background: "#fff", cursor: "pointer" }}
                                  title="Edit dish"
                                >
                                  <Pencil size={12} />
                                </button>
                                <button
                                  type="button"
                                  onClick={() =>
                                    void runAdminAction(
                                      () => merchantApi.setItemStock(adminToken, item.id, !item.inStock),
                                      `${item.name} marked ${!item.inStock ? "In Stock" : "Out of Stock"}`
                                    )
                                  }
                                  style={{
                                    padding: "5px 9px",
                                    borderRadius: 7,
                                    border: `1px solid ${item.inStock ? dlsTheme.colors.positive : dlsTheme.colors.negativeError}`,
                                    background: "#fff",
                                    color: item.inStock ? dlsTheme.colors.positive : dlsTheme.colors.negativeError,
                                    fontSize: 11.5,
                                    fontWeight: 700,
                                    cursor: "pointer"
                                  }}
                                >
                                  {item.inStock ? "In Stock" : "Out"}
                                </button>
                                <button
                                  type="button"
                                  onClick={() =>
                                    void runAdminAction(
                                      () => merchantApi.deleteDish(adminToken, m.id, item.id),
                                      `Deleted ${item.name}`
                                    )
                                  }
                                  style={{ padding: "5px 8px", borderRadius: 7, border: `1px solid ${dlsTheme.colors.negativeError}`, background: "#fff", color: dlsTheme.colors.negativeError, cursor: "pointer" }}
                                  title="Delete dish"
                                >
                                  <Trash2 size={12} />
                                </button>
                              </div>
                            </div>
                          ))}
                        </div>
                      )}
                        </div>
                      </div>
                    );
                  })()}
                </div>
              )}

              {/* RIDERS TAB */}
              {tab === "RIDERS" && (
                <div style={{ display: "grid", gap: 12 }}>
                  <form
                    onSubmit={async (e) => {
                      e.preventDefault();
                      await runAdminAction(
                        () => merchantApi.adminCreateRider(adminToken, { name: riderName, phone: riderPhone }),
                        `Rider ${riderName} registered!`
                      );
                      setRiderName("");
                      setRiderPhone("");
                    }}
                    style={{ background: "#fff", borderRadius: 14, padding: 14, display: "flex", gap: 10, flexWrap: "wrap", alignItems: "center" }}
                  >
                    <span style={{ fontWeight: 800, fontSize: 14 }}>Register Rider:</span>
                    <input
                      required
                      value={riderName}
                      onChange={(e) => setRiderName(e.target.value)}
                      placeholder="Rider Full Name"
                      style={{ flex: 1, minWidth: 160, padding: "8px 10px", borderRadius: 8, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 13 }}
                    />
                    <input
                      required
                      value={riderPhone}
                      onChange={(e) => setRiderPhone(e.target.value)}
                      placeholder="10-digit Phone"
                      style={{ width: 160, padding: "8px 10px", borderRadius: 8, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 13 }}
                    />
                    <button
                      type="submit"
                      style={{ padding: "8px 14px", borderRadius: 8, border: "none", background: dlsTheme.colors.primary, color: "#fff", fontWeight: 800, fontSize: 13, cursor: "pointer" }}
                    >
                      + Add Rider
                    </button>
                  </form>

                  <div style={{ background: "#fff", borderRadius: 14, padding: 14, display: "grid", gap: 10 }}>
                    {overview.riders.map((r) => (
                      <div
                        key={r.id}
                        style={{
                          border: `1px solid ${dlsTheme.colors.borderTertiary}`,
                          borderRadius: 12,
                          padding: 12,
                          display: "flex",
                          justifyContent: "space-between",
                          alignItems: "center",
                          flexWrap: "wrap",
                          gap: 10
                        }}
                      >
                        <div>
                          <div style={{ fontWeight: 800, fontSize: 14 }}>{r.name}</div>
                          <div style={{ fontSize: 12.5, color: dlsTheme.colors.textMed }}>
                            GPS: {r.lat.toFixed(4)}, {r.lng.toFixed(4)} ·{" "}
                            {r.activeOrderId
                              ? `Active Order #${r.activeOrderId.slice(0, 8)} (${r.activeAssignmentStatus})`
                              : "Idle / Available"}
                          </div>
                        </div>
                        <button
                          type="button"
                          onClick={() =>
                            void runAdminAction(
                              () => merchantApi.adminToggleRiderStatus(adminToken, r.id, !r.isOnline),
                              `Rider ${r.name} is now ${!r.isOnline ? "Online" : "Offline"}`
                            )
                          }
                          style={{
                            padding: "6px 12px",
                            borderRadius: 8,
                            border: "none",
                            background: r.isOnline ? dlsTheme.colors.positiveSub : dlsTheme.colors.negativeSub,
                            color: r.isOnline ? dlsTheme.colors.positive : dlsTheme.colors.negativeError,
                            fontWeight: 800,
                            fontSize: 12,
                            cursor: "pointer"
                          }}
                        >
                          {r.isOnline ? "Online" : "Offline"}
                        </button>
                      </div>
                    ))}
                  </div>
                </div>
              )}

              {/* USERS & ROLES TAB */}
              {tab === "USERS" && (
                <div style={{ display: "grid", gap: 12 }}>
                  <form
                    onSubmit={async (e) => {
                      e.preventDefault();
                      await runAdminAction(
                        () =>
                          merchantApi.adminCreateUser(adminToken, {
                            fullName: newUserName,
                            phone: newUserPhone || undefined,
                            email: newUserEmail || undefined,
                            roles: [newUserRole]
                          }),
                        `User ${newUserName} created!`
                      );
                      setNewUserName("");
                      setNewUserPhone("");
                      setNewUserEmail("");
                    }}
                    style={{ background: "#fff", borderRadius: 14, padding: 14, display: "flex", gap: 8, flexWrap: "wrap", alignItems: "center" }}
                  >
                    <span style={{ fontWeight: 800, fontSize: 14 }}>Create User:</span>
                    <input
                      required
                      value={newUserName}
                      onChange={(e) => setNewUserName(e.target.value)}
                      placeholder="Full Name *"
                      style={{ flex: 1, minWidth: 140, padding: "8px 10px", borderRadius: 8, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 12.5 }}
                    />
                    <input
                      value={newUserPhone}
                      onChange={(e) => setNewUserPhone(e.target.value)}
                      placeholder="Phone"
                      style={{ width: 130, padding: "8px 10px", borderRadius: 8, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 12.5 }}
                    />
                    <input
                      value={newUserEmail}
                      onChange={(e) => setNewUserEmail(e.target.value)}
                      placeholder="Email"
                      style={{ width: 170, padding: "8px 10px", borderRadius: 8, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 12.5 }}
                    />
                    <select
                      value={newUserRole}
                      onChange={(e) => setNewUserRole(e.target.value as "CUSTOMER" | "MERCHANT" | "RIDER" | "OPS")}
                      style={{ padding: "8px 10px", borderRadius: 8, border: `1px solid ${dlsTheme.colors.borderSecondary}`, fontSize: 12.5 }}
                    >
                      <option value="CUSTOMER">CUSTOMER</option>
                      <option value="MERCHANT">MERCHANT</option>
                      <option value="RIDER">RIDER</option>
                      <option value="OPS">OPS</option>
                    </select>
                    <button
                      type="submit"
                      style={{ padding: "8px 14px", borderRadius: 8, border: "none", background: dlsTheme.colors.primary, color: "#fff", fontWeight: 800, fontSize: 12.5, cursor: "pointer" }}
                    >
                      + Create
                    </button>
                  </form>

                  <div style={{ background: "#fff", borderRadius: 14, padding: 14, display: "grid", gap: 8 }}>
                    {overview.users.map((u) => (
                      <div
                        key={u.id}
                        style={{
                          border: `1px solid ${dlsTheme.colors.borderTertiary}`,
                          borderRadius: 12,
                          padding: 12,
                          display: "flex",
                          justifyContent: "space-between",
                          alignItems: "center",
                          flexWrap: "wrap",
                          gap: 8
                        }}
                      >
                        <div>
                          <div style={{ fontWeight: 800, fontSize: 14 }}>{u.fullName}</div>
                          <div style={{ fontSize: 12, color: dlsTheme.colors.textMed }}>
                            {u.phone ? `+91 ${u.phone}` : ""}
                            {u.phone && u.email ? " · " : ""}
                            {u.email ?? ""}
                            {u.authProvider ? ` · ${u.authProvider}` : ""}
                          </div>
                        </div>
                        <div style={{ display: "flex", gap: 6, flexWrap: "wrap" }}>
                          {(["CUSTOMER", "MERCHANT", "RIDER", "OPS", "ADMIN"] as const).map((role) => {
                            const hasRole = u.roles.includes(role);
                            return (
                              <button
                                key={role}
                                type="button"
                                onClick={() => {
                                  const next = hasRole
                                    ? u.roles.filter((r) => r !== role)
                                    : [...u.roles, role];
                                  if (next.length === 0) return;
                                  void runAdminAction(
                                    () => merchantApi.adminUpdateUserRoles(adminToken, u.id, next),
                                    `Updated roles for ${u.fullName}`
                                  );
                                }}
                                style={{
                                  fontSize: 11,
                                  fontWeight: 800,
                                  padding: "4px 9px",
                                  borderRadius: 999,
                                  border: `1px solid ${hasRole ? dlsTheme.colors.primary : dlsTheme.colors.borderSecondary}`,
                                  background: hasRole ? dlsTheme.colors.primarySub : "#fff",
                                  color: hasRole ? dlsTheme.colors.primary : dlsTheme.colors.textLow,
                                  cursor: "pointer"
                                }}
                              >
                                {hasRole ? "✓ " : ""}{role}
                              </button>
                            );
                          })}
                        </div>
                      </div>
                    ))}
                  </div>
                </div>
              )}

              {/* PAYOUTS & RECONCILIATION TAB */}
              {tab === "FINANCE" && (
                <div style={{ display: "grid", gap: 12 }}>
                  {overview.reconciliation && (
                    <div style={{ background: "#fff", borderRadius: 14, padding: 16, display: "grid", gridTemplateColumns: "repeat(auto-fit, minmax(160px, 1fr))", gap: 10 }}>
                      <div>
                        <div style={{ fontSize: 11, fontWeight: 700, color: dlsTheme.colors.textMed }}>ORDERS SETTLED</div>
                        <div style={{ fontSize: 18, fontWeight: 800 }}>{overview.reconciliation.totalOrdersSettled}</div>
                      </div>
                      <div>
                        <div style={{ fontSize: 11, fontWeight: 700, color: dlsTheme.colors.textMed }}>TOTAL GROSS</div>
                        <div style={{ fontSize: 18, fontWeight: 800 }}>₹{(overview.reconciliation.totalGrossMinor / 100).toFixed(2)}</div>
                      </div>
                      <div>
                        <div style={{ fontSize: 11, fontWeight: 700, color: dlsTheme.colors.textMed }}>COMMISSION</div>
                        <div style={{ fontSize: 18, fontWeight: 800 }}>₹{(overview.reconciliation.totalCommissionMinor / 100).toFixed(2)}</div>
                      </div>
                      <div>
                        <div style={{ fontSize: 11, fontWeight: 700, color: dlsTheme.colors.textMed }}>MERCHANT PAYOUTS</div>
                        <div style={{ fontSize: 18, fontWeight: 800, color: dlsTheme.colors.positive }}>
                          ₹{(overview.reconciliation.totalMerchantPayoutMinor / 100).toFixed(2)}
                        </div>
                      </div>
                      <div>
                        <div style={{ fontSize: 11, fontWeight: 700, color: dlsTheme.colors.textMed }}>RIDER EARNINGS</div>
                        <div style={{ fontSize: 18, fontWeight: 800 }}>₹{(overview.reconciliation.totalRiderEarningMinor / 100).toFixed(2)}</div>
                      </div>
                    </div>
                  )}

                  <div style={{ background: "#fff", borderRadius: 14, padding: 16 }}>
                    <div style={{ fontWeight: 800, fontSize: 15, marginBottom: 10 }}>All Merchant Payout Settlements</div>
                    {overview.payouts.length === 0 ? (
                      <div style={{ color: dlsTheme.colors.textMed, fontSize: 13.5 }}>No settled payouts yet.</div>
                    ) : (
                      <table style={{ width: "100%", borderCollapse: "collapse", fontSize: 13 }}>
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
                          {overview.payouts.map((p) => (
                            <tr key={p.id} style={{ borderTop: `1px solid ${dlsTheme.colors.borderTertiary}` }}>
                              <td style={{ padding: "9px 0", fontWeight: 700 }}>#{p.merchantOrderId.slice(0, 8)}</td>
                              <td>₹{(p.grossMinor / 100).toFixed(2)}</td>
                              <td>₹{(p.commissionMinor / 100).toFixed(2)}</td>
                              <td style={{ fontWeight: 800, color: dlsTheme.colors.positive }}>₹{(p.netPayoutMinor / 100).toFixed(2)}</td>
                              <td>
                                <span style={{ display: "inline-flex", alignItems: "center", gap: 4, fontWeight: 700, color: dlsTheme.colors.positive }}>
                                  <CheckCircle2 size={13} /> {p.status}
                                </span>
                              </td>
                            </tr>
                          ))}
                        </tbody>
                      </table>
                    )}
                  </div>
                </div>
              )}
            </>
          )}
        </div>
      </div>
    </div>
  );
}
