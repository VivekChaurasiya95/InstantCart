package in.swiggy.android.mvvm.home;

/* JADX INFO: loaded from: classes.dex */
public final class p extends c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f57600a;

    public p(boolean z) {
        this.f57600a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p) && this.f57600a == ((p) obj).f57600a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f57600a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("HideSwiggySplashImage(addPreDrawCheck=", ")", this.f57600a);
    }
}
