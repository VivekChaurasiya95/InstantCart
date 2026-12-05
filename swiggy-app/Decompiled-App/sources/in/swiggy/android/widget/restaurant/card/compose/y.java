package in.swiggy.android.widget.restaurant.card.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class y implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77154a;

    public y(String str) {
        str.getClass();
        this.f77154a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y) && Intrinsics.e(this.f77154a, ((y) obj).f77154a);
    }

    public final int hashCode() {
        return this.f77154a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("ExtraActionsDismiss(restaurantId=", this.f77154a, ")");
    }
}
