# InstantCart

**InstantCart** is a multi-restaurant food ordering, synchronized kitchen orchestration, and multi-stop delivery platform. Customers can combine dishes from multiple restaurants into a single cart and checkout once, while the backend coordinates preparation schedules, assigns riders based on both **kitchen readiness and travel time**, and keeps the Customer, Restaurant, and Rider applications synchronized in real time.

---

## Core Capabilities

- **Unlimited Multi-Restaurant Carts**: Order from one or multiple restaurants in a single parent order with transparent extra-stop fee calculation, distance-tier discovery (`≤ 1.5 km`, `1.5–3.5 km`, `> 3.5 km`), and configurable unavailability fallback (`PROCEED_WITH_REMAINING` or `CANCEL_ALL`).
- **Synchronized Kitchen Orchestration**: Calculates per-restaurant preparation windows (`S_i = R_i - P_i`) using `kitchen.prep_buffer_seconds`, restaurant `busyPrepBoostSec`, and inter-store travel time. Shorter-prep restaurants enter `SCHEDULED_HOLD` and are released via milestone triggers or hybrid timeout checks.
- **Readiness- & Distance-Aware Dispatch**: Assigns the nearest available online rider, evaluates pickup permutations by minimum total completion time (`max(arrivalTime, readyTime)` + drop-off travel), cascades declined/timed-out offers (`30s` TTL) to the next nearest rider, and dynamically re-sequences pending stops on kitchen milestones or reported delays.
- **Three-Sided Real-Time Experience**:
  - **Customer App (`customer-web` + Android APK)**: Restaurant discovery, Instant Cart distance planner, checkout, live OpenStreetMap + OSRM route tracking, and order history.
  - **Rider App (`rider-web` + Android APK)**: Online/offline toggle, incoming dispatch offers with countdown & decline cascade, OSRM stop-by-stop navigation, GPS movement simulation, pickup/drop confirmation, and payout tracking.
  - **Restaurant Partner Portal (`merchant-portal`)**: OTP sign-in, live operational overview, scheduled-hold countdowns, accept/reject with reason, kitchen delay reporting, rider arrival & handoff coordination, store/menu stock controls, and payout/order history.
- **Hybrid Persistence**: Active rides and orders operate in memory for low-latency updates, with PostgreSQL + PostGIS persistence (`apps/api/src/pg-persistence.ts`) when `DATABASE_URL` is reachable (including archiving completed `delivery_plans`, `delivery_stops`, and `assignments`), and automatic in-memory fallback when offline.

---

## Repository Structure

```text
InstantCart/
├── apps/
│   ├── api/                 # Fastify REST API, orchestration & Postgres sync (port 3000)
│   │   └── src/__tests__/   # Vitest unit & E2E suites (Phase 1–4)
│   ├── customer-web/        # Customer React + Vite app & Capacitor Android project (port 5173)
│   ├── rider-web/           # Rider Partner React + Vite app & Capacitor Android project (port 5174)
│   ├── merchant-portal/     # Restaurant Partner Console (port 5175)
│   ├── ops-console/         # Operations console UI
│   ├── worker/              # Background worker process
│   ├── mcp-server/          # MCP server integration
│   └── mobile/              # Mobile client workspace
├── modules/                 # Domain modules
│   ├── cart-pricing/        # Multi-merchant cart, coupons, extra-stop fees & bill rendering
│   ├── catalog/             # Merchant profiles, menus, variants, add-ons & stock state
│   ├── discovery/           # Location-aware restaurant search & distance tiers
│   ├── dispatch-routing/    # Nearest-rider assignment, cascade, min-time routing & simulation
│   ├── identity/            # OTP / Firebase auth, sessions & role-based access
│   ├── kitchen-orchestration/ # Prep schedules, scheduled hold/release & delay reporting
│   ├── order-core/          # ParentOrder / MerchantOrder state machines & checkout
│   ├── payments-ledger/     # Payment intents, webhooks, refunds, payouts & rider earnings
│   ├── ratings-support/     # Ratings, masked calling & support tickets
│   └── recovery/            # Split delivery, delay evaluation & ops overrides
├── packages/                # Shared workspace libraries
│   ├── adapters/            # Local/external maps, payments, notifications & telephony adapters
│   ├── db/                  # PostgreSQL pool, migrations & outbox
│   ├── dls-tokens/          # Shared design tokens
│   ├── policy-config/       # Runtime policy thresholds (buffers, timeouts, fees)
│   └── shared-kernel/       # Branded IDs, domain errors, state transitions & events
├── infra/                   # Docker Compose for PostgreSQL + PostGIS & Redis
└── docs/                    # Architecture, PRD, SRS, API & domain specifications
```

---

## Tech Stack

- **Backend**: Node.js (`>=22`), TypeScript, Fastify 5, Vitest
- **Frontend**: React 19, Vite 6, Lucide Icons, Leaflet + OpenStreetMap + OSRM
- **Mobile**: Capacitor Android (`com.instantcart.customer`, `com.instantcart.rider`)
- **Database**: PostgreSQL + PostGIS, Redis (via `infra/docker-compose.yml`), with in-memory fallback
- **Package Manager**: `pnpm` workspaces (`pnpm@11.4.0`)

---

## Getting Started

### 1. Install Dependencies

```bash
pnpm install
```

### 2. Environment Configuration

Copy `.env.example` to `.env` if needed (default local `.env` points to `postgresql://instantcart:instantcart@localhost:5432/instantcart` and `PORT=3000`).

### 3. (Optional) Start PostgreSQL & Redis

If Docker Desktop is running:

```bash
pnpm db:up
pnpm db:migrate
```

If PostgreSQL is not running, the API server automatically starts in **in-memory fallback mode**.

### 4. Run the Applications

Start each service in a separate terminal:

```bash
# Backend API (http://127.0.0.1:3000)
pnpm --filter @instantcart/api dev

# Customer App (http://127.0.0.1:5173)
pnpm --filter @instantcart/customer-web dev

# Rider App (http://127.0.0.1:5174)
pnpm --filter @instantcart/rider-web dev

# Restaurant Merchant Portal (http://127.0.0.1:5175)
pnpm --filter @instantcart/merchant-portal dev
```

---

## Mobile APK Builds (Capacitor Android)

Both the **Customer App** and **Rider App** are configured with Capacitor to build Android APKs, while the **Merchant Portal** runs as a web console.

- Set `ANDROID_HOME` to your local Android SDK path (e.g. `C:\Users\<user>\AppData\Local\Android\Sdk`).
- For Android Emulator, API requests inside the APK automatically target `http://10.0.2.2:3000`.
- For a physical device on the same Wi-Fi network, set `VITE_API_BASE_URL=http://<YOUR_LAN_IP>:3000` before building.

```bash
# Build Customer App Debug APK
pnpm --filter @instantcart/customer-web apk:debug
# Output: apps/customer-web/android/app/build/outputs/apk/debug/app-debug.apk

# Build Rider App Debug APK
pnpm --filter @instantcart/rider-web apk:debug
# Output: apps/rider-web/android/app/build/outputs/apk/debug/app-debug.apk
```

---

## Testing & Verification

```bash
# Run all unit and end-to-end Vitest suites (9 test files, 25 tests)
pnpm test

# Typecheck all workspace packages
pnpm typecheck

# Build all workspace packages
pnpm build
```

---

## Demo Walkthrough & Seeded Accounts

In development, OTP verification accepts `123456` (or the `devOtpHint` returned by `/v1/auth/otp`):

| Role | Phone | Notes |
|---|---|---|
| Customer | Any 10-digit number | Sign in via Customer App (`5173`) |
| Merchant Partner | `9000000001` | Quick Demo Sign-In available on Merchant Portal (`5175`) |
| Rider 1 (Ravi Kumar) | `9000000002` | Quick Demo Sign-In available on Rider App (`5174`) |
| Rider 2 (Suresh Babu) | `9000000004` | Used to test offer decline/timeout cascade on Rider App (`5174`) |
| Ops Admin | `9000000003` | Operations / Admin role |

### End-to-End Flow

1. **Customer (`5173`)**: Add items from one or more restaurants across distance tiers and complete checkout.
2. **Merchant (`5175`)**: Accept each restaurant order, monitor scheduled hold / target-ready countdowns, start preparing, report delays if needed, and mark **Ready for Pickup**.
3. **Rider (`5174`)**: Go **ONLINE**, accept (or decline to cascade) the dispatch offer, simulate GPS movement or open Google Maps navigation, confirm pickup at each stop, and mark **Delivered**.
4. **Customer Track Tab (`5173`)**: Watch live order status, route stops, and rider coordinates update in real time.

---

## Documentation

Detailed product, architecture, domain, and API specifications are available in [`docs/`](docs/README.txt).

