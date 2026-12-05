package androidx.compose.ui.graphics;

/* JADX INFO: loaded from: classes.dex */
public final class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7079a;

    public final boolean equals(Object obj) {
        if (obj instanceof d1) {
            return this.f7079a == ((d1) obj).f7079a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f7079a);
    }

    public final String toString() {
        int i2 = this.f7079a;
        if (i2 == 0) {
            return "Miter";
        }
        if (i2 == 1) {
            return "Round";
        }
        return i2 == 2 ? "Bevel" : "Unknown";
    }
}
