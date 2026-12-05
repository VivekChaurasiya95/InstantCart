package in.swiggy.android.searchresults;

/* JADX INFO: loaded from: classes7.dex */
public final class h0 extends k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f64031a;

    public h0(boolean z) {
        this.f64031a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h0) && this.f64031a == ((h0) obj).f64031a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f64031a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("TriggerIMSRPAlphaAnimation(visibility=", ")", this.f64031a);
    }
}
