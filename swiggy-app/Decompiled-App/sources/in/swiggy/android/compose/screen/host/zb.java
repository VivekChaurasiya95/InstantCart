package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public final class zb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36004a;
    public final float b;

    public zb(float f2, int i2) {
        this.f36004a = i2;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zb)) {
            return false;
        }
        zb zbVar = (zb) obj;
        return this.f36004a == zbVar.f36004a && Float.compare(this.b, zbVar.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Integer.hashCode(this.f36004a) * 31);
    }

    public final String toString() {
        return "MenuFilterScrollTarget(index=" + this.f36004a + ", stickyTopOffsetDp=" + this.b + ")";
    }
}
