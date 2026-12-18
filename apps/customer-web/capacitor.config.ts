import type { CapacitorConfig } from "@capacitor/cli";

const config: CapacitorConfig = {
  appId: "com.instantcart.customer",
  appName: "InstantCart",
  webDir: "dist",
  server: {
    androidScheme: "http",
    cleartext: true
  },
  android: {
    allowMixedContent: true
  }
};

export default config;

