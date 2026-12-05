package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/c0;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/layout/d0;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class c0 extends androidx.compose.ui.node.y0 {
    public final Function1 b;

    public c0(Function1 function1, Function1 function2) {
        this.b = function1;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        d0 d0Var = new d0();
        d0Var.q = this.b;
        return d0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c0) && ((c0) obj).b == this.b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        d0 d0Var = (d0) pVar;
        Function1 function1 = d0Var.q;
        Function1 function2 = this.b;
        if (function2 != function1) {
            d0Var.q = function2;
        }
    }
}
