package in.swiggy.android.dishkit;

import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuItemInCart f43864a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.customisationsheets.sheets.viewmodels.i f43865c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Restaurant f43866d;

    public b(MenuItemInCart menuItemInCart, String str, in.swiggy.android.customisationsheets.sheets.viewmodels.i iVar, Restaurant restaurant) {
        menuItemInCart.getClass();
        str.getClass();
        this.f43864a = menuItemInCart;
        this.b = str;
        this.f43865c = iVar;
        this.f43866d = restaurant;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (Intrinsics.e(this.f43864a, bVar.f43864a) && Intrinsics.e(this.b, bVar.b) && this.f43865c == bVar.f43865c && Intrinsics.e(this.f43866d, bVar.f43866d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f43865c.hashCode() + defpackage.w.b(this.f43864a.hashCode() * 31, 31, this.b)) * 31;
        Restaurant restaurant = this.f43866d;
        return iHashCode + (restaurant == null ? 0 : restaurant.hashCode());
    }

    public final String toString() {
        return "EditCustomisation(menuItemInCart=" + this.f43864a + ", restId=" + this.b + ", action=" + this.f43865c + ", restaurant=" + this.f43866d + ")";
    }
}
