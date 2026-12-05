package androidx.compose.ui.text.style;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final r f8670c = new r(2, false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final r f8671d = new r(1, true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8672a;
    public final boolean b;

    public r(int i2, boolean z) {
        this.f8672a = i2;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f8672a == rVar.f8672a && this.b == rVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Integer.hashCode(this.f8672a) * 31);
    }

    public final String toString() {
        if (equals(f8670c)) {
            return "TextMotion.Static";
        }
        return equals(f8671d) ? "TextMotion.Animated" : "Invalid";
    }
}
