import React, { useEffect, useRef, useState } from "react";
import { Capacitor } from "@capacitor/core";
import { ArrowRight, ChevronLeft, RefreshCw, ShieldCheck, Smartphone, User as UserIcon } from "lucide-react";
import type { ConfirmationResult } from "firebase/auth";
import { dlsTheme } from "@instantcart/dls-tokens";
import { getApiBaseUrl } from "../main";
import {
  completeGoogleRedirectFirebase,
  isFirebaseConfigured,
  isFirebasePhoneBillingError,
  sendPhoneOtpFirebase,
  signInWithGoogleFirebase,
  verifyPhoneOtpFirebase
} from "../lib/firebaseAuth";

export interface AuthUser {
  id: string;
  phone: string;
  fullName: string;
  roles: string[];
}

interface LoginPageProps {
  onAuthenticated: (token: string, user: AuthUser) => void;
}

export function LoginPage({ onAuthenticated }: LoginPageProps) {
  const [step, setStep] = useState<"PHONE" | "OTP">("PHONE");
  const [phone, setPhone] = useState("");
  const [otpDigits, setOtpDigits] = useState<string[]>(["", "", "", "", "", ""]);
  const [fullName, setFullName] = useState("");
  const [isNewUser, setIsNewUser] = useState(true);
  const [resendSeconds, setResendSeconds] = useState(0);
  const [devHint, setDevHint] = useState("");
  const [firebaseConfirmation, setFirebaseConfirmation] = useState<ConfirmationResult | null>(null);
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(false);

  const firebaseEnabled = isFirebaseConfigured();

  const boxRefs = useRef<Array<HTMLInputElement | null>>([]);
  const isNative = Capacitor.isNativePlatform();
  const [serverUrl, setServerUrl] = useState(() => getApiBaseUrl());
  const [serverSaved, setServerSaved] = useState("");

  useEffect(() => {
    if (resendSeconds <= 0) return;
    const t = setTimeout(() => setResendSeconds((s) => Math.max(0, s - 1)), 1000);
    return () => clearTimeout(t);
  }, [resendSeconds]);

  useEffect(() => {
    void completeGoogleRedirectFirebase("CUSTOMER")
      .then((session) => {
        if (session) onAuthenticated(session.token, session.user);
      })
      .catch((err) => {
        setError(err instanceof Error ? err.message : "Google sign-in failed");
      });
  }, []);

  async function requestOtp(e?: React.FormEvent) {
    e?.preventDefault();
    setError("");
    setLoading(true);
    try {
      if (firebaseEnabled) {
        try {
          const confirmation = await sendPhoneOtpFirebase(phone, "customer-recaptcha-container");
          setFirebaseConfirmation(confirmation);
          setIsNewUser(false);
          setResendSeconds(30);
          setDevHint("");
          setOtpDigits(["", "", "", "", "", ""]);
          setStep("OTP");
          setTimeout(() => boxRefs.current[0]?.focus(), 80);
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
      if (!res.ok) throw new Error(data?.error?.message ?? "Failed to send OTP");

      setFirebaseConfirmation(null);
      setIsNewUser(Boolean(data.isNewUser));
      setResendSeconds(Number(data.resendInSeconds ?? 30));
      setDevHint(data.devOtpHint ?? "");
      setOtpDigits(["", "", "", "", "", ""]);
      setStep("OTP");
      setTimeout(() => boxRefs.current[0]?.focus(), 80);
    } catch (err) {
      setError(err instanceof Error ? err.message : "Failed to send OTP");
    } finally {
      setLoading(false);
    }
  }

  function handleDigitChange(idx: number, raw: string) {
    const cleaned = raw.replace(/\D/g, "");
    if (cleaned.length > 1) {
      // Handle pasting 6-digit OTP
      const next = [...otpDigits];
      for (let i = 0; i < 6; i++) {
        next[i] = cleaned[i] ?? "";
      }
      setOtpDigits(next);
      const lastFilled = Math.min(5, cleaned.length - 1);
      boxRefs.current[lastFilled]?.focus();
      return;
    }

    const next = [...otpDigits];
    next[idx] = cleaned;
    setOtpDigits(next);
    if (cleaned && idx < 5) {
      boxRefs.current[idx + 1]?.focus();
    }
  }

  function handleDigitKeyDown(idx: number, e: React.KeyboardEvent<HTMLInputElement>) {
    if (e.key === "Backspace" && !otpDigits[idx] && idx > 0) {
      boxRefs.current[idx - 1]?.focus();
    }
  }

  async function verifyOtp(e: React.FormEvent) {
    e.preventDefault();
    const otp = otpDigits.join("");
    if (otp.length !== 6) {
      setError("Please enter all 6 digits of the OTP");
      return;
    }
    setError("");
    setLoading(true);
    try {
      if (firebaseConfirmation) {
        const session = await verifyPhoneOtpFirebase(
          firebaseConfirmation,
          otp,
          "CUSTOMER",
          fullName || undefined
        );
        onAuthenticated(session.token, session.user);
      } else {
        const res = await fetch("/v1/auth/verify", {
          method: "POST",
          headers: { "Content-Type": "application/json" },
          body: JSON.stringify({
            phone,
            otp,
            fullName: isNewUser ? fullName : undefined
          })
        });
        const data = await res.json();
        if (!res.ok) throw new Error(data?.error?.message ?? "Invalid OTP");
        onAuthenticated(data.token, data.user);
      }
    } catch (err) {
      setError(err instanceof Error ? err.message : "Verification failed");
    } finally {
      setLoading(false);
    }
  }

  async function handleGoogleSignIn() {
    setError("");
    setLoading(true);
    try {
      const session = await signInWithGoogleFirebase("CUSTOMER");
      onAuthenticated(session.token, session.user);
    } catch (err) {
      setError(err instanceof Error ? err.message : "Google sign-in failed");
    } finally {
      setLoading(false);
    }
  }

  const otpComplete = otpDigits.every((d) => d.length === 1);

  return (
    <div
      style={{
        width: "100%",
        maxWidth: 430,
        minHeight: "100vh",
        background: "#FFFFFF",
        display: "flex",
        flexDirection: "column",
        boxShadow: "0 12px 48px rgba(0,0,0,0.45)",
        overflowX: "hidden"
      }}
    >
      {/* Swiggy-style Header */}
      <div
        style={{
          background: "linear-gradient(135deg, #FF5200 0%, #FC801A 100%)",
          padding: "44px 24px 32px",
          color: "#FFFFFF"
        }}
      >
        <div style={{ fontSize: 28, fontWeight: 800, letterSpacing: -0.5 }}>Swiggy</div>
        <div style={{ fontSize: 13, fontWeight: 700, opacity: 0.92, marginTop: 4 }}>
          with Native Instant Cart
        </div>
        <div style={{ fontSize: 13.5, opacity: 0.95, marginTop: 16, lineHeight: 1.45 }}>
          Order from your favorite restaurant or pair compatible nearby stores in one delivery.
        </div>
      </div>

      <div className="anim-screen" style={{ padding: 24, flex: 1 }}>
        {step === "OTP" && (
          <button
            type="button"
            onClick={() => {
              setStep("PHONE");
              setError("");
            }}
            style={{
              border: "none",
              background: "none",
              padding: 0,
              color: dlsTheme.colors.textMed,
              fontWeight: 700,
              fontSize: 13,
              display: "inline-flex",
              alignItems: "center",
              gap: 4,
              marginBottom: 14
            }}
          >
            <ChevronLeft size={16} /> Back
          </button>
        )}

        <div style={{ display: "flex", alignItems: "center", gap: 8 }}>
          {step === "PHONE" ? (
            <Smartphone size={20} color={dlsTheme.colors.primary} />
          ) : (
            <ShieldCheck size={20} color={dlsTheme.colors.positive} />
          )}
          <span style={{ fontSize: 20, fontWeight: 800, color: dlsTheme.colors.textHighest }}>
            {step === "PHONE" ? "Login or Sign up" : "Verify OTP"}
          </span>
        </div>

        <div style={{ fontSize: 13, color: dlsTheme.colors.textMed, marginTop: 6 }}>
          {step === "PHONE"
            ? "Enter your 10-digit mobile number to receive an OTP"
            : `Enter the 6-digit verification code sent to +91 ${phone}`}
        </div>

        {error && (
          <div
            style={{
              marginTop: 14,
              padding: "10px 12px",
              borderRadius: 10,
              background: dlsTheme.colors.negativeSub,
              color: dlsTheme.colors.negativeError,
              fontSize: 13,
              fontWeight: 600
            }}
          >
            {error}
          </div>
        )}

        {step === "PHONE" ? (
          <form onSubmit={requestOtp} style={{ marginTop: 22 }}>
            <label style={{ display: "block", fontSize: 11, fontWeight: 800, color: dlsTheme.colors.textMed, letterSpacing: 0.5 }}>
              MOBILE NUMBER
            </label>
            <div
              style={{
                display: "flex",
                alignItems: "center",
                border: `1.5px solid ${dlsTheme.colors.borderSecondary}`,
                borderRadius: 12,
                padding: "0 14px",
                height: 50,
                marginTop: 8
              }}
            >
              <span style={{ fontWeight: 700, marginRight: 10, color: dlsTheme.colors.textHigh }}>+91</span>
              <input
                type="tel"
                maxLength={10}
                value={phone}
                onChange={(e) => setPhone(e.target.value.replace(/\D/g, ""))}
                placeholder="98765 43210"
                required
                style={{ flex: 1, border: "none", outline: "none", fontSize: 16, fontWeight: 600, letterSpacing: 0.5 }}
              />
            </div>

            <button
              type="submit"
              disabled={loading || phone.length < 10}
              style={{
                marginTop: 20,
                width: "100%",
                height: 48,
                borderRadius: 12,
                border: "none",
                background: phone.length === 10 ? dlsTheme.colors.primary : dlsTheme.colors.borderSecondary,
                color: "#FFFFFF",
                fontWeight: 800,
                fontSize: 15,
                display: "flex",
                alignItems: "center",
                justifyContent: "center",
                gap: 8
              }}
            >
              <span>{loading ? "Sending OTP..." : "Continue"}</span>
              <ArrowRight size={17} />
            </button>

            <div style={{ display: "flex", alignItems: "center", gap: 10, margin: "18px 0 14px" }}>
              <div style={{ flex: 1, height: 1, background: dlsTheme.colors.borderTertiary }} />
              <span style={{ fontSize: 11, fontWeight: 700, color: dlsTheme.colors.textLow }}>OR</span>
              <div style={{ flex: 1, height: 1, background: dlsTheme.colors.borderTertiary }} />
            </div>

            <button
              type="button"
              disabled={loading}
              onClick={() => void handleGoogleSignIn()}
              style={{
                width: "100%",
                height: 46,
                borderRadius: 12,
                border: `1.5px solid ${dlsTheme.colors.borderSecondary}`,
                background: "#FFFFFF",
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
              <svg width="18" height="18" viewBox="0 0 24 24" aria-hidden="true">
                <path fill="#4285F4" d="M23.745 12.27c0-.7-.06-1.4-.19-2.07H12v4.51h6.6c-.29 1.52-1.14 2.82-2.4 3.68v3.05h3.88c2.27-2.09 3.665-5.17 3.665-9.17Z" />
                <path fill="#34A853" d="M12 24c3.24 0 5.95-1.08 7.93-2.91l-3.88-3.05c-1.08.72-2.45 1.16-4.05 1.16-3.12 0-5.77-2.11-6.72-4.96H1.29v3.14C3.26 21.3 7.31 24 12 24Z" />
                <path fill="#FBBC05" d="M5.28 14.24c-.24-.72-.38-1.49-.38-2.24s.14-1.52.38-2.24V6.62H1.29C.47 8.24 0 10.06 0 12s.47 3.76 1.29 5.38l3.99-3.14Z" />
                <path fill="#EA4335" d="M12 4.75c1.77 0 3.35.61 4.6 1.8l3.42-3.42C17.95 1.19 15.24 0 12 0 7.31 0 3.26 2.7 1.29 6.62l3.99 3.14c.95-2.85 3.6-4.96 6.72-4.96Z" />
              </svg>
              <span>Continue with Google</span>
            </button>
            <div id="customer-recaptcha-container" />
          </form>
        ) : (
          <form onSubmit={verifyOtp} style={{ marginTop: 20 }}>
            {devHint && (
              <div
                style={{
                  marginBottom: 14,
                  padding: "8px 12px",
                  borderRadius: 10,
                  background: dlsTheme.colors.primarySub,
                  color: dlsTheme.colors.primary,
                  fontSize: 12,
                  fontWeight: 700,
                  display: "flex",
                  justifyContent: "space-between",
                  alignItems: "center"
                }}
              >
                <span>Local Dev SMS OTP: <strong>{devHint}</strong></span>
                <button
                  type="button"
                  onClick={() => setOtpDigits(devHint.split("").slice(0, 6))}
                  style={{
                    border: "none",
                    background: dlsTheme.colors.primary,
                    color: "#fff",
                    borderRadius: 6,
                    padding: "3px 8px",
                    fontSize: 11,
                    fontWeight: 800
                  }}
                >
                  Auto-fill
                </button>
              </div>
            )}

            <label style={{ display: "block", fontSize: 11, fontWeight: 800, color: dlsTheme.colors.textMed, letterSpacing: 0.5 }}>
              ENTER 6-DIGIT OTP
            </label>
            <div style={{ display: "flex", gap: 8, marginTop: 8, width: "100%" }}>
              {otpDigits.map((digit, idx) => (
                <input
                  key={idx}
                  ref={(el) => {
                    boxRefs.current[idx] = el;
                  }}
                  type="text"
                  inputMode="numeric"
                  maxLength={6}
                  value={digit}
                  onChange={(e) => handleDigitChange(idx, e.target.value)}
                  onKeyDown={(e) => handleDigitKeyDown(idx, e)}
                  style={{
                    flex: "1 1 0",
                    width: 0,
                    minWidth: 0,
                    height: 48,
                    padding: 0,
                    textAlign: "center",
                    fontSize: 18,
                    fontWeight: 800,
                    borderRadius: 12,
                    border: `1.5px solid ${digit ? dlsTheme.colors.primary : dlsTheme.colors.borderSecondary}`,
                    outline: "none",
                    boxSizing: "border-box"
                  }}
                />
              ))}
            </div>

            <div style={{ display: "flex", justifyContent: "space-between", alignItems: "center", marginTop: 12, fontSize: 12 }}>
              <span style={{ color: dlsTheme.colors.textMed }}>
                {isNewUser ? "New account — enter your name below" : "Welcome back!"}
              </span>
              <button
                type="button"
                disabled={resendSeconds > 0 || loading}
                onClick={() => void requestOtp()}
                style={{
                  border: "none",
                  background: "none",
                  padding: 0,
                  color: resendSeconds > 0 ? dlsTheme.colors.textLow : dlsTheme.colors.primary,
                  fontWeight: 800,
                  display: "inline-flex",
                  alignItems: "center",
                  gap: 4
                }}
              >
                <RefreshCw size={12} />
                {resendSeconds > 0 ? `Resend in ${resendSeconds}s` : "Resend OTP"}
              </button>
            </div>

            {isNewUser && (
              <div style={{ marginTop: 16 }}>
                <label style={{ display: "block", fontSize: 11, fontWeight: 800, color: dlsTheme.colors.textMed, letterSpacing: 0.5 }}>
                  YOUR FULL NAME
                </label>
                <div
                  style={{
                    display: "flex",
                    alignItems: "center",
                    border: `1.5px solid ${dlsTheme.colors.borderSecondary}`,
                    borderRadius: 12,
                    padding: "0 12px",
                    height: 46,
                    marginTop: 6,
                    gap: 8
                  }}
                >
                  <UserIcon size={16} color={dlsTheme.colors.textMed} />
                  <input
                    type="text"
                    value={fullName}
                    onChange={(e) => setFullName(e.target.value)}
                    placeholder="Enter your name"
                    required
                    style={{ flex: 1, border: "none", outline: "none", fontSize: 14, fontWeight: 600 }}
                  />
                </div>
              </div>
            )}

            <button
              type="submit"
              disabled={loading || !otpComplete || (isNewUser && fullName.trim().length < 2)}
              style={{
                marginTop: 22,
                width: "100%",
                height: 48,
                borderRadius: 12,
                border: "none",
                background: otpComplete ? dlsTheme.colors.positive : dlsTheme.colors.borderSecondary,
                color: "#FFFFFF",
                fontWeight: 800,
                fontSize: 15
              }}
            >
              {loading ? "Verifying..." : isNewUser ? "Create Account & Continue" : "Verify & Login"}
            </button>
          </form>
        )}

        {isNative && (
          <div
            style={{
              marginTop: 24,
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
    </div>
  );
}
