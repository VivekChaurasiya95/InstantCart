package androidx.compose.animation;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/animation/j1;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/animation/k1;", "animation"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* data */ class j1 extends androidx.compose.ui.node.y0 {
    public final g1 b;

    public j1(g1 g1Var) {
        this.b = g1Var;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        k1 k1Var = new k1();
        k1Var.o = this.b;
        return k1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j1) && Intrinsics.e(this.b, ((j1) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        k1 k1Var = (k1) pVar;
        g1 g1Var = k1Var.o;
        g1 g1Var2 = this.b;
        if (!Intrinsics.e(g1Var2, g1Var)) {
            androidx.compose.ui.node.c0.g(k1Var, g1Var2.f2716e);
        }
        k1Var.o = g1Var2;
    }

    public final String toString() {
        return "SharedTransitionScopeRootModifierElement(sharedTransitionScope=" + this.b + ')';
    }
}
