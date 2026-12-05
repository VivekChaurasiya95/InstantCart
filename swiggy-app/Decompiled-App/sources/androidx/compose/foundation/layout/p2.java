package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/p2;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/layout/q2;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class p2 extends androidx.compose.ui.node.y0 {
    public final Function1 b;

    public p2(Function1 function1, Function1 function2) {
        this.b = function2;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        q2 q2Var = new q2(z2.f3707a);
        q2Var.r = this.b;
        return q2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof p2) {
            return this.b == ((p2) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        q2 q2Var = (q2) pVar;
        Function1 function1 = q2Var.r;
        Function1 function2 = this.b;
        if (function1 != function2) {
            q2Var.r = function2;
            y2 y2Var = q2Var.s;
            if (y2Var != null) {
                x2 x2Var = (x2) function2.invoke(y2Var);
                if (Intrinsics.e(x2Var, q2Var.q)) {
                    return;
                }
                q2Var.q = x2Var;
                q2Var.b1();
            }
        }
    }
}
