package in.swiggy.android.dishkit;

import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuItem f43884a;
    public final Restaurant b;

    public m(MenuItem menuItem, Restaurant restaurant) {
        menuItem.getClass();
        restaurant.getClass();
        this.f43884a = menuItem;
        this.b = restaurant;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.f43884a, mVar.f43884a) && Intrinsics.e(this.b, mVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f43884a.hashCode() * 31);
    }

    public final String toString() {
        return "DecreaseQuantity(item=" + this.f43884a + ", restaurant=" + this.b + ")";
    }
}
