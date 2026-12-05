package androidx.compose.ui.text.style;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8654a;

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            return this.f8654a == ((g) obj).f8654a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f8654a);
    }

    public final String toString() {
        int i2 = this.f8654a;
        if (i2 == 0) {
            return "LineHeightStyle.Mode.Fixed";
        }
        if (i2 == 1) {
            return "LineHeightStyle.Mode.Minimum";
        }
        return i2 == 2 ? "LineHeightStyle.Mode.Tight" : "Invalid";
    }
}
