package androidx.compose.foundation.text;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text/k2;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/text/l2;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class k2 extends androidx.compose.ui.node.y0 {
    public final androidx.compose.ui.text.b1 b;

    public k2(androidx.compose.ui.text.b1 b1Var) {
        this.b = b1Var;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        return new l2(this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k2)) {
            return false;
        }
        return Intrinsics.e(this.b, ((k2) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        l2 l2Var = (l2) pVar;
        l2Var.getClass();
        androidx.compose.ui.text.b1 b1VarS = com.facebook.appevents.c.S(this.b, androidx.compose.ui.node.k.j(l2Var).A);
        l2Var.a1(b1VarS, (androidx.compose.ui.text.font.h) androidx.compose.ui.node.c0.a(l2Var, androidx.compose.ui.platform.i1.f8069k));
        j2 j2Var = l2Var.q;
        if (j2Var == null) {
            throw defpackage.w.x("Min size state is not set.");
        }
        j2.a(j2Var, null, null, b1VarS, 23);
        androidx.compose.ui.node.c0.d(l2Var);
    }
}
