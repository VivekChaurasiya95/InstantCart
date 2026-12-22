<div align="center">

<!-- Animated Typing Header -->
<img src="https://readme-typing-svg.demolab.com?font=Inter&weight=800&size=34&duration=3200&pause=1000&color=FF5200&center=true&vCenter=true&width=720&lines=InstantCart+%E2%80%94+Multi-Restaurant+Delivery;Synchronized+Kitchen+Orchestration;Multi-Stop+Routing+%26+Live+OSRM+Tracking;Customer+%E2%80%A2+Merchant+%E2%80%A2+Rider+%E2%80%A2+Admin" alt="InstantCart Animated Banner" />

<p align="center">
  <strong>Order from multiple restaurants in a single cart — with synchronized kitchen prep holds, readiness-aware multi-stop rider dispatch, live OpenStreetMap tracking, and native Android APKs.</strong>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Node.js-22%2B-339933?style=for-the-badge&logo=nodedotjs&logoColor=white" alt="Node.js 22+" />
  <img src="https://img.shields.io/badge/TypeScript-5.7-3178C6?style=for-the-badge&logo=typescript&logoColor=white" alt="TypeScript" />
  <img src="https://img.shields.io/badge/Fastify-5-000000?style=for-the-badge&logo=fastify&logoColor=white" alt="Fastify 5" />
  <img src="https://img.shields.io/badge/React-19-61DAFB?style=for-the-badge&logo=react&logoColor=black" alt="React 19" />
  <img src="https://img.shields.io/badge/Capacitor-Android_APK-119EFF?style=for-the-badge&logo=capacitor&logoColor=white" alt="Capacitor Android" />
  <img src="https://img.shields.io/badge/PostgreSQL-PostGIS_Neon-4169E1?style=for-the-badge&logo=postgresql&logoColor=white" alt="PostgreSQL + PostGIS" />
  <img src="https://img.shields.io/badge/Firebase-Auth-FFCA28?style=for-the-badge&logo=firebase&logoColor=black" alt="Firebase Auth" />
  <img src="https://img.shields.io/badge/Render-Live_API-46E3B7?style=for-the-badge&logo=render&logoColor=black" alt="Render Live API" />
</p>

<p align="center">
  <a href="#-system-architecture">Architecture</a> •
  <a href="#-mobile-apk-installation-android">Install Android APKs</a> •
  <a href="#-hackathon-demo-walkthrough">Demo Walkthrough</a> •
  <a href="#-getting-started-local-development">Local Setup</a> •
  <a href="#-cloud-deployment-render--neon">Cloud Deployment</a>
</p>

</div>

---

## 🎯 Problem & Solution

| Traditional Food Delivery | InstantCart |
|---|---|
| Restricted to **1 restaurant per order** — ordering biryani from Restaurant A and dessert from Restaurant B requires two separate carts, two delivery fees, and two riders. | **Unlimited Multi-Restaurant Carts** — combine dishes from multiple nearby restaurants in **one checkout** with transparent extra-stop fees and distance-tier discovery (`≤ 1.5 km`, `1.5–3.5 km`, `> 3.5 km`). |
| Without coordination, a fast-prep store finishes 20 minutes early and food sits cold waiting for a slow-prep store. | **Synchronized Kitchen Orchestration** — computes per-restaurant start delays (`S_i = R_i - P_i`), puts faster kitchens in `SCHEDULED_HOLD`, and releases them via milestone triggers. |
| Riders are dispatched blindly by straight-line distance. | **Readiness- & Route-Aware Multi-Stop Dispatch** — evaluates pickup permutations by minimum total completion time (`max(arrivalTime, readyTime)` + OSRM/route travel) with automatic offer cascade. |

---

## ✨ Key Features

- **🔐 Dual-Mode Authentication Across All 3 Apps**:
  - **Firebase Google Sign-In** (popup on desktop + automatic redirect fallback on mobile WebViews) and **Firebase Phone OTP**.
  - **Backend Cryptographic Random 6-Digit OTP** (`/v1/auth/otp` + `/v1/auth/verify`) with SHA-256 challenge hashing, cooldowns, and automatic fallback when Firebase SMS billing is disabled.
  - **RS256 Firebase ID Token Verification** (`modules/identity/src/firebaseVerifier.ts`) against Google's public X.509 certificates.
- **🗺️ OpenStreetMap Discovery, Live GPS & Food Image Buffer**:
  - Fetches real nearby restaurants around the user's live GPS or searched/written address via **OpenStreetMap Overpass API** + **Nominatim/Photon** geocoding.
  - Continuous `watchPosition` GPS pinpointing with street-level zoom (`16`) and de-overlapped multi-stop map pins (`S1`, `S2`, ..., `Home`).
  - **Buffered Food Image Auto-Matcher** (`FOOD_IMAGE_BUFFER`) automatically assigns appetizing dish photos whenever a restaurant or OSM item has no custom image.
- **🏪 Owner-Scoped Merchant Portal + Hidden Admin Control Center (`Ctrl + A`)**:
  - Any merchant can sign in, register their restaurant(s), and perform full **CRUD** on their own restaurants & dishes (price, packaging, category, Veg/Non-Veg/Egg, image URL/upload, variants, add-ons, stock).
  - Merchants see only orders and payouts for their own restaurants and can **Assign Riders** directly after preparation.
  - Hidden **Admin Control Center** inside the Merchant Portal opened via **`Ctrl + A`** (passcode configured via `ADMIN_PASSCODE` in `.env`) with full control over **Users, Restaurants, Dishes, Riders, Live Orders & Dispatch, and Payouts/Reconciliation**.
- **📱 Production Cloud API + Native Android APKs**:
  - Live backend deployed on **Render** (`https://instantcart-u8ko.onrender.com`) backed by **Neon PostgreSQL + PostGIS**.
  - Pre-configured **Customer** and **Rider** Capacitor Android APKs that connect directly to the live Render API out of the box—no manual IPv4 configuration needed on any new device.

---

## 🏗️ System Architecture

```mermaid
flowchart TB
    subgraph Clients["Client Applications"]
        C["Customer Web & Android APK<br/>(customer-web :5173)"]
        M["Merchant Portal + Hidden Admin (Ctrl+A)<br/>(merchant-portal :5175)"]
        R["Rider Web & Android APK<br/>(rider-web :5174)"]
    end

    subgraph Auth["Authentication & Maps"]
        FB["Firebase Auth<br/>(Google & Phone)"]
        OSM["OpenStreetMap<br/>(Overpass • Nominatim • Photon • OSRM)"]
    end

    subgraph API["Fastify REST API (apps/api :3000 / Render)"]
        ID["Identity Module<br/>(OTP + RS256 Firebase Verifier)"]
        CAT["Catalog & Discovery<br/>(Owner CRUD + OSM Sync)"]
        CART["Cart, Pricing & Order Core<br/>(1..N Multi-Store State Machine)"]
        KO["Kitchen Orchestration<br/>(S_i = R_i - P_i Hold/Release)"]
        DISP["Dispatch & Routing<br/>(Nearest Rider + 5m Offer Cascade)"]
        PAY["Payments, Ledger & Recovery"]
    end

    subgraph DB["Persistence"]
        MEM["In-Memory Hot Store<br/>(Sub-ms Order & Rider State)"]
        PG["Neon PostgreSQL + PostGIS<br/>(44 Tables + Spatial Persistence)"]
    end

    C <-->|HTTPS /v1/*| API
    M <-->|HTTPS /v1/*| API
    R <-->|HTTPS /v1/*| API
    Clients <--> FB
    Clients <--> OSM
    API --> ID & CAT & CART & KO & DISP & PAY
    API <--> MEM
    API <-->|pg-persistence| PG
```

### Synchronized Order & Kitchen Lifecycle

```mermaid
sequenceDiagram
    actor Customer
    participant API as InstantCart API
    actor Merchant as Merchant(s)
    actor Rider

    Customer->>API: Checkout (N restaurants)
    API-->>Merchant: Order broadcast (AWAITING_ACCEPTANCE)
    Merchant->>API: Accept order
    API->>API: Compute prep schedule (S_i = R_i - P_i)
    Note over API,Merchant: Shorter-prep stores enter SCHEDULED_HOLD<br/>until milestone release
    Merchant->>API: Start Preparing -> Ready for Pickup
    Merchant->>API: Assign Rider (Auto or Pick Online Rider)
    API-->>Rider: Dispatch Offer (5-min TTL)
    Rider->>API: Accept -> Arrive & Pickup (Stop 1..N) -> Deliver
    API->>API: Settle Merchant Payouts & Rider Earnings
    API-->>Customer: Live OSRM Route & Delivered Status
```

---

## 📱 Mobile APK Installation (Android)

Both the **Customer App** (`com.instantcart.customer`) and **Rider App** (`com.instantcart.rider`) are packaged with **Capacitor Android** and pre-configured to talk to the live Render API (`https://instantcart-u8ko.onrender.com`).

### Option A: Install Directly on Any Android Phone
1. Locate the built APK files:
   - **Customer App**: [`apps/customer-web/android/app/build/outputs/apk/debug/app-debug.apk`](apps/customer-web/android/app/build/outputs/apk/debug/app-debug.apk)
   - **Rider App**: [`apps/rider-web/android/app/build/outputs/apk/debug/app-debug.apk`](apps/rider-web/android/app/build/outputs/apk/debug/app-debug.apk)
2. Transfer the `.apk` file(s) to your Android phone (USB, Google Drive, WhatsApp, etc.).
3. Tap the `.apk` on your phone → if prompted, enable **"Allow from this source" / Install unknown apps** → tap **Install**.
4. Open **InstantCart** (Customer) or **InstantCart Rider** — it connects directly to `https://instantcart-u8ko.onrender.com` with **no IPv4 setup required**.

> **Note**: On Render's free tier, the very first request after 15 minutes of inactivity may take ~20–30 seconds while the backend instance wakes up.

### Option B: Install via USB (`adb`)
```bash
adb install -r apps/customer-web/android/app/build/outputs/apk/debug/app-debug.apk
adb install -r apps/rider-web/android/app/build/outputs/apk/debug/app-debug.apk
```

### Rebuilding the APKs Yourself
Ensure `ANDROID_HOME` points to your Android SDK (e.g. `C:\Users\<user>\AppData\Local\Android\Sdk`) and `VITE_API_BASE_URL` is set in `.env`:
```bash
# Customer APK
pnpm --filter @instantcart/customer-web apk:debug

# Rider APK
pnpm --filter @instantcart/rider-web apk:debug
```

---

## 🗂️ Repository Structure

<details>
<summary><strong>Click to expand full monorepo tree</strong></summary>

```text
InstantCart/
├── apps/
│   ├── api/                 # Fastify 5 REST API, orchestration & Neon Postgres sync (port 3000)
│   ├── customer-web/        # Customer React 19 + Vite app & Capacitor Android project (port 5173)
│   ├── rider-web/           # Rider Partner React 19 + Vite app & Capacitor Android project (port 5174)
│   ├── merchant-portal/     # Owner-scoped Merchant Console + hidden Ctrl+A Admin Panel (port 5175)
│   ├── ops-console/         # Operations console UI
│   ├── worker/              # Background worker process
│   ├── mcp-server/          # MCP server integration
│   └── mobile/              # Mobile prototype workspace
├── modules/                 # Modular domain packages
│   ├── cart-pricing/        # Multi-merchant cart, coupons, extra-stop fees & bill breakdown
│   ├── catalog/             # Merchant profiles, menus, CRUD, variants, add-ons & stock
│   ├── discovery/           # Overpass/Nominatim OSM restaurant sync & distance tiers
│   ├── dispatch-routing/    # Nearest-rider assignment, cascade, min-time routing & simulation
│   ├── identity/            # Random 6-digit OTP, RS256 Firebase verifier, sessions & roles
│   ├── kitchen-orchestration/ # Prep schedules, scheduled hold/release & delay reporting
│   ├── order-core/          # ParentOrder / MerchantOrder state machines & checkout
│   ├── payments-ledger/     # Payment intents, webhooks, refunds, payouts & rider earnings
│   ├── ratings-support/     # Ratings, masked calling & support tickets
│   └── recovery/            # Split delivery, delay evaluation & ops overrides
├── packages/                # Shared libraries
│   ├── adapters/            # Maps, payments, notifications & telephony adapters
│   ├── db/                  # PostgreSQL pool, SQL migrations (44 tables) & outbox
│   ├── dls-tokens/          # Shared design tokens
│   ├── policy-config/       # Runtime policy thresholds
│   └── shared-kernel/       # Branded IDs, domain errors, state transitions & events
├── infra/                   # Docker Compose for local PostgreSQL + PostGIS & Redis
├── render.yaml              # Render Blueprint for cloud API deployment
└── docs/                    # Architecture, PRD, SRS, API & domain specifications
```

</details>

---

## 🚀 Getting Started (Local Development)

### 1. Install Dependencies
```bash
pnpm install
```

### 2. Configure `.env`
Copy `.env.example` to `.env` and fill in:
```env
DATABASE_URL=postgresql://neondb_owner:...@ep-....aws.neon.tech/neondb?sslmode=verify-full
PORT=3000
HOST=0.0.0.0
NODE_ENV=development

# Firebase Auth
FIREBASE_PROJECT_ID=your-firebase-project-id
VITE_FIREBASE_API_KEY=...
VITE_FIREBASE_AUTH_DOMAIN=...
VITE_FIREBASE_PROJECT_ID=...
VITE_FIREBASE_STORAGE_BUCKET=...
VITE_FIREBASE_MESSAGING_SENDER_ID=...
VITE_FIREBASE_APP_ID=...

# Hidden Admin Panel Passcode (Ctrl + A in Merchant Portal)
ADMIN_PASSCODE=CART123

# Mobile APK Backend URL
VITE_API_BASE_URL=https://instantcart-u8ko.onrender.com
```

### 3. Apply Database Schema (Neon or Local Docker)
```bash
# Optional if using local Docker instead of Neon:
# pnpm db:up

pnpm db:migrate
```
*(If `DATABASE_URL` is unreachable, the API automatically falls back to in-memory mode.)*

### 4. Start All Services
```bash
# Backend API (http://127.0.0.1:3000)
pnpm --filter @instantcart/api dev

# Customer App (http://127.0.0.1:5173)
pnpm --filter @instantcart/customer-web dev

# Rider App (http://127.0.0.1:5174)
pnpm --filter @instantcart/rider-web dev

# Merchant Portal + Hidden Admin (http://127.0.0.1:5175)
pnpm --filter @instantcart/merchant-portal dev
```

---

## ☁️ Cloud Deployment (Render + Neon)

This repo includes [`render.yaml`](render.yaml) for one-click deployment on **Render**:

| Setting | Value |
|---|---|
| **Root Directory** | *(leave blank)* |
| **Build Command** | `pnpm install --frozen-lockfile && pnpm --filter @instantcart/api... build` |
| **Start Command** | `pnpm --filter @instantcart/api start` |
| **Health Check Path** | `/health` |
| **Live URL** | `https://instantcart-u8ko.onrender.com` |

---

## 🧪 Hackathon Demo Walkthrough

| App | Access | What to Demo |
|---|---|---|
| **Customer App** | `http://127.0.0.1:5173` or Android APK | Sign in with **Google** or **Mobile OTP**; allow GPS or search any city/street on OpenStreetMap; add dishes from multiple nearby restaurants; checkout & watch live tracking. |
| **Merchant Portal** | `http://127.0.0.1:5175` | Sign in (or use Quick Demo `9000000001`), register your own restaurant, add dishes with price/category/image/Veg-NonVeg, accept incoming orders, and click **Assign Rider**. |
| **Rider App** | `http://127.0.0.1:5174` or Android Rider APK | Sign in (`9000000002` / `9000000004` or Google/OTP), go **ONLINE**, accept dispatch, confirm multi-stop pickups & final drop, and view earnings. |
| **Hidden Admin Center** | Press **`Ctrl + A`** inside Merchant Portal | Enter `ADMIN_PASSCODE` (`CART123`) to inspect & control all **Users, Restaurants, Dishes, Riders, Live Orders, and Payouts** in real time. |

---

## ✅ Testing & Verification

```bash
# Run Vitest unit & integration suites
pnpm test

# Typecheck workspace packages
pnpm typecheck

# Build all workspace packages
pnpm build
```

---

## 📊 Campus User Research & Validation Dataset

InstantCart's multi-restaurant cart design is backed by a primary campus user survey included directly in the repository root:

- 📁 **[`InstantCart_Campus_Research_Pack_Updated.xlsx`](InstantCart_Campus_Research_Pack_Updated.xlsx)** — Survey dataset (`n = 150` student respondents) across 4 structured sheets:
  - `Multi_Restaurant_Cart_Data`: 150 respondent records across 20 variables
  - `Survey_Questionnaire`: Full 18-question survey instrument (`Q1`–`Q18`)
  - `Codebook`: Field definitions and response coding for all 20 columns
  - `Cart_Summary`: Aggregated breakdown of multi-restaurant ordering demand and feature priorities

| Validation Metric (`Cart_Summary`, `n = 150`) | Result |
|---|---|
| Want food from multiple restaurants (`Often` + `Sometimes`) | **74.6%** (`45.3%` + `29.3%`) |
| Prefer a single unified checkout (`Strongly prefer` + `Prefer`) | **80.0%** (`46.7%` + `33.3%`) |
| Prefer **2–3 restaurants** per cart (`2` + `3` restaurants) | **78.7%** (`46.0%` + `32.7%`) |
| Rate multi-restaurant cart as useful (`Useful` + `Very useful`) | **67.3%** (`34.0%` + `33.3%`) |
| Likely to try InstantCart (`Definitely` + `Probably`) | **71.3%** (`43.3%` + `28.0%`) |

---

## 📚 Documentation

Detailed product, architecture, domain, and API specifications are available in [`docs/`](docs/README.txt).
