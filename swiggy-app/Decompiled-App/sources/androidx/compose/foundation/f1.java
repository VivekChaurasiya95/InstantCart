package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/f1;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/g1;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class f1 extends androidx.compose.ui.node.y0 {
    public final androidx.compose.foundation.interaction.l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h1 f3039c;

    public f1(androidx.compose.foundation.interaction.l lVar, h1 h1Var) {
        this.b = lVar;
        this.f3039c = h1Var;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        androidx.compose.ui.node.i iVarA = this.f3039c.a(this.b);
        g1 g1Var = new g1();
        g1Var.q = iVarA;
        g1Var.a1(iVarA);
        return g1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f1)) {
            return false;
        }
        f1 f1Var = (f1) obj;
        return Intrinsics.e(this.b, f1Var.b) && Intrinsics.e(this.f3039c, f1Var.f3039c);
    }

    public final int hashCode() {
        return this.f3039c.hashCode() + (this.b.hashCode() * 31);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        g1 g1Var = (g1) pVar;
        androidx.compose.ui.node.i iVarA = this.f3039c.a(this.b);
        g1Var.b1(g1Var.q);
        g1Var.q = iVarA;
        g1Var.a1(iVarA);
    }
}
