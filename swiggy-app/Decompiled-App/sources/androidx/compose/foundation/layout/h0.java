package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/h0;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/layout/i0;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class h0 extends androidx.compose.ui.node.y0 {
    public final x2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.appcompat.app.c0 f3574c;

    public h0(x2 x2Var, Function1 function1, androidx.appcompat.app.c0 c0Var) {
        this.b = x2Var;
        this.f3574c = c0Var;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        i0 i0Var = new i0();
        i0Var.q = this.b;
        i0Var.r = this.f3574c;
        i0Var.s = z2.f3707a;
        return i0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return Intrinsics.e(this.b, h0Var.b) && this.f3574c == h0Var.f3574c;
    }

    public final int hashCode() {
        return this.f3574c.hashCode() + (this.b.hashCode() * 31);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        i0 i0Var = (i0) pVar;
        x2 x2Var = i0Var.q;
        x2 x2Var2 = this.b;
        boolean zE = Intrinsics.e(x2Var, x2Var2);
        androidx.appcompat.app.c0 c0Var = this.f3574c;
        if (zE && c0Var == i0Var.r) {
            return;
        }
        i0Var.q = x2Var2;
        i0Var.r = c0Var;
        i0Var.s = new j0(x2Var2, i0Var.o);
        androidx.compose.ui.node.c0.d(i0Var);
    }
}
