package in.swiggy.android.menucommons.generator;

import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RestaurantEntity f56127a;
    public final Map b;

    public a(RestaurantEntity restaurantEntity, Map map) {
        restaurantEntity.getClass();
        this.f56127a = restaurantEntity;
        this.b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f56127a, aVar.f56127a) && Intrinsics.e(this.b, aVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f56127a.hashCode() * 31;
        Map map = this.b;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        return "MenuLinkData(restaurantEntity=" + this.f56127a + ", searchResultData=" + this.b + ")";
    }
}
