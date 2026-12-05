# 17 — MVP Roadmap & Phased Delivery Plan

**Status:** Pre-Development Baseline • Working Document  
**Companion Doc:** [16_Swiggy_Parity_and_Instant_Cart_Blueprint.md](16_Swiggy_Parity_and_Instant_Cart_Blueprint.md)  
**Engineering Reference:** [05_Technical_Design_and_Implementation_Guidelines.docx](05_Technical_Design_and_Implementation_Guidelines.docx), [13_Quality_Assurance_and_Test_Strategy.docx](13_Quality_Assurance_and_Test_Strategy.docx)

> [!IMPORTANT]
> This roadmap sequences implementation into **vertical slices** so that a complete, testable Swiggy-parity single-merchant loop works end-to-end before activating multi-merchant Instant Cart coordination, followed by dynamic recovery and operational hardening.

---

## Guiding Delivery Strategy

1. **Build the unified `1..N` data model from Phase 1**, even while Phase 2 only exposes `N = 1` in the customer UI. This prevents an expensive rewrite when enabling Instant Cart in Phase 3.
2. **Every phase delivers a working vertical slice** (DB migrations + domain invariants + API + UI + observability + automated tests).
3. **Keep all thresholds configurable** (via policy config tables/env) so pilot tuning requires zero code changes.

---

## Phase 0 — Architecture Decisions, Schema & Foundation
**Goal:** Lock technical choices, project skeleton, and unified domain/persistence foundations.

* **Key Decisions (Register in [15](15_Research_Assumptions_and_Decision_Register.docx)):**
  * Confirm stack (recommended baseline per [05](05_Technical_Design_and_Implementation_Guidelines.docx): TypeScript/Node.js modular monolith, PostgreSQL, Redis durable queue, React/React Native clients).
  * Select initial Map/Routing adapter, Payment Gateway adapter (UPI/Cards/Wallets + webhook verification), and Notification adapter (Push/SMS).
  * Define initial policy defaults (COD allowed on `N = 1` vs. online-only for `N > 1`, max merchants per Instant Cart during initial pilot).
* **Deliverables:**
  * Monorepo/workspace setup with linting, type checking, migration tooling, Docker Compose (Postgres + Redis), and CI test pipeline.
  * Unified PostgreSQL schema covering:
    * **Swiggy Parity:** Users, Addresses, Merchants, Menus/Categories/Items/Variants/Addons, Coupons/Promos, Ratings/Reviews, Support Tickets, Payouts/Earnings.
    * **Instant Cart Core:** `Cart` (`1..N` merchant groups), `ParentOrder`, `MerchantOrder`, `OrderItem` (price snapshots), `Reservation`, `PaymentIntent/Transaction`, `Refund`, `PreparationSchedule`, `MilestoneEvent`, `DeliveryPlan`, `DeliveryStop`, `Assignment`, `RecoveryCase`, `AuditRecord`, plus `OutboxEvent` & `InboxProcessed`.
  * Core domain state machines ([08_Order_Lifecycle_and_State_Model.docx](08_Order_Lifecycle_and_State_Model.docx)) with optimistic locking, idempotency middleware, and correlation-ID logging.

**Exit Criteria:** Schema migrations pass cleanly; state-machine unit tests and transactional outbox/inbox tests pass in CI.

---

## Phase 1 — Core Swiggy Parity: Discovery, Catalog & Single-Merchant Ordering (`N = 1`)
**Goal:** Deliver a working Swiggy-parity single-merchant ordering flow end-to-end across Customer, Merchant, Rider, and Ops.

* **Customer Capabilities:**
  * OTP/Auth, Saved Addresses & GPS pin-drop, serviceability check.
  * Store feed, search (dish + store), category/veg/ETA filters.
  * Store menu with variants, customizations/add-ons, availability indicators.
  * Single-merchant cart, coupon application, itemized bill breakdown, checkout & online payment (auth/capture + webhook verification; COD if enabled).
  * Live order tracking (timeline + rider map) and order history / 1-tap reorder.
* **Merchant Capabilities:**
  * Merchant login, store open/close & busy toggle, item stock toggle.
  * Live order inbox: incoming alert, Accept/Reject, Preparing → Ready → Handed Over.
* **Rider Capabilities:**
  * Go online/offline, GPS location updates.
  * Receive `1`-pickup / `1`-drop assignment, accept/reject, navigate, confirm pickup & delivery completion.
* **Ops / Admin Capabilities:**
  * Basic merchant/menu onboarding, zone & fee config, live order viewer, manual cancel/refund override.

**Exit Criteria:** A full single-merchant order can be placed, paid, accepted by a merchant, picked up by a rider, tracked live, and completed—with full webhook idempotency and financial ledger entries.

---

## Phase 2 — Swiggy Parity Completion: Trust, Support & Partner Operations
**Goal:** Complete the baseline Swiggy experience required for real users and partners before layering multi-merchant orchestration.

* **Capabilities:**
  * Post-order **ratings & reviews** (merchant, item, rider).
  * **Self-serve customer support** (missing/wrong/damaged item claims, instant refund/credit workflow with audit trace).
  * **Number masking / protected contact** between customer and rider during active delivery.
  * **Merchant & Rider financial views:** Merchant settlement/payout statements (orders, commissions, taxes, adjustments) and Rider earnings/incentive breakdown.
  * **Promo engine hardening:** Platform-funded vs. merchant-funded discount attribution and usage limits.
  * **Operational dashboards & alerts:** Stuck-order alerts, webhook failure/dead-letter queue inspection, payment reconciliation job.

**Exit Criteria:** End-to-end QA passes across payments, refunds, cancellations, support claims, and daily reconciliation without manual DB intervention.

---

## Phase 3 — Native Instant Cart V1: Compatibility, Multi-Merchant Checkout & 2-Stop Dispatch (`N > 1`)
**Goal:** Enable coordinated multi-merchant ordering natively inside the Swiggy-parity app with deterministic rules and strict guardrails.

* **Compatibility & Discovery:**
  * Compatibility evaluator checking route detour overhead, combined delivery time feasibility, merchant capacity/status, and item holding-time policy.
  * Contextual "Add from compatible nearby store" UX inside discovery/cart (pre-gating incompatibility early).
* **Multi-Merchant Cart & Checkout:**
  * Grouped cart view per merchant under one unified bill, combined delivery fee calculation, single payment intent with per-merchant allocation snapshots.
  * Checkout fallback preference capture (proceed with remaining vs. cancel whole order on partial rejection).
* **Kitchen Readiness Scheduling (Deterministic V1):**
  * Milestone-triggered buffer queue ([09_Kitchen_Orchestration_and_Readiness_Scheduling.docx](09_Kitchen_Orchestration_and_Readiness_Scheduling.docx)): calculate `Target Ready By` per merchant; release held orders on milestone events or safe hybrid timeout reevaluation.
  * Merchant inbox displays clear "Hold until / Start prep by" cues alongside normal single-merchant orders.
* **Multi-Stop Dispatch:**
  * Candidate rider selection + 2-pickup sequence evaluation (`Stop 1 → Stop 2 → Drop`) balancing travel time, readiness alignment, and food holding limits ([10_Dispatch_Routing_and_Recovery_Specification.docx](10_Dispatch_Routing_and_Recovery_Specification.docx)).
  * Consolidated customer tracking showing per-merchant prep states and multi-stop rider progress.

**Exit Criteria:** Two compatible merchants can be ordered in one checkout, coordinated via readiness scheduling, picked up in sequence by one rider, and tracked on one screen; partial merchant rejection prior to prep triggers clean consent/fallback + partial refund.

---

## Phase 4 — Dynamic Recovery, Split Delivery & Pilot Hardening
**Goal:** Handle real-world multi-merchant failures gracefully and validate unit economics under simulated and controlled pilot traffic.

* **Automated & Ops-Assisted Recovery:**
  * Contextual **split-delivery evaluator** (comparing continued wait + holding-time decay vs. dispatching a second rider).
  * Dynamic replanning on late milestones, traffic spikes, rider cancellation/no-show, or failed pickup.
  * Customer consent workflow when order composition, ETA, or price changes post-checkout (with deadline guardrails).
  * Full Ops override console preserving automated recommendation vs. human override rationale.
* **Simulation & Resilience Testing ([13](13_Quality_Assurance_and_Test_Strategy.docx)):**
  * Discrete-event simulation testing prep-time variance, missing merchant milestones, holding-time breaches, and rider wait spikes.
  * Chaos/resilience checks: worker crash recovery, duplicate/out-of-order events, concurrent transitions, and payment reconciliation edge cases.
* **Controlled Pilot Launch:**
  * Start with tight configurable guardrails (e.g., co-located merchant clusters or complementary categories) while logging baseline metrics (food holding time, rider wait time, detour overhead, split rate, refund rate, contribution margin).

**Exit Criteria:** Simulation and staging resilience suites pass; pilot telemetry validates delivery reliability and recovery rates within configured guardrails.

---

## Summary Milestone Matrix

| Phase | Core Focus | Order Scope | Key Milestone |
| :--- | :--- | :--- | :--- |
| **Phase 0** | Stack, Unified Schema, State Machines | Foundation (`1..N` schema) | CI green on schema, outbox & lifecycle invariants |
| **Phase 1** | Swiggy Core Ordering Loop | Single-Merchant (`N = 1`) | End-to-end order, payment, kitchen & live rider tracking |
| **Phase 2** | Swiggy Parity Completion | Single-Merchant (`N = 1`) | Ratings, self-serve support, payouts & reconciliation |
| **Phase 3** | Native Instant Cart V1 | Multi-Merchant (`N > 1`) | Compatibility, readiness scheduler & multi-stop dispatch |
| **Phase 4** | Recovery, Simulation & Pilot | Multi-Merchant (`N > 1`) | Split delivery, resilience suite & controlled live pilot |

