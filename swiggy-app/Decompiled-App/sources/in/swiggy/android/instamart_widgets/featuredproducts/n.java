package in.swiggy.android.instamart_widgets.featuredproducts;

/* JADX INFO: loaded from: classes6.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f54577a;
    public final e b;

    public n(f fVar, e eVar) {
        this.f54577a = fVar;
        this.b = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f54577a == nVar.f54577a && this.b == nVar.b;
    }

    public final int hashCode() {
        return hashCode() + (this.f54577a.hashCode() * 31);
    }

    public final String toString() {
        return "InstaupBlurScrollAttach(scrollListener=" + this.f54577a + ", layoutListener=" + this.b + ")";
    }
}
