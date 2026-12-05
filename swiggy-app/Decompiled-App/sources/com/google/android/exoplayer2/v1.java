package com.google.android.exoplayer2;

/* JADX INFO: loaded from: classes3.dex */
public final class v1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final v1 f19777c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f19778a;
    public final long b;

    static {
        v1 v1Var = new v1(0L, 0L);
        new v1(Long.MAX_VALUE, Long.MAX_VALUE);
        new v1(Long.MAX_VALUE, 0L);
        new v1(0L, Long.MAX_VALUE);
        f19777c = v1Var;
    }

    public v1(long j2, long j3) {
        com.google.android.exoplayer2.util.c.e(j2 >= 0);
        com.google.android.exoplayer2.util.c.e(j3 >= 0);
        this.f19778a = j2;
        this.b = j3;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x005d A[RETURN] */
    public final long a(long j2, long j3, long j4) {
        long j5 = this.f19778a;
        long j6 = this.b;
        if (j5 == 0 && j6 == 0) {
            return j2;
        }
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        long j7 = j2 - j5;
        if (((j5 ^ j2) & (j2 ^ j7)) < 0) {
            j7 = Long.MIN_VALUE;
        }
        long j8 = j2 + j6;
        if (((j6 ^ j8) & (j2 ^ j8)) < 0) {
            j8 = Long.MAX_VALUE;
        }
        boolean z = false;
        boolean z2 = j7 <= j3 && j3 <= j8;
        if (j7 <= j4 && j4 <= j8) {
            z = true;
        }
        if (z2 && z) {
            if (Math.abs(j3 - j2) <= Math.abs(j4 - j2)) {
                return j3;
            }
            return j4;
        }
        if (!z2) {
            if (z) {
                return j4;
            }
            return j7;
        }
        return j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && v1.class == obj.getClass()) {
            v1 v1Var = (v1) obj;
            if (this.f19778a == v1Var.f19778a && this.b == v1Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.f19778a) * 31) + ((int) this.b);
    }
}
