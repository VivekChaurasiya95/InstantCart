package com.swiggy.android.dw.renderer.compose.view;

import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.z0;
import in.swiggy.android.widget.grid.compose.f0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class s implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25659a = 1;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f25660c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f25661d;

    public /* synthetic */ s(float f2, float f3, f0 f0Var) {
        this.b = f2;
        this.f25660c = f3;
        this.f25661d = f0Var;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long jD;
        int i2 = this.f25659a;
        u0 u0Var = i0.b;
        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
        Object obj4 = this.f25661d;
        float f2 = this.f25660c;
        float f3 = this.b;
        switch (i2) {
            case 0:
                androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) obj4;
                androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                yVar.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((androidx.compose.runtime.i0) mVar).g(yVar) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                    float fV0 = dVar.v0(yVar.d());
                    androidx.compose.ui.q qVarA = androidx.compose.foundation.layout.w.f3660a.a(n2.g(n2.e(nVar, 1.0f), 2.0f), androidx.compose.ui.b.f6882e);
                    z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarA);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                    k0 k0Var = n2.f3607c;
                    long j2 = androidx.compose.ui.graphics.a0.f7009e;
                    androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(k0Var, androidx.compose.ui.graphics.a0.c(0.3f, j2, 14), u0Var), i0Var, 6);
                    androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(n2.e(n2.c(nVar, 1.0f), f3), j2, u0Var), i0Var, 0);
                    i0Var.s(true);
                    float f4 = (fV0 - f2) * f3;
                    float f5 = f4 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0.0f : f4;
                    androidx.compose.ui.q qVarO = n2.o(nVar, 10.0f);
                    boolean zD = i0Var.d(f5);
                    Object objU = i0Var.U();
                    if (zD || objU == androidx.compose.runtime.l.f6605a) {
                        objU = new u(f5, 0);
                        i0Var.t0(objU);
                    }
                    androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(n1.f(qVarO, (Function1) objU), androidx.compose.foundation.shape.g.f4514a), j2, u0Var), i0Var, 0);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                f0 f0Var = (f0) obj4;
                androidx.compose.foundation.layout.y yVar2 = (androidx.compose.foundation.layout.y) obj;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                yVar2.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((androidx.compose.runtime.i0) mVar2).g(yVar2) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    float fC = kotlin.ranges.r.c(f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f) * yVar2.d();
                    androidx.compose.ui.q qVarA2 = androidx.compose.ui.draw.n.a(n2.g(n2.s(n1.h(kotlin.ranges.r.c(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f) * (yVar2.d() - fC), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), fC), f0Var.b), androidx.compose.foundation.shape.g.a(50));
                    androidx.compose.ui.graphics.a0 a0VarE0 = com.payu.otpparser.d.e0(f0Var.f71569c);
                    if (a0VarE0 == null) {
                        i0Var2.j0(-1958033661);
                        i0Var2.j0(468356887);
                        jD = com.airbnb.lottie.compose.a.D(i0Var2, false, (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b), false);
                    } else {
                        i0Var2.j0(-1958035676);
                        i0Var2.s(false);
                        jD = a0VarE0.f7017a;
                    }
                    androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarA2, jD, u0Var), i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ s(androidx.compose.ui.unit.d dVar, float f2, float f3) {
        this.f25661d = dVar;
        this.b = f2;
        this.f25660c = f3;
    }
}
