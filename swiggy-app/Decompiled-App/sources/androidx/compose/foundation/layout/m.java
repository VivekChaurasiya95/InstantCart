package androidx.compose.foundation.layout;

/* JADX INFO: loaded from: classes3.dex */
public final class m extends androidx.compose.ui.p implements androidx.compose.ui.node.w {
    public float o;
    public boolean p;

    public final long a1(long j2, boolean z) {
        int iRound;
        int iH = androidx.compose.ui.unit.b.h(j2);
        if (iH == Integer.MAX_VALUE || (iRound = Math.round(iH * this.o)) <= 0) {
            return 0L;
        }
        if (!z || c.e(iRound, iH, j2)) {
            return (((long) iRound) << 32) | (((long) iH) & 4294967295L);
        }
        return 0L;
    }

    @Override // androidx.compose.ui.node.w
    public final int b(androidx.compose.ui.node.n0 n0Var, androidx.compose.ui.layout.y0 y0Var, int i2) {
        return i2 != Integer.MAX_VALUE ? Math.round(i2 * this.o) : y0Var.H(i2);
    }

    public final long b1(long j2, boolean z) {
        int iRound;
        int i2 = androidx.compose.ui.unit.b.i(j2);
        if (i2 == Integer.MAX_VALUE || (iRound = Math.round(i2 / this.o)) <= 0) {
            return 0L;
        }
        if (!z || c.e(i2, iRound, j2)) {
            return (((long) i2) << 32) | (((long) iRound) & 4294967295L);
        }
        return 0L;
    }

    public final long c1(long j2, boolean z) {
        int iJ = androidx.compose.ui.unit.b.j(j2);
        int iRound = Math.round(iJ * this.o);
        if (iRound <= 0) {
            return 0L;
        }
        if (!z || c.e(iRound, iJ, j2)) {
            return (((long) iRound) << 32) | (((long) iJ) & 4294967295L);
        }
        return 0L;
    }

    @Override // androidx.compose.ui.node.w
    public final int d(androidx.compose.ui.node.n0 n0Var, androidx.compose.ui.layout.y0 y0Var, int i2) {
        return i2 != Integer.MAX_VALUE ? Math.round(i2 / this.o) : y0Var.y(i2);
    }

    public final long d1(long j2, boolean z) {
        int iK = androidx.compose.ui.unit.b.k(j2);
        int iRound = Math.round(iK / this.o);
        if (iRound <= 0) {
            return 0L;
        }
        if (!z || c.e(iK, iRound, j2)) {
            return (((long) iK) << 32) | (((long) iRound) & 4294967295L);
        }
        return 0L;
    }

    @Override // androidx.compose.ui.node.w
    public final int e(androidx.compose.ui.node.n0 n0Var, androidx.compose.ui.layout.y0 y0Var, int i2) {
        return i2 != Integer.MAX_VALUE ? Math.round(i2 / this.o) : y0Var.b(i2);
    }

    @Override // androidx.compose.ui.node.w
    public final int f(androidx.compose.ui.node.n0 n0Var, androidx.compose.ui.layout.y0 y0Var, int i2) {
        return i2 != Integer.MAX_VALUE ? Math.round(i2 * this.o) : y0Var.O(i2);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00bf  */
    @Override // androidx.compose.ui.node.w
    public final androidx.compose.ui.layout.a1 i(androidx.compose.ui.layout.b1 b1Var, androidx.compose.ui.layout.y0 y0Var, long j2) {
        long jA1;
        if (this.p) {
            jA1 = a1(j2, true);
            if (androidx.compose.ui.unit.m.b(jA1, 0L)) {
                jA1 = b1(j2, true);
                if (androidx.compose.ui.unit.m.b(jA1, 0L)) {
                    jA1 = c1(j2, true);
                    if (androidx.compose.ui.unit.m.b(jA1, 0L)) {
                        jA1 = d1(j2, true);
                        if (androidx.compose.ui.unit.m.b(jA1, 0L)) {
                            jA1 = a1(j2, false);
                            if (androidx.compose.ui.unit.m.b(jA1, 0L)) {
                                jA1 = b1(j2, false);
                                if (androidx.compose.ui.unit.m.b(jA1, 0L)) {
                                    jA1 = c1(j2, false);
                                    if (androidx.compose.ui.unit.m.b(jA1, 0L)) {
                                        jA1 = d1(j2, false);
                                        if (androidx.compose.ui.unit.m.b(jA1, 0L)) {
                                            jA1 = 0;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            jA1 = b1(j2, true);
            if (androidx.compose.ui.unit.m.b(jA1, 0L)) {
                jA1 = a1(j2, true);
                if (androidx.compose.ui.unit.m.b(jA1, 0L)) {
                    jA1 = d1(j2, true);
                    if (androidx.compose.ui.unit.m.b(jA1, 0L)) {
                        jA1 = c1(j2, true);
                        if (androidx.compose.ui.unit.m.b(jA1, 0L)) {
                            jA1 = b1(j2, false);
                            if (androidx.compose.ui.unit.m.b(jA1, 0L)) {
                                jA1 = a1(j2, false);
                                if (androidx.compose.ui.unit.m.b(jA1, 0L)) {
                                    jA1 = d1(j2, false);
                                    if (androidx.compose.ui.unit.m.b(jA1, 0L)) {
                                        jA1 = c1(j2, false);
                                        if (androidx.compose.ui.unit.m.b(jA1, 0L)) {
                                            jA1 = 0;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (!androidx.compose.ui.unit.m.b(jA1, 0L)) {
            int i2 = (int) (jA1 >> 32);
            int i3 = (int) (4294967295L & jA1);
            if (!((i2 >= 0) & (i3 >= 0))) {
                androidx.compose.ui.unit.j.a("width and height must be >= 0");
            }
            j2 = androidx.compose.ui.unit.c.h(i2, i2, i3, i3);
        }
        androidx.compose.ui.layout.t1 t1VarR = y0Var.R(j2);
        return b1Var.c0(t1VarR.f7711a, t1VarR.b, kotlin.collections.p0.c(), new androidx.compose.foundation.p1(t1VarR, 1));
    }
}
