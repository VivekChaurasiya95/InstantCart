package androidx.compose.ui.text.font;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8446a;

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            return this.f8446a == ((p) obj).f8446a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f8446a);
    }

    public final String toString() {
        int i2 = this.f8446a;
        if (i2 == 0) {
            return "Normal";
        }
        return i2 == 1 ? "Italic" : "Invalid";
    }
}
