package in.swiggy.android.track.v4.navigation;

/* JADX INFO: loaded from: classes7.dex */
public final class b0 extends o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f66853a;

    public b0(boolean z) {
        this.f66853a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b0) && this.f66853a == ((b0) obj).f66853a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f66853a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("SetToolbarIconColor(dark=", ")", this.f66853a);
    }
}
