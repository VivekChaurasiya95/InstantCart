package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public final class tc implements id {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget.dish.compose.kit.m0 f35645a;

    public tc(in.swiggy.android.widget.dish.compose.kit.m0 m0Var) {
        this.f35645a = m0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof tc) && this.f35645a.equals(((tc) obj).f35645a);
    }

    public final int hashCode() {
        return this.f35645a.hashCode();
    }

    public final String toString() {
        return "MutateMenuComboCart(request=" + this.f35645a + ")";
    }
}
