package in.swiggy.android.mndutils.navigation;

/* JADX INFO: loaded from: classes6.dex */
public final class w2 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f57412a;

    public w2(boolean z) {
        this.f57412a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w2) && this.f57412a == ((w2) obj).f57412a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f57412a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("SetStatusBarIconColor(isLightTheme=", ")", this.f57412a);
    }
}
