package in.swiggy.android.dishkit;

import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class q extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuItem f43893a;
    public final Restaurant b;

    public q(MenuItem menuItem, Restaurant restaurant) {
        menuItem.getClass();
        restaurant.getClass();
        this.f43893a = menuItem;
        this.b = restaurant;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Intrinsics.e(this.f43893a, qVar.f43893a) && Intrinsics.e(this.b, qVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f43893a.hashCode() * 31);
    }

    public final String toString() {
        return "IncreaseQuantity(item=" + this.f43893a + ", restaurant=" + this.b + ")";
    }
}
