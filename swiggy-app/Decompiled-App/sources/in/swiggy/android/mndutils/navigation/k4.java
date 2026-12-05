package in.swiggy.android.mndutils.navigation;

/* JADX INFO: loaded from: classes6.dex */
public final class k4 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f57318a;

    public k4(boolean z) {
        this.f57318a = z;
    }

    public final boolean a() {
        return this.f57318a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k4) && this.f57318a == ((k4) obj).f57318a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f57318a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("ToggleAppBarLayoutWithoutAnimation(show=", ")", this.f57318a);
    }
}
