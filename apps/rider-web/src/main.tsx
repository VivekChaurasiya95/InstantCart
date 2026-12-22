import React from "react";
import { createRoot } from "react-dom/client";
import { Capacitor } from "@capacitor/core";
import { App } from "./App";

export function getApiBaseUrl(): string {
  const saved = localStorage.getItem("ic_api_base_url")?.trim();
  const envUrl = (import.meta.env.VITE_API_BASE_URL as string | undefined)?.trim();
  return (saved || envUrl || "http://10.0.2.2:3000").replace(/\/+$/, "");
}

if (Capacitor.isNativePlatform()) {
  const origFetch = window.fetch.bind(window);
  window.fetch = (input: RequestInfo | URL, init?: RequestInit) => {
    if (typeof input === "string" && input.startsWith("/v1")) {
      return origFetch(`${getApiBaseUrl()}${input}`, init);
    }
    return origFetch(input, init);
  };
}

class AppErrorBoundary extends React.Component<
  { children: React.ReactNode },
  { error: Error | null }
> {
  constructor(props: { children: React.ReactNode }) {
    super(props);
    this.state = { error: null };
  }

  static getDerivedStateFromError(error: Error) {
    return { error };
  }

  render() {
    if (this.state.error) {
      return (
        <div
          style={{
            minHeight: "100vh",
            width: "100%",
            maxWidth: 430,
            background: "#fff",
            padding: 24,
            fontFamily: "system-ui, sans-serif",
            color: "#111"
          }}
        >
          <h2 style={{ margin: "0 0 8px", color: "#dc2626" }}>Rider App Recovery</h2>
          <p style={{ fontSize: 13, color: "#444", lineHeight: 1.5 }}>
            {this.state.error.message || "Unexpected rendering error."}
          </p>
          <button
            onClick={() => {
              localStorage.removeItem("ic_rider_token");
              localStorage.removeItem("ic_rider_name");
              window.location.reload();
            }}
            style={{
              marginTop: 12,
              padding: "10px 16px",
              borderRadius: 10,
              border: "none",
              background: "#ff5200",
              color: "#fff",
              fontWeight: 700
            }}
          >
            Reset Session & Reload
          </button>
        </div>
      );
    }
    return this.props.children;
  }
}

createRoot(document.getElementById("root")!).render(
  <React.StrictMode>
    <AppErrorBoundary>
      <App />
    </AppErrorBoundary>
  </React.StrictMode>
);
