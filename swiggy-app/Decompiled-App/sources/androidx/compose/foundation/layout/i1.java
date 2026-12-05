package androidx.compose.foundation.layout;

/* JADX INFO: loaded from: classes3.dex */
public class i1 extends e1 implements androidx.compose.ui.node.w {
    public x2 q;

    public i1(x2 x2Var) {
        this.q = x2Var;
    }

    @Override // androidx.compose.foundation.layout.e1
    public final x2 a1(x2 x2Var) {
        return new r2(x2Var, this.q);
    }

    @Override // androidx.compose.foundation.layout.e1
    public final void b1() {
        super.b1();
        androidx.compose.ui.node.c0.d(this);
    }

    @Override // androidx.compose.ui.node.w
    public final androidx.compose.ui.layout.a1 i(androidx.compose.ui.layout.b1 b1Var, androidx.compose.ui.layout.y0 y0Var, long j2) {
        int iD = this.p.d(b1Var, b1Var.getLayoutDirection()) - this.o.d(b1Var, b1Var.getLayoutDirection());
        int iA = this.p.a(b1Var) - this.o.a(b1Var);
        int iB = (this.p.b(b1Var, b1Var.getLayoutDirection()) - this.o.b(b1Var, b1Var.getLayoutDirection())) + iD;
        int iC = (this.p.c(b1Var) - this.o.c(b1Var)) + iA;
        androidx.compose.ui.layout.t1 t1VarR = y0Var.R(androidx.compose.ui.unit.c.i(-iB, -iC, j2));
        return b1Var.c0(androidx.compose.ui.unit.c.g(t1VarR.f7711a + iB, j2), androidx.compose.ui.unit.c.f(t1VarR.b + iC, j2), kotlin.collections.p0.c(), new h1(t1VarR, iD, iA, 0));
    }
}
