import { McpServer } from "@modelcontextprotocol/sdk/server/mcp.js";
import { z } from "zod";
import { CartPricingService } from "@instantcart/cart-pricing";
import { CatalogService } from "@instantcart/catalog";
import { DiscoveryService } from "@instantcart/discovery";
import { DispatchRoutingService } from "@instantcart/dispatch-routing";
import { OrderCoreService, asParentOrderId } from "@instantcart/order-core";
import { CustomerId, MerchantId, asId } from "@instantcart/shared-kernel";

export interface InstantCartMcpDeps {
  readonly catalog: CatalogService;
  readonly discovery: DiscoveryService;
  readonly cartPricing: CartPricingService;
  readonly orderCore: OrderCoreService;
  readonly dispatch: DispatchRoutingService;
}

function jsonContent(data: unknown) {
  return {
    content: [{ type: "text" as const, text: JSON.stringify(data, null, 2) }]
  };
}

export function createInstantCartMcpServer(deps: InstantCartMcpDeps): McpServer {
  const server = new McpServer({
    name: "instantcart-mcp",
    version: "1.0.0"
  });

  server.tool(
    "search_restaurants",
    "Search serviceable restaurants by location, query, or veg-only filter.",
    {
      lat: z.number().default(12.933),
      lng: z.number().default(77.625),
      query: z.string().optional(),
      vegOnly: z.boolean().optional()
    },
    async ({ lat, lng, query, vegOnly }) => {
      const restaurants = await deps.discovery.getHomeFeed({ lat, lng, query, vegOnly });
      return jsonContent({ restaurants });
    }
  );

  server.tool(
    "get_store_menu",
    "Get categorized menu items, variants, and add-ons for a restaurant.",
    {
      merchantId: z.string(),
      lat: z.number().default(12.933),
      lng: z.number().default(77.625),
      vegOnly: z.boolean().optional()
    },
    async ({ merchantId, lat, lng, vegOnly }) => {
      const menu = await deps.discovery.getStoreMenu(asId<MerchantId>(merchantId), lat, lng, vegOnly);
      return jsonContent(menu);
    }
  );

  server.tool(
    "find_compatible_stores",
    "Instant Cart: find nearby stores compatible for 1-delivery pairing with the primary cart restaurant.",
    {
      primaryMerchantId: z.string(),
      lat: z.number().default(12.933),
      lng: z.number().default(77.625)
    },
    async ({ primaryMerchantId, lat, lng }) => {
      const stores = await deps.discovery.getCompatibleNearbyStores(
        asId<MerchantId>(primaryMerchantId),
        lat,
        lng
      );
      return jsonContent({ stores });
    }
  );

  server.tool(
    "add_to_instant_cart",
    "Add a menu item to the customer's Instant Cart (supports multi-merchant N > 1 pairing).",
    {
      customerId: z.string(),
      catalogItemId: z.string(),
      quantity: z.number().int().positive().default(1),
      allowMultiMerchant: z.boolean().default(true)
    },
    async ({ customerId, catalogItemId, quantity, allowMultiMerchant }) => {
      const cart = await deps.cartPricing.addItem(asId<CustomerId>(customerId), {
        catalogItemId,
        quantity,
        allowMultiMerchant
      });
      return jsonContent({ cart });
    }
  );

  server.tool(
    "get_cart",
    "Get the customer's current grouped cart and itemized bill breakdown.",
    {
      customerId: z.string()
    },
    async ({ customerId }) => {
      const cart = await deps.cartPricing.getCart(asId<CustomerId>(customerId));
      return jsonContent({ cart });
    }
  );

  server.tool(
    "checkout_instant_cart",
    "Place a single or multi-merchant Instant Cart order.",
    {
      customerId: z.string(),
      paymentMethod: z.enum(["UPI", "CARD", "WALLET", "COD"]).default("UPI"),
      formattedAddress: z.string().default("4th Block, Koramangala, Bengaluru"),
      lat: z.number().default(12.933),
      lng: z.number().default(77.625)
    },
    async ({ customerId, paymentMethod, formattedAddress, lat, lng }) => {
      const order = await deps.orderCore.checkout(asId<CustomerId>(customerId), {
        paymentMethod,
        deliveryAddress: { formattedAddress, lat, lng }
      });
      return jsonContent({ order });
    }
  );

  server.tool(
    "track_order",
    "Get live status, per-merchant prep state, and delivery stops for a ParentOrder.",
    {
      parentOrderId: z.string()
    },
    async ({ parentOrderId }) => {
      const id = asParentOrderId(parentOrderId);
      const order = deps.orderCore.getOrder(id);
      const deliveryPlan = deps.dispatch.getPlanForOrder(id);
      return jsonContent({ order, deliveryPlan });
    }
  );

  return server;
}

