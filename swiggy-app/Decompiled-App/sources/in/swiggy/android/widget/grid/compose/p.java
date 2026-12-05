package in.swiggy.android.widget.grid.compose;

/* JADX INFO: loaded from: classes8.dex */
public final class p implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0 f71700a;

    public p(a0 a0Var) {
        this.f71700a = a0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p) && this.f71700a.equals(((p) obj).f71700a);
    }

    public final int hashCode() {
        return this.f71700a.hashCode();
    }

    public final String toString() {
        return "ForegroundAsset(cta=" + this.f71700a + ")";
    }
}
