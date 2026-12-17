import { CatalogItem, CatalogService, Merchant } from "@instantcart/catalog";
import { MerchantId, asId } from "@instantcart/shared-kernel";

interface NominatimPlace {
  readonly osm_type?: string;
  readonly osm_id: number;
  readonly lat: string;
  readonly lon: string;
  readonly name?: string;
  readonly display_name: string;
  readonly category?: string;
  readonly type?: string;
  readonly address?: {
    readonly suburb?: string;
    readonly neighbourhood?: string;
    readonly city_district?: string;
    readonly town?: string;
    readonly city?: string;
    readonly state_district?: string;
  };
  readonly extratags?: {
    readonly cuisine?: string;
  };
}

interface CacheEntry {
  readonly fetchedAt: number;
  readonly merchantIds: readonly MerchantId[];
}

const CACHE_TTL_MS = 10 * 60 * 1000;
const gridCache = new Map<string, CacheEntry>();
const inFlight = new Map<string, Promise<readonly MerchantId[]>>();

function parseCuisines(place: NominatimPlace): string[] {
  const raw = place.extratags?.cuisine;
  if (raw) {
    const parts = raw
      .split(/[;,]/)
      .map((s) => s.trim())
      .filter(Boolean)
      .slice(0, 3)
      .map((s) => s.replace(/_/g, " ").replace(/\b\w/g, (c) => c.toUpperCase()));
    if (parts.length > 0) return parts;
  }
  if (place.type === "cafe") return ["Cafe", "Coffee", "Bakery"];
  if (place.type === "fast_food") return ["Fast Food", "Burgers", "Snacks"];
  if (place.type === "ice_cream") return ["Ice Cream", "Desserts"];
  return ["North Indian", "Chinese", "Multi-Cuisine"];
}

export function buildMenuForPlace(merchantId: MerchantId, placeType: string | undefined, cuisines: string[]): CatalogItem[] {
  const isCafe = placeType === "cafe" || cuisines.some((c) => /cafe|coffee|bakery/i.test(c));
  const isFastFood = placeType === "fast_food" || cuisines.some((c) => /fast food|burger|pizza/i.test(c));

  if (isCafe) {
    return [
      {
        id: `${merchantId}-item-1`,
        merchantId,
        categoryName: "Recommended",
        name: "Signature Cappuccino",
        description: "Freshly brewed espresso with velvety steamed milk foam.",
        dietaryTag: "VEG",
        basePriceMinor: 19000,
        packagingMinor: 1500,
        holdingPolicyClass: "PREP_SENSITIVE",
        inStock: true,
        isRecommended: true,
        isBestseller: true,
        rating: 4.6,
        ratingCount: "320",
        variants: [],
        addonGroups: []
      },
      {
        id: `${merchantId}-item-2`,
        merchantId,
        categoryName: "Recommended",
        name: "Iced Latte",
        description: "Chilled double-shot espresso over milk and ice.",
        dietaryTag: "VEG",
        basePriceMinor: 22000,
        packagingMinor: 1500,
        holdingPolicyClass: "PREP_SENSITIVE",
        inStock: true,
        isRecommended: true,
        rating: 4.5,
        ratingCount: "210",
        variants: [],
        addonGroups: []
      },
      {
        id: `${merchantId}-item-3`,
        merchantId,
        categoryName: "Bakery & Bites",
        name: "Butter Croissant & Dip",
        description: "Flaky baked croissant served warm.",
        dietaryTag: "VEG",
        basePriceMinor: 16000,
        packagingMinor: 1000,
        holdingPolicyClass: "HIGH_HOLD",
        inStock: true,
        isRecommended: false,
        rating: 4.4,
        ratingCount: "145",
        variants: [],
        addonGroups: []
      }
    ];
  }

  if (isFastFood) {
    return [
      {
        id: `${merchantId}-item-1`,
        merchantId,
        categoryName: "Recommended",
        name: "Crispy Herb Burger",
        description: "Golden patty with lettuce, house sauce, and toasted brioche bun.",
        dietaryTag: "VEG",
        basePriceMinor: 18900,
        packagingMinor: 1500,
        holdingPolicyClass: "STANDARD",
        inStock: true,
        isRecommended: true,
        isBestseller: true,
        rating: 4.5,
        ratingCount: "540",
        variants: [],
        addonGroups: []
      },
      {
        id: `${merchantId}-item-2`,
        merchantId,
        categoryName: "Recommended",
        name: "Peri Peri Fries",
        description: "Crispy salted fries tossed in tangy peri-peri spice mix.",
        dietaryTag: "VEG",
        basePriceMinor: 11900,
        packagingMinor: 1000,
        holdingPolicyClass: "STANDARD",
        inStock: true,
        isRecommended: true,
        rating: 4.4,
        ratingCount: "380",
        variants: [],
        addonGroups: []
      },
      {
        id: `${merchantId}-item-3`,
        merchantId,
        categoryName: "Mains",
        name: "Grilled Chicken Wrap",
        description: "Spiced grilled chicken wrapped with fresh veggies and garlic mayo.",
        dietaryTag: "NON_VEG",
        basePriceMinor: 22900,
        packagingMinor: 1500,
        holdingPolicyClass: "STANDARD",
        inStock: true,
        isRecommended: false,
        rating: 4.6,
        ratingCount: "290",
        variants: [],
        addonGroups: []
      }
    ];
  }

  return [
    {
      id: `${merchantId}-item-1`,
      merchantId,
      categoryName: "Recommended",
      name: "Chef Special Veg Thali",
      description: "Wholesome platter with dal, paneer curry, jeera rice, rotis, and sweet.",
      dietaryTag: "VEG",
      basePriceMinor: 26000,
      packagingMinor: 2000,
      holdingPolicyClass: "HIGH_HOLD",
      inStock: true,
      isRecommended: true,
      isBestseller: true,
      rating: 4.5,
      ratingCount: "610",
      variants: [],
      addonGroups: []
    },
    {
      id: `${merchantId}-item-2`,
      merchantId,
      categoryName: "Recommended",
      name: "Paneer Tikka Masala Bowl",
      description: "Char-grilled cottage cheese simmered in spiced tomato gravy with rice.",
      dietaryTag: "VEG",
      basePriceMinor: 24000,
      packagingMinor: 1500,
      holdingPolicyClass: "HIGH_HOLD",
      inStock: true,
      isRecommended: true,
      rating: 4.4,
      ratingCount: "420",
      variants: [],
      addonGroups: []
    },
    {
      id: `${merchantId}-item-3`,
      merchantId,
      categoryName: "Mains",
      name: "Classic Chicken Dum Biryani",
      description: "Aromatic basmati rice slow-cooked with spiced chicken and raita.",
      dietaryTag: "NON_VEG",
      basePriceMinor: 29900,
      packagingMinor: 2000,
      holdingPolicyClass: "HIGH_HOLD",
      inStock: true,
      isRecommended: false,
      rating: 4.6,
      ratingCount: "780",
      variants: [],
      addonGroups: []
    }
  ];
}

interface OverpassElement {
  readonly type: "node" | "way" | "relation";
  readonly id: number;
  readonly lat?: number;
  readonly lon?: number;
  readonly center?: { readonly lat: number; readonly lon: number };
  readonly tags?: {
    readonly name?: string;
    readonly amenity?: string;
    readonly cuisine?: string;
    readonly "addr:street"?: string;
    readonly "addr:suburb"?: string;
    readonly "addr:neighbourhood"?: string;
    readonly "addr:city"?: string;
    readonly "addr:full"?: string;
  };
}

async function queryOverpassRestaurants(lat: number, lng: number): Promise<NominatimPlace[]> {
  const query = `[out:json][timeout:6];(node["amenity"~"^(restaurant|cafe|fast_food|ice_cream|bakery)$"]["name"](around:5000,${lat},${lng});way["amenity"~"^(restaurant|cafe|fast_food|ice_cream|bakery)$"]["name"](around:5000,${lat},${lng}););out center 40;`;
  const res = await fetch("https://overpass-api.de/api/interpreter", {
    method: "POST",
    headers: {
      "Content-Type": "application/x-www-form-urlencoded",
      "User-Agent": "InstantCart/1.0"
    },
    body: `data=${encodeURIComponent(query)}`,
    signal: AbortSignal.timeout(6500)
  });
  if (!res.ok) return [];
  const data = (await res.json()) as { elements?: OverpassElement[] };
  if (!Array.isArray(data.elements)) return [];

  const places: NominatimPlace[] = [];
  for (const el of data.elements) {
    const pLat = el.lat ?? el.center?.lat;
    const pLng = el.lon ?? el.center?.lon;
    const name = el.tags?.name?.trim();
    if (!name || typeof pLat !== "number" || typeof pLng !== "number") continue;

    const area =
      el.tags?.["addr:suburb"] ||
      el.tags?.["addr:neighbourhood"] ||
      el.tags?.["addr:street"] ||
      el.tags?.["addr:city"] ||
      "Nearby";
    const city = el.tags?.["addr:city"] || "Local";
    const displayName = el.tags?.["addr:full"] || [name, area, city].filter(Boolean).join(", ");

    places.push({
      osm_type: el.type === "node" ? "node" : "way",
      osm_id: el.id,
      lat: String(pLat),
      lon: String(pLng),
      name,
      display_name: displayName,
      category: "amenity",
      type: el.tags?.amenity ?? "restaurant",
      address: {
        suburb: el.tags?.["addr:suburb"],
        neighbourhood: el.tags?.["addr:neighbourhood"],
        city: el.tags?.["addr:city"]
      },
      extratags: {
        cuisine: el.tags?.cuisine
      }
    });
  }
  return places;
}

async function queryNominatimCategory(
  category: "restaurant" | "cafe" | "fast_food",
  lat: number,
  lng: number
): Promise<NominatimPlace[]> {
  const delta = 0.06;
  const viewbox = `${(lng - delta).toFixed(4)},${(lat + delta).toFixed(4)},${(lng + delta).toFixed(4)},${(lat - delta).toFixed(4)}`;
  const url =
    `https://nominatim.openstreetmap.org/search?format=jsonv2&q=${category}` +
    `&viewbox=${viewbox}&bounded=1&limit=40&extratags=1&addressdetails=1`;

  const res = await fetch(url, {
    headers: {
      "User-Agent": "InstantCart/1.0",
      Accept: "application/json"
    },
    signal: AbortSignal.timeout(5000)
  });
  if (!res.ok) return [];
  const data = (await res.json()) as NominatimPlace[];
  return Array.isArray(data) ? data : [];
}

/**
 * Fetches real nearby restaurants and cafes from OpenStreetMap Nominatim around (lat, lng)
 * and registers them in CatalogService so menus, carts, and orders work seamlessly.
 * Skipped during automated unit/E2E tests to keep test runs offline and deterministic.
 */
export async function syncNearbyOsmPlaces(
  catalog: CatalogService,
  lat: number,
  lng: number
): Promise<readonly MerchantId[]> {
  if (process.env.NODE_ENV === "test" || Boolean(process.env.VITEST)) {
    return [];
  }

  const gridKey = `${lat.toFixed(2)},${lng.toFixed(2)}`;
  const cached = gridCache.get(gridKey);
  if (cached && Date.now() - cached.fetchedAt < CACHE_TTL_MS) {
    return cached.merchantIds;
  }

  const pending = inFlight.get(gridKey);
  if (pending) return pending;

  const task = (async () => {
    try {
      // Query Overpass API first for complete map POI coverage around (lat, lng);
      // fall back to Nominatim if Overpass returns empty or times out.
      let combined = await queryOverpassRestaurants(lat, lng).catch(() => []);
      if (combined.length === 0) {
        const restaurants = await queryNominatimCategory("restaurant", lat, lng).catch(() => []);
        const cafes = await queryNominatimCategory("cafe", lat, lng).catch(() => []);
        combined = [...restaurants, ...cafes];
      }
      const seen = new Set<string>();
      const ids: MerchantId[] = [];

      for (const place of combined) {
        const isFoodPlace =
          place.category === "amenity" ||
          ["restaurant", "cafe", "fast_food", "ice_cream", "bakery", "food_court"].includes(place.type ?? "");
        if (!isFoodPlace) continue;

        const rawName = place.name?.trim() || place.display_name.split(",")[0]?.trim();
        if (!rawName || rawName.length < 2) continue;

        const pLat = Number(place.lat);
        const pLng = Number(place.lon);
        if (!Number.isFinite(pLat) || !Number.isFinite(pLng)) continue;

        const merchantId = asId<MerchantId>(`osm-${place.osm_type ?? "n"}-${place.osm_id}`);
        if (seen.has(merchantId)) continue;
        seen.add(merchantId);

        const cuisines = parseCuisines(place);
        const area =
          place.address?.suburb ||
          place.address?.neighbourhood ||
          place.address?.city_district ||
          place.address?.town ||
          place.address?.city ||
          place.display_name.split(",")[1]?.trim() ||
          "Nearby";
        const city =
          place.address?.city ||
          place.address?.town ||
          place.address?.state_district ||
          "Local";

        const ratingSeed = (Math.abs(place.osm_id) % 9) * 0.1;
        const avgRating = Number((3.9 + ratingSeed).toFixed(1));
        const isCafe = place.type === "cafe";

        const merchant: Merchant = {
          id: merchantId,
          ownerUserId: "merchant-user-1",
          name: rawName,
          slug: `${rawName.toLowerCase().replace(/[^a-z0-9]+/g, "-")}-${place.osm_id}`,
          city,
          area,
          address: place.display_name.split(",").slice(0, 3).join(", "),
          lat: pLat,
          lng: pLng,
          cuisines,
          costForTwoMinor: isCafe ? 35000 : 50000,
          isVegOnly: false,
          isOpen: true,
          busyPrepBoostSec: 0,
          baselinePrepSec: isCafe ? 600 : 900,
          avgRating,
          totalRatingsString: `${1 + (Math.abs(place.osm_id) % 5)}K+ ratings`,
          offerBadgeText: isCafe ? "FREE DELIVERY" : "20% OFF UPTO ₹80"
        };

        catalog.registerMerchant(merchant, buildMenuForPlace(merchantId, place.type, cuisines));
        ids.push(merchantId);
      }

      if (ids.length > 0) {
        gridCache.set(gridKey, { fetchedAt: Date.now(), merchantIds: ids });
      }
      return ids;
    } finally {
      inFlight.delete(gridKey);
    }
  })();

  inFlight.set(gridKey, task);
  return task;
}
