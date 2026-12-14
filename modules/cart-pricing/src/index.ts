import { randomUUID } from "node:crypto";
import { CatalogItem, CatalogService } from "@instantcart/catalog";
import { PolicyService } from "@instantcart/policy-config";
import { CustomerId, DomainError, MerchantId, Money } from "@instantcart/shared-kernel";

export interface CartItemSelection {
  readonly variantId?: string;
  readonly addonOptionIds?: readonly string[];
  readonly cookingInstruction?: string;
}

export interface CartItemEntry {
  readonly id: string;
  readonly catalogItemId: string;
  readonly name: string;
  readonly quantity: number;
  readonly unitPriceMinor: number;
  readonly packagingMinor: number;
  readonly selections: CartItemSelection;
}

export interface CartMerchantGroup {
  readonly merchantId: MerchantId;
  readonly merchantName: string;
  readonly items: CartItemEntry[];
}

export interface RenderingDetailLine {
  readonly key: string;
  readonly displayText: string;
  readonly valueMinor: number;
  readonly formattedValue: string;
  readonly isNegative: boolean;
}

export type FallbackPreference = "PROCEED_WITH_REMAINING" | "CANCEL_ALL";

export interface PricedCart {
  readonly id: string;
  readonly customerId: CustomerId;
  readonly addressId?: string;
  readonly couponCode?: string;
  readonly tipMinor: number;
  readonly fallbackPreference: FallbackPreference;
  readonly merchantGroups: readonly CartMerchantGroup[];
  readonly itemTotalMinor: number;
  readonly packagingMinor: number;
  readonly deliveryFeeMinor: number;
  readonly platformFeeMinor: number;
  readonly taxMinor: number;
  readonly discountMinor: number;
  readonly grandTotalMinor: number;
  readonly currency: string;
  readonly renderingDetails: readonly RenderingDetailLine[];
}

export class CartPricingService {
  private readonly carts = new Map<
    CustomerId,
    {
      id: string;
      customerId: CustomerId;
      addressId?: string;
      couponCode?: string;
      tipMinor: number;
      fallbackPreference: FallbackPreference;
      groups: Map<MerchantId, CartMerchantGroup>;
    }
  >();

  constructor(
    private readonly catalog: CatalogService,
    private readonly policies: PolicyService
  ) {}

  private getOrCreateRawCart(customerId: CustomerId) {
    let cart = this.carts.get(customerId);
    if (!cart) {
      cart = {
        id: randomUUID(),
        customerId,
        tipMinor: 0,
        fallbackPreference: "PROCEED_WITH_REMAINING",
        groups: new Map()
      };
      this.carts.set(customerId, cart);
    }
    return cart;
  }

  async addItem(
    customerId: CustomerId,
    input: {
      catalogItemId: string;
      quantity: number;
      selections?: CartItemSelection;
      replaceCart?: boolean;
      allowMultiMerchant?: boolean;
    }
  ): Promise<PricedCart> {
    if (input.quantity <= 0) {
      throw new DomainError("INVALID_QUANTITY", "Quantity must be positive", 400);
    }
    const item = this.catalog.getItem(input.catalogItemId);
    if (!item.inStock) {
      throw new DomainError("ITEM_OUT_OF_STOCK", `${item.name} is currently out of stock`, 409);
    }
    const merchant = this.catalog.getMerchant(item.merchantId);
    if (!merchant.isOpen) {
      throw new DomainError("MERCHANT_CLOSED", `${merchant.name} is currently closed`, 409);
    }

    const cart = this.getOrCreateRawCart(customerId);
    const maxMerchants = input.allowMultiMerchant
      ? await this.policies.get("instantcart.max_merchants_per_order")
      : 1;

    if (!cart.groups.has(merchant.id) && cart.groups.size >= maxMerchants) {
      if (input.replaceCart) {
        cart.groups.clear();
        cart.couponCode = undefined;
      } else {
        throw new DomainError(
          "CART_MERCHANT_CONFLICT",
          "Your cart contains items from another restaurant. Replace cart to add this item.",
          409,
          { existingMerchantIds: Array.from(cart.groups.keys()), newMerchantId: merchant.id }
        );
      }
    }

    const unitPriceMinor = this.computeUnitPrice(item, input.selections);
    let group = cart.groups.get(merchant.id);
    if (!group) {
      group = { merchantId: merchant.id, merchantName: merchant.name, items: [] };
      cart.groups.set(merchant.id, group);
    }

    const selKey = JSON.stringify(input.selections ?? {});
    const existingIdx = group.items.findIndex(
      (e) => e.catalogItemId === item.id && JSON.stringify(e.selections) === selKey
    );

    if (existingIdx >= 0) {
      const existing = group.items[existingIdx]!;
      group.items[existingIdx] = {
        ...existing,
        quantity: existing.quantity + input.quantity
      };
    } else {
      group.items.push({
        id: randomUUID(),
        catalogItemId: item.id,
        name: item.name,
        quantity: input.quantity,
        unitPriceMinor,
        packagingMinor: item.packagingMinor,
        selections: input.selections ?? {}
      });
    }

    return this.getCart(customerId);
  }

  async updateCartMeta(
    customerId: CustomerId,
    meta: {
      addressId?: string;
      couponCode?: string | null;
      tipMinor?: number;
      fallbackPreference?: FallbackPreference;
    }
  ): Promise<PricedCart> {
    const cart = this.getOrCreateRawCart(customerId);
    if (meta.addressId !== undefined) cart.addressId = meta.addressId;
    if (meta.couponCode !== undefined) cart.couponCode = meta.couponCode ?? undefined;
    if (meta.tipMinor !== undefined) {
      if (meta.tipMinor < 0) throw new DomainError("INVALID_TIP", "Tip cannot be negative", 400);
      cart.tipMinor = meta.tipMinor;
    }
    if (meta.fallbackPreference !== undefined) cart.fallbackPreference = meta.fallbackPreference;
    return this.getCart(customerId);
  }

  async clearCart(customerId: CustomerId): Promise<void> {
    this.carts.delete(customerId);
  }

  async getCart(customerId: CustomerId): Promise<PricedCart> {
    const cart = this.getOrCreateRawCart(customerId);
    const currency = await this.policies.get("pricing.default_currency");
    const platformFeeMinor =
      cart.groups.size > 0 ? await this.policies.get("pricing.platform_fee_minor") : 0;

    let itemTotalMinor = 0;
    let packagingMinor = 0;
    for (const group of cart.groups.values()) {
      for (const item of group.items) {
        itemTotalMinor += item.unitPriceMinor * item.quantity;
        packagingMinor += item.packagingMinor * item.quantity;
      }
    }

    const deliveryFeeMinor =
      cart.groups.size > 0 ? 3500 + (cart.groups.size - 1) * 1500 : 0; // ₹35 base + ₹15 per extra stop
    const discountMinor = this.computeCouponDiscount(cart.couponCode, itemTotalMinor);
    const taxableMinor = Math.max(0, itemTotalMinor - discountMinor) + packagingMinor;
    const taxMinor = Math.round(taxableMinor * 0.05); // 5% GST

    const grandTotalMinor = Math.max(
      0,
      itemTotalMinor + packagingMinor + deliveryFeeMinor + platformFeeMinor + taxMinor - discountMinor + cart.tipMinor
    );

    const renderingDetails: RenderingDetailLine[] = [
      {
        key: "item_total",
        displayText: "Item Total",
        valueMinor: itemTotalMinor,
        formattedValue: Money.of(itemTotalMinor, currency).format(),
        isNegative: false
      },
      {
        key: "delivery_fee",
        displayText: "Delivery Fee",
        valueMinor: deliveryFeeMinor,
        formattedValue: Money.of(deliveryFeeMinor, currency).format(),
        isNegative: false
      },
      {
        key: "platform_fee",
        displayText: "Platform Fee",
        valueMinor: platformFeeMinor,
        formattedValue: Money.of(platformFeeMinor, currency).format(),
        isNegative: false
      },
      {
        key: "taxes_and_charges",
        displayText: "GST & Restaurant Charges",
        valueMinor: taxMinor + packagingMinor,
        formattedValue: Money.of(taxMinor + packagingMinor, currency).format(),
        isNegative: false
      }
    ];

    if (discountMinor > 0) {
      renderingDetails.push({
        key: "coupon_discount",
        displayText: `Coupon (${cart.couponCode})`,
        valueMinor: discountMinor,
        formattedValue: `-${Money.of(discountMinor, currency).format()}`,
        isNegative: true
      });
    }

    if (cart.tipMinor > 0) {
      renderingDetails.push({
        key: "delivery_tip",
        displayText: "Delivery Partner Tip",
        valueMinor: cart.tipMinor,
        formattedValue: Money.of(cart.tipMinor, currency).format(),
        isNegative: false
      });
    }

    renderingDetails.push({
      key: "grand_total",
      displayText: "To Pay",
      valueMinor: grandTotalMinor,
      formattedValue: Money.of(grandTotalMinor, currency).format(),
      isNegative: false
    });

    return {
      id: cart.id,
      customerId: cart.customerId,
      addressId: cart.addressId,
      couponCode: cart.couponCode,
      tipMinor: cart.tipMinor,
      fallbackPreference: cart.fallbackPreference,
      merchantGroups: Array.from(cart.groups.values()),
      itemTotalMinor,
      packagingMinor,
      deliveryFeeMinor,
      platformFeeMinor,
      taxMinor,
      discountMinor,
      grandTotalMinor,
      currency,
      renderingDetails
    };
  }

  private computeUnitPrice(item: CatalogItem, selections?: CartItemSelection): number {
    let price = item.basePriceMinor;

    if (item.variants.length > 0) {
      const selected = selections?.variantId
        ? item.variants.find((v) => v.id === selections.variantId)
        : item.variants.find((v) => v.isDefault) ?? item.variants[0];

      if (!selected) {
        throw new DomainError("INVALID_VARIANT", "Selected variant not found", 400);
      }
      if (!selected.inStock) {
        throw new DomainError("VARIANT_OUT_OF_STOCK", `Variant ${selected.name} is out of stock`, 409);
      }
      price += selected.priceDeltaMinor;
    }

    const selectedAddonIds = new Set(selections?.addonOptionIds ?? []);
    for (const group of item.addonGroups) {
      const chosen = group.options.filter((o) => selectedAddonIds.has(o.id));
      if (chosen.length < group.minAddons || chosen.length > group.maxAddons) {
        throw new DomainError(
          "INVALID_ADDONS",
          `Addon group "${group.name}" requires ${group.minAddons}-${group.maxAddons} selections`,
          400
        );
      }
      const chargeable = chosen.slice(group.maxFreeAddons);
      for (const opt of chargeable) {
        if (!opt.inStock) {
          throw new DomainError("ADDON_OUT_OF_STOCK", `Addon ${opt.name} is out of stock`, 409);
        }
        price += opt.priceMinor;
      }
    }

    return price;
  }

  private computeCouponDiscount(couponCode: string | undefined, itemTotalMinor: number): number {
    if (!couponCode || itemTotalMinor === 0) return 0;
    const code = couponCode.trim().toUpperCase();
    if (code === "WELCOME50") {
      // 50% off up to ₹100 (10000 minor) on orders >= ₹149
      if (itemTotalMinor < 14900) {
        throw new DomainError("COUPON_MIN_ORDER", "WELCOME50 requires minimum item total of ₹149", 400);
      }
      return Math.min(10000, Math.round(itemTotalMinor * 0.5));
    }
    if (code === "FLAT100") {
      if (itemTotalMinor < 29900) {
        throw new DomainError("COUPON_MIN_ORDER", "FLAT100 requires minimum item total of ₹299", 400);
      }
      return 10000;
    }
    throw new DomainError("INVALID_COUPON", `Coupon ${couponCode} is not valid`, 400);
  }
}

