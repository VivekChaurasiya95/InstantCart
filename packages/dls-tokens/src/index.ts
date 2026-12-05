/**
 * Swiggy Design Language System (DLS) tokens reverse-engineered from:
 * swiggy-app/Decompiled-App/resources/res/values/{colors,styles,dimens}.xml
 */

export const colors = {
  // Brand & Primary Accents
  primary: "#FF5200",
  primaryAlt: "#F15700",
  primaryOrange100: "#FC801A",
  primarySub: "#FFEEE5",
  primaryAccent: "#5134B6",
  primaryAccentSub: "#EEE9FF",
  swiggyOne: "#F15C52",

  // Semantic Status & Dietary
  positive: "#1BA672",
  positiveSub: "#C8F9E5",
  ratingExcellent: "#116649",
  ratingMedium: "#2BAF9F",
  negative: "#FA3C5A",
  negativeError: "#E53554",
  negativeSub: "#FFECEF",
  warning: "#FFB608",
  highlight: "#D07D00",
  highlightSub: "#FFF0CD",
  veg: "#008000",
  nonVeg: "#843821",

  // Light Mode Surfaces
  bgPrimary: "#FFFFFF",
  bgSecondary: "#F0F0F5",
  bgTertiary: "#F6F6F9",
  bgWarm: "#F8F6F3",
  bgInverse: "#02060C",

  // Dark Mode Surfaces
  darkBgPrimary: "#02060C",
  darkBgElevated: "#1D1E20",
  darkBgCard: "#1B1E24",
  darkBgSurface: "#2E3136",

  // Text Emphasis Hierarchy (Light)
  textHighest: "rgba(2, 6, 12, 0.92)",
  textHigh: "rgba(2, 6, 12, 0.75)",
  textMed: "rgba(2, 6, 12, 0.60)",
  textLow: "rgba(2, 6, 12, 0.45)",
  textDisabled: "rgba(2, 6, 12, 0.30)",

  // Text Emphasis Hierarchy (Dark)
  darkTextHighest: "rgba(255, 255, 255, 0.92)",
  darkTextHigh: "rgba(255, 255, 255, 0.75)",
  darkTextMed: "rgba(255, 255, 255, 0.60)",
  darkTextLow: "rgba(255, 255, 255, 0.45)",

  // Borders & Shimmer
  borderPrimary: "rgba(2, 6, 12, 0.75)",
  borderSecondary: "rgba(2, 6, 12, 0.15)",
  borderTertiary: "rgba(2, 6, 12, 0.10)",
  shimmerBase: "#F0F0F5",
  shimmerHighlight: "#E4E4E8"
} as const;

export const spacing = {
  none: 0,
  xxxs: 2,
  xxs: 4,
  xs: 8,
  sm: 12,
  md: 16,
  lg: 24,
  xl: 32
} as const;

export const radii = {
  xxxs: 2,
  xxs: 4,
  xs: 8,
  sm: 12,
  md: 16,
  lg: 20,
  xl: 24,
  xxl: 30,
  searchBar: 32,
  pill: 999
} as const;

export const typography = {
  header1: { fontSize: 36, lineHeight: 40, fontWeight: "900" as const, letterSpacing: -0.72 },
  header2: { fontSize: 28, lineHeight: 32, fontWeight: "900" as const, letterSpacing: -0.56 },
  header3: { fontSize: 24, lineHeight: 28, fontWeight: "900" as const, letterSpacing: -0.48 },
  header4: { fontSize: 20, lineHeight: 24, fontWeight: "900" as const, letterSpacing: -0.4 },
  header5: { fontSize: 18, lineHeight: 20, fontWeight: "700" as const, letterSpacing: -0.36 },
  subheader1: { fontSize: 18, lineHeight: 24, fontWeight: "400" as const, letterSpacing: -0.36 },
  body1: { fontSize: 16, lineHeight: 19, fontWeight: "400" as const, letterSpacing: -0.32 },
  body2: { fontSize: 14, lineHeight: 18, fontWeight: "400" as const, letterSpacing: -0.28 },
  body3: { fontSize: 13, lineHeight: 16, fontWeight: "400" as const, letterSpacing: -0.26 },
  button4: { fontSize: 14, lineHeight: 20, fontWeight: "800" as const, letterSpacing: -0.14 },
  button5: { fontSize: 13, lineHeight: 16, fontWeight: "700" as const, letterSpacing: -0.13 },
  tag: { fontSize: 11, lineHeight: 14, fontWeight: "900" as const, letterSpacing: -0.22 },
  caption: { fontSize: 10, lineHeight: 12, fontWeight: "400" as const, letterSpacing: -0.2 },
  allCaps1: { fontSize: 12, lineHeight: 16, fontWeight: "500" as const, letterSpacing: 2.04 }
} as const;

export const componentDimensions = {
  addButtonHeight: 40,
  searchBarHeight: 48,
  snackbarMaxHeight: 56
} as const;

export const dlsTheme = {
  colors,
  spacing,
  radii,
  typography,
  componentDimensions
} as const;

export type DlsTheme = typeof dlsTheme;

