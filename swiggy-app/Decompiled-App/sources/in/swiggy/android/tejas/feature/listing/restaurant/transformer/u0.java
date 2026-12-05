package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.RestaurantLabel;

/* JADX INFO: loaded from: classes7.dex */
public final class u0 implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        RestaurantLabel restaurantLabel = (RestaurantLabel) obj;
        restaurantLabel.getClass();
        in.swiggy.android.tejas.commons.oldapi.models.restaurant.j jVar = new in.swiggy.android.tejas.commons.oldapi.models.restaurant.j();
        jVar.title = restaurantLabel.getTitle();
        jVar.message = restaurantLabel.getMessage();
        return jVar;
    }
}
