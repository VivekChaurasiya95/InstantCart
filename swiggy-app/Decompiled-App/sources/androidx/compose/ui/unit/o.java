package androidx.compose.ui.unit;

/* JADX INFO: loaded from: classes.dex */
public final class o {
    public static final p[] b = {new p(0), new p(4294967296L), new p(8589934592L)};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f8739c = com.google.android.gms.dynamite.f.F0(0, Float.NaN);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8740a;

    public static final boolean a(long j2, long j3) {
        return j2 == j3;
    }

    public static final long b(long j2) {
        return b[(int) ((j2 & 1095216660480L) >>> 32)].f8741a;
    }

    public static final float c(long j2) {
        return Float.intBitsToFloat((int) (j2 & 4294967295L));
    }

    public static final boolean d(long j2) {
        return (j2 & 1095216660480L) == 4294967296L;
    }

    public static String e(long j2) {
        long jB = b(j2);
        if (p.a(jB, 0L)) {
            return "Unspecified";
        }
        if (p.a(jB, 4294967296L)) {
            return c(j2) + ".sp";
        }
        if (!p.a(jB, 8589934592L)) {
            return "Invalid";
        }
        return c(j2) + ".em";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o) {
            return this.f8740a == ((o) obj).f8740a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f8740a);
    }

    public final String toString() {
        return e(this.f8740a);
    }
}
