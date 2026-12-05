package in.swiggy.android.compose.screen.host;

import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class xc implements id {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Restaurant f35906a;

    public xc(Restaurant restaurant) {
        restaurant.getClass();
        this.f35906a = restaurant;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof xc) && Intrinsics.e(this.f35906a, ((xc) obj).f35906a);
    }

    public final int hashCode() {
        return this.f35906a.hashCode();
    }

    public final String toString() {
        return "OpenExclusivityComms(restaurant=" + this.f35906a + ")";
    }
}
