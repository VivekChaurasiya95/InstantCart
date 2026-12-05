package in.swiggy.android.menucommons.datamodel;

import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a0 extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Restaurant f56040a;

    public a0(Restaurant restaurant) {
        restaurant.getClass();
        this.f56040a = restaurant;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a0) && Intrinsics.e(this.f56040a, ((a0) obj).f56040a);
    }

    public final int hashCode() {
        return this.f56040a.hashCode();
    }

    public final String toString() {
        return "LaunchPocketHeroPopUp(restaurant=" + this.f56040a + ")";
    }
}
