package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/u1;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/layout/v1;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class u1 extends androidx.compose.ui.node.y0 {
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f3655c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f3656d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f3657e;

    public u1(float f2, float f3, boolean z, Function1 function1) {
        this.b = f2;
        this.f3655c = f3;
        this.f3656d = z;
        this.f3657e = function1;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        v1 v1Var = new v1();
        v1Var.o = this.b;
        v1Var.p = this.f3655c;
        v1Var.q = this.f3656d;
        return v1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        u1 u1Var = obj instanceof u1 ? (u1) obj : null;
        return u1Var != null && androidx.compose.ui.unit.g.c(this.b, u1Var.b) && androidx.compose.ui.unit.g.c(this.f3655c, u1Var.f3655c) && this.f3656d == u1Var.f3656d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f3656d) + androidx.appcompat.widget.a1.c(this.f3655c, Float.hashCode(this.b) * 31, 31);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        v1 v1Var = (v1) pVar;
        float f2 = v1Var.o;
        float f3 = this.b;
        boolean zC = androidx.compose.ui.unit.g.c(f2, f3);
        float f4 = this.f3655c;
        boolean z = this.f3656d;
        if (!zC || !androidx.compose.ui.unit.g.c(v1Var.p, f4) || v1Var.q != z) {
            androidx.compose.ui.node.f0 f0VarJ = androidx.compose.ui.node.k.j(v1Var);
            androidx.compose.ui.node.b0 b0Var = androidx.compose.ui.node.f0.S;
            f0VarJ.V(false);
        }
        v1Var.o = f3;
        v1Var.p = f4;
        v1Var.q = z;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OffsetModifierElement(x=");
        sb.append((Object) androidx.compose.ui.unit.g.d(this.b));
        sb.append(", y=");
        sb.append((Object) androidx.compose.ui.unit.g.d(this.f3655c));
        sb.append(", rtlAware=");
        return androidx.camera.camera2.internal.l.x(sb, this.f3656d, ')');
    }
}
