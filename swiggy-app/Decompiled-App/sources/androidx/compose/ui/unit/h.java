package androidx.compose.ui.unit;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8730a;

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            return this.f8730a == ((h) obj).f8730a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f8730a);
    }

    public final String toString() {
        long j2 = this.f8730a;
        if (j2 == 9205357640488583168L) {
            return "DpOffset.Unspecified";
        }
        return "(" + ((Object) g.d(Float.intBitsToFloat((int) (j2 >> 32)))) + ", " + ((Object) g.d(Float.intBitsToFloat((int) (4294967295L & j2)))) + ')';
    }
}
