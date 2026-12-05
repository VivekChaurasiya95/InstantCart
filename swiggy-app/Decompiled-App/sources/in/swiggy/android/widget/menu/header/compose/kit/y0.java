package in.swiggy.android.widget.menu.header.compose.kit;

import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class y0 implements in.swiggy.android.widget.compose.kit.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Restaurant f75616a;
    public final Map b;

    public y0(Restaurant restaurant, Map map) {
        restaurant.getClass();
        map.getClass();
        this.f75616a = restaurant;
        this.b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y0)) {
            return false;
        }
        y0 y0Var = (y0) obj;
        return Intrinsics.e(this.f75616a, y0Var.f75616a) && Intrinsics.e(this.b, y0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f75616a.hashCode() * 31);
    }

    public final String toString() {
        return "OpenOutletSelector(restaurant=" + this.f75616a + ", extras=" + this.b + ")";
    }
}
