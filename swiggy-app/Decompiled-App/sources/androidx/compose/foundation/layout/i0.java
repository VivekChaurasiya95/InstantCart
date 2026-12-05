package androidx.compose.foundation.layout;

/* JADX INFO: loaded from: classes3.dex */
public final class i0 extends e1 implements androidx.compose.ui.node.w {
    public x2 q;
    public androidx.appcompat.app.c0 r;
    public x2 s;

    @Override // androidx.compose.foundation.layout.e1
    public final x2 a1(x2 x2Var) {
        return x2Var;
    }

    @Override // androidx.compose.foundation.layout.e1
    public final void b1() {
        this.s = new j0(this.q, this.o);
        super.b1();
        androidx.compose.ui.node.c0.d(this);
    }

    @Override // androidx.compose.ui.node.w
    public final androidx.compose.ui.layout.a1 i(androidx.compose.ui.layout.b1 b1Var, androidx.compose.ui.layout.y0 y0Var, long j2) {
        int iA;
        androidx.appcompat.app.c0 c0Var = this.r;
        x2 x2Var = this.s;
        switch (c0Var.f230a) {
            case 26:
                iA = x2Var.a(b1Var);
                break;
            default:
                iA = x2Var.c(b1Var);
                break;
        }
        int i2 = iA;
        if (i2 == 0) {
            return b1Var.c0(0, 0, kotlin.collections.p0.c(), new androidx.activity.m0(17));
        }
        androidx.compose.ui.layout.t1 t1VarR = y0Var.R(androidx.compose.ui.unit.b.b(j2, 0, 0, i2, i2, 3));
        return b1Var.c0(t1VarR.f7711a, i2, kotlin.collections.p0.c(), new androidx.compose.foundation.p1(t1VarR, 2));
    }
}
