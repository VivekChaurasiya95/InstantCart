package com.google.android.exoplayer2;

import android.util.Pair;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c2 implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z1 f17121a = new z1();

    public int a(boolean z) {
        return p() ? -1 : 0;
    }

    public abstract int b(Object obj);

    public int c(boolean z) {
        if (p()) {
            return -1;
        }
        return o() - 1;
    }

    public final int d(int i2, a2 a2Var, b2 b2Var, int i3, boolean z) {
        int i4 = f(i2, a2Var, false).f16859c;
        if (m(i4, b2Var, 0L).p != i2) {
            return i2 + 1;
        }
        int iE = e(i4, i3, z);
        if (iE == -1) {
            return -1;
        }
        return m(iE, b2Var, 0L).o;
    }

    public int e(int i2, int i3, boolean z) {
        if (i3 == 0) {
            if (i2 == c(z)) {
                return -1;
            }
            return i2 + 1;
        }
        if (i3 == 1) {
            return i2;
        }
        if (i3 == 2) {
            return i2 == c(z) ? a(z) : i2 + 1;
        }
        kotlinx.io.a.z();
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof c2) {
                c2 c2Var = (c2) obj;
                if (c2Var.o() == o() && c2Var.h() == h()) {
                    b2 b2Var = new b2();
                    a2 a2Var = new a2();
                    b2 b2Var2 = new b2();
                    a2 a2Var2 = new a2();
                    for (int i2 = 0; i2 < o(); i2++) {
                        if (m(i2, b2Var, 0L).equals(c2Var.m(i2, b2Var2, 0L))) {
                        }
                    }
                    for (int i3 = 0; i3 < h(); i3++) {
                        if (f(i3, a2Var, true).equals(c2Var.f(i3, a2Var2, true))) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public abstract a2 f(int i2, a2 a2Var, boolean z);

    public a2 g(Object obj, a2 a2Var) {
        return f(b(obj), a2Var, true);
    }

    public abstract int h();

    public final int hashCode() {
        b2 b2Var = new b2();
        a2 a2Var = new a2();
        int iO = o() + 217;
        for (int i2 = 0; i2 < o(); i2++) {
            iO = (iO * 31) + m(i2, b2Var, 0L).hashCode();
        }
        int iH = h() + (iO * 31);
        for (int i3 = 0; i3 < h(); i3++) {
            iH = (iH * 31) + f(i3, a2Var, true).hashCode();
        }
        return iH;
    }

    public final Pair i(b2 b2Var, a2 a2Var, int i2, long j2) {
        Pair pairJ = j(b2Var, a2Var, i2, j2, 0L);
        pairJ.getClass();
        return pairJ;
    }

    public final Pair j(b2 b2Var, a2 a2Var, int i2, long j2, long j3) {
        com.google.android.exoplayer2.util.c.h(i2, o());
        m(i2, b2Var, j3);
        if (j2 == -9223372036854775807L) {
            j2 = b2Var.f17104m;
            if (j2 == -9223372036854775807L) {
                return null;
            }
        }
        int i3 = b2Var.o;
        f(i3, a2Var, false);
        while (i3 < b2Var.p && a2Var.f16861e != j2) {
            int i4 = i3 + 1;
            if (f(i4, a2Var, false).f16861e > j2) {
                break;
            }
            i3 = i4;
        }
        f(i3, a2Var, true);
        long jMin = j2 - a2Var.f16861e;
        long j4 = a2Var.f16860d;
        if (j4 != -9223372036854775807L) {
            jMin = Math.min(jMin, j4 - 1);
        }
        long jMax = Math.max(0L, jMin);
        Object obj = a2Var.b;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(jMax));
    }

    public int k(int i2, int i3, boolean z) {
        if (i3 == 0) {
            if (i2 == a(z)) {
                return -1;
            }
            return i2 - 1;
        }
        if (i3 == 1) {
            return i2;
        }
        if (i3 == 2) {
            return i2 == a(z) ? c(z) : i2 - 1;
        }
        kotlinx.io.a.z();
        return 0;
    }

    public abstract Object l(int i2);

    public abstract b2 m(int i2, b2 b2Var, long j2);

    public final void n(int i2, b2 b2Var) {
        m(i2, b2Var, 0L);
    }

    public abstract int o();

    public final boolean p() {
        return o() == 0;
    }
}
