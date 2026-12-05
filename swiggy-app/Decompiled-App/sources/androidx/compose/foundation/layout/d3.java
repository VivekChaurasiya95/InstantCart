package androidx.compose.foundation.layout;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class d3 extends androidx.compose.ui.p implements androidx.compose.ui.node.w {
    public Direction o;
    public boolean p;
    public Function2 q;

    @Override // androidx.compose.ui.node.w
    public final androidx.compose.ui.layout.a1 i(androidx.compose.ui.layout.b1 b1Var, androidx.compose.ui.layout.y0 y0Var, long j2) {
        Direction direction = this.o;
        Direction direction2 = Direction.Vertical;
        int iK = direction != direction2 ? 0 : androidx.compose.ui.unit.b.k(j2);
        Direction direction3 = this.o;
        Direction direction4 = Direction.Horizontal;
        androidx.compose.ui.layout.t1 t1VarR = y0Var.R(androidx.compose.ui.unit.c.a(iK, (this.o == direction2 || !this.p) ? androidx.compose.ui.unit.b.i(j2) : Integer.MAX_VALUE, direction3 == direction4 ? androidx.compose.ui.unit.b.j(j2) : 0, (this.o == direction4 || !this.p) ? androidx.compose.ui.unit.b.h(j2) : Integer.MAX_VALUE));
        int iD = kotlin.ranges.r.d(t1VarR.f7711a, androidx.compose.ui.unit.b.k(j2), androidx.compose.ui.unit.b.i(j2));
        int iD2 = kotlin.ranges.r.d(t1VarR.b, androidx.compose.ui.unit.b.j(j2), androidx.compose.ui.unit.b.h(j2));
        return b1Var.c0(iD, iD2, kotlin.collections.p0.c(), new h2(this, iD, t1VarR, iD2, b1Var));
    }
}
