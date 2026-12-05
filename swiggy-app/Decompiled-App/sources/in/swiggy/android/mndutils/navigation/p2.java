package in.swiggy.android.mndutils.navigation;

/* JADX INFO: loaded from: classes6.dex */
public final class p2 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f57354a;

    public p2(int i2) {
        this.f57354a = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p2) && this.f57354a == ((p2) obj).f57354a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f57354a);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.j(this.f57354a, "ScrollToPosition(position=", ")");
    }
}
