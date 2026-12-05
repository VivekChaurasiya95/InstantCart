package androidx.compose.foundation.text;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text/x0;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/text/y0;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class x0 extends androidx.compose.ui.node.y0 {
    public final androidx.compose.ui.text.b1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5277d;

    public x0(androidx.compose.ui.text.b1 b1Var, int i2, int i3) {
        this.b = b1Var;
        this.f5276c = i2;
        this.f5277d = i3;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        y0 y0Var = new y0();
        y0Var.o = this.b;
        y0Var.p = this.f5276c;
        y0Var.q = this.f5277d;
        y0Var.s = -1;
        y0Var.t = -1;
        return y0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) obj;
        return Intrinsics.e(this.b, x0Var.b) && this.f5276c == x0Var.f5276c && this.f5277d == x0Var.f5277d;
    }

    public final int hashCode() {
        return (((this.b.hashCode() * 31) + this.f5276c) * 31) + this.f5277d;
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        y0 y0Var = (y0) pVar;
        androidx.compose.ui.text.b1 b1Var = y0Var.o;
        androidx.compose.ui.text.b1 b1Var2 = this.b;
        boolean zE = Intrinsics.e(b1Var, b1Var2);
        int i2 = this.f5276c;
        int i3 = this.f5277d;
        if (zE && y0Var.p == i2 && y0Var.q == i3) {
            return;
        }
        y0Var.o = b1Var2;
        y0Var.p = i2;
        y0Var.q = i3;
        y0Var.u = com.facebook.appevents.c.S(b1Var2, androidx.compose.ui.node.k.j(y0Var).A);
        y0Var.r = true;
        androidx.compose.ui.node.c0.d(y0Var);
    }
}
