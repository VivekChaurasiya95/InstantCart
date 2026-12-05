package androidx.compose.ui.unit;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8731a;

    public static final float a(long j2) {
        return Float.intBitsToFloat((int) (j2 & 4294967295L));
    }

    public static final float b(long j2) {
        return Float.intBitsToFloat((int) (j2 >> 32));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            return this.f8731a == ((i) obj).f8731a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f8731a);
    }

    public final String toString() {
        long j2 = this.f8731a;
        if (j2 == 9205357640488583168L) {
            return "DpSize.Unspecified";
        }
        return ((Object) g.d(b(j2))) + " x " + ((Object) g.d(a(j2)));
    }
}
