package in.swiggy.android.feature.landing.navigation;

/* JADX INFO: loaded from: classes6.dex */
public final class s extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f49294a;

    public s(boolean z) {
        this.f49294a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s) && this.f49294a == ((s) obj).f49294a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f49294a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("SetStatusBarIconColor(isIconLight=", ")", this.f49294a);
    }
}
