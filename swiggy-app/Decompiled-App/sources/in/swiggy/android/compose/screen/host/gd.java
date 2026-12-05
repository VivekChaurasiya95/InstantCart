package in.swiggy.android.compose.screen.host;

import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class gd implements id {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Restaurant f34982a;
    public final String b;

    public gd(Restaurant restaurant, String str) {
        restaurant.getClass();
        this.f34982a = restaurant;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gd)) {
            return false;
        }
        gd gdVar = (gd) obj;
        return Intrinsics.e(this.f34982a, gdVar.f34982a) && this.b.equals(gdVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f34982a.hashCode() * 31);
    }

    public final String toString() {
        return "ShareMenu(restaurant=" + this.f34982a + ", menuUrl=" + this.b + ")";
    }
}
