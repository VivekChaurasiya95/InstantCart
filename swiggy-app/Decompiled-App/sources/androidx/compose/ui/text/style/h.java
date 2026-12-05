package androidx.compose.ui.text.style;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8655a;

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            return this.f8655a == ((h) obj).f8655a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f8655a);
    }

    public final String toString() {
        int i2 = this.f8655a;
        if (i2 == 1) {
            return "LineHeightStyle.Trim.FirstLineTop";
        }
        if (i2 == 16) {
            return "LineHeightStyle.Trim.LastLineBottom";
        }
        if (i2 == 17) {
            return "LineHeightStyle.Trim.Both";
        }
        return i2 == 0 ? "LineHeightStyle.Trim.None" : "Invalid";
    }
}
