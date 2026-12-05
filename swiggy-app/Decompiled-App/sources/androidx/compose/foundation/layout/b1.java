package androidx.compose.foundation.layout;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/b1;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/layout/c1;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class b1 extends androidx.compose.ui.node.y0 {
    public final androidx.compose.ui.e b;

    public b1(androidx.compose.ui.e eVar) {
        this.b = eVar;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        c1 c1Var = new c1();
        c1Var.o = this.b;
        return c1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        b1 b1Var = obj instanceof b1 ? (b1) obj : null;
        if (b1Var == null) {
            return false;
        }
        return this.b.equals(b1Var.b);
    }

    public final int hashCode() {
        return Float.hashCode(this.b.f6936a);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        ((c1) pVar).o = this.b;
    }
}
