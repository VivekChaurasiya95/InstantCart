package in.swiggy.android.searchresults;

/* JADX INFO: loaded from: classes7.dex */
public final class g0 extends k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f64022a;

    public g0(int i2) {
        this.f64022a = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g0) && this.f64022a == ((g0) obj).f64022a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f64022a);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.j(this.f64022a, "ShowAllFilterHalfCard(selectedFacetGroupPos=", ")");
    }
}
