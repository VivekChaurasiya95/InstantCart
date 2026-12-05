package androidx.compose.ui.text.style;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8669a;

    public final boolean equals(Object obj) {
        if (obj instanceof q) {
            return this.f8669a == ((q) obj).f8669a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f8669a);
    }

    public final String toString() {
        int i2 = this.f8669a;
        if (i2 == 1) {
            return "Linearity.Linear";
        }
        if (i2 == 2) {
            return "Linearity.FontHinting";
        }
        return i2 == 3 ? "Linearity.None" : "Invalid";
    }
}
