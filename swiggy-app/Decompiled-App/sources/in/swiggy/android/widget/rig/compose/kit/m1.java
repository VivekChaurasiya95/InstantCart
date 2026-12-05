package in.swiggy.android.widget.rig.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class m1 implements o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f77763a;

    public m1(int i2) {
        this.f77763a = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m1) && this.f77763a == ((m1) obj).f77763a;
    }

    public final int hashCode() {
        return Integer.hashCode(175) + (Integer.hashCode(this.f77763a) * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.j(this.f77763a, "Deterministic(calculatedHeightDp=", ", minimumHeightDp=175)");
    }
}
