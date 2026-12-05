package androidx.compose.foundation.layout;

/* JADX INFO: loaded from: classes.dex */
public final class m0 extends androidx.compose.ui.p implements androidx.compose.ui.node.w {
    public Direction o;
    public float p;

    @Override // androidx.compose.ui.node.w
    public final androidx.compose.ui.layout.a1 i(androidx.compose.ui.layout.b1 b1Var, androidx.compose.ui.layout.y0 y0Var, long j2) {
        int iK;
        int i2;
        int iH;
        int i3;
        if (!androidx.compose.ui.unit.b.e(j2) || this.o == Direction.Vertical) {
            iK = androidx.compose.ui.unit.b.k(j2);
            i2 = androidx.compose.ui.unit.b.i(j2);
        } else {
            int iRound = Math.round(androidx.compose.ui.unit.b.i(j2) * this.p);
            int iK2 = androidx.compose.ui.unit.b.k(j2);
            iK = androidx.compose.ui.unit.b.i(j2);
            if (iRound < iK2) {
                iRound = iK2;
            }
            if (iRound <= iK) {
                iK = iRound;
            }
            i2 = iK;
        }
        if (!androidx.compose.ui.unit.b.d(j2) || this.o == Direction.Horizontal) {
            int iJ = androidx.compose.ui.unit.b.j(j2);
            int iH2 = androidx.compose.ui.unit.b.h(j2);
            iH = iJ;
            i3 = iH2;
        } else {
            int iRound2 = Math.round(androidx.compose.ui.unit.b.h(j2) * this.p);
            int iJ2 = androidx.compose.ui.unit.b.j(j2);
            iH = androidx.compose.ui.unit.b.h(j2);
            if (iRound2 < iJ2) {
                iRound2 = iJ2;
            }
            if (iRound2 <= iH) {
                iH = iRound2;
            }
            i3 = iH;
        }
        androidx.compose.ui.layout.t1 t1VarR = y0Var.R(androidx.compose.ui.unit.c.a(iK, i2, iH, i3));
        return b1Var.c0(t1VarR.f7711a, t1VarR.b, kotlin.collections.p0.c(), new l0(t1VarR, 0));
    }
}
