package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public final class sc implements id {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget.dish.compose.kit.r f35581a;

    public sc(in.swiggy.android.widget.dish.compose.kit.r rVar) {
        this.f35581a = rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof sc) && this.f35581a.equals(((sc) obj).f35581a);
    }

    public final int hashCode() {
        return this.f35581a.hashCode();
    }

    public final String toString() {
        return "MutateDishFirstCart(request=" + this.f35581a + ")";
    }
}
