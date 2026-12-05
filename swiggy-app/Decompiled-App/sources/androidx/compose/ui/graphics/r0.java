package androidx.compose.ui.graphics;

/* JADX INFO: loaded from: classes.dex */
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7218a;

    public final boolean equals(Object obj) {
        if (obj instanceof r0) {
            return this.f7218a == ((r0) obj).f7218a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f7218a);
    }

    public final String toString() {
        int i2 = this.f7218a;
        if (i2 == 0) {
            return "NonZero";
        }
        return i2 == 1 ? "EvenOdd" : "Unknown";
    }
}
