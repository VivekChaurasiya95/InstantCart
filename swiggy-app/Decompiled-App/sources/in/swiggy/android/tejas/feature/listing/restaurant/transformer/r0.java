package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.RestaurantFooterInfo;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantFooterInfoDto;

/* JADX INFO: loaded from: classes7.dex */
public final class r0 implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        RestaurantFooterInfo restaurantFooterInfo = (RestaurantFooterInfo) obj;
        restaurantFooterInfo.getClass();
        return new RestaurantFooterInfoDto(restaurantFooterInfo.getIcon_id(), restaurantFooterInfo.getFooter_text());
    }
}
