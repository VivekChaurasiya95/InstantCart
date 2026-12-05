package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/b0;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/a0;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b0 extends androidx.compose.ui.node.y0 {
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.ui.graphics.w f2967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.ui.graphics.z0 f2968d;

    public b0(float f2, androidx.compose.ui.graphics.w wVar, androidx.compose.ui.graphics.z0 z0Var) {
        this.b = f2;
        this.f2967c = wVar;
        this.f2968d = z0Var;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        return new a0(this.b, this.f2967c, this.f2968d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return androidx.compose.ui.unit.g.c(this.b, b0Var.b) && this.f2967c.equals(b0Var.f2967c) && Intrinsics.e(this.f2968d, b0Var.f2968d);
    }

    public final int hashCode() {
        return this.f2968d.hashCode() + ((this.f2967c.hashCode() + (Float.hashCode(this.b) * 31)) * 31);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        a0 a0Var = (a0) pVar;
        float f2 = a0Var.r;
        androidx.compose.ui.draw.c cVar = a0Var.u;
        float f3 = this.b;
        if (!androidx.compose.ui.unit.g.c(f2, f3)) {
            a0Var.r = f3;
            cVar.a1();
        }
        androidx.compose.ui.graphics.w wVar = a0Var.s;
        androidx.compose.ui.graphics.w wVar2 = this.f2967c;
        if (!Intrinsics.e(wVar, wVar2)) {
            a0Var.s = wVar2;
            cVar.a1();
        }
        androidx.compose.ui.graphics.z0 z0Var = a0Var.t;
        androidx.compose.ui.graphics.z0 z0Var2 = this.f2968d;
        if (Intrinsics.e(z0Var, z0Var2)) {
            return;
        }
        a0Var.t = z0Var2;
        cVar.a1();
        androidx.compose.ui.node.c0.e(a0Var);
    }

    public final String toString() {
        return "BorderModifierNodeElement(width=" + ((Object) androidx.compose.ui.unit.g.d(this.b)) + ", brush=" + this.f2967c + ", shape=" + this.f2968d + ')';
    }
}
