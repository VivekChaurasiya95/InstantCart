package in.swiggy.android.track.v4.navigation;

/* JADX INFO: loaded from: classes7.dex */
public final class q0 extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f66894a;

    public q0(boolean z) {
        this.f66894a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q0) && this.f66894a == ((q0) obj).f66894a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f66894a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("HandleImmersiveAdsVisibility(show=", ")", this.f66894a);
    }
}
