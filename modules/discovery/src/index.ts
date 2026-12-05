import { MapsAdapter } from "@instantcart/adapters";
import { CatalogItem, CatalogService, Merchant } from "@instantcart/catalog";
import { MerchantId } from "@instantcart/shared-kernel";

export interface DiscoveryFilter {
  readonly lat: number;
  readonly lng: number;
  readonly query?: string;
  readonly vegOnly?: boolean;
  readonly minRating?: number;
  readonly maxEtaMinutes?: number;
  readonly cuisine?: string;
}

export interface RestaurantCardDto {
  readonly id: MerchantId;
  readonly name: string;
  readonly area: string;
  readonly cuisines: readonly string[];
  readonly avgRating: number;
  readonly totalRatingsString: string;
  readonly costForTwoMessage: string;
  readonly deliveryTimeMinutes: number;
  readonly slaString: string;
  readonly distanceKm: number;
  readonly isVegOnly: boolean;
  readonly isOpen: boolean;
  readonly offerBadgeText?: string;
}

export interface StoreMenuResponseDto {
  readonly restaurant: RestaurantCardDto;
  readonly categories: ReadonlyArray<{
    readonly categoryName: string;
    readonly items: readonly CatalogItem[];
  }>;
}

export class DiscoveryService {
  constructor(
    private readonly catalog: CatalogService,
    private readonly maps: MapsAdapter
  ) {}

  async getHomeFeed(filter: DiscoveryFilter): Promise<readonly RestaurantCardDto[]> {
    const merchants = this.catalog.listMerchants();
    const cards: RestaurantCardDto[] = [];

    for (const m of merchants) {
      if (filter.vegOnly && !m.isVegOnly) continue;
      if (filter.minRating && m.avgRating < filter.minRating) continue;
      if (
        filter.cuisine &&
        !m.cuisines.some((c) => c.toLowerCase().includes(filter.cuisine!.toLowerCase()))
      ) {
        continue;
      }

      const route = await this.maps.estimateRoute(
        { lat: m.lat, lng: m.lng },
        { lat: filter.lat, lng: filter.lng }
      );
      if (route.distanceMeters > 12_000) continue;

      const totalSec = m.baselinePrepSec + m.busyPrepBoostSec + route.durationSeconds;
      const etaMin = Math.max(10, Math.round(totalSec / 60));
      if (filter.maxEtaMinutes && etaMin > filter.maxEtaMinutes) continue;

      if (filter.query) {
        const q = filter.query.trim().toLowerCase();
        const nameMatch = m.name.toLowerCase().includes(q);
        const cuisineMatch = m.cuisines.some((c) => c.toLowerCase().includes(q));
        const itemMatch = this.catalog
          .getItemsForMerchant(m.id)
          .some((i) => i.name.toLowerCase().includes(q));
        if (!nameMatch && !cuisineMatch && !itemMatch) continue;
      }

      cards.push(this.toCardDto(m, etaMin, route.distanceMeters));
    }

    return cards.sort((a, b) => Number(b.isOpen) - Number(a.isOpen) || a.deliveryTimeMinutes - b.deliveryTimeMinutes);
  }

  async getStoreMenu(
    merchantId: MerchantId,
    customerLat: number,
    customerLng: number,
    vegOnly = false
  ): Promise<StoreMenuResponseDto> {
    const m = this.catalog.getMerchant(merchantId);
    const route = await this.maps.estimateRoute(
      { lat: m.lat, lng: m.lng },
      { lat: customerLat, lng: customerLng }
    );
    const etaMin = Math.max(10, Math.round((m.baselinePrepSec + m.busyPrepBoostSec + route.durationSeconds) / 60));

    const rawItems = this.catalog.getItemsForMerchant(merchantId);
    const filtered = vegOnly ? rawItems.filter((i) => i.dietaryTag === "VEG") : rawItems;

    const grouped = new Map<string, CatalogItem[]>();
    for (const item of filtered) {
      const list = grouped.get(item.categoryName) ?? [];
      list.push(item);
      grouped.set(item.categoryName, list);
    }

    return {
      restaurant: this.toCardDto(m, etaMin, route.distanceMeters),
      categories: Array.from(grouped.entries()).map(([categoryName, items]) => ({
        categoryName,
        items
      }))
    };
  }

  private toCardDto(m: Merchant, etaMin: number, distanceMeters: number): RestaurantCardDto {
    const minEta = Math.max(10, etaMin - 5);
    const maxEta = etaMin + 5;
    return {
      id: m.id,
      name: m.name,
      area: m.area,
      cuisines: m.cuisines,
      avgRating: m.avgRating,
      totalRatingsString: m.totalRatingsString,
      costForTwoMessage: `₹${Math.round(m.costForTwoMinor / 100)} for two`,
      deliveryTimeMinutes: etaMin,
      slaString: `${minEta}-${maxEta} MINS`,
      distanceKm: Number((distanceMeters / 1000).toFixed(1)),
      isVegOnly: m.isVegOnly,
      isOpen: m.isOpen,
      offerBadgeText: m.offerBadgeText
    };
  }
}

