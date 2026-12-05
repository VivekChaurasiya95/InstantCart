package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.RestaurantSla;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.IconType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class y0 implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        String string;
        RestaurantSla restaurantSla = (RestaurantSla) obj;
        restaurantSla.getClass();
        if (new RestaurantSla(null, 0, 0, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, false, false, null, 0, null, null, null, null, 524287, null).equals(restaurantSla)) {
            return null;
        }
        in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla restaurantSla2 = new in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla();
        restaurantSla2.deliveryTime = restaurantSla.getDelivery_time();
        restaurantSla2.minDeliveryTime = restaurantSla.getMin_delivery_time();
        restaurantSla2.maxDeliveryTime = restaurantSla.getMax_delivery_time();
        RestaurantSla.RainMode rain_mode = restaurantSla.getRain_mode();
        rain_mode.getClass();
        restaurantSla2.rainMode = rain_mode instanceof RestaurantSla.RainMode.Unrecognized ? "UNRECOGNIZED" : rain_mode.toString();
        RestaurantSla.LongDistance long_distance = restaurantSla.getLong_distance();
        long_distance.getClass();
        if (long_distance instanceof RestaurantSla.LongDistance.Unrecognized) {
            RestaurantSla.LongDistance.LONG_DISTANCE_INVALID.INSTANCE.getClass();
            string = "LONG_DISTANCE_INVALID";
        } else {
            string = long_distance.toString();
        }
        restaurantSla2.longDistance = string;
        restaurantSla2.serviceability = restaurantSla.getServiceability();
        restaurantSla2.slaString = restaurantSla.getSla_string();
        restaurantSla2.lastMileDistanceString = restaurantSla.getLast_mile_travel_string();
        RestaurantSla.IconType icon_type = restaurantSla.getIcon_type();
        for (IconType iconType : IconType.getEntries()) {
            icon_type.getClass();
            if (Intrinsics.e(icon_type instanceof RestaurantSla.IconType.Unrecognized ? "UNRECOGNIZED" : icon_type.toString(), iconType.name())) {
                restaurantSla2.iconType = iconType;
                restaurantSla2.lastMileTravel = Float.valueOf(restaurantSla.getLast_mile_travel());
                restaurantSla2.zoneId = restaurantSla.getZone_id();
                return restaurantSla2;
            }
        }
        iconType = IconType.ICON_TYPE_INVALID;
        restaurantSla2.iconType = iconType;
        restaurantSla2.lastMileTravel = Float.valueOf(restaurantSla.getLast_mile_travel());
        restaurantSla2.zoneId = restaurantSla.getZone_id();
        return restaurantSla2;
    }
}
