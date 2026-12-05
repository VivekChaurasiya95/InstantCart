package in.swiggy.android.widget.dish.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements in.swiggy.android.widget.compose.kit.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f70852a;

    public b(c cVar) {
        this.f70852a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f70852a.equals(((b) obj).f70852a);
    }

    public final int hashCode() {
        return this.f70852a.hashCode();
    }

    public final String toString() {
        return "DishCartMutationHostEvent(request=" + this.f70852a + ")";
    }
}
