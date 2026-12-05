package in.swiggy.android.tejas.feature.home.model.pageconfig;

import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class j extends HomeConfig {

    @NotNull
    private final Restaurant restaurant;

    public j(Restaurant restaurant) {
        super((String) null, 1, (DefaultConstructorMarker) null);
        this.restaurant = restaurant;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && Intrinsics.e(this.restaurant, ((j) obj).restaurant);
    }

    public final int hashCode() {
        return this.restaurant.hashCode();
    }

    public final String toString() {
        return "RestaurantConfig(restaurant=" + this.restaurant + ")";
    }
}
