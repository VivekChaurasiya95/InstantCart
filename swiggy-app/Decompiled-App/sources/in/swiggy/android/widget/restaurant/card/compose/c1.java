package in.swiggy.android.widget.restaurant.card.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c1 implements h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76824a;

    public c1(String str) {
        str.getClass();
        this.f76824a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c1) && Intrinsics.e(this.f76824a, ((c1) obj).f76824a);
    }

    public final int hashCode() {
        return this.f76824a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("ExtraActionsTap(restaurantId=", this.f76824a, ")");
    }
}
