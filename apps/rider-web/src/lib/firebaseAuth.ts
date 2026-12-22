import { Capacitor } from "@capacitor/core";
import { FirebaseApp, getApps, initializeApp } from "firebase/app";
import {
  Auth,
  ConfirmationResult,
  GoogleAuthProvider,
  RecaptchaVerifier,
  getAuth,
  getRedirectResult,
  signInWithPhoneNumber,
  signInWithPopup,
  signInWithRedirect
} from "firebase/auth";

export type AppRole = "CUSTOMER" | "MERCHANT" | "RIDER";

export interface AuthUser {
  id: string;
  phone: string;
  email?: string;
  fullName: string;
  roles: string[];
}

export interface AuthSessionResponse {
  token: string;
  user: AuthUser;
  isNewUser: boolean;
}

const env = (import.meta as unknown as { env?: Record<string, string | undefined> }).env ?? {};

const firebaseConfig = {
  apiKey: env.VITE_FIREBASE_API_KEY?.trim() ?? "",
  authDomain: env.VITE_FIREBASE_AUTH_DOMAIN?.trim() ?? "",
  projectId: env.VITE_FIREBASE_PROJECT_ID?.trim() ?? "",
  storageBucket: env.VITE_FIREBASE_STORAGE_BUCKET?.trim() ?? "",
  messagingSenderId: env.VITE_FIREBASE_MESSAGING_SENDER_ID?.trim() ?? "",
  appId: env.VITE_FIREBASE_APP_ID?.trim() ?? ""
};

export function isFirebaseConfigured(): boolean {
  if (Capacitor.isNativePlatform()) {
    return false;
  }
  return Boolean(
    firebaseConfig.apiKey &&
      firebaseConfig.authDomain &&
      firebaseConfig.projectId &&
      firebaseConfig.appId
  );
}

let cachedApp: FirebaseApp | null = null;
let cachedAuth: Auth | null = null;
let activeRecaptcha: RecaptchaVerifier | null = null;

function getFirebaseAuth(): Auth {
  if (!isFirebaseConfigured()) {
    throw new Error(
      "Firebase is not configured. Set VITE_FIREBASE_API_KEY, VITE_FIREBASE_AUTH_DOMAIN, VITE_FIREBASE_PROJECT_ID, and VITE_FIREBASE_APP_ID in .env."
    );
  }
  if (!cachedApp) {
    cachedApp = getApps().length > 0 ? getApps()[0]! : initializeApp(firebaseConfig);
  }
  if (!cachedAuth) {
    cachedAuth = getAuth(cachedApp);
  }
  return cachedAuth;
}

export function isFirebasePhoneBillingError(err: unknown): boolean {
  const code = (err as { code?: string })?.code ?? "";
  const msg = err instanceof Error ? err.message : "";
  return (
    code === "auth/billing-not-enabled" ||
    code === "auth/captcha-check-failed" ||
    code === "auth/invalid-app-credential" ||
    code === "auth/unauthorized-domain" ||
    msg.includes("auth/billing-not-enabled")
  );
}

function formatFirebaseError(err: unknown): Error {
  const code = (err as { code?: string })?.code ?? "";
  let formatted: Error;
  switch (code) {
    case "auth/popup-closed-by-user":
      formatted = new Error("Google sign-in popup was closed before completing.");
      break;
    case "auth/popup-blocked":
      formatted = new Error("Popup was blocked by your browser. Please allow popups and try again.");
      break;
    case "auth/invalid-verification-code":
      formatted = new Error("Invalid OTP code. Please check the 6-digit code and try again.");
      break;
    case "auth/code-expired":
      formatted = new Error("OTP has expired. Please request a new code.");
      break;
    case "auth/too-many-requests":
      formatted = new Error("Too many attempts. Please wait a moment before trying again.");
      break;
    case "auth/operation-not-allowed":
      formatted = new Error("This sign-in provider is not enabled in your Firebase project Console.");
      break;
    case "auth/billing-not-enabled":
      formatted = new Error("Firebase Phone SMS requires the Blaze plan (falling back to local OTP).");
      break;
    default:
      formatted = err instanceof Error ? err : new Error("Firebase authentication failed");
  }
  if (code) {
    (formatted as Error & { code?: string }).code = code;
  }
  return formatted;
}

async function exchangeFirebaseToken(
  idToken: string,
  appRole: AppRole,
  extra?: { fullName?: string; phone?: string }
): Promise<AuthSessionResponse> {
  const res = await fetch("/v1/auth/firebase", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({
      idToken,
      appRole,
      fullName: extra?.fullName,
      phone: extra?.phone
    })
  });
  const data = await res.json().catch(() => ({}));
  if (!res.ok) {
    throw new Error(data?.error?.message ?? data?.message ?? "Backend Firebase verification failed");
  }
  return data as AuthSessionResponse;
}

export async function signInWithGoogleFirebase(appRole: AppRole): Promise<AuthSessionResponse> {
  try {
    const auth = getFirebaseAuth();
    const provider = new GoogleAuthProvider();
    provider.setCustomParameters({ prompt: "select_account" });
    try {
      const credential = await signInWithPopup(auth, provider);
      const idToken = await credential.user.getIdToken();
      return await exchangeFirebaseToken(idToken, appRole, {
        fullName: credential.user.displayName ?? undefined,
        phone: credential.user.phoneNumber ?? undefined
      });
    } catch (popupErr) {
      const code = (popupErr as { code?: string })?.code ?? "";
      if (
        code === "auth/popup-blocked" ||
        code === "auth/operation-not-supported-in-this-environment"
      ) {
        await signInWithRedirect(auth, provider);
        throw new Error("Redirecting to Google Sign-In...");
      }
      throw popupErr;
    }
  } catch (err) {
    throw formatFirebaseError(err);
  }
}

export async function completeGoogleRedirectFirebase(
  appRole: AppRole
): Promise<AuthSessionResponse | null> {
  if (!isFirebaseConfigured()) return null;
  try {
    const auth = getFirebaseAuth();
    const result = await getRedirectResult(auth);
    if (!result?.user) return null;
    const idToken = await result.user.getIdToken();
    return await exchangeFirebaseToken(idToken, appRole, {
      fullName: result.user.displayName ?? undefined,
      phone: result.user.phoneNumber ?? undefined
    });
  } catch (err) {
    throw formatFirebaseError(err);
  }
}

export async function sendPhoneOtpFirebase(
  rawPhone: string,
  recaptchaContainerId: string
): Promise<ConfirmationResult> {
  try {
    const auth = getFirebaseAuth();
    const digits = rawPhone.replace(/\D/g, "");
    const e164 = rawPhone.trim().startsWith("+")
      ? rawPhone.trim()
      : digits.length === 12 && digits.startsWith("91")
        ? `+${digits}`
        : `+91${digits}`;

    if (activeRecaptcha) {
      try {
        activeRecaptcha.clear();
      } catch {
        // Ignore cleanup errors
      }
      activeRecaptcha = null;
    }

    const containerEl = typeof document !== "undefined" ? document.getElementById(recaptchaContainerId) : null;
    if (containerEl) {
      containerEl.innerHTML = "";
    }

    activeRecaptcha = new RecaptchaVerifier(auth, recaptchaContainerId, {
      size: "invisible"
    });

    return await signInWithPhoneNumber(auth, e164, activeRecaptcha);
  } catch (err) {
    throw formatFirebaseError(err);
  }
}

export async function verifyPhoneOtpFirebase(
  confirmation: ConfirmationResult,
  otp: string,
  appRole: AppRole,
  fullName?: string
): Promise<AuthSessionResponse> {
  try {
    const credential = await confirmation.confirm(otp.trim());
    const idToken = await credential.user.getIdToken();
    return await exchangeFirebaseToken(idToken, appRole, {
      fullName: fullName?.trim() || credential.user.displayName || undefined,
      phone: credential.user.phoneNumber ?? undefined
    });
  } catch (err) {
    throw formatFirebaseError(err);
  }
}

