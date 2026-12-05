package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/a1;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/b1;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class a1 extends androidx.compose.ui.node.y0 {
    public final androidx.compose.foundation.interaction.l b;

    public a1(androidx.compose.foundation.interaction.l lVar) {
        this.b = lVar;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        b1 b1Var = new b1();
        b1Var.o = this.b;
        return b1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a1) && Intrinsics.e(((a1) obj).b, this.b);
    }

    public final int hashCode() {
        return this.b.hashCode() * 31;
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        b1 b1Var = (b1) pVar;
        androidx.compose.foundation.interaction.l lVar = b1Var.o;
        androidx.compose.foundation.interaction.l lVar2 = this.b;
        if (Intrinsics.e(lVar, lVar2)) {
            return;
        }
        b1Var.c1();
        b1Var.o = lVar2;
    }
}
