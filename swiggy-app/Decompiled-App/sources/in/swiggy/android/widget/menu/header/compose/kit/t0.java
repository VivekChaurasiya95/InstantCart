package in.swiggy.android.widget.menu.header.compose.kit;

import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class t0 implements in.swiggy.android.widget.compose.kit.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Restaurant f75605a;

    public t0(Restaurant restaurant) {
        restaurant.getClass();
        this.f75605a = restaurant;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t0) && Intrinsics.e(this.f75605a, ((t0) obj).f75605a);
    }

    public final int hashCode() {
        return this.f75605a.hashCode();
    }

    public final String toString() {
        return "OpenExclusivityComms(restaurant=" + this.f75605a + ")";
    }
}
