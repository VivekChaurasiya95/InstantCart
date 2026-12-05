package in.swiggy.android.locationhalfcard;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.locationhalfcard.viewmodels.e f55497a;

    public e(in.swiggy.android.locationhalfcard.viewmodels.e eVar) {
        this.f55497a = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.f55497a == ((e) obj).f55497a;
    }

    public final int hashCode() {
        return this.f55497a.hashCode();
    }

    public final String toString() {
        return "IsCoarseOnlyLocationPermissionGranted(coarseOnlyLocationPermissionGranted=" + this.f55497a + ")";
    }
}
