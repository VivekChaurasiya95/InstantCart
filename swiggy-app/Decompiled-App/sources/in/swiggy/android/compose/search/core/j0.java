package in.swiggy.android.compose.search.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class j0 implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget.compose.kit.h0 f36115a;

    public j0(in.swiggy.android.widget.compose.kit.h0 h0Var) {
        h0Var.getClass();
        this.f36115a = h0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j0) && Intrinsics.e(this.f36115a, ((j0) obj).f36115a);
    }

    public final int hashCode() {
        return this.f36115a.hashCode();
    }

    public final String toString() {
        return "SimilarRestaurantCentered(slot=" + this.f36115a + ")";
    }
}
