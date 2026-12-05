package androidx.compose.ui.semantics;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8221a;

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            return this.f8221a == ((h) obj).f8221a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f8221a);
    }

    public final String toString() {
        int i2 = this.f8221a;
        if (i2 == 0) {
            return "Polite";
        }
        return i2 == 1 ? "Assertive" : "Unknown";
    }
}
