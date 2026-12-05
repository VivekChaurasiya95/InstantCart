package in.swiggy.android.widget.restaurant.card.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class w implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77133a;

    public w(String str) {
        str.getClass();
        this.f77133a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w) && Intrinsics.e(this.f77133a, ((w) obj).f77133a);
    }

    public final int hashCode() {
        return this.f77133a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("CardTap(restaurantId=", this.f77133a, ")");
    }
}
