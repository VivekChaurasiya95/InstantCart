package in.swiggy.android.widget.menu.header.compose.kit;

import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c1 implements in.swiggy.android.widget.compose.kit.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Restaurant f75497a;

    public c1(Restaurant restaurant) {
        restaurant.getClass();
        this.f75497a = restaurant;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c1) && Intrinsics.e(this.f75497a, ((c1) obj).f75497a);
    }

    public final int hashCode() {
        return this.f75497a.hashCode();
    }

    public final String toString() {
        return "ShowPocketHeroPopup(restaurant=" + this.f75497a + ")";
    }
}
