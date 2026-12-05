package androidx.compose.ui.unit;

import defpackage.w;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8732a;

    public /* synthetic */ k(long j2) {
        this.f8732a = j2;
    }

    public static long a(int i2, int i3, int i4, long j2) {
        if ((i4 & 1) != 0) {
            i2 = (int) (j2 >> 32);
        }
        if ((i4 & 2) != 0) {
            i3 = (int) (j2 & 4294967295L);
        }
        return (((long) i3) & 4294967295L) | (((long) i2) << 32);
    }

    public static final boolean b(long j2, long j3) {
        return j2 == j3;
    }

    public static final long c(long j2, long j3) {
        return (((long) (((int) (j2 >> 32)) - ((int) (j3 >> 32)))) << 32) | (((long) (((int) (j2 & 4294967295L)) - ((int) (j3 & 4294967295L)))) & 4294967295L);
    }

    public static final long d(long j2, long j3) {
        return (((long) (((int) (j2 >> 32)) + ((int) (j3 >> 32)))) << 32) | (((long) (((int) (j2 & 4294967295L)) + ((int) (j3 & 4294967295L)))) & 4294967295L);
    }

    public static String e(long j2) {
        StringBuilder sb = new StringBuilder("(");
        sb.append((int) (j2 >> 32));
        sb.append(", ");
        return w.o(sb, (int) (j2 & 4294967295L), ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            return this.f8732a == ((k) obj).f8732a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f8732a);
    }

    public final String toString() {
        return e(this.f8732a);
    }
}
