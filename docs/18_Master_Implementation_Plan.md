# 18 — Master Implementation Plan: Swiggy-Parity Platform + Native Instant Cart

**Status:** Execution Blueprint • Working Document  
**Baseline References:** [00–15 Pre-Development Specs](00_Documentation_Index_and_Guidance.docx), [16_Swiggy_Parity_and_Instant_Cart_Blueprint.md](16_Swiggy_Parity_and_Instant_Cart_Blueprint.md), [17_MVP_Roadmap.md](17_MVP_Roadmap.md)

> [!NOTE]
> All operational thresholds (radii, detour caps, prep buffers, holding-time ceilings, timeout intervals, fees, commissions, and COD eligibility) MUST be stored in the configurable Policy Store—never hard-coded in business logic.

---

## 1. Target Stack & Repository Architecture

Following [05_Technical_Design_and_Implementation_Guidelines.docx](05_Technical_Design_and_Implementation_Guidelines.docx), build as a **modular monolith** with explicit domain-capability modules, durable background workers, and thin actor clients.

### 1.1 Candidate Technology Stack (Confirm via Phase 0 Spikes)
* **Backend API & Workers:** TypeScript + Node.js (`Fastify` HTTP/REST + WebSockets/SSE for live updates)
* **Database & Geospatial:** PostgreSQL + PostGIS (transactional source of truth) + Drizzle or Prisma ORM (strict migrations)
* **Queues & Ephemeral State:** Redis + BullMQ (durable delayed jobs, retries, dead-letter inspection)
* **Client Surfaces:**
  * **Customer App:** React Native (mobile) or Next.js/React PWA (initial web/mobile shell)
  * **Merchant Partner App:** React web/tablet PWA + real-time WebSocket order inbox + audio alerts
  * **Rider App:** React Native / mobile-first PWA with background location updates
  * **Ops & Admin Console:** React / Next.js internal web dashboard
* **External Adapters (Isolated Interfaces):**
  * Maps/Routing Adapter (distance matrix, road travel times, polyline geometry)
  * Payment Gateway Adapter (UPI, cards, wallets, auth/capture, refunds, signed webhooks)
  * Notification Adapter (Push, SMS, WhatsApp/Email)
  * Telephony/Masking Adapter (customer ↔ rider masked calls)

### 1.2 Monorepo Structure
```text
instantcart/
├── apps/
│   ├── api/                    # Modular monolith HTTP + WS entrypoint
│   ├── worker/                 # Background consumers: outbox relay, scheduler, dispatch, webhooks, reconciliation
│   ├── customer-web/           # Swiggy-parity customer app + native Instant Cart UX
│   ├── merchant-portal/        # Merchant order inbox, prep cues, menu & payout controls
│   ├── rider-app/              # Rider availability, 1..N stop execution, earnings
│   └── ops-console/            # Live monitor, exception/recovery workbench, policy & catalog admin
├── packages/
│   ├── shared-kernel/          # Branded IDs, Money(minor, currency), Result/Errors, CorrelationContext, EventEnvelope
│   ├── db/                     # Migrations, connection pool, outbox/inbox primitives, optimistic lock helpers
│   ├── policy-config/          # Runtime-validated configurable policy loader + audit trail
│   └── adapters/               # Interfaces + provider implementations (maps, payments, notifications, masking)
├── modules/                    # Domain modules (strict write ownership per module)
│   ├── identity/               # Auth, sessions/JWT, RBAC, resource ownership guards
│   ├── customer-profile/       # Saved addresses, delivery instructions, favorites
│   ├── catalog/                # Merchants, hours, categories, items, variants, add-on groups, stock state
│   ├── discovery/              # Geo-serviceability, search, filters, compatible-merchant pairing
│   ├── cart-pricing/           # 1..N merchant cart, coupons/promos, fees, taxes, bill breakdown
│   ├── order-core/             # ParentOrder, MerchantOrder, OrderItem, Reservation, state machines, consent/fallback
│   ├── kitchen-orchestration/  # PreparationSchedule, MilestoneEvents, buffer queue, hybrid timeout reevaluation
│   ├── dispatch-routing/       # DeliveryPlan, DeliveryStops, rider eligibility, route evaluation, Assignments
│   ├── recovery/               # RecoveryCases, split-delivery evaluator, dynamic replanning, Ops overrides
│   ├── payments-ledger/        # PaymentIntents, Transactions, Refunds, MerchantPayouts, RiderEarnings, reconciliation
│   ├── ratings-support/        # Ratings/reviews, self-serve item claims, support tickets
│   └── notifications/          # Actor notification dispatch + template/dedupe tracking
└── infra/
    ├── docker-compose.yml      # Local Postgres + PostGIS + Redis
    └── ci/                     # Lint, typecheck, unit/integration/e2e/simulation pipelines
```

---

## 2. Domain Data Ownership & Schema Blueprint

Each module owns writes to its tables. Cross-module updates happen via explicit application services or transactional outbox events—never direct cross-module table writes.

### 2.1 Platform Cross-Cutting Tables
* `policy_configs` (`key`, `scope_type`, `scope_id`, `value_json`, `version`, `updated_by`, `updated_at`)
* `outbox_events` (`id`, `event_type`, `schema_version`, `aggregate_type`, `aggregate_id`, `aggregate_version`, `correlation_id`, `occurred_at`, `payload_json`, `published_at`)
* `inbox_processed` (`consumer_name`, `event_id`, `processed_at`) — composite PK prevents duplicate consumption
* `idempotency_keys` (`actor_id`, `endpoint`, `idempotency_key`, `request_hash`, `response_status`, `response_json`, `expires_at`)
* `audit_records` (`id`, `actor_type`, `actor_id`, `action`, `entity_type`, `entity_id`, `reason`, `snapshot_json`, `correlation_id`, `created_at`)

### 2.2 Swiggy-Parity Baseline Tables
* **Identity & Customer:** `users`, `user_roles`, `customer_addresses` (lat/lng, formatted address, label, instructions), `customer_favorites`
* **Catalog:** `merchants` (geo point, prep baseline, status, busy boost, commission config), `merchant_hours`, `menu_categories`, `catalog_items` (dietary tag, base price minor, holding_policy_class, in_stock), `item_variants`, `addon_groups`, `addon_options`, `item_addon_mappings`
* **Promotions:** `coupons` (code, funding_type: `PLATFORM | MERCHANT | SPLIT`, rules_json, usage_limits, validity), `coupon_redemptions`
* **Trust & Settlement:** `ratings_reviews` (parent_order_id, merchant_order_id, rider_id, scores, comment), `support_tickets` (issue_type, evidence_urls, resolution_type, credit_amount_minor), `merchant_payouts`, `rider_earnings`

### 2.3 Unified `1..N` Order, Scheduling, Dispatch & Payment Tables
* **Cart:** `carts`, `cart_merchant_groups`, `cart_items` (item/variant/addons selection)
* **Orders:**
  * `parent_orders` (`id`, `customer_id`, `delivery_address_snapshot_json`, `status`, `fallback_preference`, `total_amount_minor`, `currency`, `version`, `created_at`)
  * `merchant_orders` (`id`, `parent_order_id`, `merchant_id`, `status`, `subtotal_minor`, `packaging_minor`, `tax_minor`, `discount_minor`, `estimated_prep_sec`, `target_ready_at`, `hold_until_at`, `version`)
  * `order_items` (`id`, `merchant_order_id`, `catalog_item_id`, `title_snapshot`, `variants_addons_snapshot_json`, `quantity`, `unit_price_minor`, `total_minor`)
  * `reservations` (`id`, `merchant_order_id`, `resource_type`, `resource_id`, `quantity`, `status`, `expires_at`)
* **Kitchen Orchestration:**
  * `preparation_schedules` (`id`, `merchant_order_id`, `schedule_version`, `target_ready_at`, `recommended_start_at`, `confidence_range_json`, `input_snapshot_json`, `decision_reason`, `is_active`)
  * `milestone_events` (`id`, `merchant_order_id`, `milestone_type`, `producer_id`, `occurred_at`, `ingested_at`, `payload_json`)
* **Dispatch & Routing:**
  * `riders` (`id`, `status`, `vehicle_type`, `capacity_units`, `current_lat`, `current_lng`, `last_location_at`)
  * `delivery_plans` (`id`, `parent_order_id`, `plan_version`, `status`, `estimated_total_sec`, `estimated_distance_m`)
  * `delivery_stops` (`id`, `delivery_plan_id`, `sequence_index`, `stop_type`: `PICKUP | DROP`, `merchant_order_id`, `address_snapshot_json`, `eta_at`, `arrived_at`, `completed_at`, `status`)
  * `assignments` (`id`, `delivery_plan_id`, `rider_id`, `status`, `offered_at`, `accepted_at`, `ended_at`, `end_reason`)
* **Payments & Recovery:**
  * `payment_intents` (`id`, `parent_order_id`, `provider`, `provider_ref`, `method_type`, `status`, `authorized_minor`, `captured_minor`, `currency`, `version`)
  * `payment_transactions` (`id`, `payment_intent_id`, `tx_type`, `amount_minor`, `provider_event_id`, `status`, `occurred_at`)
  * `refunds` (`id`, `parent_order_id`, `merchant_order_id`, `payment_intent_id`, `amount_minor`, `reason`, `status`, `provider_ref`)
  * `recovery_cases` (`id`, `parent_order_id`, `trigger_type`, `recommended_strategy`, `chosen_strategy`, `override_by`, `override_reason`, `status`, `created_at`)

---

## 3. Core Lifecycles & Invariants

Maintain **four decoupled state machines** (never combine into one status column):

1. **`ParentOrder.status`:**
   `CREATED` → `VALIDATED` → `PAYMENT_PENDING` → `CONFIRMED` → `IN_FULFILLMENT` → `OUT_FOR_DELIVERY` → `DELIVERED`  
   *Exception states:* `AWAITING_CUSTOMER_CONSENT`, `PARTIALLY_FULFILLED`, `SPLIT_FULFILLMENT`, `CANCELLED`, `FAILED`
2. **`MerchantOrder.status`:**
   `CREATED` → `RESERVED` → `AWAITING_ACCEPTANCE` → (`SCHEDULED_HOLD` *for coordinated orders* | `READY_TO_PREP`) → `PREPARING` → `PACKING` → `READY_FOR_PICKUP` → `PICKED_UP` → `COMPLETED`  
   *Exception states:* `REJECTED`, `RESERVATION_EXPIRED`, `DELAYED`, `CANCELLED`, `UNABLE_TO_FULFILL`
3. **`PaymentIntent.status`:**
   `INITIATED` → `AUTHORIZED` → `CAPTURED` (or `PARTIALLY_CAPTURED`) → `SETTLED`  
   *Exception states:* `FAILED`, `VOIDED`, `REFUND_PENDING`, `PARTIALLY_REFUNDED`, `REFUNDED`
4. **`Assignment.status`:**
   `PROPOSED` → `OFFERED` → `ACCEPTED` → `ACTIVE` → `COMPLETED`  
   *Exception states:* `DECLINED`, `TIMED_OUT`, `REASSIGNED`, `CANCELLED`, `FAILED`

### Non-Negotiable Domain Invariants
* Every state transition checks `version` (optimistic locking) and executes inside a DB transaction that writes the `outbox_events` row atomically.
* `MerchantOrder` cannot transition to `PICKED_UP` unless `READY_FOR_PICKUP` (or an audited Ops override exists).
* A confirmed `ParentOrder` is **never silently modified**—composition or price changes require pre-authorized checkout fallback or explicit customer consent.
* `PaymentIntent` state cannot mutate directly from merchant/delivery status updates; only verified payment operations/webhooks drive financial state.
* When `ParentOrder` has `1` `MerchantOrder`, `kitchen-orchestration` immediately bypasses `SCHEDULED_HOLD` → `READY_TO_PREP`.

---

## 4. Critical End-to-End Execution Flows

### 4.1 Single-Merchant Fast Path (`N = 1`)
1. Customer selects address → browses/searches serviceable stores → configures item variants/addons → applies coupon → places order (`PaymentIntent` auth/capture or COD).
2. `order-core` creates `1 ParentOrder` + `1 MerchantOrder` + `1 DeliveryPlan` (`1 Pickup`, `1 Drop`).
3. Merchant accepts → starts prep immediately (`SCHEDULED_HOLD` bypassed) → `dispatch-routing` assigns rider based on prep ETA + rider proximity → Rider picks up & delivers → OTP/completion → ratings & payout ledger entry.

### 4.2 Native Instant Cart Path (`N > 1`)
1. Customer adds items from Merchant A. `discovery` evaluates compatibility for nearby stores using configurable policy:
   * Road-network detour overhead ≤ threshold
   * Combined prep + travel feasibility ≤ max delivery window
   * Holding-time compatibility (e.g., high-hold items paired safely with prep-sensitive items)
   * Merchant capacity & live rider supply check
2. Customer adds compatible Merchant B items into the same grouped cart, selects fallback preference (`PROCEED_WITH_REMAINING` or `CANCEL_ALL`), and completes single checkout.
3. **Coordinated Prep & Hold:**
   * Both `MerchantOrder`s enter `AWAITING_ACCEPTANCE`.
   * `kitchen-orchestration` computes `target_ready_at` and `recommended_start_at` for each store from expected pickup sequence + road travel times + prep estimates + buffers.
   * Store with shorter prep / higher sensitivity enters `SCHEDULED_HOLD` with a durable BullMQ hybrid timeout job.
   * When Store A emits `PREPARING` or `NEAR_READY`, `kitchen-orchestration` recalculates and releases Store B (or evaluates hybrid timeout if a milestone is missed—**never releasing unconditionally**).
4. **Sequenced Multi-Stop Dispatch:**
   * `dispatch-routing` evaluates feasible pickup sequences (`A→B→Drop` vs `B→A→Drop`) minimizing total holding time + rider wait + delivery delay, then dispatches one `Assignment`.
5. **Partial Rejection / Delay Recovery:**
   * If Merchant A rejects before prep: apply pre-authorized fallback (`CANCEL_ALL` → void/full refund; `PROCEED_WITH_REMAINING` → recalculate bill, issue partial refund, convert `DeliveryPlan` to 1-stop).
   * If Merchant B delays severely after Merchant A is already `READY_FOR_PICKUP` or picked up: `recovery` runs the **split-delivery evaluator** (comparing holding decay + rider wait cost vs. dispatching a second rider) and either adjusts schedule, triggers split delivery, or requests Ops/customer resolution.

---

## 5. Feature Anatomy, Decomposition & Workbench Methodology

To build Swiggy-parity functionality reliably alongside **Instant Cart** from our own specifications (`docs/00–17`), this plan adopts four complementary **engineering decomposition and workbench concepts** inspired by `morluto/rea`, `skylot/jadx`, `iBotPeaches/Apktool`, and `APKLab/APKLab`—applied purely as clean-room software design, static analysis, configuration separation, and IDE automation practices for our own codebase:

| Reference Concept | Engineering Principle Adopted | Concrete Application in Instant Cart |
| :--- | :--- | :--- |
| **`morluto/rea`** *(Evidence-Backed Feature Tracing)* | Never guess cross-layer behavior; trace every flow with structured evidence, explicit assumptions, and verifiable call chains. | Write an explicit **Evidence Trace** (`UI Trigger → API Contract → Policy/Guard → State Transition → Outbox Event → Consumer/UI`) for every Swiggy-parity and Instant Cart feature before coding, backed by integration tests and correlation-ID runtime tracing. |
| **`skylot/jadx`** *(Control-Flow & Cross-Reference Graph)* | Maintain high-level structural clarity: strong type hierarchies, call/dependency graphs, and boundary visibility across modules. | Enforce strict TypeScript project references, dependency-cruiser / module-boundary lint rules, explicit state-machine transition graphs, and clean separation between internal domain models and public API DTOs. |
| **`iBotPeaches/Apktool`** *(Resource/Config Separation & Lossless Round-Trip)* | Separate declarative resources, manifests, and configurations cleanly from executable logic so config edits rebuild deterministically. | Externalize all operating thresholds (`policy_configs`), fee/tax rules, feature flags, UI theme tokens, localization strings, and actor capability manifests from compiled business logic—enabling safe config updates without code changes. |
| **`APKLab/APKLab`** *(Unified IDE Workbench & Automated Pipeline)* | Eliminate context switching by unifying code intelligence, build/packaging, signing, device/emulator launch, and inspection in one IDE workflow. | Provide a one-command **Unified Monorepo Workbench** (VS Code tasks + LSP/OpenAPI/ORM codegen + Docker Postgres/Redis + local client launchers + log/trace inspector) for build, migrate, seed, test, and simulation runs. |

### 5.1 Pre-Implementation Decomposition Artifacts (Per Feature)
1. **Capability & Permission Boundary Map:** Catalog every actor role (`Customer`, `Merchant`, `Rider`, `Ops`) and the exact permissions, device capabilities (GPS, push, audio alerts), and feature flags required.
2. **Screen, Navigation & State Graph:** Map every screen, bottom sheet, modal, and edge state (`loading`, `empty`, `out_of_stock`, `incompatible_store`, `payment_pending`, `partial_rejection`, `consent_required`, `split_delivery`, `offline`) into one unified navigation tree for both `1`-store and `N`-store journeys.
3. **Evidence-Backed Behavioral Traces:** Document `Input → Guard/Policy → State Transition → Outbox Event → UI Update` for each core action.
4. **Contract & Schema First:** Author OpenAPI REST schemas, WebSocket event envelopes, and PostgreSQL table contracts directly around the `1..N` domain model.
5. **Traceability Matrix:** Link every requirement in [00–17](00_Documentation_Index_and_Guidance.docx) through `Screen/Flow ID → API Route → Domain Module → DB Table(s) → Automated Test ID`.

---

## 6. Phased Work Breakdown Structure (WBS)

### Phase 0 — Foundation & Architecture Lock (Weeks 1–2)
* **P0.0 Feature Anatomy, Evidence Traces & Contract Specs (`rea` + `jadx` pattern):** Produce the Capability Map, Screen/Navigation Graph, State-Machine Control-Flow Diagrams, Evidence-Backed Traceability Matrix, and OpenAPI/WebSocket contract drafts for Phase 1–3 flows grounded in `docs/00–17`.
* **P0.1 ADR & Provider Selection:** Finalize HTTP framework, ORM, map/routing provider, payment gateway, and notification provider in [15_Research_Assumptions_and_Decision_Register.docx](15_Research_Assumptions_and_Decision_Register.docx).
* **P0.2 Unified Monorepo & IDE Workbench (`APKLab` + `Apktool` pattern):** Scaffold workspace, strict TypeScript + module-boundary lint rules, OpenAPI/ORM codegen, declarative config/resource separation, Docker Compose (Postgres + PostGIS + Redis), VS Code one-click dev/test/simulate tasks, and GitHub Actions CI.
* **P0.3 Shared Kernel & Reliability Primitives:** Implement `Money`, `EventEnvelope`, correlation-ID async context, `outbox_events` relay worker, `inbox_processed` deduplicator, `idempotency_keys` middleware, and `policy_configs` service.
* **P0.4 Unified Schema Migration v1:** Create all core tables with foreign keys, unique constraints, and optimistic `version` columns.
* **Gate 0:** Automated tests verify outbox atomicity, idempotent event replay, and concurrent state-transition conflict handling.

### Phase 1 — Swiggy Core Single-Merchant Loop (`N = 1`) (Weeks 3–6)
* **P1.1 Identity & Addresses:** OTP/token auth, RBAC guards, saved addresses, PostGIS serviceability polygons/radii.
* **P1.2 Catalog & Merchant Controls:** Merchant profile, operating hours, categories, items, variants, add-on groups, stock/busy toggles.
* **P1.3 Discovery & Search:** Serviceable home feed, full-text + fuzzy search (dish & store), filters, store menu endpoint.
* **P1.4 Cart, Pricing & Coupons:** Cart CRUD (scoped to 1 merchant in UI, `1..N` schema underneath), coupon validation, itemized tax/fee calculator.
* **P1.5 Order Core & Payments (`N = 1`):** Checkout orchestration, Payment Gateway adapter (auth/capture + signed webhook handler), `ParentOrder` & `MerchantOrder` state transitions.
* **P1.6 Merchant Portal V1 & Rider App V1:** Live WebSocket order alert, accept/reject/prep/ready flow; rider online/GPS ping, 1-stop assignment accept/pickup/drop.
* **P1.7 Customer Tracking & Ops V1:** Live tracking timeline + rider map, order history, 1-tap reorder, basic Ops live order monitor + manual cancel/refund.
* **Gate 1:** Full E2E test & manual walkthrough of a single-merchant order from address selection to delivery completion and payment capture.

### Phase 2 — Swiggy Parity Completion: Trust, Support & Financials (Weeks 7–8)
* **P2.1 Ratings & Reviews:** Post-delivery rating submission and merchant/item rating aggregation.
* **P2.2 Self-Serve Support & Refunds:** Issue reporting UI, automated policy-based credit/refund workflow, audit records.
* **P2.3 Privacy & Communication:** Customer ↔ Rider phone-number masking adapter; push/SMS milestone notifications.
* **P2.4 Partner Financials & Reconciliation:** Merchant payout ledger, rider earnings statements, daily automated payment-provider reconciliation job + mismatch alerting.
* **P2.5 Observability & Alerting:** Structured logs, Prometheus/OTel metrics (order latency, webhook errors, stuck orders, DLQ depth), Ops dashboards.
* **Gate 2:** Financial reconciliation tests, security authorization tests (cross-tenant access blocked), and refund retry/DLQ tests pass.

### Phase 3 — Native Instant Cart V1 (`N > 1`) (Weeks 9–12)
* **P3.1 Compatibility Engine:** Route detour + timing feasibility + holding-policy validator using Maps Adapter; surface "Compatible Nearby Stores" in Customer Discovery & Cart.
* **P3.2 Multi-Merchant Cart & Checkout UI:** Grouped multi-merchant cart sections, combined delivery-fee calculation, fallback preference selector, unified payment allocation snapshots.
* **P3.3 Kitchen Orchestration & Readiness Scheduler:** Implement `PreparationSchedule` calculator, milestone-triggered BullMQ buffer queue, hybrid timeout evaluator, and "Start Prep By / Target Ready By" UI cues in Merchant Portal.
* **P3.4 Multi-Stop Dispatch & Rider Stop UI:** Candidate sequence evaluator (`Stop 1 → Stop 2 → Drop`), pickup service-time & holding-limit scoring, Rider App ordered multi-stop checklist.
* **P3.5 Consolidated Customer Tracking:** Multi-merchant prep progress cards + multi-stop route progress on one screen.
* **Gate 3:** E2E integration tests pass for 2-merchant happy path, dissimilar prep durations (hold & release), missing milestone hybrid timeout, and pre-prep partial rejection with partial refund.

### Phase 4 — Dynamic Recovery, Simulation & Pilot Hardening (Weeks 13–15)
* **P4.1 Dynamic Replanning & Split Delivery:** Implement `recovery` module: mid-flight ETA shift reevaluation, contextual split-delivery cost/quality evaluator, second-rider dispatch, and customer consent flow.
* **P4.2 Ops Recovery Workbench:** Side-by-side display of automated recovery recommendations vs. authorized Ops override controls with mandatory audit rationale.
* **P4.3 Discrete-Event Simulation & Chaos Suite:** Build simulation harness feeding realistic prep-time variance, kitchen delays, missing milestones, and rider no-shows; run crash/restart and out-of-order event resilience tests.
* **P4.4 Pilot Readiness & Guardrail Tuning:** Configure initial pilot zone/cluster policies, load-test maps/DB/queue costs, run staging dry-run pilot, and finalize incident runbooks.
* **Gate 4:** Simulation validates holding-time compliance, split-delivery rate, and zero stuck orders across injected worker crashes and duplicate webhooks.

---

## 7. Verification & Quality Gates Summary

| Verification Type | Scope & Requirement | Target Phase |
| :--- | :--- | :--- |
| **Unit & Invariant Tests** | State transitions, money rounding, coupon attribution, compatibility math, schedule calculation | Continuous (P0–P4) |
| **Concurrency & Idempotency** | Parallel accept/cancel races, duplicate webhooks, out-of-order milestone events | P0, P1, P3 |
| **Security & RBAC Tests** | Cross-customer, cross-merchant, unauthorized rider, forged/replayed webhook checks | P1, P2, P3 |
| **Financial Reconciliation** | Auth/capture failure, partial merchant rejection refund, COD edge cases, ledger match | P1, P2, P3 |
| **Resilience & Simulation** | Worker kill mid-schedule, Redis/DB reconnect, prep-variance & split-delivery simulation | P3, P4 |

---

## 8. Immediate Next Step (Kickoff Checklist)
To begin **Phase 0**, confirm:
1. **Client target for V1:** Web/PWA first vs. React Native mobile + Web portals?
2. **Geography / Provider preferences:** Target market (e.g., India — Razorpay/Cashfree + Google Maps/Mappls + MSG91/Firebase) so adapters and currency/tax defaults match your operating region.
3. **Start scaffolding:** Initialize the monorepo, `docker-compose.yml`, shared kernel, and unified schema migrations.

