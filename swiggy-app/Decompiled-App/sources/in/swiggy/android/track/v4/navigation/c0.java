package in.swiggy.android.track.v4.navigation;

/* JADX INFO: loaded from: classes7.dex */
public final class c0 extends o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f66856a;

    public c0(boolean z) {
        this.f66856a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c0) && this.f66856a == ((c0) obj).f66856a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f66856a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("SetWindowStatusBarToTransparent(isAdsDisplayed=", ")", this.f66856a);
    }
}
