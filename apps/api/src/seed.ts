import { CatalogService } from "@instantcart/catalog";
import { DispatchRoutingService } from "@instantcart/dispatch-routing";
import { IdentityService } from "@instantcart/identity";
import { MerchantId, RiderId, asId } from "@instantcart/shared-kernel";

export const SEED_MERCHANT_1_ID = asId<MerchantId>("11111111-1111-1111-1111-111111111111");
export const SEED_MERCHANT_2_ID = asId<MerchantId>("22222222-2222-2222-2222-222222222222");
export const SEED_MERCHANT_3_ID = asId<MerchantId>("33333333-3333-3333-3333-333333333333");
export const SEED_MERCHANT_4_ID = asId<MerchantId>("44444444-4444-4444-4444-444444444444");
export const SEED_MERCHANT_5_ID = asId<MerchantId>("55555555-5555-5555-5555-555555555555");
export const SEED_MERCHANT_6_ID = asId<MerchantId>("66666666-6666-6666-6666-666666666666");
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
    id: SEED_RIDER_2_ID,
    phone: "9000000004",
    fullName: "Suresh Babu (Rider)",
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
      },
      {
        id: "item-brownie-1",
        merchantId: SEED_MERCHANT_2_ID,
        categoryName: "Sundae Classics",
        name: "Hot Chocolate Fudge",
        description: "Warm fudge poured over vanilla scoop with roasted cashews.",
        dietaryTag: "VEG",
        basePriceMinor: 21000,
        packagingMinor: 1500,
        holdingPolicyClass: "PREP_SENSITIVE",
        inStock: true,
        isRecommended: false,
        variants: [],
        addonGroups: []
      }
    ]
  );

  // Store 3: Truffles (Nearby ~0.4 km)
  catalog.registerMerchant(
    {
      id: SEED_MERCHANT_3_ID,
      ownerUserId: "merchant-user-1",
      name: "Truffles",
      slug: "truffles-koramangala",
      city: "Bengaluru",
      area: "Koramangala",
      address: "4th Block, Koramangala, Bengaluru",
      lat: 12.9345,
      lng: 77.6265,
      cuisines: ["Burgers", "American", "Cafe"],
      costForTwoMinor: 60000,
      isVegOnly: false,
      isOpen: true,
      busyPrepBoostSec: 0,
      baselinePrepSec: 720,
      avgRating: 4.7,
      totalRatingsString: "15K+ ratings",
      offerBadgeText: "20% OFF UPTO ₹120"
    },
    [
      {
        id: "item-truffles-1",
        merchantId: SEED_MERCHANT_3_ID,
        categoryName: "Signature Burgers",
        name: "All American Cheese Burger",
        description: "Juicy grilled patty, cheddar melt, caramelized onions & fries.",
        dietaryTag: "NON_VEG",
        basePriceMinor: 29500,
        packagingMinor: 2000,
        holdingPolicyClass: "STANDARD",
        inStock: true,
        isRecommended: true,
        isBestseller: true,
        variants: [],
        addonGroups: []
      },
      {
        id: "item-truffles-2",
        merchantId: SEED_MERCHANT_3_ID,
        categoryName: "Shakes & Sides",
        name: "Ferrero Rocher Thick Shake",
        description: "Creamy hazelnut chocolate shake blended with Ferrero Rocher.",
        dietaryTag: "VEG",
        basePriceMinor: 22000,
        packagingMinor: 1500,
        holdingPolicyClass: "PREP_SENSITIVE",
        inStock: true,
        isRecommended: false,
        variants: [],
        addonGroups: []
      }
    ]
  );

  // Store 4: Third Wave Coffee (Nearby ~0.7 km)
  catalog.registerMerchant(
    {
      id: SEED_MERCHANT_4_ID,
      ownerUserId: "merchant-user-1",
      name: "Third Wave Coffee",
      slug: "third-wave-koramangala",
      city: "Bengaluru",
      area: "Koramangala",
      address: "6th Block, Koramangala, Bengaluru",
      lat: 12.9382,
      lng: 77.6218,
      cuisines: ["Coffee", "Bakery", "Beverages"],
      costForTwoMinor: 45000,
      isVegOnly: true,
      isOpen: true,
      busyPrepBoostSec: 0,
      baselinePrepSec: 360,
      avgRating: 4.5,
      totalRatingsString: "3K+ ratings",
      offerBadgeText: "FREE COOKIE ON ₹399"
    },
    [
      {
        id: "item-twc-1",
        merchantId: SEED_MERCHANT_4_ID,
        categoryName: "Specialty Coffee",
        name: "Iced Vietnamese Shakerato",
        description: "Double-shot espresso shaken with condensed milk over ice.",
        dietaryTag: "VEG",
        basePriceMinor: 21500,
        packagingMinor: 1000,
        holdingPolicyClass: "PREP_SENSITIVE",
        inStock: true,
        isRecommended: true,
        isBestseller: true,
        variants: [],
        addonGroups: []
      },
      {
        id: "item-twc-2",
        merchantId: SEED_MERCHANT_4_ID,
        categoryName: "Bakery",
        name: "Butter Croissant",
        description: "Flaky, freshly baked French-butter laminated croissant.",
        dietaryTag: "VEG",
        basePriceMinor: 16500,
        packagingMinor: 1000,
        holdingPolicyClass: "HIGH_HOLD",
        inStock: true,
        isRecommended: false,
        variants: [],
        addonGroups: []
      }
    ]
  );

  // Store 5: A2B - Adyar Ananda Bhavan (Moderate Distance ~2.2 km in HSR Layout)
  catalog.registerMerchant(
    {
      id: SEED_MERCHANT_5_ID,
      ownerUserId: "merchant-user-1",
      name: "A2B - Adyar Ananda Bhavan",
      slug: "a2b-hsr-layout",
      city: "Bengaluru",
      area: "HSR Layout",
      address: "27th Main, HSR Layout, Bengaluru",
      lat: 12.9142,
      lng: 77.6387,
      cuisines: ["South Indian", "Pure Veg", "Sweets"],
      costForTwoMinor: 35000,
      isVegOnly: true,
      isOpen: true,
      busyPrepBoostSec: 0,
      baselinePrepSec: 600,
      avgRating: 4.4,
      totalRatingsString: "8K+ ratings",
      offerBadgeText: "30% OFF UPTO ₹75"
    },
    [
      {
        id: "item-a2b-1",
        merchantId: SEED_MERCHANT_5_ID,
        categoryName: "Tiffin Classics",
        name: "Ghee Masala Dosa",
        description: "Crispy golden dosa roasted in pure ghee with spiced potato masala.",
        dietaryTag: "VEG",
        basePriceMinor: 14500,
        packagingMinor: 1500,
        holdingPolicyClass: "PREP_SENSITIVE",
        inStock: true,
        isRecommended: true,
        isBestseller: true,
        variants: [],
        addonGroups: []
      },
      {
        id: "item-a2b-2",
        merchantId: SEED_MERCHANT_5_ID,
        categoryName: "Sweets",
        name: "Mysore Pak (250g)",
        description: "Melt-in-mouth traditional gram flour and pure ghee sweet.",
        dietaryTag: "VEG",
        basePriceMinor: 22000,
        packagingMinor: 1500,
        holdingPolicyClass: "HIGH_HOLD",
        inStock: true,
        isRecommended: false,
        variants: [],
        addonGroups: []
      }
    ]
  );

  // Store 6: Leon's Burgers & Wings (Extended Range ~4.6 km in Indiranagar)
  catalog.registerMerchant(
    {
      id: SEED_MERCHANT_6_ID,
      ownerUserId: "merchant-user-1",
      name: "Leon's Burgers & Wings",
      slug: "leons-indiranagar",
      city: "Bengaluru",
      area: "Indiranagar",
      address: "100 Feet Road, Indiranagar, Bengaluru",
      lat: 12.9784,
      lng: 77.6408,
      cuisines: ["Burgers", "Wings", "Fast Food"],
      costForTwoMinor: 50000,
      isVegOnly: false,
      isOpen: true,
      busyPrepBoostSec: 120,
      baselinePrepSec: 780,
      avgRating: 4.5,
      totalRatingsString: "7K+ ratings",
      offerBadgeText: "BUY 1 GET 1 WINGS"
    },
    [
      {
        id: "item-leons-1",
        merchantId: SEED_MERCHANT_6_ID,
        categoryName: "Peri Peri Wings",
        name: "Flame Grilled Chicken Wings (6 pcs)",
        description: "Smoky peri-peri glazed wings served with garlic mayo dip.",
        dietaryTag: "NON_VEG",
        basePriceMinor: 26900,
        packagingMinor: 2000,
        holdingPolicyClass: "STANDARD",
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

