package androidx.compose.foundation.lazy.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/lazy/layout/f0;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/lazy/layout/g0;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* data */ class f0 extends androidx.compose.ui.node.y0 {
    public final k0 b;

    public f0(k0 k0Var) {
        this.b = k0Var;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        g0 g0Var = new g0();
        g0Var.o = this.b;
        return g0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f0) && this.b == ((f0) obj).b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        g0 g0Var = (g0) pVar;
        k0 k0Var = g0Var.o;
        k0 k0Var2 = this.b;
        if (Intrinsics.e(k0Var, k0Var2) || !g0Var.f7911a.n) {
            return;
        }
        k0 k0Var3 = g0Var.o;
        k0Var3.e();
        k0Var3.b = null;
        k0Var3.f4012c = -1;
        k0Var2.f4019j = g0Var;
        g0Var.o = k0Var2;
    }

    public final String toString() {
        return "DisplayingDisappearingItemsElement(animator=" + this.b + ')';
    }
}
