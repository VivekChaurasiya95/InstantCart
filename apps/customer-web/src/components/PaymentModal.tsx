import React, { useEffect, useState } from "react";
import { CheckCircle2, CreditCard, Loader2, ShieldCheck, Smartphone, Wallet, Banknote } from "lucide-react";
import { dlsTheme } from "@instantcart/dls-tokens";

interface PaymentModalProps {
  amountMinor: number;
  paymentMethod: "UPI" | "CARD" | "WALLET" | "COD";
  onConfirmAndPay: () => Promise<void>;
  onClose: () => void;
}

export function PaymentModal({
  amountMinor,
  paymentMethod,
  onConfirmAndPay,
  onClose
}: PaymentModalProps) {
  const [stage, setStage] = useState<"READY" | "CONNECTING" | "VERIFYING" | "SUCCESS">("READY");
  const [upiId, setUpiId] = useState("arin@okaxis");
  const [error, setError] = useState("");

  useEffect(() => {
    if (stage !== "CONNECTING") return;
    const t = setTimeout(() => setStage("VERIFYING"), 750);
    return () => clearTimeout(t);
  }, [stage]);

  async function startPayment() {
    setError("");
    setStage("CONNECTING");
    try {
      await new Promise((r) => setTimeout(r, 1500));
      await onConfirmAndPay();
      setStage("SUCCESS");
    } catch (e) {
      setStage("READY");
      setError(e instanceof Error ? e.message : "Payment failed");
    }
  }

  const Icon =
    paymentMethod === "UPI"
      ? Smartphone
      : paymentMethod === "CARD"
        ? CreditCard
        : paymentMethod === "WALLET"
          ? Wallet
          : Banknote;

  return (
    <div
      style={{
        position: "fixed",
        inset: 0,
        background: "rgba(2,6,12,0.62)",
        display: "flex",
        justifyContent: "center",
        alignItems: "flex-end",
        zIndex: 60
      }}
      onClick={() => {
        if (stage === "READY") onClose();
      }}
    >
      <div
        className="anim-sheet"
        onClick={(e) => e.stopPropagation()}
        style={{
          width: "100%",
          maxWidth: 430,
          background: "#fff",
          borderTopLeftRadius: 24,
          borderTopRightRadius: 24,
          padding: 22,
          paddingBottom: "calc(22px + env(safe-area-inset-bottom, 0px))"
        }}
      >
        <div style={{ display: "flex", justifyContent: "space-between", alignItems: "center" }}>
          <div style={{ display: "flex", alignItems: "center", gap: 8 }}>
            <ShieldCheck size={20} color={dlsTheme.colors.positive} />
            <span style={{ fontWeight: 800, fontSize: 16 }}>Swiggy Secure Pay (Demo)</span>
          </div>
          <span style={{ fontWeight: 800, fontSize: 17, color: dlsTheme.colors.textHighest }}>
            ₹{(amountMinor / 100).toFixed(2)}
          </span>
        </div>

        {error && (
          <div
            style={{
              marginTop: 12,
              padding: "8px 12px",
              borderRadius: 10,
              background: dlsTheme.colors.negativeSub,
              color: dlsTheme.colors.negativeError,
              fontSize: 12,
              fontWeight: 700
            }}
          >
            {error}
          </div>
        )}

        {stage === "READY" && (
          <div style={{ marginTop: 18 }}>
            <div
              style={{
                display: "flex",
                alignItems: "center",
                gap: 10,
                padding: 12,
                borderRadius: 12,
                background: dlsTheme.colors.bgSecondary
              }}
            >
              <Icon size={20} color={dlsTheme.colors.primary} />
              <div>
                <div style={{ fontWeight: 800, fontSize: 14 }}>Paying via {paymentMethod}</div>
                <div style={{ fontSize: 12, color: dlsTheme.colors.textMed }}>
                  {paymentMethod === "UPI"
                    ? "Instant UPI collect / intent"
                    : paymentMethod === "CARD"
                      ? "HDFC Visa •••• 4242"
                      : paymentMethod === "WALLET"
                        ? "Swiggy Money / Amazon Pay"
                        : "Pay cash at doorstep"}
                </div>
              </div>
            </div>

            {paymentMethod === "UPI" && (
              <div style={{ marginTop: 12 }}>
                <label style={{ fontSize: 11, fontWeight: 800, color: dlsTheme.colors.textMed }}>
                  UPI ID
                </label>
                <input
                  value={upiId}
                  onChange={(e) => setUpiId(e.target.value)}
                  style={{
                    width: "100%",
                    marginTop: 6,
                    padding: "10px 12px",
                    borderRadius: 10,
                    border: `1.5px solid ${dlsTheme.colors.borderSecondary}`,
                    fontSize: 14,
                    fontWeight: 600
                  }}
                />
              </div>
            )}

            <button
              onClick={startPayment}
              style={{
                marginTop: 18,
                width: "100%",
                height: 48,
                borderRadius: 12,
                border: "none",
                background: dlsTheme.colors.positive,
                color: "#fff",
                fontWeight: 800,
                fontSize: 15
              }}
            >
              Authorize & Pay ₹{(amountMinor / 100).toFixed(2)}
            </button>
          </div>
        )}

        {(stage === "CONNECTING" || stage === "VERIFYING") && (
          <div style={{ padding: "30px 12px", textAlign: "center" }}>
            <Loader2
              size={40}
              color={dlsTheme.colors.primary}
              style={{ animation: "spin 0.9s linear infinite" }}
            />
            <div style={{ fontWeight: 800, fontSize: 16, marginTop: 14 }}>
              {stage === "CONNECTING"
                ? `Connecting to ${paymentMethod} gateway...`
                : "Verifying payment & confirming kitchens..."}
            </div>
            <div style={{ fontSize: 12, color: dlsTheme.colors.textMed, marginTop: 4 }}>
              Please do not close or refresh this window
            </div>
          </div>
        )}

        {stage === "SUCCESS" && (
          <div style={{ padding: "28px 12px", textAlign: "center" }}>
            <CheckCircle2 size={46} color={dlsTheme.colors.positive} />
            <div style={{ fontWeight: 800, fontSize: 18, marginTop: 10, color: dlsTheme.colors.positive }}>
              Payment Successful!
            </div>
            <div style={{ fontSize: 13, color: dlsTheme.colors.textMed, marginTop: 4 }}>
              Routing your order to kitchen(s)...
            </div>
          </div>
        )}
      </div>
    </div>
  );
}

