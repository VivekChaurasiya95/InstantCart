package androidx.compose.ui.node;

import androidx.compose.ui.unit.LayoutDirection;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public abstract class o0 extends n0 implements androidx.compose.ui.layout.y0 {
    public final g1 p;
    public LinkedHashMap r;
    public androidx.compose.ui.layout.a1 t;
    public final androidx.collection.h0 u;
    public long q = 0;
    public final androidx.compose.ui.layout.v0 s = new androidx.compose.ui.layout.v0(this);

    public o0(g1 g1Var) {
        this.p = g1Var;
        androidx.collection.h0 h0Var = androidx.collection.t0.f2197a;
        this.u = new androidx.collection.h0();
    }

    public static final void W0(o0 o0Var, androidx.compose.ui.layout.a1 a1Var) {
        LinkedHashMap linkedHashMap;
        if (a1Var != null) {
            o0Var.D0((((long) a1Var.getHeight()) & 4294967295L) | (((long) a1Var.getWidth()) << 32));
        } else {
            o0Var.D0(0L);
        }
        if (!Intrinsics.e(o0Var.t, a1Var) && a1Var != null && ((((linkedHashMap = o0Var.r) != null && !linkedHashMap.isEmpty()) || !a1Var.a().isEmpty()) && !Intrinsics.e(a1Var.a(), o0Var.r))) {
            q0 q0Var = o0Var.p.p.H.q;
            q0Var.getClass();
            q0Var.s.g();
            LinkedHashMap linkedHashMap2 = o0Var.r;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                o0Var.r = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(a1Var.a());
        }
        o0Var.t = a1Var;
    }

    @Override // androidx.compose.ui.node.n0
    public final n0 L0() {
        g1 g1Var = this.p.s;
        if (g1Var != null) {
            return g1Var.f1();
        }
        return null;
    }

    @Override // androidx.compose.ui.node.n0, androidx.compose.ui.layout.w
    public final boolean M() {
        return true;
    }

    @Override // androidx.compose.ui.node.n0
    public final androidx.compose.ui.layout.c0 M0() {
        return this.s;
    }

    @Override // androidx.compose.ui.node.n0
    public final boolean N0() {
        return this.t != null;
    }

    @Override // androidx.compose.ui.node.n0
    public final f0 O0() {
        return this.p.p;
    }

    @Override // androidx.compose.ui.node.n0
    public final androidx.compose.ui.layout.a1 P0() {
        androidx.compose.ui.layout.a1 a1Var = this.t;
        if (a1Var != null) {
            return a1Var;
        }
        throw androidx.camera.camera2.internal.l.A("LookaheadDelegate has not been measured yet when measureResult is requested.");
    }

    @Override // androidx.compose.ui.node.n0
    public final n0 Q0() {
        g1 g1Var = this.p.t;
        if (g1Var != null) {
            return g1Var.f1();
        }
        return null;
    }

    @Override // androidx.compose.ui.node.n0
    public final long R0() {
        return this.q;
    }

    @Override // androidx.compose.ui.node.n0
    public final void V0() {
        z0(this.q, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null);
    }

    public final int X0(androidx.compose.ui.layout.a aVar) {
        androidx.collection.h0 h0Var = this.u;
        int iD = h0Var.d(aVar);
        if (iD >= 0) {
            return h0Var.f2141c[iD];
        }
        return Integer.MIN_VALUE;
    }

    public final long Y0() {
        return this.f7713d;
    }

    public final g1 Z0() {
        return this.p;
    }

    public final androidx.compose.ui.layout.v0 a1() {
        return this.s;
    }

    public final long b1() {
        return (((long) this.f7711a) << 32) | (((long) this.b) & 4294967295L);
    }

    public void c1() {
        P0().b();
    }

    public final void d1(long j2) {
        if (!androidx.compose.ui.unit.k.b(this.q, j2)) {
            this.q = j2;
            g1 g1Var = this.p;
            q0 q0Var = g1Var.p.H.q;
            if (q0Var != null) {
                q0Var.S0();
            }
            n0.T0(g1Var);
        }
        if (this.f7850k) {
            return;
        }
        K0(P0());
    }

    public final long e1(o0 o0Var, boolean z) {
        long jD = 0;
        while (!this.equals(o0Var)) {
            if (!this.f7848i || !z) {
                jD = androidx.compose.ui.unit.k.d(jD, this.q);
            }
            g1 g1Var = this.p.t;
            g1Var.getClass();
            this = g1Var.f1();
            this.getClass();
        }
        return jD;
    }

    @Override // androidx.compose.ui.layout.w
    public final LayoutDirection getLayoutDirection() {
        return this.p.p.A;
    }

    @Override // androidx.compose.ui.unit.d
    public final float l0() {
        return this.p.l0();
    }

    @Override // androidx.compose.ui.layout.t1, androidx.compose.ui.layout.y0
    public final Object m() {
        return this.p.m();
    }

    @Override // androidx.compose.ui.unit.d
    public final float s0() {
        return this.p.s0();
    }

    @Override // androidx.compose.ui.layout.t1
    public final void z0(long j2, float f2, Function1 function1) {
        d1(j2);
        if (this.f7849j) {
            return;
        }
        c1();
    }
}
