package in.swiggy.android.mndutils.navigation;

/* JADX INFO: loaded from: classes6.dex */
public final class g0 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f57280a;

    public g0(boolean z) {
        this.f57280a = z;
    }

    public final boolean a() {
        return this.f57280a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g0) && this.f57280a == ((g0) obj).f57280a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f57280a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("HideFloatyIfVisible(shouldAnimate=", ")", this.f57280a);
    }
}
