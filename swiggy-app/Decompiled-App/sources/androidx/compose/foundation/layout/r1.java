package androidx.compose.foundation.layout;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/r1;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/layout/s1;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class r1 extends androidx.compose.ui.node.y0 {
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3636c;

    public r1(float f2, boolean z) {
        this.b = f2;
        this.f3636c = z;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        s1 s1Var = new s1();
        s1Var.o = this.b;
        s1Var.p = this.f3636c;
        return s1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        r1 r1Var = obj instanceof r1 ? (r1) obj : null;
        return r1Var != null && this.b == r1Var.b && this.f3636c == r1Var.f3636c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f3636c) + (Float.hashCode(this.b) * 31);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        s1 s1Var = (s1) pVar;
        s1Var.o = this.b;
        s1Var.p = this.f3636c;
    }
}
