package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.HeaderBanner;

/* JADX INFO: loaded from: classes7.dex */
public final class y implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        HeaderBanner headerBanner = (HeaderBanner) obj;
        headerBanner.getClass();
        in.swiggy.android.tejas.commons.oldapi.models.restaurant.HeaderBanner headerBanner2 = new in.swiggy.android.tejas.commons.oldapi.models.restaurant.HeaderBanner(0);
        headerBanner2.a(headerBanner.getAspect_ratio_float());
        headerBanner2.b(headerBanner.getImage_id());
        headerBanner2.c(headerBanner.getUrl());
        return headerBanner2;
    }
}
