import { CatalogService } from "@instantcart/catalog";
import { DispatchRoutingService } from "@instantcart/dispatch-routing";
import { IdentityService } from "@instantcart/identity";
import { MerchantId, RiderId, asId } from "@instantcart/shared-kernel";

export const SEED_MERCHANT_1_ID = asId<MerchantId>("11111111-1111-1111-1111-111111111111");
export const SEED_MERCHANT_2_ID = asId<MerchantId>("22222222-2222-2222-2222-222222222222");
export const SEED_RIDER_1_ID = asId<RiderId>("99999999-9999-9999-9999-999999999999");
export const SEED_RIDER_2_ID = asId<RiderId>("88888888-8888-8888-8888-888888888888");

export function seedDemoData(
  identity: IdentityService,
  catalog: CatalogService,
  dispatch: DispatchRoutingService
): void {
  // Seed Merchant, Rider, and Ops users
  identity.seedUser({
    id: "merchant-user-1",
    phone: "9000000001",
    fullName: "Meghana Foods Partner",
    roles: ["MERCHANT"]
  });
  identity.seedUser({
    id: SEED_RIDER_1_ID,
    phone: "9000000002",
    fullName: "Ravi Kumar (Rider)",
    roles: ["RIDER"]
  });
  identity.seedUser({
    id: "ops-user-1",
    phone: "9000000003",
    fullName: "Ops Admin",
    roles: ["OPS", "ADMIN"]
  });

  // Seed 2 Bengaluru restaurants (Koramangala / Indiranagar)
  catalog.registerMerchant(
    {
      id: SEED_MERCHANT_1_ID,
      ownerUserId: "merchant-user-1",
      name: "Meghana Foods",
      slug: "meghana-foods-koramangala",
      city: "Bengaluru",
      area: "Koramangala",
      address: "5th Block, Koramangala, Bengaluru",
      lat: 12.9352,
      lng: 77.6245,
      cuisines: ["Biryani", "Andhra", "South Indian"],
      costForTwoMinor: 50000,
      isVegOnly: false,
      isOpen: true,
      busyPrepBoostSec: 0,
      baselinePrepSec: 900,
      avgRating: 4.6,
      totalRatingsString: "10K+ ratings",
      offerBadgeText: "50% OFF UPTO ₹100"
    },
    [
      {
        id: "item-biryani-1",
        merchantId: SEED_MERCHANT_1_ID,
        categoryName: "Recommended",
        name: "Meghana Special Chicken Biryani",
        description: "Signature Andhra-style boneless chicken biryani served with raita & salan.",
        dietaryTag: "NON_VEG",
        basePriceMinor: 31000,
        packagingMinor: 2000,
        holdingPolicyClass: "HIGH_HOLD",
        inStock: true,
        isRecommended: true,
        isBestseller: true,
        rating: 4.7,
        ratingCount: "2.4K",
        variants: [
          { id: "var-reg", groupName: "Portion", name: "Regular (Serves 1)", priceDeltaMinor: 0, isDefault: true, inStock: true },
          { id: "var-jumbo", groupName: "Portion", name: "Jumbo (Serves 2)", priceDeltaMinor: 19000, isDefault: false, inStock: true }
        ],
        addonGroups: [
          {
            id: "grp-sides",
            name: "Accompaniments",
            minAddons: 0,
            maxAddons: 2,
            maxFreeAddons: 0,
            options: [
              { id: "add-raita", name: "Extra Onion Raita", priceMinor: 2500, dietaryTag: "VEG", inStock: true },
              { id: "add-egg", name: "Boiled Egg", priceMinor: 2000, dietaryTag: "EGG", inStock: true }
            ]
          }
        ]
      },
      {
        id: "item-paneer-1",
        merchantId: SEED_MERCHANT_1_ID,
        categoryName: "Veg Main Course",
        name: "Paneer 65 Biryani",
        description: "Crispy spiced paneer cubes layered with aromatic basmati rice.",
        dietaryTag: "VEG",
        basePriceMinor: 28000,
        packagingMinor: 2000,
        holdingPolicyClass: "HIGH_HOLD",
        inStock: true,
        isRecommended: true,
        variants: [],
        addonGroups: []
      }
    ]
  );

  catalog.registerMerchant(
    {
      id: SEED_MERCHANT_2_ID,
      ownerUserId: "merchant-user-1",
      name: "Corner House Ice Cream",
      slug: "corner-house-koramangala",
      city: "Bengaluru",
      area: "Koramangala",
      address: "7th Block, Koramangala, Bengaluru",
      lat: 12.9365,
      lng: 77.619,
      cuisines: ["Desserts", "Ice Cream"],
      costForTwoMinor: 35000,
      isVegOnly: true,
      isOpen: true,
      busyPrepBoostSec: 0,
      baselinePrepSec: 300,
      avgRating: 4.8,
      totalRatingsString: "5K+ ratings",
      offerBadgeText: "FLAT ₹100 OFF"
    },
    [
      {
        id: "item-dbc-1",
        merchantId: SEED_MERCHANT_2_ID,
        categoryName: "Sundae Classics",
        name: "Death By Chocolate (DBC)",
        description: "Rich chocolate cake, vanilla ice cream, hot fudge, and roasted nuts.",
        dietaryTag: "VEG",
        basePriceMinor: 24000,
        packagingMinor: 1500,
        holdingPolicyClass: "PREP_SENSITIVE",
        inStock: true,
        isRecommended: true,
        isBestseller: true,
        variants: [],
        addonGroups: []
      }
    ]
  );

  // Seed online rider nearby Koramangala
  dispatch.registerRider({
    id: SEED_RIDER_1_ID,
    name: "Ravi Kumar",
    isOnline: true,
    lat: 12.934,
    lng: 77.622,
    lastLocationAt: new Date().toISOString()
  });
  dispatch.registerRider({
    id: SEED_RIDER_2_ID,
    name: "Suresh Babu",
    isOnline: true,
    lat: 12.937,
    lng: 77.621,
    lastLocationAt: new Date().toISOString()
  });
}

