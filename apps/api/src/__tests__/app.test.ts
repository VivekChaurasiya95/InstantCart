import { describe, expect, it } from "vitest";
import { buildApp } from "../app.js";

describe("API shell", () => {
  it("responds on /health and /v1/policies with correlation header", async () => {
    const app = buildApp();
    const healthRes = await app.inject({ method: "GET", url: "/health" });
    expect(healthRes.statusCode).toBe(200);
    expect(healthRes.headers["x-correlation-id"]).toBeTruthy();

    const policyRes = await app.inject({ method: "GET", url: "/v1/policies" });
    expect(policyRes.statusCode).toBe(200);
    const body = policyRes.json();
    expect(body.policies["instantcart.max_merchants_per_order"]).toBe(2);
    await app.close();
  });

  it("authenticates CUSTOMER, MERCHANT, and RIDER via /v1/auth/firebase and wires /v1/auth/me + /v1/rider/me", async () => {
    const app = buildApp({
      firebaseVerifier: async (idToken) => {
        if (idToken === "fb-customer-google") {
          return {
            uid: "fb-cust-1",
            email: "cust@example.com",
            name: "Customer Google",
            signInProvider: "google.com"
          };
        }
        if (idToken === "fb-merchant-phone") {
          return {
            uid: "fb-merch-1",
            phoneNumber: "+919822233344",
            signInProvider: "phone"
          };
        }
        return {
          uid: "fb-rider-1",
          email: "rider@example.com",
          name: "Rider Google",
          signInProvider: "google.com"
        };
      }
    });

    const custRes = await app.inject({
      method: "POST",
      url: "/v1/auth/firebase",
      payload: { idToken: "fb-customer-google", appRole: "CUSTOMER" }
    });
    expect(custRes.statusCode).toBe(200);
    expect(custRes.json().user.roles).toContain("CUSTOMER");

    const meRes = await app.inject({
      method: "GET",
      url: "/v1/auth/me",
      headers: { authorization: `Bearer ${custRes.json().token}` }
    });
    expect(meRes.statusCode).toBe(200);
    expect(meRes.json().user.email).toBe("cust@example.com");

    const merchRes = await app.inject({
      method: "POST",
      url: "/v1/auth/firebase",
      payload: { idToken: "fb-merchant-phone", appRole: "MERCHANT" }
    });
    expect(merchRes.statusCode).toBe(200);
    expect(merchRes.json().user.roles).toContain("MERCHANT");

    const riderRes = await app.inject({
      method: "POST",
      url: "/v1/auth/firebase",
      payload: { idToken: "fb-rider-google", appRole: "RIDER" }
    });
    expect(riderRes.statusCode).toBe(200);
    expect(riderRes.json().user.roles).toContain("RIDER");

    const riderMeRes = await app.inject({
      method: "GET",
      url: "/v1/rider/me",
      headers: { authorization: `Bearer ${riderRes.json().token}` }
    });
    expect(riderMeRes.statusCode).toBe(200);
    expect(riderMeRes.json().rider.name).toBe("Rider Google");

    await app.close();
  });

  it("allows merchants to register a restaurant and add dishes with price, category, image, and dietary tag", async () => {
    const app = buildApp({
      firebaseVerifier: async () => ({
        uid: "fb-merch-owner-1",
        email: "owner@spicegarden.in",
        name: "Spice Garden Owner",
        signInProvider: "google.com"
      })
    });

    const authRes = await app.inject({
      method: "POST",
      url: "/v1/auth/firebase",
      payload: { idToken: "owner-token", appRole: "MERCHANT" }
    });
    expect(authRes.statusCode).toBe(200);
    const merchantHeaders = { authorization: `Bearer ${authRes.json().token}` };

    const storeRes = await app.inject({
      method: "POST",
      url: "/v1/merchant/stores",
      headers: merchantHeaders,
      payload: {
        name: "Spice Garden Kitchen",
        area: "Koramangala",
        city: "Bengaluru",
        address: "100 Ft Rd, Koramangala",
        cuisines: ["North Indian", "Biryani"],
        costForTwoRupees: 500,
        baselinePrepMinutes: 20,
        isVegOnly: false,
        offerBadgeText: "20% OFF"
      }
    });
    expect(storeRes.statusCode).toBe(201);
    const storeId = storeRes.json().merchant.id as string;

    const dishRes = await app.inject({
      method: "POST",
      url: `/v1/merchant/stores/${storeId}/items`,
      headers: merchantHeaders,
      payload: {
        name: "Paneer Tikka Masala",
        description: "Char-grilled paneer in rich makhani gravy",
        categoryName: "Main Course",
        priceRupees: 280,
        packagingRupees: 20,
        dietaryTag: "VEG",
        imageUrl: "https://example.com/paneer.jpg",
        isBestseller: true,
        variants: [
          { groupName: "Portion", name: "Regular", priceDeltaRupees: 0, isDefault: true },
          { groupName: "Portion", name: "Full", priceDeltaRupees: 120, isDefault: false }
        ]
      }
    });
    expect(dishRes.statusCode).toBe(201);
    expect(dishRes.json().item.basePriceMinor).toBe(28000);
    expect(dishRes.json().item.imageUrl).toBe("https://example.com/paneer.jpg");
    expect(dishRes.json().item.dietaryTag).toBe("VEG");

    // Verify new restaurant & dish appear in customer discovery
    const menuRes = await app.inject({
      method: "GET",
      url: `/v1/merchants/${storeId}/menu?lat=12.9352&lng=77.6245`
    });
    expect(menuRes.statusCode).toBe(200);
    expect(menuRes.json().restaurant.name).toBe("Spice Garden Kitchen");
    expect(menuRes.json().categories[0].categoryName).toBe("Main Course");
    expect(menuRes.json().categories[0].items[0].imageUrl).toBe("https://example.com/paneer.jpg");

    await app.close();
  });

  it("isolates merchant accounts to their own restaurants/orders, supports CRUD + rider assignment, and unlocks hidden admin panel with CART123", async () => {
    const app = buildApp({
      firebaseVerifier: async (token) => {
        if (token === "merch-a") {
          return { uid: "uid-a", email: "a@rest.in", name: "Owner A", signInProvider: "google.com" };
        }
        if (token === "merch-b") {
          return { uid: "uid-b", email: "b@rest.in", name: "Owner B", signInProvider: "google.com" };
        }
        return { uid: "uid-cust", email: "c@cust.in", name: "Cust C", signInProvider: "google.com" };
      }
    });

    const authA = await app.inject({ method: "POST", url: "/v1/auth/firebase", payload: { idToken: "merch-a", appRole: "MERCHANT" } });
    const authB = await app.inject({ method: "POST", url: "/v1/auth/firebase", payload: { idToken: "merch-b", appRole: "MERCHANT" } });
    const authC = await app.inject({ method: "POST", url: "/v1/auth/firebase", payload: { idToken: "cust-c", appRole: "CUSTOMER" } });

    const headersA = { authorization: `Bearer ${authA.json().token}` };
    const headersB = { authorization: `Bearer ${authB.json().token}` };
    const headersC = { authorization: `Bearer ${authC.json().token}` };

    // Owner A registers a restaurant and adds a dish
    const storeARes = await app.inject({
      method: "POST",
      url: "/v1/merchant/stores",
      headers: headersA,
      payload: { name: "Owner A Bistro", area: "Koramangala", address: "1st Cross", cuisines: ["Cafe"], costForTwoRupees: 300, baselinePrepMinutes: 10, isVegOnly: true }
    });
    const storeAId = storeARes.json().merchant.id as string;

    const dishARes = await app.inject({
      method: "POST",
      url: `/v1/merchant/stores/${storeAId}/items`,
      headers: headersA,
      payload: { name: "Masala Chai", categoryName: "Beverages", priceRupees: 80, dietaryTag: "VEG" }
    });
    const dishAId = dishARes.json().item.id as string;

    // Owner A updates dish price
    const patchDishRes = await app.inject({
      method: "PATCH",
      url: `/v1/merchant/stores/${storeAId}/items/${dishAId}`,
      headers: headersA,
      payload: { priceRupees: 95 }
    });
    expect(patchDishRes.statusCode).toBe(200);
    expect(patchDishRes.json().item.basePriceMinor).toBe(9500);

    // Owner B only sees 0 stores (not Owner A's store) and gets 403 trying to edit Owner A's store
    const catB = await app.inject({ method: "GET", url: "/v1/merchant/catalog", headers: headersB });
    expect(catB.json().merchants).toHaveLength(0);

    const forbidRes = await app.inject({
      method: "PATCH",
      url: `/v1/merchant/stores/${storeAId}`,
      headers: headersB,
      payload: { name: "Hacked" }
    });
    expect(forbidRes.statusCode).toBe(403);

    // Customer C places an order at Owner A Bistro
    await app.inject({
      method: "POST",
      url: "/v1/cart/items",
      headers: headersC,
      payload: { catalogItemId: dishAId, quantity: 2 }
    });
    const checkoutRes = await app.inject({
      method: "POST",
      url: "/v1/orders/checkout",
      headers: { ...headersC, "idempotency-key": "test-sync-1" },
      payload: { paymentMethod: "COD", deliveryAddress: { formattedAddress: "Koramangala 4th Block", lat: 12.935, lng: 77.624 } }
    });
    expect(checkoutRes.statusCode).toBe(201);
    const parentOrderId = checkoutRes.json().order.id as string;
    const merchantOrderId = checkoutRes.json().order.merchantOrders[0].id as string;

    // Owner A sees the order, Owner B does NOT
    const ordersA = await app.inject({ method: "GET", url: "/v1/merchant/orders", headers: headersA });
    const ordersB = await app.inject({ method: "GET", url: "/v1/merchant/orders", headers: headersB });
    expect(ordersA.json().orders).toHaveLength(1);
    expect(ordersB.json().orders).toHaveLength(0);

    // Owner A accepts, prepares, marks ready, and assigns a rider
    await app.inject({ method: "POST", url: `/v1/merchant/orders/${parentOrderId}/${merchantOrderId}/accept`, headers: headersA });
    await app.inject({ method: "POST", url: `/v1/merchant/orders/${parentOrderId}/${merchantOrderId}/status`, headers: headersA, payload: { status: "PREPARING" } });
    await app.inject({ method: "POST", url: `/v1/merchant/orders/${parentOrderId}/${merchantOrderId}/status`, headers: headersA, payload: { status: "READY_FOR_PICKUP" } });

    const assignRes = await app.inject({
      method: "POST",
      url: `/v1/merchant/orders/${parentOrderId}/assign-rider`,
      headers: headersA,
      payload: {}
    });
    expect(assignRes.statusCode).toBe(200);
    expect(assignRes.json().assignment.riderId).toBeTruthy();

    // Hidden Admin unlock: rejects wrong password, accepts CART123
    const badUnlock = await app.inject({ method: "POST", url: "/v1/admin/unlock", payload: { password: "WRONG" } });
    expect(badUnlock.statusCode).toBe(401);

    const okUnlock = await app.inject({ method: "POST", url: "/v1/admin/unlock", payload: { password: "CART123" } });
    expect(okUnlock.statusCode).toBe(200);
    const adminToken = okUnlock.json().token as string;

    const overviewRes = await app.inject({
      method: "GET",
      url: "/v1/admin/overview",
      headers: { authorization: `Bearer ${adminToken}` }
    });
    expect(overviewRes.statusCode).toBe(200);
    expect(overviewRes.json().stats.totalUsers).toBeGreaterThanOrEqual(3);
    expect(overviewRes.json().merchants.some((m: { id: string }) => m.id === storeAId)).toBe(true);
    expect(overviewRes.json().orders.some((o: { id: string }) => o.id === parentOrderId)).toBe(true);

    // Admin can create a user, register a rider, register a restaurant, add a dish, place an order, and drive rider delivery
    const adminUserRes = await app.inject({
      method: "POST",
      url: "/v1/admin/users",
      headers: { authorization: `Bearer ${adminToken}` },
      payload: { fullName: "Admin Created Customer", phone: "9877766655", roles: ["CUSTOMER"] }
    });
    expect(adminUserRes.statusCode).toBe(201);
    const createdCustId = adminUserRes.json().user.id as string;

    const adminRiderRes = await app.inject({
      method: "POST",
      url: "/v1/admin/riders",
      headers: { authorization: `Bearer ${adminToken}` },
      payload: { name: "Vikram Rider", phone: "9877766644" }
    });
    expect(adminRiderRes.statusCode).toBe(201);
    const createdRiderId = adminRiderRes.json().rider.id as string;

    const adminOrderRes = await app.inject({
      method: "POST",
      url: "/v1/admin/orders",
      headers: { authorization: `Bearer ${adminToken}` },
      payload: {
        customerId: createdCustId,
        items: [{ catalogItemId: dishAId, quantity: 1 }],
        paymentMethod: "COD",
        formattedAddress: "Indiranagar 100ft Rd"
      }
    });
    expect(adminOrderRes.statusCode).toBe(201);
    const adminParentOrderId = adminOrderRes.json().order.id as string;

    const adminAssignRes = await app.inject({
      method: "POST",
      url: `/v1/merchant/orders/${adminParentOrderId}/assign-rider`,
      headers: { authorization: `Bearer ${adminToken}` },
      payload: { riderId: createdRiderId }
    });
    expect(adminAssignRes.statusCode).toBe(200);

    const pickupAction = await app.inject({
      method: "POST",
      url: `/v1/admin/orders/${adminParentOrderId}/rider-action`,
      headers: { authorization: `Bearer ${adminToken}` },
      payload: { action: "PICKUP" }
    });
    expect(pickupAction.statusCode).toBe(200);

    const deliverAction = await app.inject({
      method: "POST",
      url: `/v1/admin/orders/${adminParentOrderId}/rider-action`,
      headers: { authorization: `Bearer ${adminToken}` },
      payload: { action: "DELIVER" }
    });
    expect(deliverAction.statusCode).toBe(200);
    expect(deliverAction.json().settlement.payouts.length).toBeGreaterThanOrEqual(1);

    await app.close();
  });
});

