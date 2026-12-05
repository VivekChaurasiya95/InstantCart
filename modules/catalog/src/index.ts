import { DomainError, MerchantId } from "@instantcart/shared-kernel";

export type DietaryTag = "VEG" | "NON_VEG" | "EGG";
export type HoldingPolicyClass = "HIGH_HOLD" | "STANDARD" | "PREP_SENSITIVE";

export interface ItemVariant {
  readonly id: string;
  readonly groupName: string;
  readonly name: string;
  readonly priceDeltaMinor: number;
  readonly isDefault: boolean;
  readonly inStock: boolean;
}

export interface AddonOption {
  readonly id: string;
  readonly name: string;
  readonly priceMinor: number;
  readonly dietaryTag: DietaryTag;
  readonly inStock: boolean;
}

export interface AddonGroup {
  readonly id: string;
  readonly name: string;
  readonly minAddons: number;
  readonly maxAddons: number;
  readonly maxFreeAddons: number;
  readonly options: readonly AddonOption[];
}

export interface CatalogItem {
  readonly id: string;
  readonly merchantId: MerchantId;
  readonly categoryName: string;
  readonly name: string;
  readonly description: string;
  readonly dietaryTag: DietaryTag;
  readonly basePriceMinor: number;
  readonly packagingMinor: number;
  readonly holdingPolicyClass: HoldingPolicyClass;
  inStock: boolean;
  readonly isRecommended: boolean;
  readonly isBestseller?: boolean;
  readonly rating?: number;
  readonly ratingCount?: string;
  readonly variants: readonly ItemVariant[];
  readonly addonGroups: readonly AddonGroup[];
}

export interface Merchant {
  readonly id: MerchantId;
  readonly ownerUserId: string;
  readonly name: string;
  readonly slug: string;
  readonly city: string;
  readonly area: string;
  readonly address: string;
  readonly lat: number;
  readonly lng: number;
  readonly cuisines: readonly string[];
  readonly costForTwoMinor: number;
  readonly isVegOnly: boolean;
  isOpen: boolean;
  busyPrepBoostSec: number;
  readonly baselinePrepSec: number;
  readonly avgRating: number;
  readonly totalRatingsString: string;
  readonly offerBadgeText?: string;
}

export class CatalogService {
  private readonly merchants = new Map<MerchantId, Merchant>();
  private readonly items = new Map<string, CatalogItem>();

  registerMerchant(merchant: Merchant, items: readonly CatalogItem[]): void {
    this.merchants.set(merchant.id, { ...merchant });
    for (const item of items) {
      this.items.set(item.id, { ...item });
    }
  }

  listMerchants(): readonly Merchant[] {
    return Array.from(this.merchants.values());
  }

  getMerchant(merchantId: MerchantId): Merchant {
    const m = this.merchants.get(merchantId);
    if (!m) {
      throw new DomainError("MERCHANT_NOT_FOUND", `Merchant ${merchantId} not found`, 404);
    }
    return m;
  }

  getItemsForMerchant(merchantId: MerchantId): readonly CatalogItem[] {
    return Array.from(this.items.values()).filter((i) => i.merchantId === merchantId);
  }

  getItem(itemId: string): CatalogItem {
    const item = this.items.get(itemId);
    if (!item) {
      throw new DomainError("ITEM_NOT_FOUND", `Catalog item ${itemId} not found`, 404);
    }
    return item;
  }

  setMerchantOpen(merchantId: MerchantId, isOpen: boolean, busyPrepBoostSec = 0): Merchant {
    const m = this.getMerchant(merchantId);
    m.isOpen = isOpen;
    m.busyPrepBoostSec = busyPrepBoostSec;
    return m;
  }

  setItemStock(itemId: string, inStock: boolean): CatalogItem {
    const item = this.getItem(itemId);
    item.inStock = inStock;
    return item;
  }
}

