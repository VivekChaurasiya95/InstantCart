package in.swiggy.android.mvvm.home;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f57563a;

    public d0(boolean z) {
        this.f57563a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d0) && this.f57563a == ((d0) obj).f57563a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f57563a) + 3393167;
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("LogAppLaunchEnd(deeplink=nux, isNewSplashEnabled=", ")", this.f57563a);
    }
}
