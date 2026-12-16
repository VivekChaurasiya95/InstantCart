import React, { useCallback, useEffect, useRef, useState } from "react";
import { Store } from "lucide-react";
import { dlsTheme } from "@instantcart/dls-tokens";
import {
  MerchantApiError,
  MerchantPayoutRow,
  MerchantStoreCatalog,
  merchantApi
} from "./api";
import { MerchantDashboard, MerchantInboxOrder } from "./MerchantDashboard";

export function App() {
  const [token, setToken] = useState<string>(() => localStorage.getItem("ic_merchant_token") ?? "");
  const [partnerName, setPartnerName] = useState<string>(
    () => localStorage.getItem("ic_merchant_name") ?? "InstantCart Restaurant Partner"
  );
  const [phone, setPhone] = useState("9000000001");
  const [otp, setOtp] = useState("");
  const [otpSent, setOtpSent] = useState(false);
  const [authError, setAuthError] = useState<string | null>(null);
  const [authLoading, setAuthLoading] = useState(false);

  const [orders, setOrders] = useState<MerchantInboxOrder[]>([]);
  const [stores, setStores] = useState<MerchantStoreCatalog[]>([]);
  const [payouts, setPayouts] = useState<MerchantPayoutRow[]>([]);
  const [loadingInitial, setLoadingInitial] = useState(false);
  const [syncError, setSyncError] = useState<string | null>(null);
  const [lastSyncedAt, setLastSyncedAt] = useState<string | null>(null);
  const [busyKey, setBusyKey] = useState<string | null>(null);
  const [toast, setToast] = useState<{ text: string; isError?: boolean } | null>(null);

  const inFlightRef = useRef(false);
  const abortRef = useRef<AbortController | null>(null);

  function notify(text: string, isError = false) {
    setToast({ text, isError });
    setTimeout(() => setToast(null), 3200);
  }

  function handleSessionExpired(message = "Session expired. Please sign in again.") {
    localStorage.removeItem("ic_merchant_token");
    localStorage.removeItem("ic_merchant_name");
    setToken("");
    setOtpSent(false);
    setAuthError(message);
  }

  const refreshAll = useCallback(
    async (authToken = token) => {
      if (!authToken || inFlightRef.current) return;
      inFlightRef.current = true;
      abortRef.current?.abort();
      const controller = new AbortController();
      abortRef.current = controller;

      try {
        const [ordersData, catData, payData] = await Promise.all([
          merchantApi.fetchOrders(authToken, controller.signal),
          merchantApi.fetchCatalog(authToken, controller.signal),
          merchantApi.fetchPayouts(authToken, controller.signal)
        ]);

        const flat: MerchantInboxOrder[] = [];
        for (const po of ordersData.orders) {
          for (const mo of po.merchantOrders) {
            const sched = po.schedules?.find((s) => s.merchantOrderId === mo.id);
            const stop = po.riderInfo?.stops?.find((s) => s.merchantOrderId === mo.id);
            flat.push({
              parentOrderId: po.id,
              parentStatus: po.status,
              createdAt: po.createdAt,
              merchantOrderId: mo.id,
              merchantId: mo.merchantId,
              merchantName: mo.merchantName,
              status: mo.status,
              subtotalMinor: mo.subtotalMinor,
              estimatedPrepSec: mo.estimatedPrepSec,
              items: mo.items,
              recommendedStartAt: sched?.recommendedStartAt,
              targetReadyAt: sched?.targetReadyAt,
              decisionReason: sched?.decisionReason,
              delayReason: sched?.delayReason,
              delayedAt: sched?.delayedAt,
              riderName: po.riderInfo?.riderName,
              riderAssignmentStatus: po.riderInfo?.assignmentStatus,
              riderStopStatus: stop?.status
            });
          }
        }
        setOrders(flat);
        setStores(catData.merchants);
        setPayouts(payData.payouts);
        setSyncError(null);
        setLastSyncedAt(new Date().toISOString());
      } catch (err) {
        if ((err as Error).name === "AbortError") return;
        if (err instanceof MerchantApiError && (err.status === 401 || err.status === 403)) {
          handleSessionExpired("Your partner session expired. Please sign in again.");
          return;
        }
        setSyncError(err instanceof Error ? err.message : "Failed to sync with server");
      } finally {
        inFlightRef.current = false;
        setLoadingInitial(false);
      }
    },
    [token]
  );

  useEffect(() => {
    if (!token) return;
    setLoadingInitial(true);
    void refreshAll(token);
    const id = setInterval(() => void refreshAll(token), 2500);
    return () => {
      clearInterval(id);
      abortRef.current?.abort();
    };
  }, [token, refreshAll]);

  async function handleRequestOtp(e: React.FormEvent) {
    e.preventDefault();
    setAuthError(null);
    setAuthLoading(true);
    try {
      const data = await merchantApi.requestOtp(phone);
      setOtp(data.devOtpHint ?? "123456");
      setOtpSent(true);
    } catch (err) {
      setAuthError(err instanceof Error ? err.message : "Failed to send OTP");
    } finally {
      setAuthLoading(false);
    }
  }

  async function handleVerifyOtp(e: React.FormEvent) {
    e.preventDefault();
    setAuthError(null);
    setAuthLoading(true);
    try {
      const data = await merchantApi.verifyOtp(phone, otp);
      localStorage.setItem("ic_merchant_token", data.token);
      localStorage.setItem("ic_merchant_name", data.user.fullName);
      setPartnerName(data.user.fullName);
      setToken(data.token);
    } catch (err) {
      setAuthError(err instanceof Error ? err.message : "Invalid OTP");
    } finally {
      setAuthLoading(false);
    }
  }

  async function handleDemoSignIn() {
    setAuthError(null);
    setAuthLoading(true);
    try {
      const otpRes = await merchantApi.requestOtp("9000000001");
      const verRes = await merchantApi.verifyOtp("9000000001", otpRes.devOtpHint ?? "123456");
      localStorage.setItem("ic_merchant_token", verRes.token);
      localStorage.setItem("ic_merchant_name", verRes.user.fullName);
      setPartnerName(verRes.user.fullName);
      setToken(verRes.token);
    } catch (err) {
      setAuthError(err instanceof Error ? err.message : "Demo sign-in failed");
    } finally {
      setAuthLoading(false);
    }
  }

  async function runMutation(key: string, fn: () => Promise<unknown>, successMsg: string) {
    if (busyKey) return;
    setBusyKey(key);
    try {
      await fn();
      notify(successMsg);
      await refreshAll();
    } catch (err) {
      if (err instanceof MerchantApiError && (err.status === 401 || err.status === 403)) {
        handleSessionExpired();
        return;
      }
      notify(err instanceof Error ? err.message : "Action failed", true);
    } finally {
      setBusyKey(null);
    }
  }

  if (!token) {
    return (
      <div
        style={{
          minHeight: "100vh",
          background: dlsTheme.colors.bgSecondary,
          display: "flex",
          alignItems: "center",
          justifyContent: "center",
          padding: 20,
          fontFamily: "system-ui, -apple-system, sans-serif"
        }}
      >
        <div
          style={{
            width: "100%",
            maxWidth: 400,
            background: "#fff",
            borderRadius: 18,
            padding: 28,
            boxShadow: "0 10px 30px rgba(2,6,12,0.08)"
          }}
        >
          <div
            style={{
              width: 48,
              height: 48,
              borderRadius: 12,
              background: dlsTheme.colors.primary,
              color: "#fff",
              display: "flex",
              alignItems: "center",
              justifyContent: "center",
              marginBottom: 14
            }}
          >
            <Store size={24} />
          </div>
          <h1 style={{ margin: 0, fontSize: 22, fontWeight: 800 }}>Merchant Partner Portal</h1>
          <p style={{ margin: "6px 0 20px", fontSize: 13.5, color: dlsTheme.colors.textMed }}>
            Sign in to manage incoming Instant Cart orders, kitchen schedules, and store availability.
          </p>

          {authError && (
            <div
              style={{
                background: dlsTheme.colors.negativeSub,
                color: dlsTheme.colors.negativeError,
                padding: "10px 12px",
                borderRadius: 10,
                fontSize: 12.5,
                fontWeight: 700,
                marginBottom: 14
              }}
            >
              {authError}
            </div>
          )}

          <form
            onSubmit={otpSent ? handleVerifyOtp : handleRequestOtp}
            style={{ display: "flex", flexDirection: "column", gap: 12 }}
          >
            <input
              value={phone}
              onChange={(e) => setPhone(e.target.value)}
              placeholder="Partner phone number"
              style={{
                padding: "11px 13px",
                borderRadius: 10,
                border: `1px solid ${dlsTheme.colors.borderSecondary}`,
                fontSize: 14
              }}
            />
            {otpSent && (
              <input
                value={otp}
                onChange={(e) => setOtp(e.target.value)}
                placeholder="Enter 6-digit OTP"
                style={{
                  padding: "11px 13px",
                  borderRadius: 10,
                  border: `1px solid ${dlsTheme.colors.borderSecondary}`,
                  fontSize: 14
                }}
              />
            )}
            <button
              type="submit"
              disabled={authLoading}
              style={{
                padding: "12px 16px",
                borderRadius: 10,
                border: "none",
                background: dlsTheme.colors.primary,
                color: "#fff",
                fontWeight: 800,
                fontSize: 14,
                cursor: "pointer"
              }}
            >
              {authLoading ? "Please wait…" : otpSent ? "Verify & Sign In" : "Send OTP"}
            </button>
          </form>

          <div style={{ marginTop: 18, paddingTop: 16, borderTop: `1px solid ${dlsTheme.colors.borderTertiary}` }}>
            <button
              type="button"
              disabled={authLoading}
              onClick={handleDemoSignIn}
              style={{
                width: "100%",
                padding: "10px 12px",
                borderRadius: 10,
                border: `1px solid ${dlsTheme.colors.primary}`,
                background: dlsTheme.colors.primarySub,
                color: dlsTheme.colors.primary,
                fontWeight: 800,
                fontSize: 13,
                cursor: "pointer"
              }}
            >
              Quick Demo Sign-In (9000000001)
            </button>
          </div>
        </div>
      </div>
    );
  }

  return (
    <>
      {toast && (
        <div
          style={{
            position: "fixed",
            top: 16,
            right: 20,
            background: toast.isError ? dlsTheme.colors.negativeError : "#02060c",
            color: "#fff",
            padding: "10px 16px",
            borderRadius: 10,
            fontSize: 13,
            fontWeight: 700,
            zIndex: 999,
            boxShadow: "0 8px 24px rgba(0,0,0,0.22)"
          }}
        >
          {toast.text}
        </div>
      )}
      <MerchantDashboard
        merchantName={partnerName}
        orders={orders}
        stores={stores}
        payouts={payouts}
        loadingInitial={loadingInitial}
        syncError={syncError}
        lastSyncedAt={lastSyncedAt}
        busyKey={busyKey}
        onRefresh={() => void refreshAll()}
        onLogout={() => handleSessionExpired("")}
        onAccept={(parentOrderId, merchantOrderId) =>
          void runMutation(
            merchantOrderId,
            () => merchantApi.acceptOrder(token, parentOrderId, merchantOrderId),
            "Order accepted"
          )
        }
        onUpdateStatus={(parentOrderId, merchantOrderId, status) =>
          void runMutation(
            merchantOrderId,
            () => merchantApi.updateOrderStatus(token, parentOrderId, merchantOrderId, status),
            status === "PREPARING" ? "Kitchen started preparing" : "Marked ready for pickup"
          )
        }
        onReject={(parentOrderId, merchantOrderId, reason) =>
          void runMutation(
            merchantOrderId,
            () => merchantApi.rejectOrder(token, parentOrderId, merchantOrderId, reason),
            "Order rejected & customer refunded"
          )
        }
        onReportDelay={(parentOrderId, merchantOrderId, reason, extraMinutes) =>
          void runMutation(
            merchantOrderId,
            () => merchantApi.reportDelay(token, parentOrderId, merchantOrderId, reason, extraMinutes),
            `Delay reported (+${extraMinutes}m)`
          )
        }
        onConfirmHandoff={(parentOrderId, merchantOrderId) =>
          void runMutation(
            merchantOrderId,
            () => merchantApi.confirmHandoff(token, parentOrderId, merchantOrderId),
            "Handed off to rider"
          )
        }
        onToggleStoreOpen={(merchantId, isOpen, busyPrepBoostSec) =>
          void runMutation(
            merchantId,
            () => merchantApi.setStoreStatus(token, merchantId, isOpen, busyPrepBoostSec),
            isOpen ? "Store availability updated" : "Store set offline"
          )
        }
        onToggleItemStock={(itemId, inStock) =>
          void runMutation(
            itemId,
            () => merchantApi.setItemStock(token, itemId, inStock),
            inStock ? "Item marked in stock" : "Item marked out of stock"
          )
        }
      />
    </>
  );
}
