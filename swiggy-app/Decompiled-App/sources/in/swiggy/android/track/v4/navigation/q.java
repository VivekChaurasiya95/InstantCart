package in.swiggy.android.track.v4.navigation;

/* JADX INFO: loaded from: classes7.dex */
public final class q extends o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.material.bottomsheet.e f66893a;
    public final boolean b;

    public q(com.google.android.material.bottomsheet.e eVar, boolean z) {
        this.f66893a = eVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof q) {
            q qVar = (q) obj;
            if (this.f66893a == qVar.f66893a && this.b == qVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f66893a.hashCode() * 31);
    }

    public final String toString() {
        return "InitiateBottomsheet(bottomsheetCallback=" + this.f66893a + ", hasImmersiveAds=" + this.b + ")";
    }
}
