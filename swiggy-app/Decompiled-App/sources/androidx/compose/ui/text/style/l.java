package androidx.compose.ui.text.style;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8663a;

    public static String a(int i2) {
        if (i2 == 1) {
            return "Ltr";
        }
        if (i2 == 2) {
            return "Rtl";
        }
        if (i2 == 3) {
            return "Content";
        }
        if (i2 == 4) {
            return "ContentOrLtr";
        }
        if (i2 == 5) {
            return "ContentOrRtl";
        }
        return i2 == 0 ? "Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            return this.f8663a == ((l) obj).f8663a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f8663a);
    }

    public final String toString() {
        return a(this.f8663a);
    }
}
