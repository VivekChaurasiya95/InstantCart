package androidx.compose.ui.node;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class e1 implements f1 {
    @Override // androidx.compose.ui.node.f1
    public final int a() {
        return 8;
    }

    @Override // androidx.compose.ui.node.f1
    public final void b(f0 f0Var, long j2, r rVar, int i2, boolean z) {
        c1 c1Var = f0Var.G;
        g1 g1Var = (g1) c1Var.f7781e;
        Function1 function1 = g1.Q;
        ((g1) c1Var.f7781e).m1(g1.W, g1Var.e1(j2, true), rVar, 1, z);
    }

    @Override // androidx.compose.ui.node.f1
    public final boolean c(androidx.compose.ui.p pVar) {
        return false;
    }

    @Override // androidx.compose.ui.node.f1
    public final boolean d(r rVar, f0 f0Var) {
        return false;
    }

    @Override // androidx.compose.ui.node.f1
    public final boolean e(f0 f0Var) {
        androidx.compose.ui.semantics.n nVarX = f0Var.x();
        boolean z = false;
        if (nVarX != null && nVarX.f8243d) {
            z = true;
        }
        return !z;
    }

    @Override // androidx.compose.ui.node.f1
    public final boolean f(androidx.compose.ui.p pVar) {
        return androidx.compose.ui.semantics.o.g(com.bumptech.glide.e.c(k.j(pVar), false));
    }
}
