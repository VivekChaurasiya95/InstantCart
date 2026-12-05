package in.swiggy.android.track.v4.navigation;

/* JADX INFO: loaded from: classes7.dex */
public final class y extends o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f66909a;

    public y(int i2) {
        this.f66909a = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y) && this.f66909a == ((y) obj).f66909a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f66909a);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.j(this.f66909a, "ScrollToPosition(position=", ")");
    }
}
