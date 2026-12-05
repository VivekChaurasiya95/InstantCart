package in.swiggy.android.widget.restaurant.card.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f1 implements h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76835a;

    public f1(String str) {
        str.getClass();
        this.f76835a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f1) && Intrinsics.e(this.f76835a, ((f1) obj).f76835a);
    }

    public final int hashCode() {
        return this.f76835a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("MoreOutletsTap(restaurantId=", this.f76835a, ")");
    }
}
