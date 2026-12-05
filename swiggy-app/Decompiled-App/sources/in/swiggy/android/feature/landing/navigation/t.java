package in.swiggy.android.feature.landing.navigation;

/* JADX INFO: loaded from: classes6.dex */
public final class t extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f49295a;

    public t(boolean z) {
        this.f49295a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t) && this.f49295a == ((t) obj).f49295a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f49295a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("SetStatusBarModeTransparent(isModeTransparent=", ")", this.f49295a);
    }
}
