package androidx.compose.foundation.layout;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/s2;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/layout/t2;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class s2 extends androidx.compose.ui.node.y0 {
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f3644c;

    public s2(float f2, float f3) {
        this.b = f2;
        this.f3644c = f3;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        t2 t2Var = new t2();
        t2Var.o = this.b;
        t2Var.p = this.f3644c;
        return t2Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof s2)) {
            return false;
        }
        s2 s2Var = (s2) obj;
        return androidx.compose.ui.unit.g.c(this.b, s2Var.b) && androidx.compose.ui.unit.g.c(this.f3644c, s2Var.f3644c);
    }

    public final int hashCode() {
        return Float.hashCode(this.f3644c) + (Float.hashCode(this.b) * 31);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        t2 t2Var = (t2) pVar;
        t2Var.o = this.b;
        t2Var.p = this.f3644c;
    }
}
