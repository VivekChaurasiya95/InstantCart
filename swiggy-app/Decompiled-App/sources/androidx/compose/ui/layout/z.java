package androidx.compose.ui.layout;

import androidx.compose.runtime.w2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/layout/z;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/ui/layout/b0;", "ui"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class z extends androidx.compose.ui.node.y0 {
    public final a0 b;

    public z(a0 a0Var) {
        this.b = a0Var;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        return new b0(this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z) && Intrinsics.e(this.b, ((z) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        b0 b0Var = (b0) pVar;
        a0 a0Var = this.b;
        b0Var.o = a0Var;
        ((w2) a0Var.f7610a).setValue(b0Var.q);
    }

    public final String toString() {
        return "LayoutBoundsElement(holder=" + this.b + ')';
    }
}
