package androidx.compose.ui.text.font;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8447a;

    public final boolean equals(Object obj) {
        if (obj instanceof q) {
            return this.f8447a == ((q) obj).f8447a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f8447a);
    }

    public final String toString() {
        int i2 = this.f8447a;
        if (i2 == 0) {
            return "None";
        }
        if (i2 == 1) {
            return "Weight";
        }
        if (i2 == 2) {
            return "Style";
        }
        return i2 == 65535 ? "All" : "Invalid";
    }
}
