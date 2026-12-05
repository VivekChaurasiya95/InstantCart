package in.swiggy.android.tejas.feature.listing.dish.transformer;

import com.swiggy.presentation.food.v2.OfferTag;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ItemLevelOfferTags;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class q implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        OfferTag offerTag = (OfferTag) obj;
        offerTag.getClass();
        if (Intrinsics.e(offerTag, new OfferTag(null, null, null, null, null, 0, null, 127, null))) {
            return null;
        }
        ItemLevelOfferTags itemLevelOfferTags = new ItemLevelOfferTags();
        itemLevelOfferTags.p(offerTag.getTitle());
        itemLevelOfferTags.n(offerTag.getSub_title());
        itemLevelOfferTags.o(offerTag.getText_color());
        itemLevelOfferTags.j(offerTag.getBackground_color());
        itemLevelOfferTags.m(Integer.valueOf(offerTag.getFilter_index()));
        return itemLevelOfferTags;
    }
}
