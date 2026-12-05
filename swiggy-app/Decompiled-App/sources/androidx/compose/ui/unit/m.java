package androidx.compose.ui.unit;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8737a;

    public static boolean a(long j2, Object obj) {
        return (obj instanceof m) && j2 == ((m) obj).f8737a;
    }

    public static final boolean b(long j2, long j3) {
        return j2 == j3;
    }

    public static String c(long j2) {
        return ((int) (j2 >> 32)) + " x " + ((int) (j2 & 4294967295L));
    }

    public final boolean equals(Object obj) {
        return a(this.f8737a, obj);
    }

    public final int hashCode() {
        return Long.hashCode(this.f8737a);
    }

    public final String toString() {
        return c(this.f8737a);
    }
}
