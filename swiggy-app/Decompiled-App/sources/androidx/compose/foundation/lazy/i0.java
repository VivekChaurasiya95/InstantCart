package androidx.compose.foundation.lazy;

import androidx.compose.foundation.p1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.layout.a1;
import androidx.compose.ui.layout.b1;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.layout.y0;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes3.dex */
public final class i0 extends androidx.compose.ui.p implements androidx.compose.ui.node.w {
    public float o;
    public y2 p;
    public y2 q;

    @Override // androidx.compose.ui.node.w
    public final a1 i(b1 b1Var, y0 y0Var, long j2) {
        y2 y2Var = this.p;
        int iRound = (y2Var == null || ((Number) y2Var.getValue()).intValue() == Integer.MAX_VALUE) ? Integer.MAX_VALUE : Math.round(((Number) y2Var.getValue()).floatValue() * this.o);
        y2 y2Var2 = this.q;
        int iRound2 = (y2Var2 == null || ((Number) y2Var2.getValue()).intValue() == Integer.MAX_VALUE) ? Integer.MAX_VALUE : Math.round(((Number) y2Var2.getValue()).floatValue() * this.o);
        int iK = iRound != Integer.MAX_VALUE ? iRound : androidx.compose.ui.unit.b.k(j2);
        int iJ = iRound2 != Integer.MAX_VALUE ? iRound2 : androidx.compose.ui.unit.b.j(j2);
        if (iRound == Integer.MAX_VALUE) {
            iRound = androidx.compose.ui.unit.b.i(j2);
        }
        if (iRound2 == Integer.MAX_VALUE) {
            iRound2 = androidx.compose.ui.unit.b.h(j2);
        }
        t1 t1VarR = y0Var.R(androidx.compose.ui.unit.c.a(iK, iRound, iJ, iRound2));
        return b1Var.c0(t1VarR.f7711a, t1VarR.b, p0.c(), new p1(t1VarR, 4));
    }
}
