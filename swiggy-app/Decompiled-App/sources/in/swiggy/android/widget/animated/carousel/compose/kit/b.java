package in.swiggy.android.widget.animated.carousel.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f68894a;

    public b(int i2) {
        this.f68894a = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f68894a == ((b) obj).f68894a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f68894a);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.j(this.f68894a, "DecrementTap(index=", ")");
    }
}
