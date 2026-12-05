package androidx.compose.ui.text;

/* JADX INFO: loaded from: classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f0 f8403c = new f0(0, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f8404a;
    public final int b;

    public f0(boolean z) {
        this.f8404a = z;
        this.b = 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return this.f8404a == f0Var.f8404a && this.b == f0Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Boolean.hashCode(this.f8404a) * 31);
    }

    public final String toString() {
        return "PlatformParagraphStyle(includeFontPadding=" + this.f8404a + ", emojiSupportMatch=" + ((Object) p.a(this.b)) + ')';
    }

    public f0(int i2, boolean z) {
        this.f8404a = z;
        this.b = i2;
    }
}
