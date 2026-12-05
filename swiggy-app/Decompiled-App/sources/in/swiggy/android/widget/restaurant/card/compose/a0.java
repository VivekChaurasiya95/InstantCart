package in.swiggy.android.widget.restaurant.card.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a0 implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76816a;

    public a0(String str) {
        str.getClass();
        this.f76816a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a0) && Intrinsics.e(this.f76816a, ((a0) obj).f76816a);
    }

    public final int hashCode() {
        return this.f76816a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("FavouriteTap(restaurantId=", this.f76816a, ")");
    }
}
