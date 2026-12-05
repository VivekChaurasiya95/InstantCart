package in.swiggy.android.widget.restaurant.card.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76832a;

    public f(String str) {
        str.getClass();
        this.f76832a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && Intrinsics.e(this.f76832a, ((f) obj).f76832a);
    }

    public final int hashCode() {
        return this.f76832a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("ShareFeedback(restaurantId=", this.f76832a, ")");
    }
}
