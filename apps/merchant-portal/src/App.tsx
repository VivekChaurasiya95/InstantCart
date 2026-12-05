import React, { useEffect, useState } from "react";
import { MerchantDashboard, MerchantInboxOrder } from "./MerchantDashboard";

interface ApiParentOrder {
  id: string;
  status: string;
  merchantOrders: Array<{
    id: string;
    merchantName: string;
    status: string;
    items: Array<{ title: string; quantity: number }>;
  }>;
  schedules?: Array<{
    merchantOrderId: string;
    recommendedStartAt?: string;
    targetReadyAt?: string;
  }>;
}

export function App() {
  const [token, setToken] = useState("");
  const [orders, setOrders] = useState<MerchantInboxOrder[]>([]);

  // Authenticate as seeded merchant partner (phone 9000000001)
  useEffect(() => {
    (async () => {
      await fetch("/v1/auth/otp", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ phone: "9000000001" })
      });
      const res = await fetch("/v1/auth/verify", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ phone: "9000000001", otp: "123456" })
      });
      const data = await res.json();
      setToken(data.token);
    })().catch(console.error);
  }, []);

  async function refreshOrders(authToken = token) {
    if (!authToken) return;
    const res = await fetch("/v1/merchant/orders", {
      headers: { Authorization: `Bearer ${authToken}` }
    });
    if (!res.ok) return;
    const data = (await res.json()) as { orders: ApiParentOrder[] };
    const flat: MerchantInboxOrder[] = [];
    for (const po of data.orders) {
      for (const mo of po.merchantOrders) {
        const sched = po.schedules?.find((s) => s.merchantOrderId === mo.id);
        flat.push({
          parentOrderId: po.id,
          merchantOrderId: mo.id,
          status: `${mo.merchantName} · ${mo.status}`,
          items: mo.items,
          recommendedStartAt: sched?.recommendedStartAt,
          targetReadyAt: sched?.targetReadyAt
        });
      }
    }
    setOrders(flat);
  }

  useEffect(() => {
    if (!token) return;
    void refreshOrders(token);
    const id = setInterval(() => void refreshOrders(token), 2500);
    return () => clearInterval(id);
  }, [token]);

  async function handleAccept(parentOrderId: string, merchantOrderId: string) {
    await fetch(`/v1/merchant/orders/${parentOrderId}/${merchantOrderId}/accept`, {
      method: "POST",
      headers: { Authorization: `Bearer ${token}` }
    });
    await refreshOrders();
  }

  async function handleUpdateStatus(
    parentOrderId: string,
    merchantOrderId: string,
    status: "PREPARING" | "READY_FOR_PICKUP"
  ) {
    await fetch(`/v1/merchant/orders/${parentOrderId}/${merchantOrderId}/status`, {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
        Authorization: `Bearer ${token}`
      },
      body: JSON.stringify({ status })
    });
    await refreshOrders();
  }

  async function handleReject(parentOrderId: string, merchantOrderId: string, reason: string) {
    await fetch(`/v1/merchant/orders/${parentOrderId}/${merchantOrderId}/reject`, {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
        Authorization: `Bearer ${token}`
      },
      body: JSON.stringify({ reason })
    });
    await refreshOrders();
  }

  // Strip the merchantName prefix when checking action buttons in MerchantDashboard
  const normalizedOrders: MerchantInboxOrder[] = orders.map((o) => ({
    ...o,
    status: o.status.includes(" · ") ? o.status.split(" · ")[1]! : o.status
  }));

  return (
    <MerchantDashboard
      merchantName="Meghana Foods & Partner Stores"
      orders={normalizedOrders}
      onAccept={handleAccept}
      onUpdateStatus={handleUpdateStatus}
      onReject={handleReject}
    />
  );
}

