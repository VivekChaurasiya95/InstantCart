package androidx.compose.ui.text.font;

/* JADX INFO: loaded from: classes.dex */
public final class b implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8413a;

    public b(int i2) {
        this.f8413a = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f8413a == ((b) obj).f8413a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f8413a);
    }

    public final String toString() {
        return defpackage.w.o(new StringBuilder("AndroidFontResolveInterceptor(fontWeightAdjustment="), this.f8413a, ')');
    }
}
