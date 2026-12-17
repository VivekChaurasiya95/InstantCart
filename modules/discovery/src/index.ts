import { MapsAdapter } from "@instantcart/adapters";
import { CatalogItem, CatalogService, Merchant } from "@instantcart/catalog";
import { PolicyService } from "@instantcart/policy-config";
import { MerchantId } from "@instantcart/shared-kernel";
import { syncNearbyOsmPlaces } from "./osm-places.js";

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
  readonly lat: number;
  readonly lng: number;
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
  readonly imageUrl?: string;
}

export interface StoreMenuResponseDto {
  readonly restaurant: RestaurantCardDto;
  readonly categories: ReadonlyArray<{
    readonly categoryName: string;
    readonly items: readonly CatalogItem[];
  }>;
}

export interface CompatibleStoreCardDto extends RestaurantCardDto {
  readonly detourSeconds: number;
  readonly combinedEtaMinutes: number;
  readonly compatibilityBadge: string;
}

export class DiscoveryService {
  constructor(
    private readonly catalog: CatalogService,
    private readonly maps: MapsAdapter,
    private readonly policies?: PolicyService
  ) { }

  async getHomeFeed(filter: DiscoveryFilter): Promise<readonly RestaurantCardDto[]> {
    const merchants = this.catalog.listMerchants();
    const resolvedPoints = await this.resolveMerchantPoints(filter.lat, filter.lng);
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

      const pt = resolvedPoints.get(m.id) ?? { lat: m.lat, lng: m.lng, relocated: false };
      const route = await this.maps.estimateRoute(
        { lat: pt.lat, lng: pt.lng },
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

      cards.push(this.toCardDto(m, etaMin, route.distanceMeters, pt));
    }

    return cards.sort(
      (a, b) =>
        Number(b.isOpen) - Number(a.isOpen) ||
        a.distanceKm - b.distanceKm ||
        a.deliveryTimeMinutes - b.deliveryTimeMinutes
    );
  }

  async getStoreMenu(
    merchantId: MerchantId,
    customerLat: number,
    customerLng: number,
    vegOnly = false
  ): Promise<StoreMenuResponseDto> {
    const resolvedPoints = await this.resolveMerchantPoints(customerLat, customerLng);
    const m = this.catalog.getMerchant(merchantId);
    const pt = resolvedPoints.get(m.id) ?? { lat: m.lat, lng: m.lng, relocated: false };
    const route = await this.maps.estimateRoute(
      { lat: pt.lat, lng: pt.lng },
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
      restaurant: this.toCardDto(m, etaMin, route.distanceMeters, pt),
      categories: Array.from(grouped.entries()).map(([categoryName, items]) => ({
        categoryName,
        items
      }))
    };
  }

  /**
   * Evaluates nearby stores for Instant Cart (N > 1) compatibility relative to
   * a primary merchant in the cart and the customer's drop address.
   */
  async getCompatibleNearbyStores(
    primaryMerchantId: MerchantId,
    customerLat: number,
    customerLng: number
  ): Promise<readonly CompatibleStoreCardDto[]> {
    const primary = this.catalog.getMerchant(primaryMerchantId);
    const resolvedPoints = await this.resolveMerchantPoints(customerLat, customerLng);
    const primaryPt = resolvedPoints.get(primary.id) ?? { lat: primary.lat, lng: primary.lng, relocated: false };
    const maxDetourSec = this.policies
      ? await this.policies.get("instantcart.max_detour_seconds")
      : 360;
    const maxCombinedEtaSec = this.policies
      ? await this.policies.get("instantcart.max_combined_eta_seconds")
      : 2700;

    const directLeg = await this.maps.estimateRoute(
      { lat: primaryPt.lat, lng: primaryPt.lng },
      { lat: customerLat, lng: customerLng }
    );

    const compatible: CompatibleStoreCardDto[] = [];
    for (const candidate of this.catalog.listMerchants()) {
      if (candidate.id === primaryMerchantId || !candidate.isOpen) continue;

      const candidatePt = resolvedPoints.get(candidate.id) ?? { lat: candidate.lat, lng: candidate.lng, relocated: false };
      const legAtoB = await this.maps.estimateRoute(
        { lat: primaryPt.lat, lng: primaryPt.lng },
        { lat: candidatePt.lat, lng: candidatePt.lng }
      );
      const legBtoDrop = await this.maps.estimateRoute(
        { lat: candidatePt.lat, lng: candidatePt.lng },
        { lat: customerLat, lng: customerLng }
      );

      const detourSeconds = Math.max(0, legAtoB.durationSeconds + legBtoDrop.durationSeconds - directLeg.durationSeconds);
      if (detourSeconds > maxDetourSec) continue;

      const maxPrepSec = Math.max(
        primary.baselinePrepSec + primary.busyPrepBoostSec,
        candidate.baselinePrepSec + candidate.busyPrepBoostSec
      );
      const combinedSec = maxPrepSec + legAtoB.durationSeconds + legBtoDrop.durationSeconds;
      if (combinedSec > maxCombinedEtaSec) continue;

      const etaMin = Math.max(10, Math.round(combinedSec / 60));
      compatible.push({
        ...this.toCardDto(candidate, etaMin, legAtoB.distanceMeters + legBtoDrop.distanceMeters, candidatePt),
        detourSeconds,
        combinedEtaMinutes: etaMin,
        compatibilityBadge: `+${Math.max(1, Math.round(detourSeconds / 60))} min detour`
      });
    }

    return compatible.sort((a, b) => a.detourSeconds - b.detourSeconds);
  }

  /**
   * Categorizes all open stores into 3 Instant Cart distance tiers relative to the customer drop
   * (or relative to an active primary merchant + drop), surfacing clear disclaimers when
   * distance exceeds recommended limits.
   */
  async getInstantCartTiers(
    customerLat: number,
    customerLng: number,
    primaryMerchantId?: MerchantId
  ): Promise<{
    recommendedNearby: RestaurantCardDto[];
    moderateDistance: RestaurantCardDto[];
    extendedRange: RestaurantCardDto[];
  }> {
    const primary = primaryMerchantId ? this.catalog.getMerchant(primaryMerchantId) : undefined;
    const resolvedPoints = await this.resolveMerchantPoints(customerLat, customerLng);
    const primaryPt = primary
      ? resolvedPoints.get(primary.id) ?? { lat: primary.lat, lng: primary.lng, relocated: false }
      : undefined;
    const recommendedNearby: RestaurantCardDto[] = [];
    const moderateDistance: RestaurantCardDto[] = [];
    const extendedRange: RestaurantCardDto[] = [];

    for (const m of this.catalog.listMerchants()) {
      if (!m.isOpen) continue;
      if (primary && m.id === primary.id) continue;

      const pt = resolvedPoints.get(m.id) ?? { lat: m.lat, lng: m.lng, relocated: false };
      const route = primaryPt
        ? await this.maps.estimateRoute({ lat: primaryPt.lat, lng: primaryPt.lng }, { lat: pt.lat, lng: pt.lng })
        : await this.maps.estimateRoute({ lat: pt.lat, lng: pt.lng }, { lat: customerLat, lng: customerLng });

      const distKm = route.distanceMeters / 1000;
      const etaMin = Math.max(10, Math.round((m.baselinePrepSec + m.busyPrepBoostSec + route.durationSeconds) / 60));
      const card = this.toCardDto(m, etaMin, route.distanceMeters, pt);

      if (distKm <= 1.5) {
        recommendedNearby.push(card);
      } else if (distKm <= 3.5) {
        moderateDistance.push(card);
      } else {
        extendedRange.push(card);
      }
    }

    return {
      recommendedNearby: recommendedNearby.sort((a, b) => a.distanceKm - b.distanceKm),
      moderateDistance: moderateDistance.sort((a, b) => a.distanceKm - b.distanceKm),
      extendedRange: extendedRange.sort((a, b) => a.distanceKm - b.distanceKm)
    };
  }

  /**
   * Resolves effective merchant coordinates for the given customer location.
   * When no seeded merchant is within 12 km of the customer (e.g. customer switched to another city),
   * projects the merchant cluster relative to its centroid onto the customer's new location.
   */
  private async resolveMerchantPoints(
    customerLat: number,
    customerLng: number
  ): Promise<Map<MerchantId, { lat: number; lng: number; relocated: boolean }>> {
    await syncNearbyOsmPlaces(this.catalog, customerLat, customerLng);
    const merchants = this.catalog.listMerchants();
    const map = new Map<MerchantId, { lat: number; lng: number; relocated: boolean }>();
    if (merchants.length === 0) return map;

    let hasNearby = false;
    for (const m of merchants) {
      const route = await this.maps.estimateRoute(
        { lat: m.lat, lng: m.lng },
        { lat: customerLat, lng: customerLng }
      );
      if (route.distanceMeters <= 12_000) {
        hasNearby = true;
        break;
      }
    }

    if (hasNearby) {
      for (const m of merchants) {
        map.set(m.id, { lat: m.lat, lng: m.lng, relocated: false });
      }
      return map;
    }

    const centerLat = merchants.reduce((sum, m) => sum + m.lat, 0) / merchants.length;
    const centerLng = merchants.reduce((sum, m) => sum + m.lng, 0) / merchants.length;
    for (const m of merchants) {
      map.set(m.id, {
        lat: Number((customerLat + (m.lat - centerLat)).toFixed(6)),
        lng: Number((customerLng + (m.lng - centerLng)).toFixed(6)),
        relocated: true
      });
    }
    return map;
  }

  private toCardDto(
    m: Merchant,
    etaMin: number,
    distanceMeters: number,
    point?: { lat: number; lng: number; relocated: boolean }
  ): RestaurantCardDto {
    const minEta = Math.max(10, etaMin - 5);
    const maxEta = etaMin + 5;
    return {
      id: m.id,
      name: m.name,
      area: point?.relocated ? "Nearby" : m.area,
      lat: point?.lat ?? m.lat,
      lng: point?.lng ?? m.lng,
      cuisines: m.cuisines,
      avgRating: m.avgRating,
      totalRatingsString: m.totalRatingsString,
      costForTwoMessage: `₹${Math.round(m.costForTwoMinor / 100)} for two`,
      deliveryTimeMinutes: etaMin,
      slaString: `${minEta}-${maxEta} MINS`,
      distanceKm: Number((distanceMeters / 1000).toFixed(1)),
      isVegOnly: m.isVegOnly,
      isOpen: m.isOpen,
      offerBadgeText: m.offerBadgeText,
      ...(m.imageUrl ? { imageUrl: m.imageUrl } : {})
    };
  }
}

