package androidx.compose.foundation.layout;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/v2;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/layout/w2;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class v2 extends androidx.compose.ui.node.y0 {
    public final androidx.compose.ui.f b;

    public v2(androidx.compose.ui.f fVar) {
        this.b = fVar;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        w2 w2Var = new w2();
        w2Var.o = this.b;
        return w2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        v2 v2Var = obj instanceof v2 ? (v2) obj : null;
        if (v2Var == null) {
            return false;
        }
        return this.b.equals(v2Var.b);
    }

    public final int hashCode() {
        return Float.hashCode(this.b.f6937a);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        ((w2) pVar).o = this.b;
    }
}
