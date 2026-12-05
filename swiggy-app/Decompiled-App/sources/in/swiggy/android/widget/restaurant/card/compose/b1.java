package in.swiggy.android.widget.restaurant.card.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b1 implements h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76820a;

    public b1(String str) {
        str.getClass();
        this.f76820a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b1) && Intrinsics.e(this.f76820a, ((b1) obj).f76820a);
    }

    public final int hashCode() {
        return this.f76820a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("ExtraActionsDismiss(restaurantId=", this.f76820a, ")");
    }
}
