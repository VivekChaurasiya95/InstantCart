package in.swiggy.android.widget.restaurant.card.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76938a;

    public g(String str) {
        str.getClass();
        this.f76938a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && Intrinsics.e(this.f76938a, ((g) obj).f76938a);
    }

    public final int hashCode() {
        return this.f76938a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("Undo(restaurantId=", this.f76938a, ")");
    }
}
