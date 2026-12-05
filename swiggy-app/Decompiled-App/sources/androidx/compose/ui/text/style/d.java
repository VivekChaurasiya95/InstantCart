package androidx.compose.ui.text.style;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8648a;

    public static String a(int i2) {
        if (i2 == 1) {
            return "Hyphens.None";
        }
        if (i2 == 2) {
            return "Hyphens.Auto";
        }
        return i2 == 0 ? "Hyphens.Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f8648a == ((d) obj).f8648a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f8648a);
    }

    public final String toString() {
        return a(this.f8648a);
    }
}
