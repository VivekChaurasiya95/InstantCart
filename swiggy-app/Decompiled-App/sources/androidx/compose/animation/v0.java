package androidx.compose.animation;

import androidx.compose.runtime.w2;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/animation/v0;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/animation/u0;", "animation"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class v0 extends androidx.compose.ui.node.y0 {
    public final y0 b;

    public v0(y0 y0Var) {
        this.b = y0Var;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        return new u0(this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v0) && this.b == ((v0) obj).b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        u0 u0Var = (u0) pVar;
        y0 y0Var = u0Var.q;
        y0 y0Var2 = this.b;
        if (y0Var2 != y0Var) {
            ((w2) y0Var.f2873a).setValue(Boolean.FALSE);
            u0Var.q = y0Var2;
            boolean z = u0Var.n;
            ((w2) y0Var2.f2873a).setValue(Boolean.valueOf(z));
            if (u0Var.n) {
                u0Var.d1();
            }
        }
    }

    public final String toString() {
        return "SharedBoundsNodeElement(sharedElementState=" + this.b + ')';
    }
}
