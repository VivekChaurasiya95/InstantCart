package androidx.compose.ui.text.input;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8522a;

    public static String a(int i2) {
        if (i2 == -1) {
            return "Unspecified";
        }
        if (i2 == 0) {
            return "None";
        }
        if (i2 == 1) {
            return "Characters";
        }
        if (i2 == 2) {
            return "Words";
        }
        return i2 == 3 ? "Sentences" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            return this.f8522a == ((l) obj).f8522a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f8522a);
    }

    public final String toString() {
        return a(this.f8522a);
    }
}
