package in.swiggy.android.tejas.feature.menu.restaddress.transformer;

import com.swiggy.presentation.food.v2.RestaurantAddress;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.menu.restaddress.model.b;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        RestaurantAddress restaurantAddress = (RestaurantAddress) obj;
        restaurantAddress.getClass();
        if (restaurantAddress.equals(new RestaurantAddress(null, null, null, null, 15, null))) {
            return null;
        }
        return new b(new in.swiggy.android.tejas.feature.menu.restaddress.model.a(restaurantAddress.getName(), restaurantAddress.getArea(), restaurantAddress.getComplete_address()));
    }
}
