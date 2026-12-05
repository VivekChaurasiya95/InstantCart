package in.swiggy.android.mndutils.navigation;

import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class m1 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RestaurantEntity f57327a;
    public final Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.koordinates.core.e f57328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f57329d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.rxcards.viewmodels.l f57330e;

    public m1(RestaurantEntity restaurantEntity, Map map, in.swiggy.koordinates.core.e eVar, Map map2, in.swiggy.android.widget.rxcards.viewmodels.l lVar) {
        restaurantEntity.getClass();
        eVar.getClass();
        this.f57327a = restaurantEntity;
        this.b = map;
        this.f57328c = eVar;
        this.f57329d = map2;
        this.f57330e = lVar;
    }

    public final Map a() {
        return this.b;
    }

    public final Function1 b() {
        return this.f57330e;
    }

    public final RestaurantEntity c() {
        return this.f57327a;
    }

    public final in.swiggy.koordinates.core.e d() {
        return this.f57328c;
    }

    public final Map e() {
        return this.f57329d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m1) {
            m1 m1Var = (m1) obj;
            return Intrinsics.e(this.f57327a, m1Var.f57327a) && Intrinsics.e(this.b, m1Var.b) && Intrinsics.e(this.f57328c, m1Var.f57328c) && Intrinsics.e(this.f57329d, m1Var.f57329d) && this.f57330e == m1Var.f57330e;
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f57327a.hashCode() * 31;
        Map map = this.b;
        int iHashCode2 = (this.f57328c.hashCode() + ((((iHashCode + (map == null ? 0 : map.hashCode())) * 31) - 1309148525) * 31)) * 31;
        Map map2 = this.f57329d;
        return this.f57330e.hashCode() + ((iHashCode2 + (map2 != null ? map2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "LaunchRestaurantMoreOutlets(restaurantEntity=" + this.f57327a + ", extraData=" + this.b + ", screenName=explore, restaurantLatLng=" + this.f57328c + ", searchResultData=" + this.f57329d + ", onItemClick=" + this.f57330e + ")";
    }
}
