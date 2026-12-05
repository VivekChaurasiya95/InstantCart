package androidx.compose.foundation.lazy.layout;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f4021a;

    public l(float f2) {
        this.f4021a = f2;
    }

    @Override // androidx.compose.foundation.lazy.layout.y
    public final int a(int i2) {
        return kotlin.math.c.b(i2 * 0.1f);
    }

    @Override // androidx.compose.foundation.lazy.layout.y
    public final int b(int i2) {
        return kotlin.math.c.b(i2 * this.f4021a);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof l) && ((l) obj).f4021a == this.f4021a;
    }

    public final int hashCode() {
        return Float.hashCode(0.1f) + (Float.hashCode(this.f4021a) * 31);
    }
}
