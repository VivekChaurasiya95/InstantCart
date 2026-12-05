package in.swiggy.android.widget.menu.header.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class u implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f75606a;

    public u(int i2) {
        this.f75606a = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u) && this.f75606a == ((u) obj).f75606a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f75606a);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.j(this.f75606a, "OfferImpression(index=", ")");
    }
}
