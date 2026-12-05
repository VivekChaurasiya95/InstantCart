package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/b2;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/layout/d2;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class b2 extends androidx.compose.ui.node.y0 {
    public final a2 b;

    public b2(a2 a2Var, androidx.activity.m0 m0Var) {
        this.b = a2Var;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        d2 d2Var = new d2();
        d2Var.o = this.b;
        return d2Var;
    }

    public final boolean equals(Object obj) {
        b2 b2Var = obj instanceof b2 ? (b2) obj : null;
        if (b2Var == null) {
            return false;
        }
        return Intrinsics.e(this.b, b2Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        ((d2) pVar).o = this.b;
    }
}
