package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.RestaurantDisplayType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class o0 implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        RestaurantDisplayType restaurantDisplayType = (RestaurantDisplayType) obj;
        restaurantDisplayType.getClass();
        if (Intrinsics.e(restaurantDisplayType, RestaurantDisplayType.RESTAURANT_DISPLAY_TYPE_DEFAULT.INSTANCE)) {
            return in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantDisplayType.Default;
        }
        if (Intrinsics.e(restaurantDisplayType, RestaurantDisplayType.RESTAURANT_DISPLAY_TYPE_BIG_CARD.INSTANCE)) {
            return in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantDisplayType.BigCard;
        }
        if (Intrinsics.e(restaurantDisplayType, RestaurantDisplayType.RESTAURANT_DISPLAY_TYPE_BIG_CARD_WITHOUT_PSLA.INSTANCE)) {
            return in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantDisplayType.WithoutPslaAndRating;
        }
        if (Intrinsics.e(restaurantDisplayType, RestaurantDisplayType.RESTAURANT_DISPLAY_TYPE_ASPECT_RATIO_CARD.INSTANCE)) {
            return in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantDisplayType.AspectRatioCard;
        }
        return Intrinsics.e(restaurantDisplayType, RestaurantDisplayType.RESTAURANT_DISPLAY_TYPE_BIG_CARD_V2.INSTANCE) ? in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantDisplayType.BigCardV2 : in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantDisplayType.Default;
    }
}
