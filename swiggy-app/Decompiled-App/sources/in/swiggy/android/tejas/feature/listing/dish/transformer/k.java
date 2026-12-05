package in.swiggy.android.tejas.feature.listing.dish.transformer;

import com.swiggy.presentation.food.v2.OfferCategory;
import in.swiggy.android.tejas.commons.oldapi.models.MenuItemOfferCategory;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class k implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        OfferCategory offerCategory = (OfferCategory) obj;
        offerCategory.getClass();
        if (Intrinsics.e(offerCategory, OfferCategory.OFFER_CATEGORY_DEAL_RUSH.INSTANCE)) {
            return MenuItemOfferCategory.DEALRUSH;
        }
        if (Intrinsics.e(offerCategory, OfferCategory.OFFER_CATEGORY_LOOT_PRICE.INSTANCE)) {
            return MenuItemOfferCategory.INVALID;
        }
        if (Intrinsics.e(offerCategory, OfferCategory.OFFER_CATEGORY_INVALID.INSTANCE)) {
            return MenuItemOfferCategory.INVALID;
        }
        return offerCategory instanceof OfferCategory.Unrecognized ? MenuItemOfferCategory.INVALID : MenuItemOfferCategory.INVALID;
    }
}
