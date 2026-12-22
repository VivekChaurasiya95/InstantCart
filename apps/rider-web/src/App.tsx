import React, { useEffect, useState } from "react";
import { Capacitor } from "@capacitor/core";
import type { ConfirmationResult } from "firebase/auth";
import { getApiBaseUrl } from "./main";
import {
  Bike,
  CheckCircle2,
  Clock,
  ExternalLink,
  IndianRupee,
  LogOut,
  MapPin,
  Navigation,
  Power,
  RefreshCw,
  ShieldCheck,
  Wallet
} from "lucide-react";
import { dlsTheme } from "@instantcart/dls-tokens";
import {
  completeGoogleRedirectFirebase,
  isFirebaseConfigured,
  isFirebasePhoneBillingError,
  sendPhoneOtpFirebase,
  signInWithGoogleFirebase,
  verifyPhoneOtpFirebase
} from "./lib/firebaseAuth";
import { RiderRouteMap, RiderStopPoint } from "./components/RiderRouteMap";

interface RiderProfile {
  id: string;
  name: string;
  isOnline: boolean;
  lat: number;
  lng: number;
  lastLocationAt: string;
}

interface Assignment {
  id: string;
  deliveryPlanId: string;
  parentOrderId: string;
  riderId: string;
  status: string;
  offeredAt: string;
  expiresAt: string;
  acceptedAt?: string;
  completedAt?: string;
}

interface DeliveryPlan {
  id: string;
  parentOrderId: string;
  estimatedTotalSec: number;
  estimatedDistanceMeters: number;
  stops: RiderStopPoint[];
}

interface AssignmentBundle {
  assignment: Assignment;
  plan?: DeliveryPlan;
  orderSummary?: {
    id: string;
    status: string;
    totalAmountMinor: number;
    customerAddress: string;
    merchantCount: number;
    merchantOrderStatuses?: Record<string, string>;
  };
}

interface EarningRecord {
  id: string;
  parentOrderId: string;
  riderPayoutMinor: number;
  settledAt?: string;
}

type Tab = "DISPATCH" | "EARNINGS";

export function App() {
  const [token, setToken] = useState<string | null>(() => localStorage.getItem("ic_rider_token"));
  const [userName, setUserName] = useState<string>(() => localStorage.getItem("ic_rider_name") ?? "");
  const [phone, setPhone] = useState("9000000002");
  const [otp, setOtp] = useState("");
  const [otpSent, setOtpSent] = useState(false);
  const [devOtpHint, setDevOtpHint] = useState("");
  const [firebaseConfirmation, setFirebaseConfirmation] = useState<ConfirmationResult | null>(null);
  const [authLoading, setAuthLoading] = useState(false);
  const [authError, setAuthError] = useState<string | null>(null);
  const firebaseEnabled = isFirebaseConfigured();
  const isNative = Capacitor.isNativePlatform();
  const [serverUrl, setServerUrl] = useState(() => getApiBaseUrl());
  const [serverSaved, setServerSaved] = useState("");

  const [tab, setTab] = useState<Tab>("DISPATCH");
  const [rider, setRider] = useState<RiderProfile | null>(null);
  const [active, setActive] = useState<AssignmentBundle | null>(null);
  const [history, setHistory] = useState<AssignmentBundle[]>([]);
  const [earnings, setEarnings] = useState<EarningRecord[]>([]);
  const [toast, setToast] = useState<string | null>(null);
  const [nowMs, setNowMs] = useState(() => Date.now());

  function showToast(msg: string) {
    setToast(msg);
    setTimeout(() => setToast(null), 3000);
  }

  useEffect(() => {
    if (token) return;
    void completeGoogleRedirectFirebase("RIDER")
      .then((data) => {
        if (!data) return;
        localStorage.setItem("ic_rider_token", data.token);
        localStorage.setItem("ic_rider_name", data.user.fullName);
        setToken(data.token);
        setUserName(data.user.fullName);
      })
      .catch((err) => {
        setAuthError(err instanceof Error ? err.message : "Google sign-in failed");
      });
  }, [token]);

  async function api<T>(path: string, options: RequestInit = {}): Promise<T> {
    const res = await fetch(path, {
      ...options,
      headers: {
        ...(options.body !== undefined ? { "Content-Type": "application/json" } : {}),
        ...(token ? { Authorization: `Bearer ${token}` } : {}),
        ...(options.headers ?? {})
      }
    });
    const data = await res.json();
    if (!res.ok) {
      throw new Error(data?.error?.message ?? data?.message ?? `Request failed (${res.status})`);
    }
    return data as T;
  }

  async function loginWithDemoPhone(demoPhone: string) {
    setAuthError(null);
    setPhone(demoPhone);
    try {
      const reqRes = await fetch("/v1/auth/otp", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ phone: demoPhone })
      });
      const reqData = await reqRes.json();
      if (!reqRes.ok) throw new Error(reqData?.error?.message ?? reqData.message ?? "OTP request failed");

      const verRes = await fetch("/v1/auth/verify", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ phone: demoPhone, otp: reqData.devOtpHint ?? "123456" })
      });
      const verData = await verRes.json();
      if (!verRes.ok) throw new Error(verData?.error?.message ?? verData.message ?? "OTP verify failed");

      localStorage.setItem("ic_rider_token", verData.token);
      localStorage.setItem("ic_rider_name", verData.user.fullName);
      setToken(verData.token);
      setUserName(verData.user.fullName);
    } catch (err) {
      setAuthError(err instanceof Error ? err.message : "Login failed");
    }
  }

  async function requestOtp(e: React.FormEvent) {
    e.preventDefault();
    setAuthError(null);
    setAuthLoading(true);
    try {
      if (firebaseEnabled) {
        try {
          const confirmation = await sendPhoneOtpFirebase(phone, "rider-recaptcha-container");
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

      const res = await fetch("/v1/auth/otp", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ phone })
      });
      const data = await res.json();
      if (!res.ok) throw new Error(data?.error?.message ?? data.message ?? "Failed to request OTP");
      setFirebaseConfirmation(null);
      setDevOtpHint(data.devOtpHint ?? "");
      setOtp("");
      setOtpSent(true);
    } catch (err) {
      setAuthError(err instanceof Error ? err.message : "Failed to request OTP");
    } finally {
      setAuthLoading(false);
    }
  }

  async function verifyOtp(e: React.FormEvent) {
    e.preventDefault();
    setAuthError(null);
    setAuthLoading(true);
    try {
      const data = firebaseConfirmation
        ? await verifyPhoneOtpFirebase(firebaseConfirmation, otp, "RIDER")
        : await (async () => {
            const res = await fetch("/v1/auth/verify", {
              method: "POST",
              headers: { "Content-Type": "application/json" },
              body: JSON.stringify({ phone, otp, appRole: "RIDER" })
            });
            const json = await res.json();
            if (!res.ok) throw new Error(json?.error?.message ?? json.message ?? "Invalid OTP");
            return json;
          })();
      localStorage.setItem("ic_rider_token", data.token);
      localStorage.setItem("ic_rider_name", data.user.fullName);
      setToken(data.token);
      setUserName(data.user.fullName);
    } catch (err) {
      setAuthError(err instanceof Error ? err.message : "Verification failed");
    } finally {
      setAuthLoading(false);
    }
  }

  async function handleGoogleSignIn() {
    setAuthError(null);
    setAuthLoading(true);
    try {
      const data = await signInWithGoogleFirebase("RIDER");
      localStorage.setItem("ic_rider_token", data.token);
      localStorage.setItem("ic_rider_name", data.user.fullName);
      setToken(data.token);
      setUserName(data.user.fullName);
    } catch (err) {
      setAuthError(err instanceof Error ? err.message : "Google sign-in failed");
    } finally {
      setAuthLoading(false);
    }
  }

  function logout() {
    localStorage.removeItem("ic_rider_token");
    localStorage.removeItem("ic_rider_name");
    setToken(null);
    setRider(null);
    setActive(null);
    setHistory([]);
    setOtpSent(false);
  }

  async function refreshRiderState() {
    if (!token) return;
    try {
      const me = await api<{
        rider: RiderProfile | null;
        active?: AssignmentBundle;
        history: AssignmentBundle[];
      }>("/v1/rider/me");
      setRider(me.rider);
      setActive(me.active ?? null);
      setHistory(me.history ?? []);

      const earn = await api<{ earnings: EarningRecord[] }>("/v1/rider/earnings");
      setEarnings(earn.earnings ?? []);
    } catch (err) {
      showToast(err instanceof Error ? err.message : "Refresh failed");
    }
  }

  useEffect(() => {
    if (!token) return;
    refreshRiderState();
    const poll = setInterval(refreshRiderState, 2000);
    const tick = setInterval(() => setNowMs(Date.now()), 1000);
    return () => {
      clearInterval(poll);
      clearInterval(tick);
    };
  }, [token]);

  async function toggleOnline() {
    if (!rider) return;
    try {
      const res = await api<{ rider: RiderProfile }>("/v1/rider/status", {
        method: "PATCH",
        body: JSON.stringify({ isOnline: !rider.isOnline })
      });
      setRider(res.rider);
      showToast(res.rider.isOnline ? "You are now ONLINE" : "You are now OFFLINE");
    } catch (err) {
      showToast(err instanceof Error ? err.message : "Failed to update status");
    }
  }

  async function acceptOffer(assignmentId: string) {
    try {
      await api(`/v1/rider/assignments/${assignmentId}/accept`, { method: "POST" });
      showToast("Ride accepted! Head to Pickup Stop 1.");
      refreshRiderState();
    } catch (err) {
      showToast(err instanceof Error ? err.message : "Could not accept");
    }
  }

  async function declineOffer(assignmentId: string) {
    try {
      const res = await api<{ next?: { assignment: Assignment } }>(
        `/v1/rider/assignments/${assignmentId}/decline`,
        { method: "POST" }
      );
      showToast(
        res.next
          ? "Offer declined — cascaded to next nearest rider."
          : "Offer declined."
      );
      refreshRiderState();
    } catch (err) {
      showToast(err instanceof Error ? err.message : "Could not decline");
    }
  }

  async function simulateMove(assignmentId: string) {
    try {
      const res = await api<{ rider: RiderProfile }>(
        `/v1/rider/assignments/${assignmentId}/simulate-move`,
        { method: "POST" }
      );
      setRider(res.rider);
      refreshRiderState();
    } catch (err) {
      showToast(err instanceof Error ? err.message : "Move failed");
    }
  }

  async function markArrived(assignmentId: string, stopId: string) {
    try {
      await api(`/v1/rider/assignments/${assignmentId}/stops/${stopId}/arrive`, {
        method: "POST"
      });
      showToast("Marked arrived at stop.");
      refreshRiderState();
    } catch (err) {
      showToast(err instanceof Error ? err.message : "Failed to mark arrived");
    }
  }

  async function confirmPickup(assignmentId: string, merchantOrderId: string) {
    try {
      await api(`/v1/rider/assignments/${assignmentId}/pickup/${merchantOrderId}`, {
        method: "POST"
      });
      showToast("Pickup confirmed!");
      refreshRiderState();
    } catch (err) {
      showToast(err instanceof Error ? err.message : "Pickup failed");
    }
  }

  async function confirmDeliver(assignmentId: string) {
    try {
      await api(`/v1/rider/assignments/${assignmentId}/deliver`, { method: "POST" });
      showToast("Order delivered & archived to Postgres!");
      refreshRiderState();
    } catch (err) {
      showToast(err instanceof Error ? err.message : "Delivery failed");
    }
  }

  if (!token) {
    return (
      <div
        style={{
          width: "100%",
          maxWidth: 430,
          minHeight: "100vh",
          background: "#fff",
          padding: 24,
          display: "flex",
          flexDirection: "column",
          justifyContent: "center",
          overflowX: "hidden"
        }}
      >
        <div
          style={{
            width: 56,
            height: 56,
            borderRadius: 16,
            background: dlsTheme.colors.primary,
            color: "#fff",
            display: "flex",
            alignItems: "center",
            justifyContent: "center",
            marginBottom: 16
          }}
        >
          <Bike size={28} />
        </div>
        <h1 style={{ margin: 0, fontSize: 24, fontWeight: 800 }}>InstantCart Rider</h1>
        <p style={{ margin: "6px 0 20px", fontSize: 13.5, color: dlsTheme.colors.textMed }}>
          Accept multi-stop dispatches, navigate to kitchens & customers, and track earnings.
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

        <form onSubmit={otpSent ? verifyOtp : requestOtp} style={{ display: "flex", flexDirection: "column", gap: 12 }}>
          <input
            value={phone}
            onChange={(e) => setPhone(e.target.value)}
            placeholder="Rider phone number"
            style={{
              padding: "12px 14px",
              borderRadius: 12,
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
                    borderRadius: 10,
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
                  padding: "12px 14px",
                  borderRadius: 12,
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
              padding: "13px 16px",
              borderRadius: 12,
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

        <div style={{ display: "flex", alignItems: "center", gap: 10, margin: "18px 0 14px" }}>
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
            padding: "12px 14px",
            borderRadius: 12,
            border: `1.5px solid ${dlsTheme.colors.borderSecondary}`,
            background: "#fff",
            color: dlsTheme.colors.textHighest,
            fontWeight: 700,
            fontSize: 14,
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
        <div id="rider-recaptcha-container" />

        <div style={{ marginTop: 22, paddingTop: 18, borderTop: `1px solid ${dlsTheme.colors.borderTertiary}` }}>
          <div style={{ fontSize: 11, fontWeight: 800, color: dlsTheme.colors.textMed, marginBottom: 10 }}>
            QUICK DEMO RIDER SIGN-IN
          </div>
          <div style={{ display: "flex", flexDirection: "column", gap: 8 }}>
            <button
              onClick={() => loginWithDemoPhone("9000000002")}
              style={{
                padding: "10px 12px",
                borderRadius: 10,
                border: `1px solid ${dlsTheme.colors.primary}`,
                background: dlsTheme.colors.primarySub,
                color: dlsTheme.colors.primary,
                fontWeight: 800,
                fontSize: 13
              }}
            >
              Sign in as Ravi Kumar (9000000002)
            </button>
            <button
              onClick={() => loginWithDemoPhone("9000000004")}
              style={{
                padding: "10px 12px",
                borderRadius: 10,
                border: `1px solid ${dlsTheme.colors.borderSecondary}`,
                background: "#fff",
                color: dlsTheme.colors.textHighest,
                fontWeight: 700,
                fontSize: 13
              }}
            >
              Sign in as Suresh Babu (9000000004)
            </button>
          </div>
        </div>

        {isNative && (
          <div
            style={{
              marginTop: 20,
              padding: 12,
              borderRadius: 12,
              background: dlsTheme.colors.bgSecondary,
              border: `1px solid ${dlsTheme.colors.borderTertiary}`
            }}
          >
            <div style={{ fontSize: 11, fontWeight: 800, color: dlsTheme.colors.textMed, marginBottom: 6 }}>
              API SERVER URL (MOBILE)
            </div>
            <div style={{ display: "flex", gap: 6 }}>
              <input
                value={serverUrl}
                onChange={(e) => setServerUrl(e.target.value)}
                placeholder="http://192.168.1.x:3000"
                style={{
                  flex: 1,
                  padding: "7px 10px",
                  borderRadius: 8,
                  border: `1px solid ${dlsTheme.colors.borderSecondary}`,
                  fontSize: 12
                }}
              />
              <button
                type="button"
                onClick={() => {
                  const clean = serverUrl.trim().replace(/\/+$/, "");
                  localStorage.setItem("ic_api_base_url", clean);
                  setServerUrl(clean);
                  setServerSaved("Saved!");
                  setTimeout(() => setServerSaved(""), 2000);
                }}
                style={{
                  padding: "7px 12px",
                  borderRadius: 8,
                  border: "none",
                  background: dlsTheme.colors.primary,
                  color: "#fff",
                  fontSize: 12,
                  fontWeight: 700
                }}
              >
                Save
              </button>
            </div>
            <div style={{ display: "flex", gap: 6, marginTop: 6, flexWrap: "wrap" }}>
              <button
                type="button"
                onClick={() => {
                  localStorage.setItem("ic_api_base_url", "http://10.0.2.2:3000");
                  setServerUrl("http://10.0.2.2:3000");
                  setServerSaved("Set for Emulator");
                }}
                style={{
                  border: `1px solid ${dlsTheme.colors.borderSecondary}`,
                  background: "#fff",
                  borderRadius: 6,
                  padding: "4px 8px",
                  fontSize: 11
                }}
              >
                Emulator (10.0.2.2)
              </button>
              <button
                type="button"
                onClick={() => {
                  localStorage.setItem("ic_api_base_url", "http://127.0.0.1:3000");
                  setServerUrl("http://127.0.0.1:3000");
                  setServerSaved("Set for USB adb reverse");
                }}
                style={{
                  border: `1px solid ${dlsTheme.colors.borderSecondary}`,
                  background: "#fff",
                  borderRadius: 6,
                  padding: "4px 8px",
                  fontSize: 11
                }}
              >
                USB adb (127.0.0.1)
              </button>
              {serverSaved && (
                <span style={{ fontSize: 11, fontWeight: 700, color: dlsTheme.colors.positive, alignSelf: "center" }}>
                  {serverSaved}
                </span>
              )}
            </div>
          </div>
        )}
      </div>
    );
  }

  const totalEarnedMinor = earnings.reduce((acc, e) => acc + e.riderPayoutMinor, 0);
  const nextStop = active?.plan?.stops.find((s) => s.status !== "COMPLETED");
  const allPickupsDone = active?.plan
    ? active.plan.stops.filter((s) => s.stopType === "PICKUP").every((s) => s.status === "COMPLETED")
    : false;
  const offerSecondsLeft =
    active?.assignment.status === "OFFERED"
      ? Math.max(0, Math.ceil((Date.parse(active.assignment.expiresAt) - nowMs) / 1000))
      : 0;

  return (
    <div
      style={{
        width: "100%",
        maxWidth: 430,
        minHeight: "100vh",
        background: dlsTheme.colors.bgSecondary,
        display: "flex",
        flexDirection: "column",
        position: "relative",
        overflowX: "hidden"
      }}
    >
      {/* Top Rider Header */}
      <header
        style={{
          background: "#fff",
          padding: "14px 16px",
          borderBottom: `1px solid ${dlsTheme.colors.borderTertiary}`,
          display: "flex",
          justifyContent: "space-between",
          alignItems: "center",
          gap: 10
        }}
      >
        <div style={{ minWidth: 0 }}>
          <div style={{ fontSize: 11, fontWeight: 800, color: dlsTheme.colors.primary }}>INSTANTCART RIDER</div>
          <div
            style={{
              fontSize: 16,
              fontWeight: 800,
              whiteSpace: "nowrap",
              overflow: "hidden",
              textOverflow: "ellipsis"
            }}
          >
            {rider?.name ?? userName}
          </div>
        </div>
        <div style={{ display: "flex", alignItems: "center", gap: 8 }}>
          <button
            onClick={toggleOnline}
            style={{
              border: "none",
              borderRadius: 999,
              padding: "7px 12px",
              background: rider?.isOnline ? dlsTheme.colors.positive : dlsTheme.colors.negativeSub,
              color: rider?.isOnline ? "#fff" : dlsTheme.colors.negativeError,
              fontWeight: 800,
              fontSize: 12,
              display: "inline-flex",
              alignItems: "center",
              gap: 5
            }}
          >
            <Power size={13} />
            {rider?.isOnline ? "ONLINE" : "OFFLINE"}
          </button>
          <button
            onClick={logout}
            title="Sign out"
            style={{
              border: `1px solid ${dlsTheme.colors.borderSecondary}`,
              background: "#fff",
              borderRadius: 10,
              padding: 7,
              display: "inline-flex",
              alignItems: "center"
            }}
          >
            <LogOut size={15} />
          </button>
        </div>
      </header>

      {toast && (
        <div
          style={{
            position: "fixed",
            top: 16,
            left: "50%",
            transform: "translateX(-50%)",
            background: "#02060c",
            color: "#fff",
            padding: "10px 16px",
            borderRadius: 999,
            fontSize: 12.5,
            fontWeight: 700,
            zIndex: 999,
            boxShadow: "0 8px 20px rgba(0,0,0,0.25)"
          }}
        >
          {toast}
        </div>
      )}

      <main style={{ flex: 1, padding: 16, paddingBottom: 78 }}>
        {tab === "DISPATCH" && (
          <>
            {rider && (
              <div
                style={{
                  background: "#fff",
                  borderRadius: 14,
                  padding: "10px 14px",
                  marginBottom: 12,
                  display: "flex",
                  justifyContent: "space-between",
                  alignItems: "center",
                  fontSize: 12
                }}
              >
                <span style={{ color: dlsTheme.colors.textMed, display: "inline-flex", alignItems: "center", gap: 6 }}>
                  <MapPin size={14} color={dlsTheme.colors.primary} />
                  GPS: {rider.lat.toFixed(4)}, {rider.lng.toFixed(4)}
                </span>
                <button
                  onClick={refreshRiderState}
                  style={{
                    border: "none",
                    background: "none",
                    color: dlsTheme.colors.primary,
                    fontWeight: 800,
                    fontSize: 12,
                    display: "inline-flex",
                    alignItems: "center",
                    gap: 4
                  }}
                >
                  <RefreshCw size={13} /> Sync
                </button>
              </div>
            )}

            {!active ? (
              <div
                style={{
                  background: "#fff",
                  borderRadius: 18,
                  padding: "36px 22px",
                  textAlign: "center"
                }}
              >
                <div
                  style={{
                    width: 56,
                    height: 56,
                    borderRadius: "50%",
                    background: dlsTheme.colors.primarySub,
                    color: dlsTheme.colors.primary,
                    display: "flex",
                    alignItems: "center",
                    justifyContent: "center",
                    margin: "0 auto 12px"
                  }}
                >
                  <Bike size={26} />
                </div>
                <div style={{ fontWeight: 800, fontSize: 16 }}>
                  {rider?.isOnline ? "Waiting for nearby dispatch…" : "You are currently offline"}
                </div>
                <div style={{ fontSize: 13, color: dlsTheme.colors.textMed, marginTop: 6, lineHeight: 1.45 }}>
                  {rider?.isOnline
                    ? "New multi-stop Instant Cart orders will appear here automatically."
                    : "Go ONLINE above to start receiving nearby delivery offers."}
                </div>
              </div>
            ) : active.assignment.status === "OFFERED" ? (
              <div
                style={{
                  background: "#fff",
                  borderRadius: 18,
                  padding: 16,
                  border: `2px solid ${dlsTheme.colors.primary}`
                }}
              >
                <div style={{ display: "flex", justifyContent: "space-between", alignItems: "center", marginBottom: 10 }}>
                  <span style={{ fontSize: 11.5, fontWeight: 800, color: dlsTheme.colors.primary }}>
                    NEW DISPATCH OFFER
                  </span>
                  <span
                    style={{
                      background: dlsTheme.colors.highlightSub,
                      color: dlsTheme.colors.highlight,
                      padding: "4px 10px",
                      borderRadius: 999,
                      fontSize: 11.5,
                      fontWeight: 800,
                      display: "inline-flex",
                      alignItems: "center",
                      gap: 4
                    }}
                  >
                    <Clock size={12} /> {offerSecondsLeft}s left
                  </span>
                </div>

                {active.plan && rider && (
                  <RiderRouteMap riderLat={rider.lat} riderLng={rider.lng} stops={active.plan.stops} />
                )}

                <div style={{ fontWeight: 800, fontSize: 15, marginBottom: 4 }}>
                  Order #{active.assignment.parentOrderId.slice(0, 8)} ·{" "}
                  {active.plan ? `${(active.plan.estimatedDistanceMeters / 1000).toFixed(2)} km` : ""}
                </div>
                <div style={{ fontSize: 12.5, color: dlsTheme.colors.textMed, marginBottom: 12 }}>
                  Est. {active.plan ? Math.ceil(active.plan.estimatedTotalSec / 60) : 15} mins · Drop:{" "}
                  {active.orderSummary?.customerAddress ?? "Customer"}
                </div>

                <div style={{ display: "flex", gap: 10 }}>
                  <button
                    onClick={() => declineOffer(active.assignment.id)}
                    style={{
                      flex: 1,
                      padding: "12px 14px",
                      borderRadius: 12,
                      border: `1px solid ${dlsTheme.colors.negativeError}`,
                      background: dlsTheme.colors.negativeSub,
                      color: dlsTheme.colors.negativeError,
                      fontWeight: 800,
                      fontSize: 13.5
                    }}
                  >
                    Decline
                  </button>
                  <button
                    onClick={() => acceptOffer(active.assignment.id)}
                    style={{
                      flex: 2,
                      padding: "12px 14px",
                      borderRadius: 12,
                      border: "none",
                      background: dlsTheme.colors.positive,
                      color: "#fff",
                      fontWeight: 800,
                      fontSize: 13.5
                    }}
                  >
                    Accept Ride →
                  </button>
                </div>
              </div>
            ) : (
              <div style={{ background: "#fff", borderRadius: 18, padding: 16 }}>
                <div style={{ display: "flex", justifyContent: "space-between", alignItems: "center", marginBottom: 10 }}>
                  <div>
                    <div style={{ fontSize: 11, fontWeight: 800, color: dlsTheme.colors.positive }}>
                      ACTIVE DELIVERY
                    </div>
                    <div style={{ fontSize: 17, fontWeight: 800 }}>
                      Order #{active.assignment.parentOrderId.slice(0, 8)}
                    </div>
                  </div>
                  <button
                    onClick={() => simulateMove(active.assignment.id)}
                    style={{
                      border: "none",
                      borderRadius: 10,
                      padding: "8px 12px",
                      background: "#02060c",
                      color: "#fff",
                      fontWeight: 800,
                      fontSize: 12,
                      display: "inline-flex",
                      alignItems: "center",
                      gap: 5
                    }}
                  >
                    <Navigation size={13} /> Simulate Move
                  </button>
                </div>

                {active.plan && rider && (
                  <RiderRouteMap riderLat={rider.lat} riderLng={rider.lng} stops={active.plan.stops} />
                )}

                <div style={{ display: "flex", flexDirection: "column", gap: 10 }}>
                  {active.plan?.stops.map((stop, idx) => {
                    const isCurrent = nextStop?.id === stop.id;
                    const isDone = stop.status === "COMPLETED";
                    const canDeliver = stop.stopType === "DROP" && allPickupsDone && !isDone;
                    const mapsUrl = `https://www.google.com/maps/dir/?api=1&destination=${stop.lat},${stop.lng}`;

                    const kitchenStatus = stop.merchantOrderId
                      ? active.orderSummary?.merchantOrderStatuses?.[stop.merchantOrderId]
                      : undefined;
                    const stopBadgeText = isDone
                      ? "PICKED UP"
                      : kitchenStatus === "READY_FOR_PICKUP"
                        ? isCurrent
                          ? "NEXT TO PICKUP · READY"
                          : "READY TO PICKUP"
                        : kitchenStatus === "PREPARING" || kitchenStatus === "PACKING"
                          ? "PREPARING"
                          : kitchenStatus
                            ? kitchenStatus.replace(/_/g, " ")
                            : stop.status;
                    const stopBadgeBg = isDone
                      ? dlsTheme.colors.positiveSub
                      : kitchenStatus === "READY_FOR_PICKUP"
                        ? dlsTheme.colors.positiveSub
                        : kitchenStatus === "PREPARING" || kitchenStatus === "PACKING"
                          ? dlsTheme.colors.highlightSub
                          : dlsTheme.colors.bgSecondary;
                    const stopBadgeColor = isDone
                      ? dlsTheme.colors.positive
                      : kitchenStatus === "READY_FOR_PICKUP"
                        ? dlsTheme.colors.positive
                        : kitchenStatus === "PREPARING" || kitchenStatus === "PACKING"
                          ? dlsTheme.colors.highlight
                          : dlsTheme.colors.textMed;

                    return (
                      <div
                        key={stop.id}
                        style={{
                          border: `1.5px solid ${
                            isDone
                              ? dlsTheme.colors.borderTertiary
                              : isCurrent
                                ? dlsTheme.colors.primary
                                : dlsTheme.colors.borderSecondary
                          }`,
                          borderRadius: 14,
                          padding: 12,
                          opacity: isDone ? 0.65 : 1,
                          background: isCurrent ? dlsTheme.colors.primarySub + "33" : "#fff"
                        }}
                      >
                        <div style={{ display: "flex", justifyContent: "space-between", alignItems: "center", gap: 8 }}>
                          <div style={{ minWidth: 0 }}>
                            <div
                              style={{
                                fontSize: 10.5,
                                fontWeight: 800,
                                color: stop.stopType === "DROP" ? dlsTheme.colors.positive : dlsTheme.colors.primary
                              }}
                            >
                              {stop.stopType === "PICKUP" ? `STOP ${idx + 1} · PICKUP` : "FINAL STOP · DROP-OFF"}
                            </div>
                            <div
                              style={{
                                fontWeight: 700,
                                fontSize: 14,
                                whiteSpace: "nowrap",
                                overflow: "hidden",
                                textOverflow: "ellipsis"
                              }}
                            >
                              {stop.label}
                            </div>
                          </div>
                          <span
                            style={{
                              fontSize: 10.5,
                              fontWeight: 800,
                              padding: "4px 8px",
                              borderRadius: 999,
                              background: stopBadgeBg,
                              color: stopBadgeColor,
                              flexShrink: 0
                            }}
                          >
                            {stopBadgeText}
                          </span>
                        </div>

                        {!isDone && (
                          <div style={{ display: "flex", gap: 8, marginTop: 10, flexWrap: "wrap" }}>
                            <a
                              href={mapsUrl}
                              target="_blank"
                              rel="noreferrer"
                              style={{
                                textDecoration: "none",
                                padding: "7px 10px",
                                borderRadius: 8,
                                border: `1px solid ${dlsTheme.colors.borderSecondary}`,
                                color: dlsTheme.colors.textHigh,
                                fontSize: 12,
                                fontWeight: 700,
                                display: "inline-flex",
                                alignItems: "center",
                                gap: 4
                              }}
                            >
                              Navigate <ExternalLink size={12} />
                            </a>

                            {stop.status === "PENDING" && (
                              <button
                                onClick={() => markArrived(active.assignment.id, stop.id)}
                                style={{
                                  border: `1px solid ${dlsTheme.colors.primary}`,
                                  background: "#fff",
                                  color: dlsTheme.colors.primary,
                                  padding: "7px 10px",
                                  borderRadius: 8,
                                  fontSize: 12,
                                  fontWeight: 800
                                }}
                              >
                                Mark Arrived
                              </button>
                            )}

                            {stop.stopType === "PICKUP" && stop.merchantOrderId && (() => {
                              const readyForPickup = kitchenStatus === "READY_FOR_PICKUP";
                              return (
                                <button
                                  disabled={!readyForPickup}
                                  onClick={() => confirmPickup(active.assignment.id, stop.merchantOrderId!)}
                                  style={{
                                    border: "none",
                                    background: readyForPickup ? dlsTheme.colors.primary : dlsTheme.colors.bgSecondary,
                                    color: readyForPickup ? "#fff" : dlsTheme.colors.textMed,
                                    padding: "7px 12px",
                                    borderRadius: 8,
                                    fontSize: 12,
                                    fontWeight: 800,
                                    opacity: readyForPickup ? 1 : 0.75,
                                    cursor: readyForPickup ? "pointer" : "not-allowed"
                                  }}
                                >
                                  {readyForPickup ? "Confirm Pickup" : "Waiting for kitchen…"}
                                </button>
                              );
                            })()}

                            {canDeliver && (
                              <button
                                onClick={() => confirmDeliver(active.assignment.id)}
                                style={{
                                  border: "none",
                                  background: dlsTheme.colors.positive,
                                  color: "#fff",
                                  padding: "7px 12px",
                                  borderRadius: 8,
                                  fontSize: 12,
                                  fontWeight: 800,
                                  display: "inline-flex",
                                  alignItems: "center",
                                  gap: 4
                                }}
                              >
                                <ShieldCheck size={13} /> Confirm Delivered
                              </button>
                            )}
                          </div>
                        )}
                      </div>
                    );
                  })}
                </div>
              </div>
            )}
          </>
        )}

        {tab === "EARNINGS" && (
          <div style={{ display: "flex", flexDirection: "column", gap: 12 }}>
            <div style={{ background: "#fff", borderRadius: 18, padding: 18 }}>
              <div style={{ fontSize: 11.5, fontWeight: 800, color: dlsTheme.colors.textMed }}>TOTAL PAYOUTS</div>
              <div style={{ fontSize: 28, fontWeight: 800, marginTop: 4, display: "flex", alignItems: "center" }}>
                <IndianRupee size={22} /> {(totalEarnedMinor / 100).toFixed(2)}
              </div>
              <div style={{ fontSize: 12.5, color: dlsTheme.colors.textMed, marginTop: 4 }}>
                {earnings.length} settled deliveries · Completed rides archived to Postgres
              </div>
            </div>

            <div style={{ background: "#fff", borderRadius: 18, padding: 16 }}>
              <div style={{ fontWeight: 800, fontSize: 14, marginBottom: 10 }}>Recent Ride History</div>
              {history.length === 0 ? (
                <div style={{ fontSize: 13, color: dlsTheme.colors.textMed }}>No completed or declined rides yet.</div>
              ) : (
                history.map((h) => (
                  <div
                    key={h.assignment.id}
                    style={{
                      display: "flex",
                      justifyContent: "space-between",
                      alignItems: "center",
                      padding: "10px 0",
                      borderTop: `1px solid ${dlsTheme.colors.borderTertiary}`
                    }}
                  >
                    <div>
                      <div style={{ fontWeight: 700, fontSize: 13.5 }}>
                        Order #{h.assignment.parentOrderId.slice(0, 8)}
                      </div>
                      <div style={{ fontSize: 11.5, color: dlsTheme.colors.textMed }}>
                        {h.plan ? `${(h.plan.estimatedDistanceMeters / 1000).toFixed(2)} km` : ""} ·{" "}
                        {new Date(h.assignment.offeredAt).toLocaleTimeString()}
                      </div>
                    </div>
                    <span
                      style={{
                        padding: "4px 10px",
                        borderRadius: 999,
                        fontSize: 11,
                        fontWeight: 800,
                        background:
                          h.assignment.status === "COMPLETED"
                            ? dlsTheme.colors.positiveSub
                            : dlsTheme.colors.negativeSub,
                        color:
                          h.assignment.status === "COMPLETED"
                            ? dlsTheme.colors.positive
                            : dlsTheme.colors.negativeError,
                        display: "inline-flex",
                        alignItems: "center",
                        gap: 4
                      }}
                    >
                      {h.assignment.status === "COMPLETED" && <CheckCircle2 size={12} />}
                      {h.assignment.status}
                    </span>
                  </div>
                ))
              )}
            </div>
          </div>
        )}
      </main>

      <nav
        style={{
          position: "sticky",
          bottom: 0,
          background: "#fff",
          borderTop: `1px solid ${dlsTheme.colors.borderTertiary}`,
          display: "flex",
          justifyContent: "space-around",
          padding: "10px 0"
        }}
      >
        <button
          onClick={() => setTab("DISPATCH")}
          style={{
            border: "none",
            background: "none",
            display: "flex",
            flexDirection: "column",
            alignItems: "center",
            gap: 3,
            fontSize: 11.5,
            fontWeight: tab === "DISPATCH" ? 800 : 600,
            color: tab === "DISPATCH" ? dlsTheme.colors.primary : dlsTheme.colors.textMed
          }}
        >
          <Bike size={20} />
          <span>Dispatch</span>
        </button>
        <button
          onClick={() => setTab("EARNINGS")}
          style={{
            border: "none",
            background: "none",
            display: "flex",
            flexDirection: "column",
            alignItems: "center",
            gap: 3,
            fontSize: 11.5,
            fontWeight: tab === "EARNINGS" ? 800 : 600,
            color: tab === "EARNINGS" ? dlsTheme.colors.primary : dlsTheme.colors.textMed
          }}
        >
          <Wallet size={20} />
          <span>Earnings</span>
        </button>
      </nav>
    </div>
  );
}

