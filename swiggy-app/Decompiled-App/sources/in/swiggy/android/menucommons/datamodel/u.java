package in.swiggy.android.menucommons.datamodel;

import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class u extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Restaurant f56101a;

    public u(Restaurant restaurant) {
        restaurant.getClass();
        this.f56101a = restaurant;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u) && Intrinsics.e(this.f56101a, ((u) obj).f56101a);
    }

    public final int hashCode() {
        return this.f56101a.hashCode();
    }

    public final String toString() {
        return "LaunchExclusivityCommsHalfCard(restaurant=" + this.f56101a + ")";
    }
}
