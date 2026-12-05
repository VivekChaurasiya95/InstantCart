package androidx.compose.ui.focus;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6955a;

    public static String a(int i2) {
        if (i2 == 1) {
            return "Next";
        }
        if (i2 == 2) {
            return "Previous";
        }
        if (i2 == 3) {
            return "Left";
        }
        if (i2 == 4) {
            return "Right";
        }
        if (i2 == 5) {
            return "Up";
        }
        if (i2 == 6) {
            return "Down";
        }
        if (i2 == 7) {
            return "Enter";
        }
        return i2 == 8 ? "Exit" : "Invalid FocusDirection";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            return this.f6955a == ((e) obj).f6955a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f6955a);
    }

    public final String toString() {
        return a(this.f6955a);
    }
}
