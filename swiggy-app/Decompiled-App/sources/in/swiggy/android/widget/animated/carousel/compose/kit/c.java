package in.swiggy.android.widget.animated.carousel.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f68895a;

    public c(int i2) {
        this.f68895a = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f68895a == ((c) obj).f68895a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f68895a);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.j(this.f68895a, "DynamicWidgetTap(index=", ")");
    }
}
