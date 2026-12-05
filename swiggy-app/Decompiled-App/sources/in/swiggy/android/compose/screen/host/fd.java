package in.swiggy.android.compose.screen.host;

import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class fd implements id {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Restaurant f34927a;
    public final Map b;

    public fd(Restaurant restaurant, Map map) {
        restaurant.getClass();
        map.getClass();
        this.f34927a = restaurant;
        this.b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fd)) {
            return false;
        }
        fd fdVar = (fd) obj;
        return Intrinsics.e(this.f34927a, fdVar.f34927a) && Intrinsics.e(this.b, fdVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f34927a.hashCode() * 31);
    }

    public final String toString() {
        return "OpenOutletSelector(restaurant=" + this.f34927a + ", extras=" + this.b + ")";
    }
}
