package in.swiggy.android.compose.search.core;

/* JADX INFO: loaded from: classes5.dex */
public final class k0 implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.compose.search.result.filters.q0 f36117a;

    public k0(in.swiggy.android.compose.search.result.filters.q0 q0Var) {
        this.f36117a = q0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k0) && this.f36117a == ((k0) obj).f36117a;
    }

    public final int hashCode() {
        return this.f36117a.hashCode();
    }

    public final String toString() {
        return "SmartFilterFtueCompleted(loader=" + this.f36117a + ")";
    }
}
