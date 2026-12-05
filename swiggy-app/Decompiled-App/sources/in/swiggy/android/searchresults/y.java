package in.swiggy.android.searchresults;

/* JADX INFO: loaded from: classes7.dex */
public final class y extends k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f64140a;

    public y(int i2) {
        this.f64140a = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y) && this.f64140a == ((y) obj).f64140a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f64140a);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.j(this.f64140a, "ChangeIMCroutonVisibility(visibility=", ")");
    }
}
