import { dlsTheme } from "@instantcart/dls-tokens";

export const theme = dlsTheme;

export type MainTabRoute = "Home" | "Search" | "Account";

export interface MobileAppShellConfig {
  readonly brandColor: string;
  readonly tabs: readonly MainTabRoute[];
}

export const mobileAppConfig: MobileAppShellConfig = {
  brandColor: theme.colors.primary,
  tabs: ["Home", "Search", "Account"]
};

