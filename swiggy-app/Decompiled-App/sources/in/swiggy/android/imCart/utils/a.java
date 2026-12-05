package in.swiggy.android.imCart.utils;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dlsutils.e;
import in.swiggy.android.imCart.data.l;
import in.swiggy.android.imCart.listeners.k;
import in.swiggy.android.imCart.operations.f;
import in.swiggy.android.imCart.quantity.ItemType;
import in.swiggy.android.instamart_base.product.FlashSalePrice;
import in.swiggy.android.instamart_base.product.MaxSaverPrice;
import in.swiggy.android.instamart_base.product.OfferHighlights;
import in.swiggy.android.instamart_base.product.SalePrice;
import in.swiggy.android.instamart_base.product.SalePriceType;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.dls.im.componentkit.items.a0;
import in.swiggy.dls.im.componentkit.items.o;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.b0;

/* JADX INFO: loaded from: classes6.dex */
public final class a {
    public static l a(l lVar) {
        Variation variation = lVar.f52274c;
        int i2 = lVar.b;
        FlashSalePrice flashSalePrice = variation.getPrice().getFlashSalePrice();
        return (flashSalePrice == null || flashSalePrice.getRedemptionUnits() == 0) ? l.a(lVar, 0, null, null, null, (int) (variation.getPrice().getDiscounted() * ((double) i2)), null, null, null, null, null, 65279) : l.a(lVar, 0, null, null, null, (int) c(variation, i2), null, null, null, null, null, 65279);
    }

    public static a0 b(Variation variation, boolean z, boolean z2) {
        ArrayList arrayList;
        List<OfferHighlights> offerHighlights;
        variation.getClass();
        FlashSalePrice flashSalePrice = variation.getPrice().getFlashSalePrice();
        if (flashSalePrice != null) {
            return new a0((int) flashSalePrice.getFlashSalePrice(), 0, "", false, variation.getInStock(), z2, flashSalePrice.getFlashSaleEndTime(), null, flashSalePrice.getNonFlashSaleUnitLevelPrice(), 544);
        }
        MaxSaverPrice maxSaverPrice = variation.getPrice().getMaxSaverPrice();
        if (maxSaverPrice == null || (offerHighlights = maxSaverPrice.getOfferHighlights()) == null) {
            arrayList = null;
        } else {
            List<OfferHighlights> list = offerHighlights;
            ArrayList arrayList2 = new ArrayList(b0.q(list, 10));
            for (OfferHighlights offerHighlights2 : list) {
                arrayList2.add(new o(8, e.c(offerHighlights2.getTextColor(), "text_color_high_emphasis"), TextStyleV2.OVERLINE_NEUTRAL_BOLD, offerHighlights2.getText()));
            }
            arrayList = arrayList2;
        }
        MaxSaverPrice maxSaverPrice2 = variation.getPrice().getMaxSaverPrice();
        if (maxSaverPrice2 == null) {
            return null;
        }
        int price = maxSaverPrice2.getPrice();
        int mov = maxSaverPrice2.getMov();
        String discount = maxSaverPrice2.getDiscount();
        if (discount == null) {
            discount = "";
        }
        return new a0(price, mov, discount, z, variation.getInStock(), z2, null, arrayList, maxSaverPrice2.getPricePerUnit(), 416);
    }

    public static double c(Variation variation, int i2) {
        if (variation == null) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        FlashSalePrice flashSalePrice = variation.getPrice().getFlashSalePrice();
        if (flashSalePrice != null) {
            int redemptionUnits = flashSalePrice.getRedemptionUnits();
            if (i2 <= redemptionUnits) {
                redemptionUnits = i2;
            }
            int i3 = i2 - redemptionUnits;
            return (flashSalePrice.getNonFlashSalePrice() * ((double) (i3 >= 0 ? i3 : 0))) + (flashSalePrice.getFlashSalePrice() * ((double) redemptionUnits));
        }
        SalePrice salePrice = variation.getPrice().getSalePrice();
        if (salePrice == null || salePrice.getPriceType() != SalePriceType.SALE_PRICE_TYPE_ITEM_PASS || salePrice.getOfferPrice() <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            salePrice = null;
        }
        if (salePrice == null) {
            return variation.getPrice().getDiscounted() * ((double) i2);
        }
        int maxAllowedQuantity = salePrice.getMaxAllowedQuantity();
        if (i2 <= maxAllowedQuantity) {
            maxAllowedQuantity = i2;
        }
        int i4 = i2 - maxAllowedQuantity;
        return (variation.getPrice().getDiscounted() * ((double) (i4 >= 0 ? i4 : 0))) + (salePrice.getOfferPrice() * ((double) maxAllowedQuantity));
    }

    public static double d(Variation variation, k kVar) {
        kVar.getClass();
        if (variation == null) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        FlashSalePrice flashSalePrice = variation.getPrice().getFlashSalePrice();
        if (flashSalePrice == null) {
            return variation.getPrice().getDiscounted();
        }
        ItemType itemType = ItemType.SPIN_COLLECTION_ITEM;
        itemType.getClass();
        FlashSalePrice flashSalePrice2 = variation.getPrice().getFlashSalePrice();
        return (flashSalePrice2 != null && kVar.W1(variation.getItemId(), variation.getSpinId(), itemType) <= flashSalePrice2.getRedemptionUnits()) ? flashSalePrice.getFlashSalePrice() : flashSalePrice.getNonFlashSalePrice();
    }

    public static f e(l lVar) {
        lVar.getClass();
        return new f(lVar.f52273a, l.a(lVar, 0, null, null, null, 0, null, null, null, null, null, 65533), lVar.b, null, false, false, null, false, false, null, 2040);
    }

    public static l f(Variation variation, String str, boolean z, int i2, String str2, String str3, String str4, String str5, String str6, int i3) {
        boolean z2 = (i3 & 2) != 0 ? false : z;
        int i4 = (i3 & 4) != 0 ? 1 : i2;
        String str7 = (i3 & 8) != 0 ? null : str2;
        String str8 = (i3 & 16) != 0 ? null : str3;
        String str9 = (i3 & 32) != 0 ? null : str4;
        String str10 = (i3 & 64) != 0 ? null : str5;
        String str11 = (i3 & 128) != 0 ? null : str6;
        variation.getClass();
        str.getClass();
        return new l(str, i4, variation, z2, variation.getStoreId(), str7, str8, str9, str10, str11, null, 59680);
    }
}
