package in.swiggy.android.menucommons.datamodel;

import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class z extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Restaurant f56123a;
    public final in.swiggy.koordinates.core.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.menucommons.intefaces.d f56124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f56125d;

    public z(Restaurant restaurant, in.swiggy.koordinates.core.e eVar, in.swiggy.android.dochatbot.databinding.b bVar, Map map) {
        restaurant.getClass();
        eVar.getClass();
        bVar.getClass();
        this.f56123a = restaurant;
        this.b = eVar;
        this.f56124c = bVar;
        this.f56125d = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return Intrinsics.e(this.f56123a, zVar.f56123a) && Intrinsics.e(this.b, zVar.b) && Intrinsics.e(this.f56124c, zVar.f56124c) && Intrinsics.e(this.f56125d, zVar.f56125d);
    }

    public final int hashCode() {
        int iHashCode = (((this.f56124c.hashCode() + ((this.b.hashCode() + o6.b(this.f56123a, 1215356747, 31)) * 31)) * 31) + 3347807) * 31;
        Map map = this.f56125d;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        return "LaunchOutletSelector(tag=MenuFragmentViewModel, restaurant=" + this.f56123a + ", restaurantLatLng=" + this.b + ", onOutletClickListener=" + this.f56124c + ", screenName=menu, extraParams=" + this.f56125d + ")";
    }
}
