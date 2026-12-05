package androidx.compose.ui.node;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class k0 extends a {
    @Override // androidx.compose.ui.node.a
    public final long b(g1 g1Var, long j2) {
        o0 o0VarF1 = g1Var.f1();
        o0VarF1.getClass();
        long j3 = o0VarF1.q;
        return androidx.compose.ui.geometry.b.g((((long) Float.floatToRawIntBits((int) (j3 & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits((int) (j3 >> 32)) << 32), j2);
    }

    @Override // androidx.compose.ui.node.a
    public final Map c(g1 g1Var) {
        o0 o0VarF1 = g1Var.f1();
        o0VarF1.getClass();
        return o0VarF1.P0().a();
    }

    @Override // androidx.compose.ui.node.a
    public final int d(g1 g1Var, androidx.compose.ui.layout.a aVar) {
        o0 o0VarF1 = g1Var.f1();
        o0VarF1.getClass();
        return o0VarF1.g0(aVar);
    }
}
