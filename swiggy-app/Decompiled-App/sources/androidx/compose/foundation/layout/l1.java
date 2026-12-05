package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/l1;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/layout/m1;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class l1 extends androidx.compose.ui.node.y0 {
    public final IntrinsicSize b;

    public l1(IntrinsicSize intrinsicSize, Function1 function1) {
        this.b = intrinsicSize;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        m1 m1Var = new m1();
        m1Var.o = this.b;
        m1Var.p = true;
        return m1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        l1 l1Var = obj instanceof l1 ? (l1) obj : null;
        return l1Var != null && this.b == l1Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (this.b.hashCode() * 31);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        m1 m1Var = (m1) pVar;
        m1Var.o = this.b;
        m1Var.p = true;
    }
}
