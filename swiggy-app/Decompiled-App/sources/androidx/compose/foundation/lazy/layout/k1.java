package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.gestures.Orientation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class k1 extends androidx.compose.ui.p implements androidx.compose.ui.node.x1 {
    public Function0 o;
    public g1 p;
    public Orientation q;
    public boolean r;
    public androidx.compose.ui.semantics.l s;
    public final j1 t = new j1(this, 1);
    public j1 u;

    public k1(Function0 function0, g1 g1Var, Orientation orientation, boolean z) {
        this.o = function0;
        this.p = g1Var;
        this.q = orientation;
        this.r = z;
        a1();
    }

    @Override // androidx.compose.ui.node.x1
    public final void I0(androidx.compose.ui.semantics.b0 b0Var) {
        androidx.compose.ui.semantics.y.q(b0Var);
        b0Var.a(androidx.compose.ui.semantics.w.N, this.t);
        Orientation orientation = this.q;
        Orientation orientation2 = Orientation.Vertical;
        androidx.compose.ui.semantics.l lVar = this.s;
        if (orientation == orientation2) {
            if (lVar == null) {
                Intrinsics.l("scrollAxisRange");
                throw null;
            }
            androidx.compose.ui.semantics.a0 a0Var = androidx.compose.ui.semantics.w.w;
            kotlin.reflect.k kVar = androidx.compose.ui.semantics.y.f8268a[13];
            b0Var.a(a0Var, lVar);
        } else {
            if (lVar == null) {
                Intrinsics.l("scrollAxisRange");
                throw null;
            }
            androidx.compose.ui.semantics.a0 a0Var2 = androidx.compose.ui.semantics.w.v;
            kotlin.reflect.k kVar2 = androidx.compose.ui.semantics.y.f8268a[12];
            b0Var.a(a0Var2, lVar);
        }
        j1 j1Var = this.u;
        if (j1Var != null) {
            b0Var.a(androidx.compose.ui.semantics.m.f8233f, new androidx.compose.ui.semantics.a(null, j1Var));
        }
        androidx.compose.ui.semantics.y.b(b0Var, new i1(this, 2));
        androidx.compose.ui.semantics.y.g(b0Var, this.p.k());
    }

    @Override // androidx.compose.ui.p
    public final boolean P0() {
        return false;
    }

    public final void a1() {
        this.s = new androidx.compose.ui.semantics.l(new i1(this, 0), new i1(this, 1));
        this.u = this.r ? new j1(this, 0) : null;
    }
}
