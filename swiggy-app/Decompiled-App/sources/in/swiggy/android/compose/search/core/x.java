package in.swiggy.android.compose.search.core;

/* JADX INFO: loaded from: classes5.dex */
public final class x implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.compose.search.result.overlays.r0 f36152a;

    public x(in.swiggy.android.compose.search.result.overlays.r0 r0Var) {
        this.f36152a = r0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x) && this.f36152a == ((x) obj).f36152a;
    }

    public final int hashCode() {
        return this.f36152a.hashCode();
    }

    public final String toString() {
        return "QueryPredictionDismissed(catalogue=" + this.f36152a + ")";
    }
}
