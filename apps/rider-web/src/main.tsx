import React from "react";
import { createRoot } from "react-dom/client";
import { App } from "./App";

const nativeCap = (window as unknown as { Capacitor?: { isNativePlatform?: () => boolean } }).Capacitor;
if (nativeCap?.isNativePlatform?.()) {
  const apiBase = (import.meta.env.VITE_API_BASE_URL as string | undefined) ?? "http://10.0.2.2:3000";
  const origFetch = window.fetch.bind(window);
  window.fetch = (input: RequestInfo | URL, init?: RequestInit) => {
    if (typeof input === "string" && input.startsWith("/v1")) {
      return origFetch(`${apiBase}${input}`, init);
    }
    return origFetch(input, init);
  };
}

createRoot(document.getElementById("root")!).render(
  <React.StrictMode>
    <App />
  </React.StrictMode>
);
