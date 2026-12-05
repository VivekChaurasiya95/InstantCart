import { StdioServerTransport } from "@modelcontextprotocol/sdk/server/stdio.js";
import { LocalMockMapsAdapter, LocalMockPaymentAdapter } from "@instantcart/adapters";
import { CartPricingService } from "@instantcart/cart-pricing";
import { CatalogService } from "@instantcart/catalog";
import { InMemoryInboxStore, InMemoryOutboxStore } from "@instantcart/db";
import { DispatchRoutingService } from "@instantcart/dispatch-routing";
import { DiscoveryService } from "@instantcart/discovery";
import { OrderCoreService } from "@instantcart/order-core";
import { InMemoryPolicyService } from "@instantcart/policy-config";
import { MerchantId, RiderId, asId } from "@instantcart/shared-kernel";
import { createInstantCartMcpServer } from "./index.js";

const policyService = new InMemoryPolicyService();
const maps = new LocalMockMapsAdapter();
const payments = new LocalMockPaymentAdapter();
const catalog = new CatalogService();
const discovery = new DiscoveryService(catalog, maps, policyService);
const cartPricing = new CartPricingService(catalog, policyService);
const orderCore = new OrderCoreService(
  cartPricing,
  catalog,
  payments,
  policyService,
  new InMemoryOutboxStore(),
  new InMemoryInboxStore()
);
const dispatch = new DispatchRoutingService(catalog, orderCore, maps);

// Seed Bengaluru restaurants for standalone MCP usage
const m1 = asId<MerchantId>("11111111-1111-1111-1111-111111111111");
const m2 = asId<MerchantId>("22222222-2222-2222-2222-222222222222");

catalog.registerMerchant(
  {
    id: m1,
    ownerUserId: "merchant-user-1",
    name: "Meghana Foods",
    slug: "meghana-foods-koramangala",
    city: "Bengaluru",
    area: "Koramangala",
    address: "5th Block, Koramangala, Bengaluru",
    lat: 12.9352,
    lng: 77.6245,
    cuisines: ["Biryani", "Andhra"],
    costForTwoMinor: 50000,
    isVegOnly: false,
    isOpen: true,
    busyPrepBoostSec: 0,
    baselinePrepSec: 900,
    avgRating: 4.6,
    totalRatingsString: "10K+ ratings"
  },
  [
    {
      id: "item-biryani-1",
      merchantId: m1,
      categoryName: "Recommended",
      name: "Meghana Special Chicken Biryani",
      description: "Signature Andhra-style boneless chicken biryani.",
      dietaryTag: "NON_VEG",
      basePriceMinor: 31000,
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
    id: m2,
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
    totalRatingsString: "5K+ ratings"
  },
  [
    {
      id: "item-dbc-1",
      merchantId: m2,
      categoryName: "Sundae Classics",
      name: "Death By Chocolate (DBC)",
      description: "Rich chocolate cake, vanilla ice cream, hot fudge, and roasted nuts.",
      dietaryTag: "VEG",
      basePriceMinor: 24000,
      packagingMinor: 1500,
      holdingPolicyClass: "PREP_SENSITIVE",
      inStock: true,
      isRecommended: true,
      variants: [],
      addonGroups: []
    }
  ]
);

dispatch.registerRider({
  id: asId<RiderId>("99999999-9999-9999-9999-999999999999"),
  name: "Ravi Kumar",
  isOnline: true,
  lat: 12.934,
  lng: 77.622,
  lastLocationAt: new Date().toISOString()
});

const server = createInstantCartMcpServer({ catalog, discovery, cartPricing, orderCore, dispatch });
const transport = new StdioServerTransport();
await server.connect(transport);

