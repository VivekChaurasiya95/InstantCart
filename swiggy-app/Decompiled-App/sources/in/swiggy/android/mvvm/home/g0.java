package in.swiggy.android.mvvm.home;

/* JADX INFO: loaded from: classes.dex */
public final class g0 extends c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f57576a;

    public g0(boolean z) {
        this.f57576a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g0) && this.f57576a == ((g0) obj).f57576a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f57576a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("NotifyBottomBarVisibility(visible=", ")", this.f57576a);
    }
}
