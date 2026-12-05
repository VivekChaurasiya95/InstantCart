package in.swiggy.android.compose.search.core;

/* JADX INFO: loaded from: classes5.dex */
public final class y implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.compose.search.result.overlays.r0 f36154a;

    public y(in.swiggy.android.compose.search.result.overlays.r0 r0Var) {
        this.f36154a = r0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y) && this.f36154a == ((y) obj).f36154a;
    }

    public final int hashCode() {
        return this.f36154a.hashCode();
    }

    public final String toString() {
        return "QueryPredictionHidden(catalogue=" + this.f36154a + ")";
    }
}
