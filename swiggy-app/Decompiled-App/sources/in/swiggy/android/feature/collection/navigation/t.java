package in.swiggy.android.feature.collection.navigation;

/* JADX INFO: loaded from: classes6.dex */
public final class t extends a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f48123a;

    public t(boolean z) {
        this.f48123a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t) && this.f48123a == ((t) obj).f48123a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f48123a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("SetStatusBarIconColor(isIconLight=", ")", this.f48123a);
    }
}
