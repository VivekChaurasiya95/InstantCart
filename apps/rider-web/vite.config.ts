import { defineConfig } from "vite";
import react from "@vitejs/plugin-react";

export default defineConfig({
  base: "./",
  envDir: "../..",
  plugins: [react()],
  server: {
    port: 5174,
    headers: {
      "Cross-Origin-Opener-Policy": "same-origin-allow-popups"
    },
    proxy: {
      "/v1": {
        target: "http://127.0.0.1:3000",
        changeOrigin: true
      }
    }
  }
});

