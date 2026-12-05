package in.swiggy.android.widget.cart.crouton.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f69173a;

    public b(f fVar) {
        this.f69173a = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f69173a.equals(((b) obj).f69173a);
    }

    public final int hashCode() {
        return this.f69173a.hashCode();
    }

    public final String toString() {
        return "Increment(image=" + this.f69173a + ")";
    }
}
