package androidx.compose.foundation.layout;

/* JADX INFO: loaded from: classes3.dex */
public final class t2 extends androidx.compose.ui.p implements androidx.compose.ui.node.w {
    public float o;
    public float p;

    @Override // androidx.compose.ui.node.w
    public final int b(androidx.compose.ui.node.n0 n0Var, androidx.compose.ui.layout.y0 y0Var, int i2) {
        int iH = y0Var.H(i2);
        int iS = !Float.isNaN(this.o) ? n0Var.S(this.o) : 0;
        return iH < iS ? iS : iH;
    }

    @Override // androidx.compose.ui.node.w
    public final int d(androidx.compose.ui.node.n0 n0Var, androidx.compose.ui.layout.y0 y0Var, int i2) {
        int iY = y0Var.y(i2);
        int iS = !Float.isNaN(this.p) ? n0Var.S(this.p) : 0;
        return iY < iS ? iS : iY;
    }

    @Override // androidx.compose.ui.node.w
    public final int e(androidx.compose.ui.node.n0 n0Var, androidx.compose.ui.layout.y0 y0Var, int i2) {
        int iB = y0Var.b(i2);
        int iS = !Float.isNaN(this.p) ? n0Var.S(this.p) : 0;
        return iB < iS ? iS : iB;
    }

    @Override // androidx.compose.ui.node.w
    public final int f(androidx.compose.ui.node.n0 n0Var, androidx.compose.ui.layout.y0 y0Var, int i2) {
        int iO = y0Var.O(i2);
        int iS = !Float.isNaN(this.o) ? n0Var.S(this.o) : 0;
        return iO < iS ? iS : iO;
    }

    @Override // androidx.compose.ui.node.w
    public final androidx.compose.ui.layout.a1 i(androidx.compose.ui.layout.b1 b1Var, androidx.compose.ui.layout.y0 y0Var, long j2) {
        int iK;
        int iJ;
        if (Float.isNaN(this.o) || androidx.compose.ui.unit.b.k(j2) != 0) {
            iK = androidx.compose.ui.unit.b.k(j2);
        } else {
            int iS = b1Var.S(this.o);
            iK = androidx.compose.ui.unit.b.i(j2);
            if (iS < 0) {
                iS = 0;
            }
            if (iS <= iK) {
                iK = iS;
            }
        }
        int i2 = androidx.compose.ui.unit.b.i(j2);
        if (Float.isNaN(this.p) || androidx.compose.ui.unit.b.j(j2) != 0) {
            iJ = androidx.compose.ui.unit.b.j(j2);
        } else {
            int iS2 = b1Var.S(this.p);
            iJ = androidx.compose.ui.unit.b.h(j2);
            int i3 = iS2 >= 0 ? iS2 : 0;
            if (i3 <= iJ) {
                iJ = i3;
            }
        }
        androidx.compose.ui.layout.t1 t1VarR = y0Var.R(androidx.compose.ui.unit.c.a(iK, i2, iJ, androidx.compose.ui.unit.b.h(j2)));
        return b1Var.c0(t1VarR.f7711a, t1VarR.b, kotlin.collections.p0.c(), new androidx.compose.foundation.p1(t1VarR, 3));
    }
}
