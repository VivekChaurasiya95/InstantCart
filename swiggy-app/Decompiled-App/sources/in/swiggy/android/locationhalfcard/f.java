package in.swiggy.android.locationhalfcard;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.locationhalfcard.viewmodels.e f55498a;

    public f(in.swiggy.android.locationhalfcard.viewmodels.e eVar) {
        this.f55498a = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && this.f55498a == ((f) obj).f55498a;
    }

    public final int hashCode() {
        return this.f55498a.hashCode();
    }

    public final String toString() {
        return "IsLocationPermissionGranted(locationPermissionGranted=" + this.f55498a + ")";
    }
}
