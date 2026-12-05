package in.swiggy.android.dishkit;

import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuItem f43867a;
    public final Restaurant b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MenuItemInCart f43868c;

    public c(MenuItem menuItem, Restaurant restaurant, MenuItemInCart menuItemInCart) {
        menuItem.getClass();
        this.f43867a = menuItem;
        this.b = restaurant;
        this.f43868c = menuItemInCart;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f43867a, cVar.f43867a) && Intrinsics.e(this.b, cVar.b) && this.f43868c.equals(cVar.f43868c);
    }

    public final int hashCode() {
        int iHashCode = this.f43867a.hashCode() * 31;
        Restaurant restaurant = this.b;
        return this.f43868c.hashCode() + ((iHashCode + (restaurant == null ? 0 : restaurant.hashCode())) * 31);
    }

    public final String toString() {
        return "OpenQuntityUpdateBottomSheet(menuItem=" + this.f43867a + ", restaurant=" + this.b + ", menuItemInCart=" + this.f43868c + ")";
    }
}
