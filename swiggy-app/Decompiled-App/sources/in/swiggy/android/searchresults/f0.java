package in.swiggy.android.searchresults;

/* JADX INFO: loaded from: classes7.dex */
public final class f0 extends k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f64012a;

    public f0(boolean z) {
        this.f64012a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f0) && this.f64012a == ((f0) obj).f64012a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f64012a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("GuidedFilterLoadingChanged(isLoading=", ")", this.f64012a);
    }
}
