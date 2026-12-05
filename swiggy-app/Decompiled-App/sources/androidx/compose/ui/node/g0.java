package androidx.compose.ui.node;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class g0 extends a {
    @Override // androidx.compose.ui.node.a
    public final long b(g1 g1Var, long j2) {
        n1 n1Var = g1Var.O;
        if (n1Var != null) {
            androidx.compose.ui.platform.o1 o1Var = (androidx.compose.ui.platform.o1) n1Var;
            float[] fArrB = o1Var.b();
            if (!o1Var.s) {
                j2 = androidx.compose.ui.graphics.n0.b(j2, fArrB);
            }
        }
        return com.facebook.appevents.c.M(j2, g1Var.C);
    }

    @Override // androidx.compose.ui.node.a
    public final Map c(g1 g1Var) {
        return g1Var.P0().a();
    }

    @Override // androidx.compose.ui.node.a
    public final int d(g1 g1Var, androidx.compose.ui.layout.a aVar) {
        return g1Var.g0(aVar);
    }
}
