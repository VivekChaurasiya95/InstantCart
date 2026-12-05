package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.RestaurantTextBadge;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.TextBadge;

/* JADX INFO: loaded from: classes7.dex */
public final class a1 implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        RestaurantTextBadge restaurantTextBadge = (RestaurantTextBadge) obj;
        restaurantTextBadge.getClass();
        TextBadge textBadge = new TextBadge(0);
        textBadge.e(restaurantTextBadge.getIcon_id());
        textBadge.f(restaurantTextBadge.getShort_description());
        textBadge.c(restaurantTextBadge.getDescription());
        textBadge.d(restaurantTextBadge.getFont_color());
        return textBadge;
    }
}
