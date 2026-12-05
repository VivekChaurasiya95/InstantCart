package androidx.compose.foundation.layout;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/k0;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/layout/m0;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class k0 extends androidx.compose.ui.node.y0 {
    public final Direction b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f3593c;

    public k0(Direction direction, float f2) {
        this.b = direction;
        this.f3593c = f2;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        m0 m0Var = new m0();
        m0Var.o = this.b;
        m0Var.p = this.f3593c;
        return m0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return this.b == k0Var.b && this.f3593c == k0Var.f3593c;
    }

    public final int hashCode() {
        return Float.hashCode(this.f3593c) + (this.b.hashCode() * 31);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        m0 m0Var = (m0) pVar;
        m0Var.o = this.b;
        m0Var.p = this.f3593c;
    }
}
