package in.swiggy.android.widget.restaurant.card.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class z implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77155a;

    public z(String str) {
        str.getClass();
        this.f77155a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z) && Intrinsics.e(this.f77155a, ((z) obj).f77155a);
    }

    public final int hashCode() {
        return this.f77155a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("ExtraActionsTap(restaurantId=", this.f77155a, ")");
    }
}
