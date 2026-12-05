package in.swiggy.android.compose.search.core;

/* JADX INFO: loaded from: classes5.dex */
public final class z implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.compose.search.result.overlays.r0 f36155a;

    public z(in.swiggy.android.compose.search.result.overlays.r0 r0Var) {
        this.f36155a = r0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z) && this.f36155a == ((z) obj).f36155a;
    }

    public final int hashCode() {
        return this.f36155a.hashCode();
    }

    public final String toString() {
        return "QueryPredictionShown(catalogue=" + this.f36155a + ")";
    }
}
