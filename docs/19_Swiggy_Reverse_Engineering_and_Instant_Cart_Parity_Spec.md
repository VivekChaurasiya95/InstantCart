# 19 — Swiggy Reverse-Engineering & Native Instant Cart Parity Specification

**Status:** Reverse-Engineered Baseline • Ready for Phase 0 Scaffolding  
**Sources:** `swiggy-app/Decompiled-App` (Swiggy Android `4.122.0`) + [16_Swiggy_Parity_and_Instant_Cart_Blueprint.md](16_Swiggy_Parity_and_Instant_Cart_Blueprint.md), [17_MVP_Roadmap.md](17_MVP_Roadmap.md), [18_Master_Implementation_Plan.md](18_Master_Implementation_Plan.md)

---

## 1. Target Architecture & Implementation Decisions

| Dimension | Locked Decision |
| :--- | :--- |
| **Customer App** | **React Native (Expo)** for Android & iOS, replicating Swiggy's UI, DLS tokens, and navigation flows natively (replacing Swiggy's hybrid `SwiggyLynx` WebView cart/checkout with native RN screens for speed and seamless `1..N` Instant Cart UX). |
| **Partner & Ops Surfaces** | **Web Portals (React / Next.js)** for Merchant Partner Portal, Ops/Admin Console, and a Rider mobile/PWA surface. |
| **Backend** | **TypeScript + Node.js (`Fastify`)** modular monolith + **PostgreSQL + PostGIS** + **Redis + BullMQ**. |
| **External Adapters** | **Hybrid Strategy:** Clean adapter interfaces (`MapsAdapter`, `PaymentAdapter`, `NotificationAdapter`, `TelephonyMaskingAdapter`) with **local/mock adapters** for instant dev/CI and **India production adapters** (Razorpay/Cashfree/UPI, Google Maps/Mappls, Firebase/MSG91). |

---

## 2. Swiggy Design Language System (DLS) Tokens

Extracted from `in/swiggy/dls` and `resources/res/values/{colors,styles,dimens}.xml`:

### 2.1 Color Palette
| Token | Hex / Value | Usage |
| :--- | :--- | :--- |
| `colorPrimary` | `#FF5200` (alt `#F15700`, `#FC801A`) | Primary brand orange, CTAs, active highlights |
| `colorPrimarySub` | `#FFEEE5` | Subtle orange tint backgrounds, selected chips |
| `colorPositive` | `#1BA672` | Add-to-cart CTA, positive ratings, success states |
| `colorPositiveSub` | `#C8F9E5` | Success badge/banner background |
| `colorNegative` | `#FA3C5A` (`#E53554`) | Errors, unavailable items, destructive actions |
| `colorNegativeSub` | `#FFECEF` | Error banner background |
| `colorWarning` | `#FFB608` / `#D07D00` | Low rating, delay warnings |
| `colorVeg` | `#008000` | Veg dietary indicator |
| `colorNonVeg` | `#843821` | Non-veg dietary indicator |
| `bgPrimary` (Light) | `#FFFFFF` | Cards, sheets, primary canvas |
| `bgSecondary` (Light) | `#F0F0F5` | Page backdrop (`slate05`) |
| `bgTertiary` (Light) | `#F6F6F9` | Selected/grouped sections (`slate03`) |
| `bgInverse` | `#02060C` | Dark mode / inverse surfaces (`chalk00`) |
| `textHighest` | `rgba(2, 6, 12, 0.92)` | Primary headings & item titles |
| `textHigh` | `rgba(2, 6, 12, 0.75)` | Subtitles, descriptions |
| `textMed` | `rgba(2, 6, 12, 0.60)` | Metadata, secondary labels |
| `textLow` | `rgba(2, 6, 12, 0.45)` | Placeholders, captions |
| `borderSecondary` | `rgba(2, 6, 12, 0.15)` | Card strokes & dividers |

### 2.2 Typography Scale (Gilroy Family)
* **Headers:** `Header1` (36/40, Black), `Header2` (28/32, Black), `Header3` (24/28, Black), `Header4` (20/24, Black), `Header5` (18/20, Bold) — tight `-0.02` tracking.
* **Body:** `Subheader1` (18/24), `Body1` (16/19), `Body2` (14/18), `Body3` (13/16).
* **UI:** `Button1–5` (18→13, Bold/Black), `TagText` (11/14, Black), `CaptionText` (10/12), `AllCaps1` (12/16, uppercase, `+0.17` tracking).

### 2.3 Spacing, Radii & Core Component Library
* **Spacing:** `2, 4, 8, 12, 16, 24, 32` dp.
* **Corner Radii:** `2dp` (XXXS), `4dp` (XXS), `8dp` (XS), `12dp` (S), `16dp` (M, standard card), `20dp` (L), `24dp` (XL), `32dp` (Search bar, `48dp` height), `999dp` (pills/chips).
* **Core DLS Components to Replicate:** `CustomAddItemButton` (`40dp` height, `+ ADD` / `- qty +`), `RestaurantCardItem`, `HorizontalMenuItem` / `VerticalMenuItem`, `CouponCardView`, `VegClassifierImageView`, `RestaurantRatingComponent`, `CroutonsHalfCard` / `CroutonView` (floating cart bar), `TransitioningSearchBar`, `Overlay` / bottom sheets, and shimmer skeletons (`#F0F0F5` / `#E4E4E8`).

---

## 3. Navigation Graph & Screen Parity Map

Derived from `AndroidManifest.xml` (72 Swiggy Activities) and `HomeActivity` + `DynamicBottomBar` + `ViewPager2`:

```text
App Entry (Splash / Location Check)
 ├── Auth Flow (LoginScreen -> OtpVerifyScreen -> SignUpScreen)
 └── Main Tab Shell (DynamicBottomBar)
      ├── Home / Food Feed (AddressBar + TransitioningSearchBar + VegToggle + Masthead + RestaurantCards + FloatingCartCrouton)
      ├── Search (PreSearch Trending/Recent -> Live AutoSuggest -> Dish/Restaurant Tabbed Results + Filters)
      └── Account / Orders (Profile + Past Orders + 1-Tap Reorder + Support)

Modal / Stack Screens:
 ├── Location & Address: LocationHalfCard -> SearchLocationScreen -> MapPinDropScreen -> AddressFormScreen (Home/Work/Other + instructions)
 ├── Store & Menu: RestaurantMenuScreen (Sticky header, offers, Veg/Non-Veg filter, category drawer, MenuItem rows, FloatingCartFab)
 │    ├── CustomizationSheet (VariantsV2 + AddonGroup min/max selection)
 │    └── DishPdpSheet (Item details, ratings, final price)
 ├── Instant Cart Discovery (Native Integration):
 │    └── CompatibleNearbyStoresSheet / Inline Carousel (shown when cart has ≥1 merchant; pre-gated by route detour & holding policy)
 ├── Cart & Checkout (Native RN replacing SwiggyLynx):
 │    ├── CartScreen (1..N Merchant Groups, Coupons/Offers, Cooking/Delivery Instructions, Rider Tip, Fallback Preference, `rendering_details` Bill Breakdown)
 │    └── CheckoutPaymentScreen (UPI, Cards, Wallets, COD [policy-gated when N > 1], Retry/Fallback)
 ├── Live Tracking: TrackOrderScreen (Map + Polyline + Rider Marker + Status Pills + Per-Merchant Prep Cards [N>1] + Ordered Stop List)
 └── Post-Order: OrderDetailsScreen -> RatingScreen / SelfServeSupportScreen
```

---

## 4. Feature Parity & Native Instant Cart Integration

Swiggy's decompiled codebase already reveals multi-cart hooks (`MroCartContext` / `MroParentCartMetadata` in `repositories.cart.services`, `parent_restaurant_id` / `parent_order_id` in cart/order DTOs, and `grouporder`). We unify these cleanly into our **`1..N` domain model**:

| Feature Area | Swiggy Baseline Behavior (Observed) | Native Instant Cart Integration (`N > 1`) |
| :--- | :--- | :--- |
| **Discovery & Feed** | Server-driven widget feed (`GET /api/v2/home/json`), category chiclets, masthead banners, filters/facets, floating cart crouton | When a cart has an active merchant, surface **"Compatible Nearby Stores"** (pre-validated for detour, timing, and holding limits) directly on Home & Cart |
| **Menu & Customization** | `VariantsV2` (`variant_groups` + `pricing_models`), `AddonGroup` (`minAddons`/`maxAddons`/`maxFreeAddons`), veg/non-veg filter, in-stock state | If user attempts to add from an *incompatible* second store, prompt clearly: *"Replace cart"* vs. *"Keep current cart"* (early compatibility gating) |
| **Cart & Bill Breakdown** | `cartItems` (`menu_item_id`, `quantity`, `variants`, `addons`), `couponCode`, `tipDetails`, `rendering_details` line items | Grouped cart sections per merchant under one `ParentOrder` preview; combined delivery fee + per-merchant subtotals; **Fallback Preference** selector (`PROCEED_WITH_REMAINING` vs `CANCEL_ALL`) |
| **Checkout & Payments** | `payment_intents` / Juspay / UPI / Wallets / COD; `PlaceAndConfirmOrderResponseData` with retry & `order_interruption_data` | Single unified payment authorization with per-merchant allocation snapshots; configurable **COD policy gate** for `N > 1` orders |
| **Live Tracking** | `TrackOrderFragmentV4` polling widgets (`PLACED_AT_RESTAURANT` → `ARRIVED_AT_RESTAURANT` → `DISPATCHED` → `DELIVERED`), map polyline + rider ETA | Consolidated parent timeline showing **per-merchant prep states** (`Accepted`, `Scheduled Hold`, `Preparing`, `Ready`, `Picked Up`) and ordered stops (`Stop 1 → Stop 2 → You`) |
| **Post-Order & Support** | `OrderDetailsActivity`, 1-tap reorder, `RatingScreen`, `/api/v2/help/issues` self-serve claims & refunds | Per-merchant item ratings, partial-refund clarity, and split-delivery status transparency |

---

## 5. Key API & DTO Alignment

Our Fastify REST + WebSocket contracts will mirror the clean parts of Swiggy's DTOs while keeping our `1..N` domain model clean:
* **Menu:** `Restaurant` (`id`, `name`, `geo`, `slaString`, `avgRating`, `isVeg`, `opened`, `availability`, `feeDetails`) + `MenuItem` (`id`, `name`, `priceMinor`, `isVeg`, `inStock`, `variantsV2`, `addons`).
* **Cart:** `Cart` (`id`, `addressId`, `merchantGroups[]`, `couponCode`, `tipMinor`, `fallbackPreference`, `renderingDetails[]` line-item breakdown, `totals`).
* **Order & Tracking:** `ParentOrder` (`id`, `status`, `merchantOrders[]`, `deliveryPlan` with `stops[]`, `paymentIntent`, `timelineEvents[]`).

---

## 6. Immediate Next Step: Phase 0 Monorepo & Schema Scaffolding

Now that the reverse-engineering baseline is locked, Phase 0 execution begins with:
1. Monorepo scaffold (`apps/api`, `apps/worker`, `apps/mobile`, `apps/merchant-portal`, `apps/ops-console`, `packages/{shared-kernel,db,policy-config,adapters}`, `infra/docker-compose.yml`).
2. Unified PostgreSQL + PostGIS schema (`1..N` orders, catalog, cart, outbox/inbox, idempotency, policy configs).
3. Shared kernel primitives + DLS theme package for the Expo mobile app.

