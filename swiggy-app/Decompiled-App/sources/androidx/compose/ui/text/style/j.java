package androidx.compose.ui.text.style;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8659a;

    public static String a(int i2) {
        if (i2 == 1) {
            return "Left";
        }
        if (i2 == 2) {
            return "Right";
        }
        if (i2 == 3) {
            return "Center";
        }
        if (i2 == 4) {
            return "Justify";
        }
        if (i2 == 5) {
            return "Start";
        }
        if (i2 == 6) {
            return "End";
        }
        return i2 == 0 ? "Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            return this.f8659a == ((j) obj).f8659a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f8659a);
    }

    public final String toString() {
        return a(this.f8659a);
    }
}
