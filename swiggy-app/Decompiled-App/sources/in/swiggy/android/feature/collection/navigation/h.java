package in.swiggy.android.feature.collection.navigation;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f48097a;

    public h(boolean z) {
        this.f48097a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && this.f48097a == ((h) obj).f48097a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f48097a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("HideOverlays(show=", ")", this.f48097a);
    }
}
