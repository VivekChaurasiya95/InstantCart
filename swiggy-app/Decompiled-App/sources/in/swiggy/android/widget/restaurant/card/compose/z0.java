package in.swiggy.android.widget.restaurant.card.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class z0 implements h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77156a;

    public z0(String str) {
        str.getClass();
        this.f77156a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z0) && Intrinsics.e(this.f77156a, ((z0) obj).f77156a);
    }

    public final int hashCode() {
        return this.f77156a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("CardTap(restaurantId=", this.f77156a, ")");
    }
}
