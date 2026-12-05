package in.swiggy.android.mndutils.navigation;

import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class y3 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Restaurant f57431a;
    public final MenuItem b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f57432c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f57433d;

    public y3(Restaurant restaurant, MenuItem menuItem, String str, Function0 function0) {
        restaurant.getClass();
        menuItem.getClass();
        function0.getClass();
        this.f57431a = restaurant;
        this.b = menuItem;
        this.f57432c = str;
        this.f57433d = function0;
    }

    public final MenuItem a() {
        return this.b;
    }

    public final Function0 b() {
        return this.f57433d;
    }

    public final Restaurant c() {
        return this.f57431a;
    }

    public final String d() {
        return this.f57432c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y3)) {
            return false;
        }
        y3 y3Var = (y3) obj;
        return Intrinsics.e(this.f57431a, y3Var.f57431a) && Intrinsics.e(this.b, y3Var.b) && this.f57432c.equals(y3Var.f57432c) && Intrinsics.e(this.f57433d, y3Var.f57433d);
    }

    public final int hashCode() {
        return this.f57433d.hashCode() + defpackage.w.c(defpackage.w.b((this.b.hashCode() + (this.f57431a.hashCode() * 31)) * 31, 31, this.f57432c), 31, true);
    }

    public final String toString() {
        return "ShowPdpBottomSheet(restaurant=" + this.f57431a + ", menuItem=" + this.b + ", screenName=" + this.f57432c + ", showRestaurantDetails=true, onClose=" + this.f57433d + ")";
    }
}
