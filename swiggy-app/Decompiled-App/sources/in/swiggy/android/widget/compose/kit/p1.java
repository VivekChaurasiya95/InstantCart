package in.swiggy.android.widget.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class p1 extends a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f69941a;

    public p1(int i2) {
        this.f69941a = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p1) && this.f69941a == ((p1) obj).f69941a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f69941a);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.j(this.f69941a, "PlayRefreshSound(resource=", ")");
    }
}
