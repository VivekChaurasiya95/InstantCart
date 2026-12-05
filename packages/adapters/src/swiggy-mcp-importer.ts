import { Client } from "@modelcontextprotocol/sdk/client/index.js";
import { StreamableHTTPClientTransport } from "@modelcontextprotocol/sdk/client/streamableHttp.js";
import type { OAuthClientProvider } from "@modelcontextprotocol/sdk/client/auth.js";
import type { Transport } from "@modelcontextprotocol/sdk/shared/transport.js";
import { DomainError } from "@instantcart/shared-kernel";

export const SWIGGY_FOOD_MCP_URL = "https://mcp.swiggy.com/food";

const ALLOWED_READ_ONLY_TOOLS = new Set([
  "search_restaurants",
  "get_menu",
  "get_restaurant_menu"
]);

export interface ImportedSwiggyRestaurant {
  readonly externalId: string;
  readonly name: string;
  readonly area: string;
  readonly city: string;
  readonly lat: number;
  readonly lng: number;
  readonly cuisines: readonly string[];
  readonly avgRating: number;
  readonly costForTwoMinor: number;
  readonly isVegOnly: boolean;
}

export interface ImportedSwiggyMenuItem {
  readonly externalId: string;
  readonly categoryName: string;
  readonly name: string;
  readonly description: string;
  readonly dietaryTag: "VEG" | "NON_VEG" | "EGG";
  readonly priceMinor: number;
  readonly inStock: boolean;
}

/**
 * Minimal OAuthClientProvider when supplying an existing Swiggy OAuth access token.
 */
export class SimpleBearerOAuthProvider implements OAuthClientProvider {
  constructor(private readonly accessToken: string) {}
  get redirectUrl() { return "http://127.0.0.1:3000/v1/oauth/callback"; }
  get clientMetadata() {
    return { client_name: "InstantCart", redirect_uris: [this.redirectUrl] };
  }
  clientInformation() { return undefined; }
  tokens() { return { access_token: this.accessToken, token_type: "Bearer" }; }
  saveTokens() {}
  redirectToAuthorization() {}
  saveCodeVerifier() {}
  codeVerifier() { return ""; }
}

export interface SwiggyMcpImporterOptions {
  readonly endpointUrl?: string;
  readonly authProvider?: OAuthClientProvider;
  readonly customTransport?: Transport;
}

/**
 * Strictly read-only client for Swiggy's Food MCP Server (https://mcp.swiggy.com/food).
 * Only discovery/menu read tools are permitted; cart/checkout/payment tools are blocked.
 */
export class SwiggyMcpReadOnlyImporter {
  private readonly endpointUrl: string;
  private readonly authProvider?: OAuthClientProvider;
  private readonly customTransport?: Transport;

  constructor(options: SwiggyMcpImporterOptions = {}) {
    this.endpointUrl = options.endpointUrl ?? SWIGGY_FOOD_MCP_URL;
    this.authProvider = options.authProvider;
    this.customTransport = options.customTransport;
  }

  private assertReadOnlyTool(toolName: string): void {
    if (!ALLOWED_READ_ONLY_TOOLS.has(toolName)) {
      throw new DomainError(
        "MCP_TOOL_BLOCKED",
        `Tool "${toolName}" is blocked. Swiggy MCP importer is strictly read-only.`,
        403,
        { toolName }
      );
    }
  }

  async callReadOnlyTool(
    toolName: string,
    args: Record<string, unknown>
  ): Promise<unknown> {
    this.assertReadOnlyTool(toolName);

    const transport =
      this.customTransport ??
      new StreamableHTTPClientTransport(new URL(this.endpointUrl), {
        authProvider: this.authProvider
      });

    const client = new Client({ name: "instantcart-catalog-importer", version: "1.0.0" });
    await client.connect(transport);
    try {
      const result = await client.callTool({ name: toolName, arguments: args });
      const textContent = Array.isArray(result.content)
        ? result.content.find((c) => c.type === "text" && typeof c.text === "string")
        : undefined;

      if (textContent && "text" in textContent && typeof textContent.text === "string") {
        try {
          return JSON.parse(textContent.text);
        } catch {
          return textContent.text;
        }
      }
      return result.content;
    } finally {
      await client.close();
    }
  }

  async searchRestaurants(addressId: string, query: string): Promise<ImportedSwiggyRestaurant[]> {
    const raw = await this.callReadOnlyTool("search_restaurants", { addressId, query });
    const list = Array.isArray(raw)
      ? raw
      : Array.isArray((raw as { restaurants?: unknown[] })?.restaurants)
        ? (raw as { restaurants: unknown[] }).restaurants
        : [];

    return list.map((entry, idx) => {
      const r = entry as Record<string, unknown>;
      return {
        externalId: String(r.id ?? r.restaurantId ?? `swiggy_${idx}`),
        name: String(r.name ?? "Unknown Restaurant"),
        area: String(r.area ?? r.locality ?? "Bengaluru"),
        city: String(r.city ?? "Bengaluru"),
        lat: Number(r.lat ?? r.latitude ?? 12.9352),
        lng: Number(r.lng ?? r.longitude ?? 77.6245),
        cuisines: Array.isArray(r.cuisines) ? r.cuisines.map(String) : ["Indian"],
        avgRating: Number(r.avgRating ?? r.rating ?? 4.2),
        costForTwoMinor: Number(r.costForTwoMinor ?? (Number(r.costForTwo ?? 400) * 100)),
        isVegOnly: Boolean(r.isVeg ?? r.isVegOnly ?? false)
      };
    });
  }

  async getRestaurantMenu(restaurantId: string): Promise<ImportedSwiggyMenuItem[]> {
    const raw = await this.callReadOnlyTool("get_menu", { restaurantId });
    const list = Array.isArray(raw)
      ? raw
      : Array.isArray((raw as { items?: unknown[] })?.items)
        ? (raw as { items: unknown[] }).items
        : [];

    return list.map((entry, idx) => {
      const item = entry as Record<string, unknown>;
      const isVeg = item.isVeg !== false;
      return {
        externalId: String(item.id ?? `item_${restaurantId}_${idx}`),
        categoryName: String(item.category ?? item.categoryName ?? "Recommended"),
        name: String(item.name ?? "Dish"),
        description: String(item.description ?? ""),
        dietaryTag: isVeg ? "VEG" : "NON_VEG",
        priceMinor: Number(item.priceMinor ?? (Number(item.price ?? 200) * 100)),
        inStock: item.inStock !== false
      };
    });
  }
}

