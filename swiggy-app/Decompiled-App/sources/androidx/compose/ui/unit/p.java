package androidx.compose.ui.unit;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8741a;

    public static final boolean a(long j2, long j3) {
        return j2 == j3;
    }

    public static String b(long j2) {
        if (a(j2, 0L)) {
            return "Unspecified";
        }
        if (a(j2, 4294967296L)) {
            return "Sp";
        }
        return a(j2, 8589934592L) ? "Em" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            return this.f8741a == ((p) obj).f8741a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f8741a);
    }

    public final String toString() {
        return b(this.f8741a);
    }
}
