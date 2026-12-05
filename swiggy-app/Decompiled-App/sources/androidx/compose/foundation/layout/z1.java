package androidx.compose.foundation.layout;

/* JADX INFO: loaded from: classes.dex */
public final class z1 extends androidx.compose.ui.p implements androidx.compose.ui.node.w {
    public float o;
    public float p;
    public float q;
    public float r;
    public boolean s;

    @Override // androidx.compose.ui.node.w
    public final androidx.compose.ui.layout.a1 i(androidx.compose.ui.layout.b1 b1Var, androidx.compose.ui.layout.y0 y0Var, long j2) {
        int iS = b1Var.S(this.q) + b1Var.S(this.o);
        int iS2 = b1Var.S(this.r) + b1Var.S(this.p);
        androidx.compose.ui.layout.t1 t1VarR = y0Var.R(androidx.compose.ui.unit.c.i(-iS, -iS2, j2));
        return b1Var.c0(androidx.compose.ui.unit.c.g(t1VarR.f7711a + iS, j2), androidx.compose.ui.unit.c.f(t1VarR.b + iS2, j2), kotlin.collections.p0.c(), new androidx.compose.foundation.y(2, this, t1VarR));
    }
}
