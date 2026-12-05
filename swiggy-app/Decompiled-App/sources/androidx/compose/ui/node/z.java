package androidx.compose.ui.node;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class z extends g1 {
    public static final androidx.compose.ui.graphics.j p0;
    public w X;
    public androidx.compose.ui.unit.b Y;
    public x Z;
    public androidx.compose.ui.layout.i c0;

    static {
        androidx.compose.ui.graphics.j jVarB = com.facebook.appevents.c.b();
        int i2 = androidx.compose.ui.graphics.a0.f7016l;
        jVarB.e(androidx.compose.ui.graphics.a0.f7012h);
        jVarB.l(1.0f);
        jVarB.m(1);
        p0 = jVarB;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public z(f0 f0Var, w wVar) {
        super(f0Var);
        this.X = wVar;
        this.Z = f0Var.f7809i != null ? new x(this) : null;
        this.c0 = (((androidx.compose.ui.p) wVar).f7911a.f7912c & 512) != 0 ? new androidx.compose.ui.layout.i(this, (androidx.compose.ui.layout.f) wVar) : null;
    }

    @Override // androidx.compose.ui.layout.y0
    public final int H(int i2) {
        androidx.compose.ui.layout.i iVar = this.c0;
        if (iVar == null) {
            w wVar = this.X;
            g1 g1Var = this.s;
            g1Var.getClass();
            return wVar.b(this, g1Var, i2);
        }
        i iVarD = iVar.d();
        g1 g1Var2 = this.s;
        g1Var2.getClass();
        g1 g1Var3 = ((androidx.compose.ui.p) iVarD).f7911a.f7917h;
        g1Var3.getClass();
        o0 o0VarF1 = g1Var3.f1();
        o0VarF1.getClass();
        if (!o0VarF1.N0()) {
            return g1Var2.H(i2);
        }
        return new i.c(iVarD, 13).H(new androidx.compose.ui.layout.e(iVar, iVar.getLayoutDirection()), new i1(g1Var2, NodeMeasuringIntrinsics$IntrinsicMinMax.Min, NodeMeasuringIntrinsics$IntrinsicWidthHeight.Width), androidx.compose.ui.unit.c.b(0, 0, 0, i2, 7)).getWidth();
    }

    @Override // androidx.compose.ui.node.n0
    public final int I0(androidx.compose.ui.layout.a aVar) {
        x xVar = this.Z;
        return xVar != null ? xVar.X0(aVar) : in.swiggy.android.utils.toolargetool.d.f(this, aVar);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004f  */
    public final void J1() {
        boolean z;
        if (this.f7849j) {
            return;
        }
        s1();
        g1 g1Var = this.s;
        g1Var.getClass();
        androidx.compose.ui.layout.i iVar = this.c0;
        if (iVar != null) {
            this.Z.getClass();
            if (iVar.c()) {
                z = false;
            } else {
                long j2 = this.f7712c;
                x xVar = this.Z;
                if (androidx.compose.ui.unit.m.a(j2, xVar != null ? new androidx.compose.ui.unit.m(xVar.b1()) : null)) {
                    long j3 = g1Var.f7712c;
                    o0 o0VarF1 = g1Var.f1();
                    if (androidx.compose.ui.unit.m.a(j3, o0VarF1 != null ? new androidx.compose.ui.unit.m(o0VarF1.b1()) : null)) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
            }
            g1Var.q = z;
        }
        g1Var.f7850k = this.f7850k;
        P0().b();
        g1Var.f7850k = false;
        g1Var.q = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void K1(w wVar) {
        if (!wVar.equals(this.X)) {
            if ((((androidx.compose.ui.p) wVar).f7911a.f7912c & 512) != 0) {
                androidx.compose.ui.layout.f fVar = (androidx.compose.ui.layout.f) wVar;
                androidx.compose.ui.layout.i iVar = this.c0;
                if (iVar != null) {
                    iVar.g(fVar);
                } else {
                    iVar = new androidx.compose.ui.layout.i(this, fVar);
                }
                this.c0 = iVar;
            } else {
                this.c0 = null;
            }
        }
        this.X = wVar;
    }

    @Override // androidx.compose.ui.layout.y0
    public final int O(int i2) {
        androidx.compose.ui.layout.i iVar = this.c0;
        if (iVar == null) {
            w wVar = this.X;
            g1 g1Var = this.s;
            g1Var.getClass();
            return wVar.f(this, g1Var, i2);
        }
        i iVarD = iVar.d();
        g1 g1Var2 = this.s;
        g1Var2.getClass();
        g1 g1Var3 = ((androidx.compose.ui.p) iVarD).f7911a.f7917h;
        g1Var3.getClass();
        o0 o0VarF1 = g1Var3.f1();
        o0VarF1.getClass();
        if (!o0VarF1.N0()) {
            return g1Var2.O(i2);
        }
        return new com.google.android.gms.auth.api.signin.internal.h(iVarD, 15).T(new androidx.compose.ui.layout.e(iVar, iVar.getLayoutDirection()), new i1(g1Var2, NodeMeasuringIntrinsics$IntrinsicMinMax.Max, NodeMeasuringIntrinsics$IntrinsicWidthHeight.Width), androidx.compose.ui.unit.c.b(0, 0, 0, i2, 7)).getWidth();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0074  */
    @Override // androidx.compose.ui.layout.y0
    public final androidx.compose.ui.layout.t1 R(long j2) {
        androidx.compose.ui.layout.a1 a1VarI;
        boolean z;
        androidx.compose.ui.unit.b bVar;
        if (this.r) {
            androidx.compose.ui.unit.b bVar2 = this.Y;
            if (bVar2 == null) {
                com.google.gson.internal.c.t("Lookahead constraints cannot be null in approach pass.");
                return null;
            }
            j2 = bVar2.f8722a;
        }
        F0(j2);
        androidx.compose.ui.layout.i iVar = this.c0;
        if (iVar != null) {
            androidx.compose.ui.layout.f fVarD = iVar.d();
            iVar.e();
            androidx.compose.animation.u0 u0Var = (androidx.compose.animation.u0) fVarD;
            iVar.f(u0Var.b1() || (bVar = this.Y) == null || j2 != bVar.f8722a);
            if (!iVar.c()) {
                g1 g1Var = this.s;
                g1Var.getClass();
                g1Var.r = true;
            }
            g1 g1Var2 = this.s;
            g1Var2.getClass();
            a1VarI = u0Var.a1(iVar, g1Var2, j2);
            g1 g1Var3 = this.s;
            g1Var3.getClass();
            g1Var3.r = false;
            int width = a1VarI.getWidth();
            x xVar = this.Z;
            xVar.getClass();
            if (width == xVar.f7711a) {
                int height = a1VarI.getHeight();
                x xVar2 = this.Z;
                xVar2.getClass();
                z = height == xVar2.b;
            }
            if (!iVar.c()) {
                g1 g1Var4 = this.s;
                g1Var4.getClass();
                long j3 = g1Var4.f7712c;
                g1 g1Var5 = this.s;
                g1Var5.getClass();
                o0 o0VarF1 = g1Var5.f1();
                if (androidx.compose.ui.unit.m.a(j3, o0VarF1 != null ? new androidx.compose.ui.unit.m(o0VarF1.b1()) : null) && !z) {
                    a1VarI = new y(a1VarI, this);
                }
            }
        } else {
            w wVar = this.X;
            g1 g1Var6 = this.s;
            g1Var6.getClass();
            a1VarI = wVar.i(this, g1Var6, j2);
        }
        A1(a1VarI);
        r1();
        return this;
    }

    @Override // androidx.compose.ui.layout.y0
    public final int b(int i2) {
        androidx.compose.ui.layout.i iVar = this.c0;
        if (iVar == null) {
            w wVar = this.X;
            g1 g1Var = this.s;
            g1Var.getClass();
            return wVar.e(this, g1Var, i2);
        }
        i iVarD = iVar.d();
        g1 g1Var2 = this.s;
        g1Var2.getClass();
        g1 g1Var3 = ((androidx.compose.ui.p) iVarD).f7911a.f7917h;
        g1Var3.getClass();
        o0 o0VarF1 = g1Var3.f1();
        o0VarF1.getClass();
        if (!o0VarF1.N0()) {
            return g1Var2.b(i2);
        }
        return new com.airbnb.lottie.network.d(iVarD, 13).s(new androidx.compose.ui.layout.e(iVar, iVar.getLayoutDirection()), new i1(g1Var2, NodeMeasuringIntrinsics$IntrinsicMinMax.Max, NodeMeasuringIntrinsics$IntrinsicWidthHeight.Height), androidx.compose.ui.unit.c.b(0, i2, 0, 0, 13)).getHeight();
    }

    @Override // androidx.compose.ui.node.g1
    public final void c1() {
        if (this.Z == null) {
            this.Z = new x(this);
        }
    }

    @Override // androidx.compose.ui.node.g1
    public final o0 f1() {
        return this.Z;
    }

    @Override // androidx.compose.ui.node.g1
    public final androidx.compose.ui.p h1() {
        return ((androidx.compose.ui.p) this.X).f7911a;
    }

    @Override // androidx.compose.ui.node.g1, androidx.compose.ui.layout.t1
    public final void w0(long j2, float f2, androidx.compose.ui.graphics.layer.b bVar) {
        z zVar;
        if (this.q) {
            o0 o0VarF1 = f1();
            o0VarF1.getClass();
            zVar = this;
            zVar.x1(o0VarF1.R0(), f2, null, bVar);
        } else {
            zVar = this;
            zVar.x1(j2, f2, null, bVar);
        }
        zVar.J1();
    }

    @Override // androidx.compose.ui.node.g1
    public final void w1(androidx.compose.ui.graphics.y yVar, androidx.compose.ui.graphics.layer.b bVar) {
        g1 g1Var;
        g1 g1Var2 = this.s;
        g1Var2.getClass();
        g1Var2.a1(yVar, bVar);
        if (!i0.a(this.p).getShowLayoutBounds() || (g1Var = this.s) == null) {
            return;
        }
        if (androidx.compose.ui.unit.m.b(this.f7712c, g1Var.f7712c) && androidx.compose.ui.unit.k.b(g1Var.C, 0L)) {
            return;
        }
        long j2 = this.f7712c;
        yVar.o(0.5f, 0.5f, ((int) (j2 >> 32)) - 0.5f, ((int) (j2 & 4294967295L)) - 0.5f, p0);
    }

    @Override // androidx.compose.ui.layout.y0
    public final int y(int i2) {
        androidx.compose.ui.layout.i iVar = this.c0;
        if (iVar == null) {
            w wVar = this.X;
            g1 g1Var = this.s;
            g1Var.getClass();
            return wVar.d(this, g1Var, i2);
        }
        i iVarD = iVar.d();
        g1 g1Var2 = this.s;
        g1Var2.getClass();
        g1 g1Var3 = ((androidx.compose.ui.p) iVarD).f7911a.f7917h;
        g1Var3.getClass();
        o0 o0VarF1 = g1Var3.f1();
        o0VarF1.getClass();
        if (!o0VarF1.N0()) {
            return g1Var2.y(i2);
        }
        return new f.b(iVarD).C(new androidx.compose.ui.layout.e(iVar, iVar.getLayoutDirection()), new i1(g1Var2, NodeMeasuringIntrinsics$IntrinsicMinMax.Min, NodeMeasuringIntrinsics$IntrinsicWidthHeight.Height), androidx.compose.ui.unit.c.b(0, i2, 0, 0, 13)).getHeight();
    }

    @Override // androidx.compose.ui.layout.t1
    public final void z0(long j2, float f2, Function1 function1) {
        if (this.q) {
            o0 o0VarF1 = f1();
            o0VarF1.getClass();
            x1(o0VarF1.R0(), f2, function1, null);
        } else {
            x1(j2, f2, function1, null);
        }
        J1();
    }
}
