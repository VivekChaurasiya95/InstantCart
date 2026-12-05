package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public final class rc implements id {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget.dish.compose.kit.c f35520a;

    public rc(in.swiggy.android.widget.dish.compose.kit.c cVar) {
        this.f35520a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rc) && this.f35520a.equals(((rc) obj).f35520a);
    }

    public final int hashCode() {
        return this.f35520a.hashCode();
    }

    public final String toString() {
        return "MutateDishCart(request=" + this.f35520a + ")";
    }
}
