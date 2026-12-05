package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.DiscountMeta;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoShortDesc;

/* JADX INFO: loaded from: classes7.dex */
public final class j implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        DiscountMeta discountMeta = (DiscountMeta) obj;
        discountMeta.getClass();
        AggregatedDiscountInfoShortDesc aggregatedDiscountInfoShortDesc = new AggregatedDiscountInfoShortDesc();
        aggregatedDiscountInfoShortDesc.c(discountMeta.getMeta());
        aggregatedDiscountInfoShortDesc.b(discountMeta.getDiscount_type());
        aggregatedDiscountInfoShortDesc.d(discountMeta.getOperation_type());
        return aggregatedDiscountInfoShortDesc;
    }
}
