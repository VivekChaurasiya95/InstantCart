package in.swiggy.android.searchresults;

/* JADX INFO: loaded from: classes7.dex */
public final class c0 extends k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f63958a;

    public c0(r rVar) {
        this.f63958a = rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c0) && this.f63958a == ((c0) obj).f63958a;
    }

    public final int hashCode() {
        return this.f63958a.hashCode();
    }

    public final String toString() {
        return "GetDiscveryFacetVM(vm=" + this.f63958a + ")";
    }
}
