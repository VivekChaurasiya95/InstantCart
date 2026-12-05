package in.swiggy.android.mndutils.navigation;

/* JADX INFO: loaded from: classes6.dex */
public final class l0 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f57320a;

    public l0(boolean z) {
        this.f57320a = z;
    }

    public final boolean a() {
        return this.f57320a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l0) && this.f57320a == ((l0) obj).f57320a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f57320a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("HideShimmerLayout(isFailedState=", ")", this.f57320a);
    }
}
