package in.swiggy.android.mndutils.navigation;

/* JADX INFO: loaded from: classes6.dex */
public final class y0 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f57428a;

    public y0(boolean z) {
        this.f57428a = z;
    }

    public final boolean a() {
        return this.f57428a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y0) && this.f57428a == ((y0) obj).f57428a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f57428a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("LaunchImRatingCrouton(show=", ")", this.f57428a);
    }
}
