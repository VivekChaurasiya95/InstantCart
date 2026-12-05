import { describe, expect, it } from "vitest";
import { Client } from "@modelcontextprotocol/sdk/client/index.js";
import { InMemoryTransport } from "@modelcontextprotocol/sdk/inMemory.js";
import { McpServer } from "@modelcontextprotocol/sdk/server/mcp.js";
import { z } from "zod";
import {
  LocalMockMapsAdapter,
  LocalMockPaymentAdapter,
  SwiggyMcpReadOnlyImporter
} from "@instantcart/adapters";
import { CartPricingService } from "@instantcart/cart-pricing";
import { CatalogService } from "@instantcart/catalog";
import { InMemoryInboxStore, InMemoryOutboxStore } from "@instantcart/db";
import { DispatchRoutingService } from "@instantcart/dispatch-routing";
import { DiscoveryService } from "@instantcart/discovery";
import { OrderCoreService } from "@instantcart/order-core";
import { InMemoryPolicyService } from "@instantcart/policy-config";
import { MerchantId, asId } from "@instantcart/shared-kernel";
import { createInstantCartMcpServer } from "./index.js";

describe("Instant Cart MCP Server + Swiggy Read-Only MCP Importer", () => {
  it("exposes Instant Cart tools over MCP and completes a 2-merchant Instant Cart checkout", async () => {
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

    const m1 = asId<MerchantId>("11111111-1111-1111-1111-111111111111");
    const m2 = asId<MerchantId>("22222222-2222-2222-2222-222222222222");

    catalog.registerMerchant(
      {
        id: m1,
        ownerUserId: "u1",
        name: "Meghana Foods",
        slug: "meghana",
        city: "Bengaluru",
        area: "Koramangala",
        address: "5th Block",
        lat: 12.9352,
        lng: 77.6245,
        cuisines: ["Biryani"],
        costForTwoMinor: 50000,
        isVegOnly: false,
        isOpen: true,
        busyPrepBoostSec: 0,
        baselinePrepSec: 900,
        avgRating: 4.6,
        totalRatingsString: "10K+"
      },
      [
        {
          id: "item-biryani-1",
          merchantId: m1,
          categoryName: "Recommended",
          name: "Chicken Biryani",
          description: "Signature biryani",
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
        ownerUserId: "u1",
        name: "Corner House",
        slug: "corner-house",
        city: "Bengaluru",
        area: "Koramangala",
        address: "7th Block",
        lat: 12.9365,
        lng: 77.619,
        cuisines: ["Desserts"],
        costForTwoMinor: 35000,
        isVegOnly: true,
        isOpen: true,
        busyPrepBoostSec: 0,
        baselinePrepSec: 300,
        avgRating: 4.8,
        totalRatingsString: "5K+"
      },
      [
        {
          id: "item-dbc-1",
          merchantId: m2,
          categoryName: "Sundaes",
          name: "DBC",
          description: "Hot fudge sundae",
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

    const server = createInstantCartMcpServer({ catalog, discovery, cartPricing, orderCore, dispatch });
    const [clientTransport, serverTransport] = InMemoryTransport.createLinkedPair();
    const client = new Client({ name: "test-agent", version: "1.0.0" });

    await server.connect(serverTransport);
    await client.connect(clientTransport);

    const { tools } = await client.listTools();
    expect(tools.map((t) => t.name)).toContain("find_compatible_stores");

    const compatRes = await client.callTool({
      name: "find_compatible_stores",
      arguments: { primaryMerchantId: m1, lat: 12.933, lng: 77.625 }
    });
    const compatData = JSON.parse((compatRes.content as Array<{ text: string }>)[0]!.text);
    expect(compatData.stores).toHaveLength(1);
    expect(compatData.stores[0].id).toBe(m2);

    await client.callTool({
      name: "add_to_instant_cart",
      arguments: { customerId: "cust-mcp-1", catalogItemId: "item-biryani-1", quantity: 1 }
    });
    await client.callTool({
      name: "add_to_instant_cart",
      arguments: { customerId: "cust-mcp-1", catalogItemId: "item-dbc-1", quantity: 1, allowMultiMerchant: true }
    });

    const chkRes = await client.callTool({
      name: "checkout_instant_cart",
      arguments: { customerId: "cust-mcp-1", paymentMethod: "UPI" }
    });
    const chkData = JSON.parse((chkRes.content as Array<{ text: string }>)[0]!.text);
    expect(chkData.order.merchantOrders).toHaveLength(2);

    const trackRes = await client.callTool({
      name: "track_order",
      arguments: { parentOrderId: chkData.order.id }
    });
    const trackData = JSON.parse((trackRes.content as Array<{ text: string }>)[0]!.text);
    expect(trackData.order.id).toBe(chkData.order.id);

    await client.close();
    await server.close();
  });

  it("blocks non-read-only tools on SwiggyMcpReadOnlyImporter and parses search_restaurants", async () => {
    const mockSwiggy = new McpServer({ name: "mock-swiggy", version: "1.0.0" });
    mockSwiggy.tool(
      "search_restaurants",
      "Mock Swiggy search",
      { addressId: z.string(), query: z.string() },
      async () => ({
        content: [
          {
            type: "text",
            text: JSON.stringify({
              restaurants: [
                { id: "sw_101", name: "Truffles", area: "Koramangala", cuisines: ["Burgers"], avgRating: 4.5, costForTwo: 600 }
              ]
            })
          }
        ]
      })
    );

    const [clientTransport, serverTransport] = InMemoryTransport.createLinkedPair();
    await mockSwiggy.connect(serverTransport);

    const importer = new SwiggyMcpReadOnlyImporter({ customTransport: clientTransport });
    const imported = await importer.searchRestaurants("addr_01", "burgers");
    expect(imported).toHaveLength(1);
    expect(imported[0]?.name).toBe("Truffles");
    expect(imported[0]?.costForTwoMinor).toBe(60000);

    await expect(importer.callReadOnlyTool("place_order", {})).rejects.toThrow(/strictly read-only/);
    await mockSwiggy.close();
  });
});

