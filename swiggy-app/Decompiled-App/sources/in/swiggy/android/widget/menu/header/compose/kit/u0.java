package in.swiggy.android.widget.menu.header.compose.kit;

import in.swiggy.android.tejas.commons.feature.menu.header.model.FasterOutletBanner;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class u0 implements in.swiggy.android.widget.compose.kit.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Restaurant f75607a;
    public final FasterOutletBanner b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f75608c;

    public u0(Restaurant restaurant, FasterOutletBanner fasterOutletBanner, Map map) {
        restaurant.getClass();
        fasterOutletBanner.getClass();
        map.getClass();
        this.f75607a = restaurant;
        this.b = fasterOutletBanner;
        this.f75608c = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        return Intrinsics.e(this.f75607a, u0Var.f75607a) && Intrinsics.e(this.b, u0Var.b) && Intrinsics.e(this.f75608c, u0Var.f75608c);
    }

    public final int hashCode() {
        return this.f75608c.hashCode() + ((this.b.hashCode() + (this.f75607a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OpenFasterOutlet(restaurant=");
        sb.append(this.f75607a);
        sb.append(", banner=");
        sb.append(this.b);
        sb.append(", extras=");
        return androidx.appcompat.widget.a1.n(sb, this.f75608c, ")");
    }
}
