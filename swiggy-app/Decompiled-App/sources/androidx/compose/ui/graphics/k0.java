package androidx.compose.ui.graphics;

/* JADX INFO: loaded from: classes.dex */
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7124a;

    public final boolean equals(Object obj) {
        if (obj instanceof k0) {
            return this.f7124a == ((k0) obj).f7124a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f7124a);
    }

    public final String toString() {
        int i2 = this.f7124a;
        if (i2 == 0) {
            return "Argb8888";
        }
        if (i2 == 1) {
            return "Alpha8";
        }
        if (i2 == 2) {
            return "Rgb565";
        }
        if (i2 == 3) {
            return "F16";
        }
        return i2 == 4 ? "Gpu" : "Unknown";
    }
}
