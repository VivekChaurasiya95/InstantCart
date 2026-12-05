package in.swiggy.android.widget.compose.kit;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lin/swiggy/android/widget/compose/kit/n0;", "Landroidx/compose/ui/node/y0;", "Lin/swiggy/android/widget/compose/kit/p0;", "widget-compose-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class n0 extends androidx.compose.ui.node.y0 {
    public final androidx.compose.foundation.interaction.l b;

    public n0(androidx.compose.foundation.interaction.l lVar) {
        lVar.getClass();
        this.b = lVar;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        return new p0(this.b, 50);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n0) {
            return this.b == ((n0) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return ((Float.hashCode(0.95f) + (this.b.hashCode() * 31)) * 31) + 50;
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        p0 p0Var = (p0) pVar;
        p0Var.getClass();
        p0Var.p = 50;
        androidx.compose.foundation.interaction.l lVar = p0Var.o;
        androidx.compose.foundation.interaction.l lVar2 = this.b;
        if (lVar != lVar2) {
            lVar2.getClass();
            p0Var.o = lVar2;
            p0Var.a1();
        }
    }
}
