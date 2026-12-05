package androidx.compose.ui.layout;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/layout/g1;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/ui/layout/h1;", "ui"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class g1 extends androidx.compose.ui.node.y0 {
    public final Function0 b;

    public g1(Function0 function0) {
        this.b = function0;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        return new h1(this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && g1.class == obj.getClass() && this.b == ((g1) obj).b;
    }

    public final int hashCode() {
        return this.b.hashCode() + androidx.appcompat.widget.a1.c(1.0f, Long.hashCode(0L) * 31, 961);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        h1 h1Var = (h1) pVar;
        h1Var.getClass();
        h1Var.o = this.b;
        h1Var.b1();
        androidx.compose.ui.spatial.c cVar = h1Var.s;
        if (cVar != null) {
            h1Var.a1(1.0f, cVar, h1Var.t);
        }
    }
}
