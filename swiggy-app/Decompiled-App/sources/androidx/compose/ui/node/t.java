package androidx.compose.ui.node;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class t extends g1 {
    public static final androidx.compose.ui.graphics.j Z;
    public final y1 X;
    public s Y;

    static {
        androidx.compose.ui.graphics.j jVarB = com.facebook.appevents.c.b();
        int i2 = androidx.compose.ui.graphics.a0.f7016l;
        jVarB.e(androidx.compose.ui.graphics.a0.f7010f);
        jVarB.l(1.0f);
        jVarB.m(1);
        Z = jVarB;
    }

    public t(f0 f0Var) {
        super(f0Var);
        y1 y1Var = new y1();
        y1Var.f7913d = 0;
        this.X = y1Var;
        y1Var.f7917h = this;
        this.Y = f0Var.f7809i != null ? new s(this) : null;
    }

    @Override // androidx.compose.ui.layout.y0
    public final int H(int i2) {
        androidx.compose.foundation.text.input.internal.n nVarU = this.p.u();
        androidx.compose.ui.layout.z0 z0VarC = nVarU.c();
        f0 f0Var = (f0) nVarU.b;
        return z0VarC.minIntrinsicWidth((g1) f0Var.G.f7781e, f0Var.m(), i2);
    }

    @Override // androidx.compose.ui.node.n0
    public final int I0(androidx.compose.ui.layout.a aVar) {
        s sVar = this.Y;
        if (sVar != null) {
            return sVar.I0(aVar);
        }
        v0 v0Var = this.p.H.p;
        g0 g0Var = v0Var.y;
        if (!v0Var.f7901m) {
            if (v0Var.f7894f.f7821d == LayoutNode$LayoutState.Measuring) {
                g0Var.f7768f = true;
                if (g0Var.b) {
                    v0Var.w = true;
                    v0Var.x = true;
                }
            } else {
                g0Var.f7769g = true;
            }
        }
        t tVarD = v0Var.D();
        boolean z = tVarD.f7850k;
        tVarD.f7850k = true;
        v0Var.t();
        tVarD.f7850k = z;
        Integer num = (Integer) g0Var.f7771i.get(aVar);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @Override // androidx.compose.ui.layout.y0
    public final int O(int i2) {
        androidx.compose.foundation.text.input.internal.n nVarU = this.p.u();
        androidx.compose.ui.layout.z0 z0VarC = nVarU.c();
        f0 f0Var = (f0) nVarU.b;
        return z0VarC.maxIntrinsicWidth((g1) f0Var.G.f7781e, f0Var.m(), i2);
    }

    @Override // androidx.compose.ui.layout.y0
    public final androidx.compose.ui.layout.t1 R(long j2) {
        if (this.r) {
            s sVar = this.Y;
            sVar.getClass();
            j2 = sVar.Y0();
        }
        F0(j2);
        f0 f0Var = this.p;
        androidx.compose.runtime.collection.c cVarZ = f0Var.z();
        Object[] objArr = cVarZ.f6310a;
        int i2 = cVarZ.f6311c;
        for (int i3 = 0; i3 < i2; i3++) {
            ((f0) objArr[i3]).H.p.f7900l = LayoutNode$UsageByParent.NotUsed;
        }
        A1(f0Var.x.mo3measure3p2s80s(this, f0Var.m(), j2));
        r1();
        return this;
    }

    @Override // androidx.compose.ui.layout.y0
    public final int b(int i2) {
        androidx.compose.foundation.text.input.internal.n nVarU = this.p.u();
        androidx.compose.ui.layout.z0 z0VarC = nVarU.c();
        f0 f0Var = (f0) nVarU.b;
        return z0VarC.maxIntrinsicHeight((g1) f0Var.G.f7781e, f0Var.m(), i2);
    }

    @Override // androidx.compose.ui.node.g1
    public final void c1() {
        if (this.Y == null) {
            this.Y = new s(this);
        }
    }

    @Override // androidx.compose.ui.node.g1
    public final o0 f1() {
        return this.Y;
    }

    @Override // androidx.compose.ui.node.g1
    public final androidx.compose.ui.p h1() {
        return this.X;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003a  */
    /* JADX WARN: Code duplicated, block: B:18:0x0047  */
    /* JADX WARN: Code duplicated, block: B:20:0x0052  */
    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
    /* JADX WARN: Code duplicated, block: B:33:0x0077 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0077 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:? A[RETURN, SYNTHETIC] */
    @Override // androidx.compose.ui.node.g1
    public final void n1(f1 f1Var, long j2, r rVar, int i2, boolean z) {
        int i3;
        boolean z2;
        Object[] objArr;
        int i4;
        f0 f0Var;
        long jA;
        f0 f0Var2 = this.p;
        boolean z3 = false;
        if (f1Var.e(f0Var2)) {
            if (!I1(j2)) {
                i3 = i2;
                if (androidx.compose.ui.input.pointer.a0.b(i3, 1) && (Float.floatToRawIntBits(Z0(j2, g1())) & Integer.MAX_VALUE) < 2139095040) {
                    z2 = false;
                }
                if (z3) {
                    int i5 = rVar.f7872c;
                    androidx.compose.runtime.collection.c cVarY = f0Var2.y();
                    objArr = cVarY.f6310a;
                    i4 = cVarY.f6311c - 1;
                    while (i4 >= 0) {
                        f0Var = (f0) objArr[i4];
                        if (f0Var.I()) {
                            f1Var.b(f0Var, j2, rVar, i3, z2);
                            jA = rVar.a();
                            if (in.swiggy.android.widgetlist.menufooter.di.a.p(jA) >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && in.swiggy.android.widgetlist.menufooter.di.a.B(jA) && !in.swiggy.android.widgetlist.menufooter.di.a.A(jA) && !f1Var.d(rVar, f0Var)) {
                                break;
                            }
                        }
                        i4--;
                        i3 = i2;
                    }
                    rVar.f7872c = i5;
                }
            }
            i3 = i2;
            z2 = z;
            z3 = true;
            if (z3) {
                int i6 = rVar.f7872c;
                androidx.compose.runtime.collection.c cVarY2 = f0Var2.y();
                objArr = cVarY2.f6310a;
                i4 = cVarY2.f6311c - 1;
                while (i4 >= 0) {
                    f0Var = (f0) objArr[i4];
                    if (f0Var.I()) {
                        f1Var.b(f0Var, j2, rVar, i3, z2);
                        jA = rVar.a();
                        if (in.swiggy.android.widgetlist.menufooter.di.a.p(jA) >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            continue;
                        }
                    }
                    i4--;
                    i3 = i2;
                }
                rVar.f7872c = i6;
            }
        }
        i3 = i2;
        z2 = z;
        if (z3) {
            int i7 = rVar.f7872c;
            androidx.compose.runtime.collection.c cVarY3 = f0Var2.y();
            objArr = cVarY3.f6310a;
            i4 = cVarY3.f6311c - 1;
            while (i4 >= 0) {
                f0Var = (f0) objArr[i4];
                if (f0Var.I()) {
                    f1Var.b(f0Var, j2, rVar, i3, z2);
                    jA = rVar.a();
                    if (in.swiggy.android.widgetlist.menufooter.di.a.p(jA) >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        continue;
                    }
                }
                i4--;
                i3 = i2;
            }
            rVar.f7872c = i7;
        }
    }

    @Override // androidx.compose.ui.node.g1, androidx.compose.ui.layout.t1
    public final void w0(long j2, float f2, androidx.compose.ui.graphics.layer.b bVar) {
        t tVar;
        if (this.q) {
            o0 o0VarF1 = f1();
            o0VarF1.getClass();
            tVar = this;
            tVar.x1(o0VarF1.R0(), f2, null, bVar);
        } else {
            tVar = this;
            tVar.x1(j2, f2, null, bVar);
        }
        if (tVar.f7849j) {
            return;
        }
        tVar.p.H.p.L0();
    }

    @Override // androidx.compose.ui.node.g1
    public final void w1(androidx.compose.ui.graphics.y yVar, androidx.compose.ui.graphics.layer.b bVar) throws Throwable {
        f0 f0Var = this.p;
        o1 o1VarA = i0.a(f0Var);
        androidx.compose.runtime.collection.c cVarY = f0Var.y();
        Object[] objArr = cVarY.f6310a;
        int i2 = cVarY.f6311c;
        for (int i3 = 0; i3 < i2; i3++) {
            f0 f0Var2 = (f0) objArr[i3];
            if (f0Var2.I()) {
                f0Var2.i(yVar, bVar);
            }
        }
        if (o1VarA.getShowLayoutBounds()) {
            long j2 = this.f7712c;
            yVar.o(0.5f, 0.5f, ((int) (j2 >> 32)) - 0.5f, ((int) (j2 & 4294967295L)) - 0.5f, Z);
        }
    }

    @Override // androidx.compose.ui.layout.y0
    public final int y(int i2) {
        androidx.compose.foundation.text.input.internal.n nVarU = this.p.u();
        androidx.compose.ui.layout.z0 z0VarC = nVarU.c();
        f0 f0Var = (f0) nVarU.b;
        return z0VarC.minIntrinsicHeight((g1) f0Var.G.f7781e, f0Var.m(), i2);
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
        if (this.f7849j) {
            return;
        }
        this.p.H.p.L0();
    }
}
