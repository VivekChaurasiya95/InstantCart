import React, { useCallback, useEffect, useRef, useState } from "react";
import { Store } from "lucide-react";
import type { ConfirmationResult } from "firebase/auth";
import { dlsTheme } from "@instantcart/dls-tokens";
import {
  AddDishInput,
  MerchantApiError,
  MerchantPayoutRow,
  MerchantRiderInfo,
  MerchantStoreCatalog,
  RegisterStoreInput,
  merchantApi
} from "./api";
import { AdminPanelModal } from "./AdminPanelModal";
import {
  completeGoogleRedirectFirebase,
  isFirebaseConfigured,
  isFirebasePhoneBillingError,
  sendPhoneOtpFirebase,
  signInWithGoogleFirebase,
  verifyPhoneOtpFirebase
} from "./lib/firebaseAuth";
import { MerchantDashboard, MerchantInboxOrder } from "./MerchantDashboard";

export function App() {
  const [token, setToken] = useState<string>(() => localStorage.getItem("ic_merchant_token") ?? "");
  const [partnerName, setPartnerName] = useState<string>(
    () => localStorage.getItem("ic_merchant_name") ?? "InstantCart Restaurant Partner"
  );
  const [phone, setPhone] = useState("9000000001");
  const [otp, setOtp] = useState("");
  const [otpSent, setOtpSent] = useState(false);
  const [devOtpHint, setDevOtpHint] = useState("");
  const [firebaseConfirmation, setFirebaseConfirmation] = useState<ConfirmationResult | null>(null);
  const [authError, setAuthError] = useState<string | null>(null);
  const [authLoading, setAuthLoading] = useState(false);
  const firebaseEnabled = isFirebaseConfigured();

  const [orders, setOrders] = useState<MerchantInboxOrder[]>([]);
  const [stores, setStores] = useState<MerchantStoreCatalog[]>([]);
  const [payouts, setPayouts] = useState<MerchantPayoutRow[]>([]);
  const [riders, setRiders] = useState<MerchantRiderInfo[]>([]);
  const [adminOpen, setAdminOpen] = useState(false);
  const [adminToken, setAdminToken] = useState("");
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
        const [ordersData, catData, payData, riderData] = await Promise.all([
          merchantApi.fetchOrders(authToken, controller.signal),
          merchantApi.fetchCatalog(authToken, controller.signal),
          merchantApi.fetchPayouts(authToken, controller.signal),
          merchantApi.fetchRiders(authToken, controller.signal)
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
        setRiders(riderData.riders);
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
    function handleKeyDown(e: KeyboardEvent) {
      if (e.ctrlKey && !e.altKey && !e.metaKey && e.key.toLowerCase() === "a") {
        const target = e.target as HTMLElement | null;
        const tag = target?.tagName;
        if (tag === "INPUT" || tag === "TEXTAREA" || tag === "SELECT" || target?.isContentEditable) {
          return;
        }
        e.preventDefault();
        setAdminOpen(true);
      }
    }
    window.addEventListener("keydown", handleKeyDown);
    return () => window.removeEventListener("keydown", handleKeyDown);
  }, []);

  useEffect(() => {
    if (token) return;
    void completeGoogleRedirectFirebase("MERCHANT")
      .then((data) => {
        if (!data) return;
        localStorage.setItem("ic_merchant_token", data.token);
        localStorage.setItem("ic_merchant_name", data.user.fullName);
        setPartnerName(data.user.fullName);
        setToken(data.token);
      })
      .catch((err) => {
        setAuthError(err instanceof Error ? err.message : "Google sign-in failed");
      });
  }, [token]);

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
      if (firebaseEnabled) {
        try {
          const confirmation = await sendPhoneOtpFirebase(phone, "merchant-recaptcha-container");
          setFirebaseConfirmation(confirmation);
          setOtp("");
          setOtpSent(true);
          return;
        } catch (fbErr) {
          if (!isFirebasePhoneBillingError(fbErr)) {
            throw fbErr;
          }
          // Firebase Phone SMS requires Blaze plan — fall back seamlessly to local backend OTP
        }
      }

      const data = await merchantApi.requestOtp(phone);
      setFirebaseConfirmation(null);
      setDevOtpHint(data.devOtpHint ?? "");
      setOtp("");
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
      const data = firebaseConfirmation
        ? await verifyPhoneOtpFirebase(firebaseConfirmation, otp, "MERCHANT")
        : await merchantApi.verifyOtp(phone, otp);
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

  async function handleGoogleSignIn() {
    setAuthError(null);
    setAuthLoading(true);
    try {
      const data = await signInWithGoogleFirebase("MERCHANT");
      localStorage.setItem("ic_merchant_token", data.token);
      localStorage.setItem("ic_merchant_name", data.user.fullName);
      setPartnerName(data.user.fullName);
      setToken(data.token);
    } catch (err) {
      setAuthError(err instanceof Error ? err.message : "Google sign-in failed");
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
              <>
                {devOtpHint && (
                  <div
                    style={{
                      padding: "8px 10px",
                      borderRadius: 8,
                      background: dlsTheme.colors.primarySub,
                      color: dlsTheme.colors.primary,
                      fontSize: 12,
                      fontWeight: 700
                    }}
                  >
                    Dev SMS OTP: <strong>{devOtpHint}</strong>
                  </div>
                )}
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
              </>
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

          <div style={{ display: "flex", alignItems: "center", gap: 10, margin: "16px 0 12px" }}>
            <div style={{ flex: 1, height: 1, background: dlsTheme.colors.borderTertiary }} />
            <span style={{ fontSize: 11, fontWeight: 700, color: dlsTheme.colors.textLow }}>OR</span>
            <div style={{ flex: 1, height: 1, background: dlsTheme.colors.borderTertiary }} />
          </div>

          <button
            type="button"
            disabled={authLoading}
            onClick={() => void handleGoogleSignIn()}
            style={{
              width: "100%",
              padding: "11px 14px",
              borderRadius: 10,
              border: `1.5px solid ${dlsTheme.colors.borderSecondary}`,
              background: "#fff",
              color: dlsTheme.colors.textHighest,
              fontWeight: 700,
              fontSize: 13.5,
              display: "flex",
              alignItems: "center",
              justifyContent: "center",
              gap: 10,
              cursor: "pointer"
            }}
          >
            <svg width="17" height="17" viewBox="0 0 24 24" aria-hidden="true">
              <path fill="#4285F4" d="M23.745 12.27c0-.7-.06-1.4-.19-2.07H12v4.51h6.6c-.29 1.52-1.14 2.82-2.4 3.68v3.05h3.88c2.27-2.09 3.665-5.17 3.665-9.17Z" />
              <path fill="#34A853" d="M12 24c3.24 0 5.95-1.08 7.93-2.91l-3.88-3.05c-1.08.72-2.45 1.16-4.05 1.16-3.12 0-5.77-2.11-6.72-4.96H1.29v3.14C3.26 21.3 7.31 24 12 24Z" />
              <path fill="#FBBC05" d="M5.28 14.24c-.24-.72-.38-1.49-.38-2.24s.14-1.52.38-2.24V6.62H1.29C.47 8.24 0 10.06 0 12s.47 3.76 1.29 5.38l3.99-3.14Z" />
              <path fill="#EA4335" d="M12 4.75c1.77 0 3.35.61 4.6 1.8l3.42-3.42C17.95 1.19 15.24 0 12 0 7.31 0 3.26 2.7 1.29 6.62l3.99 3.14c.95-2.85 3.6-4.96 6.72-4.96Z" />
            </svg>
            <span>Continue with Google</span>
          </button>
          <div id="merchant-recaptcha-container" />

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
        riders={riders}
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
        onAssignRider={async (parentOrderId, riderId) => {
          await runMutation(
            `assign-${parentOrderId}`,
            () => merchantApi.assignRider(token, parentOrderId, riderId),
            "Rider assigned & dispatched!"
          );
        }}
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
        onRegisterStore={async (input: RegisterStoreInput) => {
          await runMutation(
            "register-store",
            () => merchantApi.registerStore(token, input),
            `Restaurant "${input.name}" registered!`
          );
        }}
        onUpdateStore={async (merchantId, input) => {
          await runMutation(
            `edit-store-${merchantId}`,
            () => merchantApi.updateStore(token, merchantId, input),
            "Restaurant details updated!"
          );
        }}
        onDeleteStore={async (merchantId) => {
          await runMutation(
            `delete-store-${merchantId}`,
            () => merchantApi.deleteStore(token, merchantId),
            "Restaurant deleted"
          );
        }}
        onAddDish={async (merchantId: string, input: AddDishInput) => {
          await runMutation(
            `add-dish-${merchantId}`,
            () => merchantApi.addDish(token, merchantId, input),
            `Dish "${input.name}" added to menu!`
          );
        }}
        onUpdateDish={async (merchantId, itemId, input) => {
          await runMutation(
            `edit-dish-${itemId}`,
            () => merchantApi.updateDish(token, merchantId, itemId, input),
            "Dish updated!"
          );
        }}
        onDeleteDish={async (merchantId, itemId) => {
          await runMutation(
            `delete-dish-${itemId}`,
            () => merchantApi.deleteDish(token, merchantId, itemId),
            "Dish deleted"
          );
        }}
      />
      <AdminPanelModal
        open={adminOpen}
        adminToken={adminToken}
        onUnlock={(t) => setAdminToken(t)}
        onClose={() => setAdminOpen(false)}
        onLock={() => {
          setAdminToken("");
          setAdminOpen(false);
        }}
      />
    </>
  );
}
