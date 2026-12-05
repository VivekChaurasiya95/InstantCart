package androidx.compose.ui.node;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public abstract class c0 {
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object a(h hVar, androidx.compose.runtime.v1 v1Var) {
        if (!((androidx.compose.ui.p) hVar).f7911a.n) {
            androidx.compose.ui.internal.a.c("Cannot read CompositionLocal because the Modifier node is not currently attached.");
        }
        androidx.compose.runtime.internal.k kVar = (androidx.compose.runtime.internal.k) k.j(hVar).C;
        kVar.getClass();
        return androidx.compose.runtime.t.u(kVar, v1Var);
    }

    public static final androidx.compose.ui.geometry.c b(androidx.compose.ui.p pVar, boolean z, boolean z2) {
        if (!pVar.f7911a.n) {
            return androidx.compose.ui.geometry.c.f6992e;
        }
        if (z) {
            return k.g(pVar, 8).D1();
        }
        g1 g1VarG = k.g(pVar, 8);
        return com.facebook.internal.x.O(g1VarG).G(g1VarG, z2);
    }

    public static Function0 c() {
        b0 b0Var = f0.S;
        return LayoutNode$Companion$Constructor$1.b;
    }

    public static final void d(w wVar) {
        k.j(wVar).E();
    }

    public static final void e(x1 x1Var) {
        k.j(x1Var).F();
    }

    public static final boolean f(f0 f0Var) {
        if (f0Var.f7809i == null) {
            return false;
        }
        f0 f0VarV = f0Var.v();
        return (f0VarV != null ? f0VarV.f7809i : null) == null || f0Var.H.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void g(androidx.compose.ui.p pVar, Function0 function0) {
        k1 k1Var = pVar.f7916g;
        if (k1Var == null) {
            k1Var = new k1((j1) pVar);
            pVar.f7916g = k1Var;
        }
        q1 snapshotObserver = k.k(pVar).getSnapshotObserver();
        Function1 function1 = k1.b;
        snapshotObserver.f7864a.d(function0, k1Var, ObserverNodeOwnerScope$Companion$OnObserveReadsChanged$1.b);
    }
}
