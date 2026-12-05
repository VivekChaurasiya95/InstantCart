package in.swiggy.android.tejas.im.feature.multivariants.transformer;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.type.Money;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.im.v1.VariantAttributeOption;
import com.swiggy.im.v1.VariantAttributePresentationInfo;
import com.swiggy.im.v1.VariantAttributesInfo;
import com.swiggy.im.v1.Variation;
import in.swiggy.android.instamart_base.product.FlashSalePrice;
import in.swiggy.android.instamart_base.product.MaxSaverPrice;
import in.swiggy.android.instamart_base.product.OfferHighlights;
import in.swiggy.android.instamart_base.product.SalePrice;
import in.swiggy.android.instamart_base.product.SalePriceType;
import in.swiggy.android.instamart_base.product.transformers.ImItemTransformer;
import in.swiggy.android.tejas.commons.feature.DisplayStyle;
import in.swiggy.android.tejas.commons.feature.InventoryStatus;
import in.swiggy.android.tejas.commons.feature.a;
import in.swiggy.android.tejas.commons.feature.b;
import in.swiggy.android.tejas.commons.feature.d;
import in.swiggy.android.tejas.commons.feature.e;
import in.swiggy.android.tejas.commons.feature.f;
import in.swiggy.android.tejas.commons.feature.g;
import in.swiggy.android.tejas.commons.transformers.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0006\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0006\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0006\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010\u0006\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u001b\u0010,\u001a\u0004\u0018\u00010+2\b\u0010*\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020/2\u0006\u0010\u0006\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J#\u00106\u001a\b\u0012\u0004\u0012\u000205022\f\u00104\u001a\b\u0012\u0004\u0012\u00020302H\u0002¢\u0006\u0004\b6\u00107J\u0017\u0010:\u001a\u0002092\u0006\u0010\u0006\u001a\u000208H\u0002¢\u0006\u0004\b:\u0010;J\u0019\u0010=\u001a\u0004\u0018\u00010\u00032\u0006\u0010<\u001a\u00020\u0002H\u0016¢\u0006\u0004\b=\u0010\b¨\u0006>"}, d2 = {"Lin/swiggy/android/tejas/im/feature/multivariants/transformer/MultiVariateTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/im/v1/VariantAttributesInfo;", "Lin/swiggy/android/tejas/commons/feature/c;", "<init>", "()V", "proto", "transformToDomainModel", "(Lcom/swiggy/im/v1/VariantAttributesInfo;)Lin/swiggy/android/tejas/commons/feature/c;", "Lcom/swiggy/im/v1/VariantAttributePresentationInfo;", "Lin/swiggy/android/tejas/commons/feature/e;", "transformPresentationInfo", "(Lcom/swiggy/im/v1/VariantAttributePresentationInfo;)Lin/swiggy/android/tejas/commons/feature/e;", "Lcom/swiggy/im/v1/VariantAttributePresentationInfo$DisplayStyle;", "Lin/swiggy/android/tejas/commons/feature/DisplayStyle;", "transformDisplayStyle", "(Lcom/swiggy/im/v1/VariantAttributePresentationInfo$DisplayStyle;)Lin/swiggy/android/tejas/commons/feature/DisplayStyle;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lin/swiggy/android/tejas/commons/feature/a;", "transformCtaInfo", "(Lcom/swiggy/gandalf/widgets/v2/Cta;)Lin/swiggy/android/tejas/commons/feature/a;", "Lcom/swiggy/im/v1/VariantAttributeOption;", "Lin/swiggy/android/tejas/commons/feature/g;", "transformVariationOption", "(Lcom/swiggy/im/v1/VariantAttributeOption;)Lin/swiggy/android/tejas/commons/feature/g;", "Lcom/swiggy/im/v1/InventoryStatus;", "Lin/swiggy/android/tejas/commons/feature/InventoryStatus;", "transformInventoryStatus", "(Lcom/swiggy/im/v1/InventoryStatus;)Lin/swiggy/android/tejas/commons/feature/InventoryStatus;", "Lcom/swiggy/im/v1/Variation$Price;", "Lin/swiggy/android/tejas/commons/feature/f;", "transformPriceInfo", "(Lcom/swiggy/im/v1/Variation$Price;)Lin/swiggy/android/tejas/commons/feature/f;", "Lcom/swiggy/im/v1/Variation$Price$MaxSaverPrice;", "Lin/swiggy/android/instamart_base/product/MaxSaverPrice;", "transformMaxSaverPrice", "(Lcom/swiggy/im/v1/Variation$Price$MaxSaverPrice;)Lin/swiggy/android/instamart_base/product/MaxSaverPrice;", "Lcom/swiggy/im/v1/Variation$Price$FlashSalePriceDetails;", "Lin/swiggy/android/instamart_base/product/FlashSalePrice;", "transformFlashSalePriceDetails", "(Lcom/swiggy/im/v1/Variation$Price$FlashSalePriceDetails;)Lin/swiggy/android/instamart_base/product/FlashSalePrice;", "Lcom/swiggy/im/v1/Variation$Price$SalePrice;", "price", "Lin/swiggy/android/instamart_base/product/SalePrice;", "transformSalePrice", "(Lcom/swiggy/im/v1/Variation$Price$SalePrice;)Lin/swiggy/android/instamart_base/product/SalePrice;", "Lcom/google/type/Money;", "Lin/swiggy/android/tejas/commons/feature/b;", "transformCurrencyInfo", "(Lcom/google/type/Money;)Lin/swiggy/android/tejas/commons/feature/b;", "", "Lcom/swiggy/im/v1/Variation$Price$OfferApplied$OfferHighlight;", "offerHighlights", "Lin/swiggy/android/instamart_base/product/OfferHighlights;", "transformOfferHighlights", "(Ljava/util/List;)Ljava/util/List;", "Lcom/swiggy/im/v1/Variation$Price$OfferApplied;", "Lin/swiggy/android/tejas/commons/feature/d;", "transformOfferInfo", "(Lcom/swiggy/im/v1/Variation$Price$OfferApplied;)Lin/swiggy/android/tejas/commons/feature/d;", "t", "transform", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MultiVariateTransformer implements c {
    private final a transformCtaInfo(Cta proto) {
        return new a(proto.getText(), proto.getLink());
    }

    private final b transformCurrencyInfo(Money proto) {
        return new b(proto.getCurrency_code(), String.valueOf(proto.getUnits()), Integer.valueOf(proto.getNanos()));
    }

    private final DisplayStyle transformDisplayStyle(VariantAttributePresentationInfo.DisplayStyle proto) {
        if (Intrinsics.e(proto, VariantAttributePresentationInfo.DisplayStyle.DISPLAY_STYLE_INVALID.INSTANCE)) {
            return DisplayStyle.DISPLAY_STYLE_INVALID;
        }
        if (Intrinsics.e(proto, VariantAttributePresentationInfo.DisplayStyle.DISPLAY_STYLE_WITH_TEXT.INSTANCE)) {
            return DisplayStyle.DISPLAY_STYLE_WITH_TEXT;
        }
        if (Intrinsics.e(proto, VariantAttributePresentationInfo.DisplayStyle.DISPLAY_STYLE_WITH_IMAGE_AND_TEXT.INSTANCE)) {
            return DisplayStyle.DISPLAY_STYLE_WITH_IMAGE_AND_TEXT;
        }
        if (Intrinsics.e(proto, VariantAttributePresentationInfo.DisplayStyle.DISPLAY_STYLE_WITH_TEXT_AND_PRICE.INSTANCE)) {
            return DisplayStyle.DISPLAY_STYLE_WITH_TEXT_AND_PRICE;
        }
        if (Intrinsics.e(proto, VariantAttributePresentationInfo.DisplayStyle.DISPLAY_STYLE_WITH_IMAGE_TEXT_AND_PRICE.INSTANCE)) {
            return DisplayStyle.DISPLAY_STYLE_WITH_IMAGE_TEXT_AND_PRICE;
        }
        return Intrinsics.e(proto, VariantAttributePresentationInfo.DisplayStyle.DISPLAY_STYLE_SWATCH.INSTANCE) ? DisplayStyle.DISPLAY_STYLE_SWATCH : DisplayStyle.DISPLAY_STYLE_INVALID;
    }

    private final FlashSalePrice transformFlashSalePriceDetails(Variation.Price.FlashSalePriceDetails proto) {
        ImItemTransformer imItemTransformer = ImItemTransformer.INSTANCE;
        if (((int) imItemTransformer.transformMoney(proto.getNon_flash_sale_price())) == 0) {
            return null;
        }
        return new FlashSalePrice(imItemTransformer.transformMoney(proto.getFlash_sale_price()), imItemTransformer.transformMoney(proto.getNon_flash_sale_price()), proto.getNon_flash_sale_listing_description(), proto.getRedemption_limit_exceeded_message(), proto.getNon_flash_sale_unit_level_price(), proto.getRedemption_units(), (String) null, proto.getFlash_sale_end_time(), proto.getRedemption_limit_exceeded_title(), 64, (DefaultConstructorMarker) null);
    }

    private final InventoryStatus transformInventoryStatus(com.swiggy.im.v1.InventoryStatus proto) {
        if (Intrinsics.e(proto, com.swiggy.im.v1.InventoryStatus.INVENTORY_STATUS_INVALID.INSTANCE)) {
            return InventoryStatus.INVENTORY_STATUS_INVALID;
        }
        if (Intrinsics.e(proto, com.swiggy.im.v1.InventoryStatus.INVENTORY_STATUS_IN_STOCK.INSTANCE)) {
            return InventoryStatus.INVENTORY_STATUS_IN_STOCK;
        }
        if (Intrinsics.e(proto, com.swiggy.im.v1.InventoryStatus.INVENTORY_STATUS_SOLD_OUT.INSTANCE)) {
            return InventoryStatus.INVENTORY_STATUS_SOLD_OUT;
        }
        return Intrinsics.e(proto, com.swiggy.im.v1.InventoryStatus.INVENTORY_STATUS_NOT_IN_ASSORTMENT.INSTANCE) ? InventoryStatus.INVENTORY_STATUS_NOT_IN_ASSORTMENT : InventoryStatus.INVENTORY_STATUS_INVALID;
    }

    private final MaxSaverPrice transformMaxSaverPrice(Variation.Price.MaxSaverPrice proto) {
        Variation.Price.OfferApplied offer_details = proto.getOffer_details();
        int mov_threshold = offer_details != null ? offer_details.getMov_threshold() : 0;
        if (mov_threshold == 0) {
            return null;
        }
        Money offer_price = proto.getOffer_price();
        int units = offer_price != null ? (int) offer_price.getUnits() : 0;
        Variation.Price.OfferApplied offer_details2 = proto.getOffer_details();
        String listing_description = offer_details2 != null ? offer_details2.getListing_description() : null;
        if (listing_description == null) {
            listing_description = "";
        }
        return new MaxSaverPrice(units, mov_threshold, listing_description, proto.getUnit_level_price(), (List) null, 16, (DefaultConstructorMarker) null);
    }

    private final List<OfferHighlights> transformOfferHighlights(List<Variation.Price.OfferApplied.OfferHighlight> offerHighlights) {
        List<Variation.Price.OfferApplied.OfferHighlight> list = offerHighlights;
        ArrayList arrayList = new ArrayList(b0.q(list, 10));
        for (Variation.Price.OfferApplied.OfferHighlight offerHighlight : list) {
            arrayList.add(new OfferHighlights(offerHighlight.getText(), offerHighlight.getText_color()));
        }
        return arrayList;
    }

    private final d transformOfferInfo(Variation.Price.OfferApplied proto) {
        return new d(proto.getListing_description(), Integer.valueOf(proto.getMov_threshold()), Boolean.valueOf(proto.getSuper_offer()), transformOfferHighlights(proto.getOffer_highlights()));
    }

    private final e transformPresentationInfo(VariantAttributePresentationInfo proto) {
        String name = proto.getName();
        String title = proto.getTitle();
        DisplayStyle displayStyleTransformDisplayStyle = transformDisplayStyle(proto.getDisplay_style());
        String selected_option_id = proto.getSelected_option_id();
        Cta cta = proto.getCta();
        a aVarTransformCtaInfo = cta != null ? transformCtaInfo(cta) : null;
        List<VariantAttributeOption> options = proto.getOptions();
        ArrayList arrayList = new ArrayList(b0.q(options, 10));
        Iterator<T> it = options.iterator();
        while (it.hasNext()) {
            arrayList.add(transformVariationOption((VariantAttributeOption) it.next()));
        }
        return new e(name, title, displayStyleTransformDisplayStyle, selected_option_id, aVarTransformCtaInfo, arrayList);
    }

    private final f transformPriceInfo(Variation.Price proto) {
        Money discount_value = proto.getDiscount_value();
        b bVarTransformCurrencyInfo = discount_value != null ? transformCurrencyInfo(discount_value) : null;
        Variation.Price.FlashSalePriceDetails flash_sale_price_details = proto.getFlash_sale_price_details();
        FlashSalePrice flashSalePriceTransformFlashSalePriceDetails = flash_sale_price_details != null ? transformFlashSalePriceDetails(flash_sale_price_details) : null;
        Variation.Price.MaxSaverPrice max_saver_price = proto.getMax_saver_price();
        MaxSaverPrice maxSaverPriceTransformMaxSaverPrice = max_saver_price != null ? transformMaxSaverPrice(max_saver_price) : null;
        Money mrp = proto.getMrp();
        b bVarTransformCurrencyInfo2 = mrp != null ? transformCurrencyInfo(mrp) : null;
        Variation.Price.OfferApplied offer_applied = proto.getOffer_applied();
        d dVarTransformOfferInfo = offer_applied != null ? transformOfferInfo(offer_applied) : null;
        Money offer_price = proto.getOffer_price();
        b bVarTransformCurrencyInfo3 = offer_price != null ? transformCurrencyInfo(offer_price) : null;
        Variation.Price.SalePrice sale_price = proto.getSale_price();
        return new f(bVarTransformCurrencyInfo, flashSalePriceTransformFlashSalePriceDetails, maxSaverPriceTransformMaxSaverPrice, bVarTransformCurrencyInfo2, dVarTransformOfferInfo, bVarTransformCurrencyInfo3, sale_price != null ? transformSalePrice(sale_price) : null, proto.getUnit_level_price());
    }

    private final SalePrice transformSalePrice(Variation.Price.SalePrice price) {
        List<Variation.Price.OfferApplied.OfferHighlight> offer_highlights;
        if (price == null) {
            return null;
        }
        ImItemTransformer imItemTransformer = ImItemTransformer.INSTANCE;
        double dTransformMoney = imItemTransformer.transformMoney(price.getOffer_price());
        if (dTransformMoney <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            return null;
        }
        Variation.Price.OfferApplied offer_details = price.getOffer_details();
        if (offer_details == null || (offer_highlights = offer_details.getOffer_highlights()) == null) {
            offer_highlights = EmptyList.f87280a;
        }
        List<OfferHighlights> listTransformOfferHighlights = transformOfferHighlights(offer_highlights);
        SalePriceType salePriceTypeTransformPriceType = imItemTransformer.transformPriceType(price.getPrice_type());
        String unit_level_price = price.getUnit_level_price();
        Variation.Price.PassPriceDetails pass_price_details = price.getPass_price_details();
        int max_allowed_quantity = pass_price_details != null ? pass_price_details.getMax_allowed_quantity() : Integer.MAX_VALUE;
        Variation.Price.PassPriceDetails pass_price_details2 = price.getPass_price_details();
        String quantity_limit_breached_message = pass_price_details2 != null ? pass_price_details2.getQuantity_limit_breached_message() : null;
        if (quantity_limit_breached_message == null) {
            quantity_limit_breached_message = "";
        }
        return new SalePrice(salePriceTypeTransformPriceType, dTransformMoney, unit_level_price, max_allowed_quantity, quantity_limit_breached_message, listTransformOfferHighlights);
    }

    private final in.swiggy.android.tejas.commons.feature.c transformToDomainModel(VariantAttributesInfo proto) {
        String selected_variant_text = proto.getSelected_variant_text();
        List<VariantAttributePresentationInfo> presentation_info = proto.getPresentation_info();
        ArrayList arrayList = new ArrayList(b0.q(presentation_info, 10));
        Iterator<T> it = presentation_info.iterator();
        while (it.hasNext()) {
            arrayList.add(transformPresentationInfo((VariantAttributePresentationInfo) it.next()));
        }
        return new in.swiggy.android.tejas.commons.feature.c(selected_variant_text, arrayList);
    }

    private final g transformVariationOption(VariantAttributeOption proto) {
        String id = proto.getId();
        String image_id = proto.getImage_id();
        String text = proto.getText();
        String hex_color = proto.getHex_color();
        Variation.Price price = proto.getPrice();
        return new g(id, image_id, text, hex_color, price != null ? transformPriceInfo(price) : null, proto.getSubtext(), transformInventoryStatus(proto.getInventory_status()), proto.getSpin_ids());
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public in.swiggy.android.tejas.commons.feature.c transform(@NotNull VariantAttributesInfo t) {
        t.getClass();
        in.swiggy.android.tejas.commons.feature.c cVarTransformToDomainModel = transformToDomainModel(t);
        String selectedMultiVariantText = cVarTransformToDomainModel.getSelectedMultiVariantText();
        if (selectedMultiVariantText != null && !StringsKt.T(selectedMultiVariantText)) {
            return cVarTransformToDomainModel;
        }
        List presentationInfo = cVarTransformToDomainModel.getPresentationInfo();
        if (presentationInfo == null || presentationInfo.isEmpty()) {
            return null;
        }
        return cVarTransformToDomainModel;
    }
}
