package in.swiggy.android.widget.menu.header.compose.kit;

import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class k0 implements in.swiggy.android.widget.compose.kit.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Restaurant f75558a;
    public final in.swiggy.android.widget.menu.header.compose.factory.b b;

    public k0(Restaurant restaurant, in.swiggy.android.widget.menu.header.compose.factory.b bVar) {
        restaurant.getClass();
        this.f75558a = restaurant;
        this.b = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k0) {
            k0 k0Var = (k0) obj;
            return Intrinsics.e(this.f75558a, k0Var.f75558a) && this.b == k0Var.b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f75558a.hashCode() * 31);
    }

    public final String toString() {
        return "AutoShowPocketHero(restaurant=" + this.f75558a + ", onEligible=" + this.b + ")";
    }
}
