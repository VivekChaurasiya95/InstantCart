package in.swiggy.android.searchresults;

/* JADX INFO: loaded from: classes7.dex */
public final class x extends k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f64139a;

    public x(int i2) {
        this.f64139a = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x) && this.f64139a == ((x) obj).f64139a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f64139a);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.j(this.f64139a, "ChangeGiftingCroutonVisibility(visibility=", ")");
    }
}
