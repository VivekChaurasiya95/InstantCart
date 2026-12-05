package androidx.compose.foundation;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes.dex */
public final class s0 extends androidx.compose.ui.node.j implements androidx.compose.ui.node.x1, androidx.compose.ui.node.p, androidx.compose.ui.node.h, androidx.compose.ui.node.j1, androidx.compose.ui.node.b2 {
    public static final b w = new b();
    public androidx.compose.foundation.interaction.l q;
    public final Function1 r;
    public androidx.compose.foundation.interaction.f s;
    public androidx.compose.foundation.lazy.layout.x0 t;
    public androidx.compose.ui.node.g1 u;
    public final androidx.compose.ui.focus.z v;

    public s0(androidx.compose.foundation.interaction.l lVar, int i2, Function1 function1) {
        this.q = lVar;
        this.r = function1;
        androidx.compose.ui.focus.z zVar = new androidx.compose.ui.focus.z(i2, 10, new FocusableNode$focusTargetNode$1(2, this, s0.class, "onFocusStateChange", "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V", 0));
        a1(zVar);
        this.v = zVar;
    }

    @Override // androidx.compose.ui.node.x1
    public final void I0(androidx.compose.ui.semantics.b0 b0Var) {
        androidx.compose.ui.semantics.y.j(b0Var, this.v.f1().isFocused());
        b0Var.a(androidx.compose.ui.semantics.m.w, new androidx.compose.ui.semantics.a(null, new FocusableNode$applySemantics$1(0, this, s0.class, "requestFocus", "requestFocus()Z", 0)));
    }

    @Override // androidx.compose.ui.node.p
    public final void M0(androidx.compose.ui.node.g1 g1Var) {
        this.u = g1Var;
        if (this.v.f1().isFocused()) {
            boolean z = g1Var.h1().n;
            b bVar = t0.o;
            if (!z) {
                if (this.n) {
                    androidx.compose.ui.node.k.e(this, bVar);
                }
            } else {
                androidx.compose.ui.node.g1 g1Var2 = this.u;
                if (g1Var2 != null && g1Var2.h1().n && this.n) {
                    androidx.compose.ui.node.k.e(this, bVar);
                }
            }
        }
    }

    @Override // androidx.compose.ui.p
    public final boolean P0() {
        return false;
    }

    @Override // androidx.compose.ui.node.j1
    public final void Q() {
        androidx.compose.foundation.lazy.layout.x0 x0Var;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        androidx.compose.ui.node.c0.g(this, new androidx.compose.animation.core.d(2, ref$ObjectRef, this));
        androidx.compose.ui.layout.q1 q1Var = (androidx.compose.ui.layout.q1) ref$ObjectRef.f87429a;
        if (this.v.f1().isFocused()) {
            androidx.compose.foundation.lazy.layout.x0 x0Var2 = this.t;
            if (x0Var2 != null) {
                x0Var2.b();
            }
            if (q1Var != null) {
                x0Var = (androidx.compose.foundation.lazy.layout.x0) q1Var;
                x0Var.a();
            } else {
                x0Var = null;
            }
            this.t = x0Var;
        }
    }

    @Override // androidx.compose.ui.p
    public final void U0() {
        androidx.compose.foundation.lazy.layout.x0 x0Var = this.t;
        if (x0Var != null) {
            x0Var.b();
        }
        this.t = null;
    }

    public final void d1(androidx.compose.foundation.interaction.l lVar, androidx.compose.foundation.interaction.k kVar) {
        if (!this.n) {
            lVar.b(kVar);
        } else {
            kotlinx.coroutines.g1 g1Var = (kotlinx.coroutines.g1) ((androidx.concurrent.futures.q) O0()).b.get(kotlinx.coroutines.a0.b);
            kotlinx.coroutines.n.w(O0(), null, null, new FocusableNode$emitWithFallback$1(lVar, kVar, g1Var != null ? g1Var.E(new androidx.activity.compose.i(6, lVar, kVar)) : null, null), 3);
        }
    }

    public final void e1(androidx.compose.foundation.interaction.l lVar) {
        androidx.compose.foundation.interaction.f fVar;
        if (Intrinsics.e(this.q, lVar)) {
            return;
        }
        androidx.compose.foundation.interaction.l lVar2 = this.q;
        if (lVar2 != null && (fVar = this.s) != null) {
            lVar2.b(new androidx.compose.foundation.interaction.g(fVar));
        }
        this.s = null;
        this.q = lVar;
    }

    @Override // androidx.compose.ui.node.b2
    public final Object m() {
        return w;
    }
}
