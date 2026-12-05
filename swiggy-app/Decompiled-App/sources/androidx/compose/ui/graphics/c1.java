package androidx.compose.ui.graphics;

/* JADX INFO: loaded from: classes.dex */
public final class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7026a;

    public final boolean equals(Object obj) {
        if (obj instanceof c1) {
            return this.f7026a == ((c1) obj).f7026a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f7026a);
    }

    public final String toString() {
        int i2 = this.f7026a;
        if (i2 == 0) {
            return "Butt";
        }
        if (i2 == 1) {
            return "Round";
        }
        return i2 == 2 ? "Square" : "Unknown";
    }
}
