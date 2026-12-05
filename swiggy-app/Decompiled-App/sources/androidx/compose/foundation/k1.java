package androidx.compose.foundation;

import android.view.View;
import androidx.compose.runtime.w2;
import kotlin.Unit;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: loaded from: classes.dex */
public final class k1 extends androidx.compose.ui.p implements androidx.compose.ui.node.p, androidx.compose.ui.node.o, androidx.compose.ui.node.x1, androidx.compose.ui.node.j1 {
    public androidx.compose.foundation.text.selection.y0 o;
    public androidx.compose.foundation.text.selection.w0 p;
    public y1 q;
    public View r;
    public androidx.compose.ui.unit.d s;
    public x1 t;
    public androidx.compose.runtime.a0 v;
    public androidx.compose.ui.unit.m x;
    public kotlinx.coroutines.channels.b y;
    public final androidx.compose.runtime.h1 u = androidx.compose.runtime.t.o(null, androidx.compose.runtime.w0.f6820c);
    public long w = 9205357640488583168L;

    public k1(androidx.compose.foundation.text.selection.y0 y0Var, androidx.compose.foundation.text.selection.w0 w0Var, y1 y1Var) {
        this.o = y0Var;
        this.p = w0Var;
        this.q = y1Var;
    }

    @Override // androidx.compose.ui.node.x1
    public final void I0(androidx.compose.ui.semantics.b0 b0Var) {
        b0Var.a(l1.f3527a, new j1(this, 1));
    }

    @Override // androidx.compose.ui.node.p
    public final void M0(androidx.compose.ui.node.g1 g1Var) {
        ((w2) this.u).setValue(g1Var);
    }

    @Override // androidx.compose.ui.node.j1
    public final void Q() {
        androidx.compose.ui.node.c0.g(this, new j1(this, 0));
    }

    @Override // androidx.compose.ui.p
    public final void S0() {
        Q();
        this.y = kotlinx.coroutines.channels.l.a(0, 7, null);
        kotlinx.coroutines.n.w(O0(), null, CoroutineStart.UNDISPATCHED, new MagnifierNode$onAttach$1(this, null), 1);
    }

    @Override // androidx.compose.ui.p
    public final void T0() {
        x1 x1Var = this.t;
        if (x1Var != null) {
            ((z1) x1Var).b();
        }
        this.t = null;
    }

    public final long a1() {
        if (this.v == null) {
            this.v = androidx.compose.runtime.t.h(new androidx.activity.e(this, 3));
        }
        androidx.compose.runtime.a0 a0Var = this.v;
        if (a0Var != null) {
            return ((androidx.compose.ui.geometry.b) a0Var.getValue()).f6991a;
        }
        return 9205357640488583168L;
    }

    public final void b1() {
        x1 x1Var = this.t;
        if (x1Var != null) {
            ((z1) x1Var).b();
        }
        View viewK = this.r;
        if (viewK == null) {
            viewK = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.K(this);
        }
        this.r = viewK;
        androidx.compose.ui.unit.d dVar = this.s;
        if (dVar == null) {
            dVar = androidx.compose.ui.node.k.j(this).z;
        }
        this.s = dVar;
        this.t = this.q.b(viewK, dVar);
        d1();
    }

    @Override // androidx.compose.ui.node.o
    public final void c(androidx.compose.ui.node.h0 h0Var) {
        h0Var.a();
        kotlinx.coroutines.channels.b bVar = this.y;
        if (bVar != null) {
            bVar.g(Unit.f87273a);
        }
    }

    public final void c1() {
        androidx.compose.ui.unit.d dVar = this.s;
        if (dVar == null) {
            dVar = androidx.compose.ui.node.k.j(this).z;
            this.s = dVar;
        }
        long j2 = ((androidx.compose.ui.geometry.b) this.o.invoke(dVar)).f6991a;
        if ((j2 & 9223372034707292159L) == 9205357640488583168L || (9223372034707292159L & a1()) == 9205357640488583168L) {
            this.w = 9205357640488583168L;
            x1 x1Var = this.t;
            if (x1Var != null) {
                ((z1) x1Var).b();
                return;
            }
            return;
        }
        this.w = androidx.compose.ui.geometry.b.g(a1(), j2);
        if (this.t == null) {
            b1();
        }
        x1 x1Var2 = this.t;
        if (x1Var2 != null) {
            x1Var2.a(this.w, 9205357640488583168L);
        }
        d1();
    }

    public final void d1() {
        androidx.compose.ui.unit.d dVar;
        x1 x1Var = this.t;
        if (x1Var == null || (dVar = this.s) == null) {
            return;
        }
        z1 z1Var = (z1) x1Var;
        if (androidx.compose.ui.unit.m.a(z1Var.c(), this.x)) {
            return;
        }
        this.p.invoke(new androidx.compose.ui.unit.i(dVar.q(com.facebook.appevents.cloudbridge.c.g0(z1Var.c()))));
        this.x = new androidx.compose.ui.unit.m(z1Var.c());
    }
}
