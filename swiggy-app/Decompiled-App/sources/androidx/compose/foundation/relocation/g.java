package androidx.compose.foundation.relocation;

import androidx.compose.foundation.gestures.i;
import androidx.compose.ui.layout.c0;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.node.k;
import androidx.compose.ui.node.v;
import androidx.compose.ui.p;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes.dex */
public final class g extends p implements androidx.compose.ui.relocation.a, v {
    public i o;
    public boolean p;

    public static final androidx.compose.ui.geometry.c a1(g gVar, g1 g1Var, Function0 function0) {
        androidx.compose.ui.geometry.c cVar;
        if (gVar.n && gVar.p) {
            g1 g1VarI = k.i(gVar);
            if (!g1Var.h1().n) {
                g1Var = null;
            }
            if (g1Var != null && (cVar = (androidx.compose.ui.geometry.c) function0.invoke()) != null) {
                return cVar.i(g1VarI.G(g1Var, false).d());
            }
        }
        return null;
    }

    @Override // androidx.compose.ui.relocation.a
    public final Object N0(g1 g1Var, Function0 function0, ContinuationImpl continuationImpl) throws Throwable {
        Object objK = n.k(new BringIntoViewResponderNode$bringIntoView$2(this, g1Var, function0, new f(0, this, g1Var, function0), null), continuationImpl);
        return objK == CoroutineSingletons.COROUTINE_SUSPENDED ? objK : Unit.f87273a;
    }

    @Override // androidx.compose.ui.p
    public final boolean P0() {
        return false;
    }

    @Override // androidx.compose.ui.node.v
    public final void t(c0 c0Var) {
        this.p = true;
    }
}
