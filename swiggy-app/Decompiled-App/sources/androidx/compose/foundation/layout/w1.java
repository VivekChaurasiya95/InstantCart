package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/w1;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/layout/x1;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class w1 extends androidx.compose.ui.node.y0 {
    public final Function1 b;

    public w1(Function1 function1, androidx.compose.animation.core.d1 d1Var) {
        this.b = function1;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        x1 x1Var = new x1();
        x1Var.o = this.b;
        x1Var.p = true;
        return x1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        w1 w1Var = obj instanceof w1 ? (w1) obj : null;
        return w1Var != null && this.b == w1Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (this.b.hashCode() * 31);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        x1 x1Var = (x1) pVar;
        Function1 function1 = x1Var.o;
        Function1 function2 = this.b;
        if (function1 != function2 || !x1Var.p) {
            androidx.compose.ui.node.f0 f0VarJ = androidx.compose.ui.node.k.j(x1Var);
            androidx.compose.ui.node.b0 b0Var = androidx.compose.ui.node.f0.S;
            f0VarJ.V(false);
        }
        x1Var.o = function2;
        x1Var.p = true;
    }

    public final String toString() {
        return androidx.activity.a.q(new StringBuilder("OffsetPxModifier(offset="), this.b, ", rtlAware=true)");
    }
}
