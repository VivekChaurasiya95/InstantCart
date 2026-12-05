package androidx.compose.foundation.layout;

/* JADX INFO: loaded from: classes.dex */
public final class o2 extends androidx.compose.ui.p implements androidx.compose.ui.node.w {
    public float o;
    public float p;
    public float q;
    public float r;
    public boolean s;

    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    public final long a1(androidx.compose.ui.layout.b1 b1Var) {
        int iS;
        int iS2;
        int iS3;
        int i2 = 0;
        if (Float.isNaN(this.q)) {
            iS = Integer.MAX_VALUE;
        } else {
            iS = b1Var.S(this.q);
            if (iS < 0) {
                iS = 0;
            }
        }
        if (Float.isNaN(this.r)) {
            iS2 = Integer.MAX_VALUE;
        } else {
            iS2 = b1Var.S(this.r);
            if (iS2 < 0) {
                iS2 = 0;
            }
        }
        if (Float.isNaN(this.o)) {
            iS3 = 0;
        } else {
            iS3 = b1Var.S(this.o);
            if (iS3 < 0) {
                iS3 = 0;
            }
            if (iS3 > iS) {
                iS3 = iS;
            }
            if (iS3 == Integer.MAX_VALUE) {
                iS3 = 0;
            }
        }
        if (!Float.isNaN(this.p)) {
            int iS4 = b1Var.S(this.p);
            if (iS4 < 0) {
                iS4 = 0;
            }
            if (iS4 > iS2) {
                iS4 = iS2;
            }
            if (iS4 != Integer.MAX_VALUE) {
                i2 = iS4;
            }
        }
        return androidx.compose.ui.unit.c.a(iS3, iS, i2, iS2);
    }

    @Override // androidx.compose.ui.node.w
    public final int b(androidx.compose.ui.node.n0 n0Var, androidx.compose.ui.layout.y0 y0Var, int i2) {
        long jA1 = a1(n0Var);
        if (androidx.compose.ui.unit.b.g(jA1)) {
            return androidx.compose.ui.unit.b.i(jA1);
        }
        if (!this.s) {
            i2 = androidx.compose.ui.unit.c.f(i2, jA1);
        }
        return androidx.compose.ui.unit.c.g(y0Var.H(i2), jA1);
    }

    @Override // androidx.compose.ui.node.w
    public final int d(androidx.compose.ui.node.n0 n0Var, androidx.compose.ui.layout.y0 y0Var, int i2) {
        long jA1 = a1(n0Var);
        if (androidx.compose.ui.unit.b.f(jA1)) {
            return androidx.compose.ui.unit.b.h(jA1);
        }
        if (!this.s) {
            i2 = androidx.compose.ui.unit.c.g(i2, jA1);
        }
        return androidx.compose.ui.unit.c.f(y0Var.y(i2), jA1);
    }

    @Override // androidx.compose.ui.node.w
    public final int e(androidx.compose.ui.node.n0 n0Var, androidx.compose.ui.layout.y0 y0Var, int i2) {
        long jA1 = a1(n0Var);
        if (androidx.compose.ui.unit.b.f(jA1)) {
            return androidx.compose.ui.unit.b.h(jA1);
        }
        if (!this.s) {
            i2 = androidx.compose.ui.unit.c.g(i2, jA1);
        }
        return androidx.compose.ui.unit.c.f(y0Var.b(i2), jA1);
    }

    @Override // androidx.compose.ui.node.w
    public final int f(androidx.compose.ui.node.n0 n0Var, androidx.compose.ui.layout.y0 y0Var, int i2) {
        long jA1 = a1(n0Var);
        if (androidx.compose.ui.unit.b.g(jA1)) {
            return androidx.compose.ui.unit.b.i(jA1);
        }
        if (!this.s) {
            i2 = androidx.compose.ui.unit.c.f(i2, jA1);
        }
        return androidx.compose.ui.unit.c.g(y0Var.O(i2), jA1);
    }

    @Override // androidx.compose.ui.node.w
    public final androidx.compose.ui.layout.a1 i(androidx.compose.ui.layout.b1 b1Var, androidx.compose.ui.layout.y0 y0Var, long j2) {
        int iK;
        int i2;
        int iJ;
        int iH;
        long jA;
        long jA1 = a1(b1Var);
        if (this.s) {
            jA = androidx.compose.ui.unit.c.e(j2, jA1);
        } else {
            if (Float.isNaN(this.o)) {
                iK = androidx.compose.ui.unit.b.k(j2);
                int i3 = androidx.compose.ui.unit.b.i(jA1);
                if (iK > i3) {
                    iK = i3;
                }
            } else {
                iK = androidx.compose.ui.unit.b.k(jA1);
            }
            if (Float.isNaN(this.q)) {
                i2 = androidx.compose.ui.unit.b.i(j2);
                int iK2 = androidx.compose.ui.unit.b.k(jA1);
                if (i2 < iK2) {
                    i2 = iK2;
                }
            } else {
                i2 = androidx.compose.ui.unit.b.i(jA1);
            }
            if (Float.isNaN(this.p)) {
                iJ = androidx.compose.ui.unit.b.j(j2);
                int iH2 = androidx.compose.ui.unit.b.h(jA1);
                if (iJ > iH2) {
                    iJ = iH2;
                }
            } else {
                iJ = androidx.compose.ui.unit.b.j(jA1);
            }
            if (Float.isNaN(this.r)) {
                iH = androidx.compose.ui.unit.b.h(j2);
                int iJ2 = androidx.compose.ui.unit.b.j(jA1);
                if (iH < iJ2) {
                    iH = iJ2;
                }
            } else {
                iH = androidx.compose.ui.unit.b.h(jA1);
            }
            jA = androidx.compose.ui.unit.c.a(iK, i2, iJ, iH);
        }
        androidx.compose.ui.layout.t1 t1VarR = y0Var.R(jA);
        return b1Var.c0(t1VarR.f7711a, t1VarR.b, kotlin.collections.p0.c(), new l0(t1VarR, 2));
    }
}
