package in.swiggy.android.widget.menu.header.compose.kit;

import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b1 implements in.swiggy.android.widget.compose.kit.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Restaurant f75489a;
    public final String b;

    public b1(Restaurant restaurant, String str) {
        restaurant.getClass();
        this.f75489a = restaurant;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b1)) {
            return false;
        }
        b1 b1Var = (b1) obj;
        return Intrinsics.e(this.f75489a, b1Var.f75489a) && this.b.equals(b1Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f75489a.hashCode() * 31);
    }

    public final String toString() {
        return "ShareMenu(restaurant=" + this.f75489a + ", menuUrl=" + this.b + ")";
    }
}
