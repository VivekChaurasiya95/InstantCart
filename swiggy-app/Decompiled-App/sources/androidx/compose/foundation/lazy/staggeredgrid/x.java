package androidx.compose.foundation.lazy.staggeredgrid;

/* JADX INFO: loaded from: classes3.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4256a;

    public x(int i2) {
        this.f4256a = i2;
        if (i2 > 0) {
            return;
        }
        androidx.compose.foundation.internal.a.a("grid with no rows/columns");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x) {
            return this.f4256a == ((x) obj).f4256a;
        }
        return false;
    }

    public final int hashCode() {
        return -this.f4256a;
    }
}
