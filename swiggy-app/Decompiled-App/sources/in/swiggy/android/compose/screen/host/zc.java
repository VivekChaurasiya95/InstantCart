package in.swiggy.android.compose.screen.host;

import in.swiggy.android.tejas.commons.feature.menu.header.model.FasterOutletBanner;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class zc implements id {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Restaurant f36005a;
    public final FasterOutletBanner b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f36006c;

    public zc(Restaurant restaurant, FasterOutletBanner fasterOutletBanner, Map map) {
        restaurant.getClass();
        fasterOutletBanner.getClass();
        map.getClass();
        this.f36005a = restaurant;
        this.b = fasterOutletBanner;
        this.f36006c = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zc)) {
            return false;
        }
        zc zcVar = (zc) obj;
        return Intrinsics.e(this.f36005a, zcVar.f36005a) && Intrinsics.e(this.b, zcVar.b) && Intrinsics.e(this.f36006c, zcVar.f36006c);
    }

    public final int hashCode() {
        return this.f36006c.hashCode() + ((this.b.hashCode() + (this.f36005a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OpenFasterOutlet(restaurant=");
        sb.append(this.f36005a);
        sb.append(", banner=");
        sb.append(this.b);
        sb.append(", extras=");
        return androidx.appcompat.widget.a1.n(sb, this.f36006c, ")");
    }
}
