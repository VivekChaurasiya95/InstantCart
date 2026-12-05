package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.DisabledInfo;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantDisabledInfo;

/* JADX INFO: loaded from: classes7.dex */
public final class n0 implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        DisabledInfo disabledInfo = (DisabledInfo) obj;
        disabledInfo.getClass();
        RestaurantDisabledInfo restaurantDisabledInfo = new RestaurantDisabledInfo(0);
        restaurantDisabledInfo.c(disabledInfo.getIs_disabled());
        restaurantDisabledInfo.d(disabledInfo.getDisabled_description());
        return restaurantDisabledInfo;
    }
}
