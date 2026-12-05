package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public final class mg implements ng {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget.dish.compose.kit.s0 f35272a;

    public mg(in.swiggy.android.widget.dish.compose.kit.s0 s0Var) {
        this.f35272a = s0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof mg) && this.f35272a.equals(((mg) obj).f35272a);
    }

    public final int hashCode() {
        return this.f35272a.hashCode();
    }

    public final String toString() {
        return "UpdateValueSaverCandidate(candidate=" + this.f35272a + ")";
    }
}
