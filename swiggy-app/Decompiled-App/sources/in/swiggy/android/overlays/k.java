package in.swiggy.android.overlays;

/* JADX INFO: loaded from: classes.dex */
public final class k extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f61427a;

    public k(boolean z) {
        this.f61427a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k) && this.f61427a == ((k) obj).f61427a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f61427a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("Show(animate=", ")", this.f61427a);
    }
}
