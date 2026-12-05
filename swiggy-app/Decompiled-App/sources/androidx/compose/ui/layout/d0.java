package androidx.compose.ui.layout;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/layout/d0;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/ui/layout/k0;", "ui"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class d0 extends androidx.compose.ui.node.y0 {
    public final kotlin.jvm.functions.c b;

    public d0(kotlin.jvm.functions.c cVar) {
        this.b = cVar;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        k0 k0Var = new k0();
        k0Var.o = this.b;
        return k0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d0) {
            return this.b == ((d0) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        ((k0) pVar).o = this.b;
    }
}
