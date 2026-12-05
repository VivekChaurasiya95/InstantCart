package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.RestaurantSlugs;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSlug;

/* JADX INFO: loaded from: classes7.dex */
public final class z0 implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        RestaurantSlugs restaurantSlugs = (RestaurantSlugs) obj;
        restaurantSlugs.getClass();
        RestaurantSlug restaurantSlug = new RestaurantSlug();
        restaurantSlug.mCity = restaurantSlugs.getCity();
        restaurantSlug.mRestaurant = restaurantSlugs.getRestaurant();
        return restaurantSlug;
    }
}
