package in.swiggy.android.compose.screen.host;

import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class hd implements id {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Restaurant f35016a;

    public hd(Restaurant restaurant) {
        restaurant.getClass();
        this.f35016a = restaurant;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof hd) && Intrinsics.e(this.f35016a, ((hd) obj).f35016a);
    }

    public final int hashCode() {
        return this.f35016a.hashCode();
    }

    public final String toString() {
        return "ShowPocketHeroPopup(restaurant=" + this.f35016a + ")";
    }
}
