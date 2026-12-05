package in.swiggy.android.widget.restaurant.card.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b0 implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76819a;

    public b0(String str) {
        str.getClass();
        this.f76819a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b0) && Intrinsics.e(this.f76819a, ((b0) obj).f76819a);
    }

    public final int hashCode() {
        return this.f76819a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("OfferExpand(restaurantId=", this.f76819a, ")");
    }
}
