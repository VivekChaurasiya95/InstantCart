package in.swiggy.android.dishkit;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuItem f43878a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f43879c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f43880d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f43881e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Restaurant f43882f;

    public j(MenuItem menuItem, int i2, HashMap map, Map map2, String str, Restaurant restaurant) {
        menuItem.getClass();
        this.f43878a = menuItem;
        this.b = i2;
        this.f43879c = map;
        this.f43880d = map2;
        this.f43881e = str;
        this.f43882f = restaurant;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f43878a, jVar.f43878a) && this.b == jVar.b && Intrinsics.e(this.f43879c, jVar.f43879c) && Intrinsics.e(this.f43880d, jVar.f43880d) && Intrinsics.e(this.f43881e, jVar.f43881e) && Intrinsics.e(this.f43882f, jVar.f43882f) && Double.compare(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) == 0;
    }

    public final int hashCode() {
        int iB = androidx.camera.camera2.internal.l.b(this.b, this.f43878a.hashCode() * 31, 31);
        HashMap map = this.f43879c;
        int iHashCode = (iB + (map == null ? 0 : map.hashCode())) * 31;
        Map map2 = this.f43880d;
        int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
        String str = this.f43881e;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Restaurant restaurant = this.f43882f;
        return Double.hashCode(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) + ((iHashCode3 + (restaurant != null ? restaurant.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "UpdateCompoundMenuItem(menuItem=" + this.f43878a + ", quantity=" + this.b + ", addons=" + this.f43879c + ", variant=" + this.f43880d + ", preferenceText=" + this.f43881e + ", restaurant=" + this.f43882f + ", finalPrice=0.0)";
    }
}
