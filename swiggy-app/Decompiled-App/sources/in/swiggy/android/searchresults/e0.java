package in.swiggy.android.searchresults;

/* JADX INFO: loaded from: classes7.dex */
public final class e0 extends k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f64010a;

    public e0(r rVar) {
        this.f64010a = rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e0) && this.f64010a == ((e0) obj).f64010a;
    }

    public final int hashCode() {
        return this.f64010a.hashCode();
    }

    public final String toString() {
        return "GetSmartDiscveryFacetVM(vm=" + this.f64010a + ")";
    }
}
