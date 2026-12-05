package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.RestaurantAvailability;
import com.swiggy.presentation.food.v2.RestaurantClosedMeta;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.InActiveMeta;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class l0 implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        RestaurantAvailability restaurantAvailability = (RestaurantAvailability) obj;
        restaurantAvailability.getClass();
        InActiveMeta inActiveMeta = null;
        if (new RestaurantAvailability(null, null, null, null, null, null, null, false, false, null, null, 2047, null).equals(restaurantAvailability)) {
            return null;
        }
        in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantAvailability restaurantAvailability2 = new in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantAvailability();
        restaurantAvailability2.isOpen = restaurantAvailability.getOpened();
        restaurantAvailability2.nextCloseMessage = restaurantAvailability.getNext_close_message();
        String next_open_message = restaurantAvailability.getNext_open_message();
        if (StringsKt.T(next_open_message)) {
            next_open_message = null;
        }
        if (next_open_message == null) {
            next_open_message = restaurantAvailability.getNext_open_time_message();
        }
        restaurantAvailability2.nextOpenMessage = next_open_message;
        String next_open_time_message = restaurantAvailability.getNext_open_time_message();
        if (StringsKt.T(next_open_time_message)) {
            next_open_time_message = null;
        }
        restaurantAvailability2.nextOpenTimeMessage = next_open_time_message;
        restaurantAvailability2.nextCloseTime = restaurantAvailability.getNext_close_time();
        if (restaurantAvailability.getRestaurant_closed_meta() != null && !Intrinsics.e(restaurantAvailability.getRestaurant_closed_meta(), new RestaurantClosedMeta(null, null, null, 7, null))) {
            RestaurantClosedMeta restaurant_closed_meta = restaurantAvailability.getRestaurant_closed_meta();
            restaurant_closed_meta.getClass();
            String title = restaurant_closed_meta.getTitle();
            RestaurantClosedMeta restaurant_closed_meta2 = restaurantAvailability.getRestaurant_closed_meta();
            restaurant_closed_meta2.getClass();
            inActiveMeta = new InActiveMeta(title, restaurant_closed_meta2.getSubtitle());
        }
        restaurantAvailability2.inActiveMeta = inActiveMeta;
        return restaurantAvailability2;
    }
}
