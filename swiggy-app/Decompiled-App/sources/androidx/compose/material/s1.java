package androidx.compose.material;

/* JADX INFO: loaded from: classes3.dex */
public final class s1 extends androidx.compose.ui.p implements androidx.compose.ui.node.h, androidx.compose.ui.node.w {
    @Override // androidx.compose.ui.node.w
    public final androidx.compose.ui.layout.a1 i(androidx.compose.ui.layout.b1 b1Var, androidx.compose.ui.layout.y0 y0Var, long j2) {
        boolean z = this.n && ((Boolean) androidx.compose.ui.node.c0.a(this, m1.f5744a)).booleanValue();
        long j3 = m1.f5745c;
        androidx.compose.ui.layout.t1 t1VarR = y0Var.R(j2);
        int iMax = t1VarR.f7711a;
        if (z) {
            iMax = Math.max(iMax, b1Var.S(androidx.compose.ui.unit.i.b(j3)));
        }
        int iMax2 = t1VarR.b;
        if (z) {
            iMax2 = Math.max(iMax2, b1Var.S(androidx.compose.ui.unit.i.a(j3)));
        }
        return b1Var.c0(iMax, iMax2, kotlin.collections.p0.c(), new androidx.compose.foundation.layout.h1(iMax, iMax2, t1VarR));
    }
}
