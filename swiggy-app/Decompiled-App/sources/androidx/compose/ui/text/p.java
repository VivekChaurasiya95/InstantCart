package androidx.compose.ui.text;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8565a;

    public static String a(int i2) {
        if (i2 == 0) {
            return "EmojiSupportMatch.Default";
        }
        if (i2 == 1) {
            return "EmojiSupportMatch.None";
        }
        if (i2 == 2) {
            return "EmojiSupportMatch.All";
        }
        return "Invalid(value=" + i2 + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            return this.f8565a == ((p) obj).f8565a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f8565a);
    }

    public final String toString() {
        return a(this.f8565a);
    }
}
