import React, { useState } from "react";
import { dlsTheme } from "@instantcart/dls-tokens";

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
  const [phone, setPhone] = useState("9876543210");
  const [otp, setOtp] = useState("");
  const [fullName, setFullName] = useState("Arin");
  const [devHint, setDevHint] = useState("");
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(false);

  async function requestOtp(e: React.FormEvent) {
    e.preventDefault();
    setError("");
    setLoading(true);
    try {
      const res = await fetch("/v1/auth/otp", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ phone })
      });
      const data = await res.json();
      if (!res.ok) throw new Error(data?.error?.message ?? "Failed to send OTP");
      setDevHint(data.devOtpHint ?? "123456");
      setOtp(data.devOtpHint ?? "123456");
      setStep("OTP");
    } catch (err) {
      setError(err instanceof Error ? err.message : "Failed to send OTP");
    } finally {
      setLoading(false);
    }
  }

  async function verifyOtp(e: React.FormEvent) {
    e.preventDefault();
    setError("");
    setLoading(true);
    try {
      const res = await fetch("/v1/auth/verify", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ phone, otp, fullName })
      });
      const data = await res.json();
      if (!res.ok) throw new Error(data?.error?.message ?? "Invalid OTP");
      onAuthenticated(data.token, data.user);
    } catch (err) {
      setError(err instanceof Error ? err.message : "Verification failed");
    } finally {
      setLoading(false);
    }
  }

  return (
    <div
      style={{
        width: 412,
        minHeight: "100vh",
        background: "#FFFFFF",
        display: "flex",
        flexDirection: "column",
        boxShadow: "0 12px 48px rgba(0,0,0,0.45)"
      }}
    >
      {/* Swiggy-style Hero Banner */}
      <div
        style={{
          background: "linear-gradient(135deg, #FF5200 0%, #FC801A 100%)",
          padding: "48px 24px 36px",
          color: "#FFFFFF"
        }}
      >
        <div style={{ fontSize: 28, fontWeight: 800, letterSpacing: -0.5 }}>Swiggy</div>
        <div style={{ fontSize: 13, fontWeight: 700, opacity: 0.9, marginTop: 4 }}>
          with Native Instant Cart
        </div>
        <div style={{ fontSize: 14, opacity: 0.95, marginTop: 18, lineHeight: 1.4 }}>
          Order from your favorite restaurant or pair compatible nearby stores in one delivery.
        </div>
      </div>

      <div style={{ padding: 24, flex: 1 }}>
        <div style={{ fontSize: 20, fontWeight: 800, color: dlsTheme.colors.textHighest }}>
          {step === "PHONE" ? "Login or Sign up" : "Verify OTP"}
        </div>
        <div style={{ fontSize: 13, color: dlsTheme.colors.textMed, marginTop: 4 }}>
          {step === "PHONE"
            ? "Enter your mobile number to proceed"
            : `Enter the 6-digit OTP sent to +91 ${phone}`}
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
          <form onSubmit={requestOtp} style={{ marginTop: 20 }}>
            <label style={{ display: "block", fontSize: 12, fontWeight: 700, color: dlsTheme.colors.textMed }}>
              MOBILE NUMBER
            </label>
            <div
              style={{
                display: "flex",
                alignItems: "center",
                border: `1.5px solid ${dlsTheme.colors.borderSecondary}`,
                borderRadius: 12,
                padding: "0 14px",
                height: 48,
                marginTop: 6
              }}
            >
              <span style={{ fontWeight: 700, marginRight: 8, color: dlsTheme.colors.textMed }}>+91</span>
              <input
                type="tel"
                value={phone}
                onChange={(e) => setPhone(e.target.value)}
                placeholder="10-digit mobile number"
                required
                style={{ flex: 1, border: "none", outline: "none", fontSize: 15, fontWeight: 600 }}
              />
            </div>

            <button
              type="submit"
              disabled={loading}
              style={{
                marginTop: 20,
                width: "100%",
                height: 48,
                borderRadius: 12,
                border: "none",
                background: dlsTheme.colors.primary,
                color: "#FFFFFF",
                fontWeight: 800,
                fontSize: 15
              }}
            >
              {loading ? "Sending OTP..." : "Continue"}
            </button>
          </form>
        ) : (
          <form onSubmit={verifyOtp} style={{ marginTop: 20 }}>
            {devHint && (
              <div
                style={{
                  marginBottom: 12,
                  padding: "8px 12px",
                  borderRadius: 10,
                  background: dlsTheme.colors.primarySub,
                  color: dlsTheme.colors.primary,
                  fontSize: 12,
                  fontWeight: 700
                }}
              >
                Dev OTP: {devHint}
              </div>
            )}

            <label style={{ display: "block", fontSize: 12, fontWeight: 700, color: dlsTheme.colors.textMed }}>
              6-DIGIT OTP
            </label>
            <input
              type="text"
              value={otp}
              onChange={(e) => setOtp(e.target.value)}
              placeholder="123456"
              required
              style={{
                width: "100%",
                height: 48,
                borderRadius: 12,
                border: `1.5px solid ${dlsTheme.colors.borderSecondary}`,
                padding: "0 14px",
                marginTop: 6,
                fontSize: 16,
                fontWeight: 700,
                letterSpacing: 4
              }}
            />

            <label
              style={{
                display: "block",
                fontSize: 12,
                fontWeight: 700,
                color: dlsTheme.colors.textMed,
                marginTop: 14
              }}
            >
              YOUR NAME (FOR NEW ACCOUNTS)
            </label>
            <input
              type="text"
              value={fullName}
              onChange={(e) => setFullName(e.target.value)}
              placeholder="Enter your name"
              style={{
                width: "100%",
                height: 46,
                borderRadius: 12,
                border: `1.5px solid ${dlsTheme.colors.borderSecondary}`,
                padding: "0 14px",
                marginTop: 6,
                fontSize: 14,
                fontWeight: 600
              }}
            />

            <button
              type="submit"
              disabled={loading}
              style={{
                marginTop: 20,
                width: "100%",
                height: 48,
                borderRadius: 12,
                border: "none",
                background: dlsTheme.colors.positive,
                color: "#FFFFFF",
                fontWeight: 800,
                fontSize: 15
              }}
            >
              {loading ? "Verifying..." : "Verify & Proceed"}
            </button>

            <button
              type="button"
              onClick={() => setStep("PHONE")}
              style={{
                marginTop: 12,
                width: "100%",
                border: "none",
                background: "none",
                color: dlsTheme.colors.primary,
                fontWeight: 700,
                fontSize: 13
              }}
            >
              Change phone number
            </button>
          </form>
        )}
      </div>
    </div>
  );
}

