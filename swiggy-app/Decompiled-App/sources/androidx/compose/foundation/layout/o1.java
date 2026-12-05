package androidx.compose.foundation.layout;

/* JADX INFO: loaded from: classes.dex */
public abstract class o1 extends androidx.compose.ui.p implements androidx.compose.ui.node.w {
    public abstract long a1(androidx.compose.ui.layout.y0 y0Var, long j2);

    @Override // androidx.compose.ui.node.w
    public int b(androidx.compose.ui.node.n0 n0Var, androidx.compose.ui.layout.y0 y0Var, int i2) {
        return y0Var.H(i2);
    }

    public abstract boolean b1();

    public int d(androidx.compose.ui.node.n0 n0Var, androidx.compose.ui.layout.y0 y0Var, int i2) {
        return y0Var.y(i2);
    }

    public int e(androidx.compose.ui.node.n0 n0Var, androidx.compose.ui.layout.y0 y0Var, int i2) {
        return y0Var.b(i2);
    }

    @Override // androidx.compose.ui.node.w
    public int f(androidx.compose.ui.node.n0 n0Var, androidx.compose.ui.layout.y0 y0Var, int i2) {
        return y0Var.O(i2);
    }

    @Override // androidx.compose.ui.node.w
    public final androidx.compose.ui.layout.a1 i(androidx.compose.ui.layout.b1 b1Var, androidx.compose.ui.layout.y0 y0Var, long j2) {
        long jA1 = a1(y0Var, j2);
        if (b1()) {
            jA1 = androidx.compose.ui.unit.c.e(j2, jA1);
        }
        androidx.compose.ui.layout.t1 t1VarR = y0Var.R(jA1);
        return b1Var.c0(t1VarR.f7711a, t1VarR.b, kotlin.collections.p0.c(), new l0(t1VarR, 1));
    }
}
