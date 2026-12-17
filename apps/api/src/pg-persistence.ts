import { Pool, withTransaction } from "@instantcart/db";
import { CatalogItem, CatalogService, Merchant } from "@instantcart/catalog";
import { DispatchRoutingService } from "@instantcart/dispatch-routing";
import { IdentityService } from "@instantcart/identity";
import { MerchantId, RiderId, asId } from "@instantcart/shared-kernel";
import { SEED_MERCHANT_1_ID, SEED_MERCHANT_2_ID, SEED_RIDER_1_ID, SEED_RIDER_2_ID } from "./seed.js";

/**
 * PostgreSQL persistence & hydration layer for live server runs.
 * Keeps in-memory Vitest E2E suites fast and isolated while giving the live app
 * real PostgreSQL + PostGIS durability when DATABASE_URL is reachable.
 */
export class PostgresSync {
  constructor(private readonly pool: Pool) { }

  async ensureSeeded(): Promise<void> {
    await withTransaction(this.pool, async (db) => {
      // 1. Seed core actor users
      await db.query(
        `INSERT INTO users (id, phone, full_name)
         VALUES
           ('10000000-0000-0000-0000-000000000001', '9000000001', 'Meghana Foods Partner'),
           ('99999999-9999-9999-9999-999999999999', '9000000002', 'Ravi Kumar'),
           ('88888888-8888-8888-8888-888888888888', '9000000004', 'Suresh Babu'),
           ('10000000-0000-0000-0000-000000000003', '9000000003', 'Ops Admin')
         ON CONFLICT (phone) DO NOTHING`
      );

      await db.query(
        `INSERT INTO user_roles (user_id, role)
         VALUES
           ('10000000-0000-0000-0000-000000000001', 'MERCHANT'),
           ('99999999-9999-9999-9999-999999999999', 'RIDER'),
           ('88888888-8888-8888-8888-888888888888', 'RIDER'),
           ('10000000-0000-0000-0000-000000000003', 'OPS')
         ON CONFLICT DO NOTHING`
      );

      // 2. Seed Merchants
      await db.query(
        `INSERT INTO merchants (id, owner_user_id, name, slug, city, area, address, lat, lng, is_veg_only, is_open, baseline_prep_sec, avg_rating, total_ratings)
         VALUES
           ($1, '10000000-0000-0000-0000-000000000001', 'Meghana Foods', 'meghana-foods-koramangala', 'Bengaluru', 'Koramangala', '5th Block, Koramangala, Bengaluru', 12.9352, 77.6245, false, true, 900, 4.60, 10000),
           ($2, '10000000-0000-0000-0000-000000000001', 'Corner House Ice Cream', 'corner-house-koramangala', 'Bengaluru', 'Koramangala', '7th Block, Koramangala, Bengaluru', 12.9365, 77.6190, true, true, 300, 4.80, 5000)
         ON CONFLICT (id) DO NOTHING`,
        [SEED_MERCHANT_1_ID, SEED_MERCHANT_2_ID]
      );

      // 3. Seed Riders
      await db.query(
        `INSERT INTO riders (id, user_id, status, current_lat, current_lng, last_location_at)
         VALUES
           ($1, $1, 'ONLINE', 12.9340, 77.6220, NOW()),
           ($2, $2, 'ONLINE', 12.9370, 77.6210, NOW())
         ON CONFLICT (id) DO NOTHING`,
        [SEED_RIDER_1_ID, SEED_RIDER_2_ID]
      );
    });
  }

  async upsertUser(user: {
    id: string;
    phone: string;
    email?: string;
    fullName: string;
    roles: readonly string[];
  }): Promise<void> {
    const phoneOrNull = user.phone?.trim() ? user.phone.trim() : null;
    const emailOrNull = user.email?.trim() ? user.email.trim().toLowerCase() : null;
    let actualUserId = user.id;

    if (phoneOrNull) {
      await this.pool.query(
        `INSERT INTO users (id, phone, email, full_name) VALUES ($1, $2, $3, $4)
         ON CONFLICT (phone) DO UPDATE SET
           email = COALESCE(EXCLUDED.email, users.email),
           full_name = EXCLUDED.full_name,
           updated_at = NOW()`,
        [user.id, phoneOrNull, emailOrNull, user.fullName]
      );
      const existing = await this.pool.query<{ id: string }>(`SELECT id FROM users WHERE phone = $1`, [
        phoneOrNull
      ]);
      actualUserId = existing.rows[0]?.id ?? user.id;
    } else if (emailOrNull) {
      await this.pool.query(
        `INSERT INTO users (id, phone, email, full_name) VALUES ($1, NULL, $2, $3)
         ON CONFLICT (email) DO UPDATE SET
           full_name = EXCLUDED.full_name,
           updated_at = NOW()`,
        [user.id, emailOrNull, user.fullName]
      );
      const existing = await this.pool.query<{ id: string }>(`SELECT id FROM users WHERE email = $1`, [
        emailOrNull
      ]);
      actualUserId = existing.rows[0]?.id ?? user.id;
    }

    for (const role of user.roles) {
      await this.pool.query(
        `INSERT INTO user_roles (user_id, role) VALUES ($1, $2) ON CONFLICT DO NOTHING`,
        [actualUserId, role]
      );
    }
  }

  async findUserByPhone(phone: string): Promise<{ id: string; phone: string; fullName: string; roles: string[] } | null> {
    const res = await this.pool.query<{ id: string; phone: string; full_name: string }>(
      `SELECT id, phone, full_name FROM users WHERE phone = $1`,
      [phone]
    );
    const row = res.rows[0];
    if (!row) return null;
    const rolesRes = await this.pool.query<{ role: string }>(
      `SELECT role FROM user_roles WHERE user_id = $1`,
      [row.id]
    );
    return {
      id: row.id,
      phone: row.phone,
      fullName: row.full_name ?? "Swiggy User",
      roles: rolesRes.rows.map((r) => r.role)
    };
  }

  async saveAddress(addr: {
    id: string;
    customerId: string;
    label: string;
    formattedAddress: string;
    lat: number;
    lng: number;
    instructions?: string;
    isDefault: boolean;
  }): Promise<void> {
    await this.pool.query(
      `INSERT INTO customer_addresses (id, customer_id, label, formatted_address, lat, lng, instructions, is_default)
       VALUES ($1, $2, $3, $4, $5, $6, $7, $8)
       ON CONFLICT (id) DO NOTHING`,
      [addr.id, addr.customerId, addr.label, addr.formattedAddress, addr.lat, addr.lng, addr.instructions ?? null, addr.isDefault]
    );
  }

  async saveParentOrder(order: {
    id: string;
    customerId: string;
    deliveryAddressSnapshot: Record<string, unknown>;
    status: string;
    fallbackPreference: string;
    totalAmountMinor: number;
    currency: string;
    version: number;
    merchantOrders: ReadonlyArray<{
      id: string;
      merchantId: string;
      status: string;
      subtotalMinor: number;
      estimatedPrepSec: number;
      version: number;
      items: ReadonlyArray<{
        id: string;
        catalogItemId: string;
        title: string;
        quantity: number;
        unitPriceMinor: number;
        totalMinor: number;
      }>;
    }>;
    paymentIntent: {
      id: string;
      provider: string;
      providerRef: string;
      methodType: string;
      status: string;
      amountMinor: number;
      currency: string;
      version: number;
    };
  }): Promise<void> {
    await withTransaction(this.pool, async (db) => {
      await db.query(
        `INSERT INTO parent_orders (id, customer_id, delivery_address_snapshot_json, status, fallback_preference, total_amount_minor, currency, version)
         VALUES ($1, $2, $3, $4, $5, $6, $7, $8)
         ON CONFLICT (id) DO UPDATE SET status = EXCLUDED.status, version = EXCLUDED.version, updated_at = NOW()`,
        [
          order.id,
          order.customerId,
          JSON.stringify(order.deliveryAddressSnapshot),
          order.status,
          order.fallbackPreference,
          order.totalAmountMinor,
          order.currency,
          order.version
        ]
      );

      for (const mo of order.merchantOrders) {
        await db.query(
          `INSERT INTO merchant_orders (id, parent_order_id, merchant_id, status, subtotal_minor, estimated_prep_sec, version)
           VALUES ($1, $2, $3, $4, $5, $6, $7)
           ON CONFLICT (id) DO UPDATE SET status = EXCLUDED.status, version = EXCLUDED.version, updated_at = NOW()`,
          [mo.id, order.id, mo.merchantId, mo.status, mo.subtotalMinor, mo.estimatedPrepSec, mo.version]
        );
      }

      const pi = order.paymentIntent;
      await db.query(
        `INSERT INTO payment_intents (id, parent_order_id, provider, provider_ref, method_type, status, authorized_minor, captured_minor, currency, version)
         VALUES ($1, $2, $3, $4, $5, $6, $7, $8, $9, $10)
         ON CONFLICT (id) DO UPDATE SET status = EXCLUDED.status, version = EXCLUDED.version, updated_at = NOW()`,
        [
          pi.id,
          order.id,
          pi.provider,
          pi.providerRef,
          pi.methodType,
          pi.status,
          pi.amountMinor,
          pi.status === "CAPTURED" ? pi.amountMinor : 0,
          pi.currency,
          pi.version
        ]
      );
    });
  }

  async updateMerchantState(merchantId: string, isOpen: boolean, busyPrepBoostSec: number): Promise<void> {
    await this.pool.query(
      `UPDATE merchants SET is_open = $2, busy_prep_boost_sec = $3 WHERE id = $1`,
      [merchantId, isOpen, busyPrepBoostSec]
    );
  }

  async saveCompletedRide(
    plan: {
      readonly id: string;
      readonly parentOrderId: string;
      readonly estimatedTotalSec: number;
      readonly estimatedDistanceMeters: number;
      readonly stops: ReadonlyArray<{
        readonly id: string;
        readonly sequenceIndex: number;
        readonly stopType: "PICKUP" | "DROP";
        readonly merchantOrderId?: string;
        readonly label: string;
        readonly lat: number;
        readonly lng: number;
        readonly status: string;
      }>;
    },
    assignment: {
      readonly id: string;
      readonly deliveryPlanId: string;
      readonly riderId: string;
      readonly status: string;
      readonly offeredAt: string;
      readonly acceptedAt?: string;
      readonly completedAt?: string;
      readonly endReason?: string;
    }
  ): Promise<void> {
    await withTransaction(this.pool, async (db) => {
      await db.query(
        `INSERT INTO delivery_plans (id, parent_order_id, plan_version, status, estimated_total_sec, estimated_distance_m)
         VALUES ($1, $2, 1, $3, $4, $5)
         ON CONFLICT (id) DO UPDATE SET status = EXCLUDED.status`,
        [plan.id, plan.parentOrderId, assignment.status, plan.estimatedTotalSec, plan.estimatedDistanceMeters]
      );

      for (const stop of plan.stops) {
        await db.query(
          `INSERT INTO delivery_stops (id, delivery_plan_id, sequence_index, stop_type, merchant_order_id, address_snapshot_json, status, completed_at)
           VALUES ($1, $2, $3, $4, $5, $6, $7, CASE WHEN $7 = 'COMPLETED' THEN NOW() ELSE NULL END)
           ON CONFLICT (id) DO UPDATE SET status = EXCLUDED.status, completed_at = EXCLUDED.completed_at`,
          [
            stop.id,
            plan.id,
            stop.sequenceIndex,
            stop.stopType,
            stop.merchantOrderId ?? null,
            JSON.stringify({ label: stop.label, lat: stop.lat, lng: stop.lng }),
            stop.status
          ]
        );
      }

      await db.query(
        `INSERT INTO assignments (id, delivery_plan_id, rider_id, status, offered_at, accepted_at, ended_at, end_reason)
         VALUES ($1, $2, $3, $4, $5, $6, $7, $8)
         ON CONFLICT (id) DO UPDATE SET status = EXCLUDED.status, accepted_at = EXCLUDED.accepted_at, ended_at = EXCLUDED.ended_at, end_reason = EXCLUDED.end_reason`,
        [
          assignment.id,
          assignment.deliveryPlanId,
          assignment.riderId,
          assignment.status,
          assignment.offeredAt,
          assignment.acceptedAt ?? null,
          assignment.completedAt ?? null,
          assignment.endReason ?? null
        ]
      );
    });
  }

  async hydrateMerchants(catalog: CatalogService): Promise<void> {
    const res = await this.pool.query<{
      id: string;
      owner_user_id: string;
      name: string;
      slug: string;
      city: string;
      area: string;
      address: string;
      lat: number;
      lng: number;
      is_veg_only: boolean;
      is_open: boolean;
      busy_prep_boost_sec: number;
      baseline_prep_sec: number;
      avg_rating: string;
      total_ratings: number;
    }>(`SELECT * FROM merchants`);

    for (const row of res.rows) {
      const mId = asId<MerchantId>(row.id);
      // Preserve seeded catalog items if already registered, updating live DB state
      try {
        const existing = catalog.getMerchant(mId);
        existing.isOpen = row.is_open;
        existing.busyPrepBoostSec = row.busy_prep_boost_sec;
      } catch {
        const m: Merchant = {
          id: mId,
          ownerUserId: row.owner_user_id,
          name: row.name,
          slug: row.slug,
          city: row.city,
          area: row.area,
          address: row.address,
          lat: row.lat,
          lng: row.lng,
          cuisines: ["Indian"],
          costForTwoMinor: 40000,
          isVegOnly: row.is_veg_only,
          isOpen: row.is_open,
          busyPrepBoostSec: row.busy_prep_boost_sec,
          baselinePrepSec: row.baseline_prep_sec,
          avgRating: Number(row.avg_rating),
          totalRatingsString: `${row.total_ratings}+ ratings`
        };
        const items: CatalogItem[] = [];
        catalog.registerMerchant(m, items);
      }
    }
  }
}

