# 16 — Swiggy-Parity Platform & Native Instant Cart Blueprint

**Status:** Pre-Development Baseline • Working Document  
**Scope:** Unified Product & Module Blueprint combining full Swiggy-baseline delivery parity with native Instant Cart multi-merchant orchestration.

> [!NOTE]
> Consistent with [README.txt](README.txt) and [00_Documentation_Index_and_Guidance.docx](00_Documentation_Index_and_Guidance.docx), all operational thresholds (service radius, detour limits, prep buffers, timeout intervals, fee structures, and partner payout splits) remain **configurable policies**, not hard-coded assumptions.

---

## 1. Product Definition

This platform is a **Swiggy-parity food and local delivery application** in which **Instant Cart** (coordinated multi-merchant ordering and fulfillment) is a **native, built-in capability**—not a separate standalone app and not a vehicle for unrelated feature extensions.

* **Strict Parity Principle:** Replicate Swiggy's proven baseline features across Customer, Merchant, Rider, and Admin surfaces faithfully without adding speculative feature bloat.
* **Unified Pipeline (`1..N` Merchants):** Every order flows through the same core architecture (`Cart` → `Parent Order` → `1..N Merchant Orders` → `Payment` → `Delivery Plan` → `Assignment`).
  * When `N = 1`, the platform behaves identically to a standard single-merchant Swiggy order.
  * When `N > 1`, the Instant Cart orchestration capabilities (compatibility evaluation, milestone-triggered kitchen readiness scheduling, multi-stop routing, and split/partial recovery) activate natively within the same flow.

---

## 2. Why Baseline Parity + Native Instant Cart Work Together

1. **Merchant & Rider Liquidity:** Baseline single-merchant orders generate steady day-to-day order volume, keeping rider supply active and merchant order tablets monitored.
2. **Graceful Degradation:** When a multi-merchant pairing is incompatible or partially rejected, the journey falls back cleanly to standard single-merchant fulfillment without breaking user expectations.
3. **Single Operational Surface:** Merchants, riders, and ops teams work in one consistent set of tools rather than managing separate systems for single-store vs. bundled orders.

---

## 3. Actor Surfaces & Feature Parity Scope

### 3.1 Customer App (`Customer Experience API`)
Replicates standard Swiggy customer capabilities, with Instant Cart embedded directly into discovery, cart, checkout, and tracking:

| Domain | Swiggy-Parity Baseline | Native Instant Cart Integration |
| :--- | :--- | :--- |
| **Onboarding & Profile** | Phone/OTP or SSO auth, profile management, saved payment preferences | Pre-configured partial-failure fallback preference (optional per order) |
| **Location & Addresses** | Multiple saved addresses (Home/Work/Other), map pin-drop, delivery instructions (gate code, leave at door, call on arrival), serviceability check | Serviceability & cluster/corridor compatibility computed relative to selected drop address |
| **Discovery & Search** | Home feed (categories, banners, nearby/popular/top-rated), dish + store search, filters (veg/non-veg, rating, ETA, price, offers) | Contextual **"Compatible Nearby Stores"** surfaced once a cart has an active merchant (only shown when route/time/capacity checks pass) |
| **Store & Menu** | Store header (rating, prep ETA, open/closed/busy state), categorized menu, dietary tags, **variants & customizations/add-ons**, item stock status | Clear messaging if adding from a second store exceeds compatibility limits (offering replace-cart vs. keep-single-store choice) |
| **Cart & Pricing** | Add/modify/remove items & customizations, quantity controls, **coupons & promo codes**, itemized bill (items, packaging, delivery fee, platform fee, taxes, rider tip) | Multi-merchant grouped cart sections under one parent checkout; transparent per-merchant subtotals and shared/combined delivery fee calculation; explicit customer consent if composition/price changes |
| **Checkout & Payments** | UPI, cards, netbanking/wallets, and COD (subject to policy); payment retry on failure | Unified checkout authorization; **policy gate on COD** for multi-merchant orders (configurable to mitigate split/partial-rejection risk) |
| **Live Tracking** | Stepwise order status timeline, live rider map & dynamic ETA, call/masking with rider, delivery OTP/instructions | Consolidated parent timeline showing **per-merchant preparation states** (`Accepted`, `Preparing`, `Ready`, `Picked Up`) and ordered stops (`Stop 1 → Stop 2 → You`) |
| **Post-Order & Support** | Order history, **1-tap reorder**, favorites, merchant/item/rider ratings & reviews, self-serve issue reporting (missing/wrong/damaged items) & refund status | Per-merchant item ratings and partial-refund/split-order status clarity in order history and support tickets |

### 3.2 Merchant Partner App (`Merchant Experience API`)
One unified partner workflow supporting both standard and Instant Cart orders:

* **Order Inbox & Lifecycle:** Real-time incoming order alert, **Accept / Reject** (with structured reason codes), **Preparing / Near Ready / Packing / Ready for Pickup**, handover confirmation.
  * *Instant Cart addition:* Displays **"Start Prep By / Target Ready By"** schedule cues when held for coordination with another merchant ([09_Kitchen_Orchestration_and_Readiness_Scheduling.docx](09_Kitchen_Orchestration_and_Readiness_Scheduling.docx)).
* **Store & Menu Management:** Store online/offline toggle, busy-mode prep-time boost, operating hours, item availability (in-stock / snooze for today), menu items, prices, variants, and add-ons.
* **Order History & Financial Summary:** Completed/cancelled orders, per-order itemized breakdown, merchant payouts/settlement ledger, tax/commission statements.

### 3.3 Delivery Partner (Rider) App (`Rider Experience API`)
One unified rider app where `1`-stop and `N`-stop routes use the exact same stop-list abstraction:

* **Availability & Zones:** Go online/offline, active service zone, vehicle/carrying-capacity profile, live GPS location streaming.
* **Assignment Execution:** Offer accept/reject, turn-by-turn/map navigation, **ordered stop list** (`Pickup 1`, `Pickup 2`, ..., `Customer Drop`), arrival check-in, pickup verification (order code/bag count), delivery confirmation (OTP/photo/contactless).
* **Exceptions & Support:** Report merchant delay, closed store, spilled/damaged item, or unreachable customer directly from the active stop.
* **Earnings & History:** Trip logs, base pay + distance + wait/multi-stop incentives + customer tips, payout summary.

### 3.4 Operations & Admin Console (`Operations API`)
* **Live Order Monitor:** Real-time dashboard of active single-merchant and Instant Cart orders, highlighting stuck orders, late milestones, and SLA risks (distinguishing confirmed facts from predicted ETAs).
* **Exception & Recovery Workbench:** Inspect event/audit timelines and schedule decision snapshots; execute authorized overrides (reassign rider, adjust sequence, trigger split delivery, cancel merchant/parent order, issue partial/full refund) with mandatory reason logging.
* **Catalog, Partner & Policy Admin:** Merchant & rider onboarding/KYC approval, zone boundaries, configurable policy thresholds (detour limits, prep buffers, timeout policies, holding limits), fee/commission/tax rules, and coupon/promo management.

---

## 4. Mapping to Existing Pre-Development Documentation

This blueprint unifies the baseline Swiggy-parity requirements with the orchestration specifications already defined in `docs/`:

| Capability Area | Primary Reference Document(s) | Additions Required for Swiggy Parity |
| :--- | :--- | :--- |
| Product Vision & Scope | [01_Product_Requirements_Document.docx](01_Product_Requirements_Document.docx) | Explicit single-merchant default flow + discovery/reorder/ratings |
| System Requirements | [02_Software_Requirements_Specification.docx](02_Software_Requirements_Specification.docx) | Menu variants/add-ons, promos/coupons, saved addresses, self-serve support |
| UX & Actor Journeys | [03_Product_Experience_and_UX_Specification.docx](03_Product_Experience_and_UX_Specification.docx) | Search/browse parity, 1-store vs. N-store cart transition, post-order ratings/help |
| Architecture & Tech Stack | [04_System_Architecture.docx](04_System_Architecture.docx), [05_Technical_Design_and_Implementation_Guidelines.docx](05_Technical_Design_and_Implementation_Guidelines.docx) | Modular monolith modules for Search/Discovery, Promos, Ratings, Support, Partner Onboarding |
| Domain Model | [06_Domain_Model_and_Data_Dictionary.docx](06_Domain_Model_and_Data_Dictionary.docx) | Add `Address`, `MenuCategory`, `ItemVariant`, `AddonGroup`, `AddonOption`, `Coupon/Promotion`, `RatingReview`, `SupportTicket`, `MerchantPayout`, `RiderEarning` |
| APIs & Lifecycles | [07_API_and_Integration_Specification.docx](07_API_and_Integration_Specification.docx), [08_Order_Lifecycle_and_State_Model.docx](08_Order_Lifecycle_and_State_Model.docx) | Bypass cross-merchant hold when `MerchantOrders.length === 1`; support single-merchant fast transitions |
| Kitchen, Dispatch, Payments | [09](09_Kitchen_Orchestration_and_Readiness_Scheduling.docx), [10](10_Dispatch_Routing_and_Recovery_Specification.docx), [11](11_Payments_and_Financial_Operations.docx) | Coupon discount attribution (platform vs. merchant), rider tips, COD rules, settlement ledger |
| Security, QA, Ops, Research | [12](12_Security_Privacy_and_Trust_Specification.docx), [13](13_Quality_Assurance_and_Test_Strategy.docx), [14](14_Deployment_Observability_and_Operations.docx), [15](15_Research_Assumptions_and_Decision_Register.docx) | Contact masking (customer ↔ rider), KYC/PII protection, single-store + multi-store regression matrix |

---

## 5. Architecture & Domain Unification Rules

1. **Single Modular Monolith First:** Keep all modules (`identity`, `catalog`, `discovery`, `cart`, `pricing-promos`, `order-core`, `kitchen-orchestration`, `dispatch-routing`, `payments-ledger`, `notifications`, `ratings-support`, `ops-admin`) inside one deployable TypeScript/Node.js modular monolith (per [05_Technical_Design_and_Implementation_Guidelines.docx](05_Technical_Design_and_Implementation_Guidelines.docx)) backed by PostgreSQL + Redis/BullMQ (or equivalent durable queue).
2. **One Order Aggregate Structure (`1..N`):**
   * Never maintain separate `SingleOrder` and `MultiOrder` tables or state machines.
   * Every checkout creates `1 ParentOrder` + `1..N MerchantOrders` + `1 DeliveryPlan` (`1..N` pickup `DeliveryStops` + `1` drop-off `DeliveryStop`).
3. **Low-Signal Kitchen Compatibility:**
   * Design the Merchant UI and scheduler so **`Accepted`** and **`Ready`** are the only mandatory kitchen taps for baseline operability; optional intermediate milestones (`Prep Started`, `Near Ready`, `Packing`) improve scheduling precision without blocking fulfillment when omitted.
4. **Early Compatibility Gating:**
   * Evaluate Instant Cart pairing compatibility **before** a customer adds items from a second merchant (and re-verify at checkout), rather than letting users build a multi-merchant cart only to reject it at payment.
5. **Pre-Authorized Customer Fallback:**
   * Capture a clear customer preference at checkout for partial merchant rejection (e.g., *"Proceed with remaining merchant(s) & refund unavailable items"* vs. *"Cancel entire order"*) to avoid stalling live kitchen prep waiting on push-notification responses.

---

## 6. Immediate Pre-Implementation Deliverables

Before writing application code, convert the baseline into concrete engineering artifacts:
1. **Unified Database Schema (DDL/Prisma/Drizzle):** Covering both Swiggy-parity entities and Instant Cart orchestration/outbox tables.
2. **Core API & WebSocket Event Contracts:** OpenAPI/JSON schemas for Customer, Merchant, Rider, and Ops surfaces.
3. **Configurable Policy Register:** Seed [15_Research_Assumptions_and_Decision_Register.docx](15_Research_Assumptions_and_Decision_Register.docx) decisions (payment rails, COD policy on bundled orders, initial pairing constraints, map/payment provider choices).

