package in.swiggy.android.widget.restaurant.card.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d1 implements h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76827a;

    public d1(String str) {
        str.getClass();
        this.f76827a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d1) && Intrinsics.e(this.f76827a, ((d1) obj).f76827a);
    }

    public final int hashCode() {
        return this.f76827a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("FavouriteTap(restaurantId=", this.f76827a, ")");
    }
}
