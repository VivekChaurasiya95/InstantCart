package in.swiggy.android.widget.dish.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class p implements in.swiggy.android.widget.compose.kit.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f70936a;

    public p(r rVar) {
        this.f70936a = rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p) && this.f70936a.equals(((p) obj).f70936a);
    }

    public final int hashCode() {
        return this.f70936a.hashCode();
    }

    public final String toString() {
        return "DishFirstCartMutationHostEvent(request=" + this.f70936a + ")";
    }
}
