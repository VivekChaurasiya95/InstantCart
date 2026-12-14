import React, { useEffect, useState } from "react";
import {
  MerchantDashboard,
  MerchantInboxOrder,
  MerchantPayoutRow,
  MerchantStoreCatalog
} from "./MerchantDashboard";

interface ApiParentOrder {
  id: string;
  status: string;
  merchantOrders: Array<{
    id: string;
    merchantName: string;
    status: string;
    subtotalMinor: number;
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
  const [stores, setStores] = useState<MerchantStoreCatalog[]>([]);
  const [payouts, setPayouts] = useState<MerchantPayoutRow[]>([]);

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

  async function refreshAll(authToken = token) {
    if (!authToken) return;
    const headers = { Authorization: `Bearer ${authToken}` };

    const [ordersRes, catRes, payRes] = await Promise.all([
      fetch("/v1/merchant/orders", { headers }),
      fetch("/v1/merchant/catalog", { headers }),
      fetch("/v1/merchant/payouts", { headers })
    ]);

    if (ordersRes.ok) {
      const data = (await ordersRes.json()) as { orders: ApiParentOrder[] };
      const flat: MerchantInboxOrder[] = [];
      for (const po of data.orders) {
        for (const mo of po.merchantOrders) {
          const sched = po.schedules?.find((s) => s.merchantOrderId === mo.id);
          flat.push({
            parentOrderId: po.id,
            merchantOrderId: mo.id,
            merchantName: mo.merchantName,
            status: mo.status,
            subtotalMinor: mo.subtotalMinor,
            items: mo.items,
            recommendedStartAt: sched?.recommendedStartAt,
            targetReadyAt: sched?.targetReadyAt
          });
        }
      }
      setOrders(flat);
    }

    if (catRes.ok) {
      const catData = (await catRes.json()) as { merchants: MerchantStoreCatalog[] };
      setStores(catData.merchants);
    }

    if (payRes.ok) {
      const payData = (await payRes.json()) as { payouts: MerchantPayoutRow[] };
      setPayouts(payData.payouts);
    }
  }

  useEffect(() => {
    if (!token) return;
    void refreshAll(token);
    const id = setInterval(() => void refreshAll(token), 2500);
    return () => clearInterval(id);
  }, [token]);

  async function handleAccept(parentOrderId: string, merchantOrderId: string) {
    await fetch(`/v1/merchant/orders/${parentOrderId}/${merchantOrderId}/accept`, {
      method: "POST",
      headers: { Authorization: `Bearer ${token}` }
    });
    await refreshAll();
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
    await refreshAll();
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
    await refreshAll();
  }

  async function handleToggleStoreOpen(merchantId: string, isOpen: boolean) {
    await fetch(`/v1/merchant/stores/${merchantId}/status`, {
      method: "PATCH",
      headers: {
        "Content-Type": "application/json",
        Authorization: `Bearer ${token}`
      },
      body: JSON.stringify({ isOpen })
    });
    await refreshAll();
  }

  async function handleToggleItemStock(itemId: string, inStock: boolean) {
    await fetch(`/v1/merchant/catalog/items/${itemId}/stock`, {
      method: "PATCH",
      headers: {
        "Content-Type": "application/json",
        Authorization: `Bearer ${token}`
      },
      body: JSON.stringify({ inStock })
    });
    await refreshAll();
  }

  return (
    <MerchantDashboard
      merchantName="Meghana Foods & Partner Stores"
      orders={orders}
      stores={stores}
      payouts={payouts}
      onAccept={handleAccept}
      onUpdateStatus={handleUpdateStatus}
      onReject={handleReject}
      onToggleStoreOpen={handleToggleStoreOpen}
      onToggleItemStock={handleToggleItemStock}
    />
  );
}
