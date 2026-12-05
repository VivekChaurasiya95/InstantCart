package in.swiggy.android.discovery.reorder;

import defpackage.w;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Restaurant f42331a;
    public final MenuItem b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f42332c;

    public f(MenuItem menuItem, Restaurant restaurant, String str) {
        restaurant.getClass();
        menuItem.getClass();
        str.getClass();
        this.f42331a = restaurant;
        this.b = menuItem;
        this.f42332c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f42331a, fVar.f42331a) && Intrinsics.e(this.b, fVar.b) && Intrinsics.e(this.f42332c, fVar.f42332c);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + w.b((this.b.hashCode() + (this.f42331a.hashCode() * 31)) * 31, 31, this.f42332c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShowPdpBottomSheet(restaurant=");
        sb.append(this.f42331a);
        sb.append(", menuItem=");
        sb.append(this.b);
        sb.append(", screenName=");
        return androidx.camera.camera2.internal.l.v(sb, this.f42332c, ", showRestaurantDetails=true)");
    }
}
