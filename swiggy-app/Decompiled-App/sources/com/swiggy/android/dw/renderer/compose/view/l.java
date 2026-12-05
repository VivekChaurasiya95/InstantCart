package com.swiggy.android.dw.renderer.compose.view;

import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.ui.layout.z0;
import com.swiggy.android.dw.schema.properties.j2;
import in.swiggy.android.composer.feature.referral.data.n0;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.widget.rig.compose.f0;
import in.swiggy.android.widget.rig.compose.kit.c1;
import in.swiggy.android.widget.rig.compose.t0;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25629a;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f25630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f25631d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f25632e;

    public /* synthetic */ l(float f2, com.airbnb.lottie.compose.f fVar, Map map, com.airbnb.lottie.compose.l lVar) {
        this.f25629a = 1;
        this.b = f2;
        this.f25630c = fVar;
        this.f25631d = map;
        this.f25632e = lVar;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i2 = this.f25629a;
        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        float f2 = this.b;
        Object obj4 = this.f25632e;
        Object obj5 = this.f25631d;
        Object obj6 = this.f25630c;
        switch (i2) {
            case 0:
                androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) obj6;
                com.swiggy.android.dw.renderer.compose.h hVar = (com.swiggy.android.dw.renderer.compose.h) obj5;
                j2 j2Var = (j2) obj4;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((String) obj).getClass();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 17) != 16)) {
                    int iS = dVar.S(f2);
                    com.swiggy.android.dw.renderer.compose.utils.res.d.a(hVar.f25505c, hVar.b(j2Var.f26193a, iS, iS, i0Var, 0), null, n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, j2Var.f26195d, 1, n2.f3607c), androidx.compose.ui.layout.o.b, null, null, false, i0Var, 1794432, 128);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                com.airbnb.lottie.compose.f fVar = (com.airbnb.lottie.compose.f) obj6;
                Map map = (Map) obj5;
                com.airbnb.lottie.compose.l lVar = (com.airbnb.lottie.compose.l) obj4;
                androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                yVar.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((i0) mVar2).g(yVar) ? 4 : 2;
                }
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    com.airbnb.lottie.j value = lVar.getValue();
                    androidx.compose.ui.q qVarG = n2.g(n2.n(n2.x(nVar, androidx.compose.ui.b.f6879a, true), yVar.c() * f2), yVar.c());
                    Object objU = i0Var2.U();
                    if (objU == w0Var) {
                        objU = new in.swiggy.android.compose.search.result.overlays.x(1);
                        i0Var2.t0(objU);
                    }
                    androidx.compose.ui.q qVarC = androidx.compose.ui.draw.h.c(qVarG, (Function1) objU);
                    boolean zG = i0Var2.g(fVar);
                    Object objU2 = i0Var2.U();
                    if (zG || objU2 == w0Var) {
                        objU2 = new in.swiggy.address.ui.editaddressV2.a(fVar, 7);
                        i0Var2.t0(objU2);
                    }
                    com.airbnb.lottie.compose.c.c(value, (Function0) objU2, qVarC, false, false, false, false, null, false, null, null, androidx.compose.ui.layout.o.f7679a, false, false, map, null, false, i0Var2, 0, 48, 112632);
                } else {
                    i0Var2.c0();
                }
                break;
            case 2:
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj2;
                ((Integer) obj3).getClass();
                ((androidx.compose.animation.p) obj).getClass();
                i0 i0Var3 = (i0) mVar3;
                i0Var3.j0(1043118094);
                d0 d0Var = (d0) i0Var3.k(e0.f44707a);
                i0Var3.s(false);
                d0Var.getClass();
                in.swiggy.android.composer.feature.referral.ui.toing.a.d((n0) obj6, this.b, (Function0) obj5, (Function0) obj4, mVar3, 0);
                break;
            case 3:
                in.swiggy.android.widget.primary.filters.compose.kit.e eVar = (in.swiggy.android.widget.primary.filters.compose.kit.e) obj6;
                Function1 function1 = (Function1) obj5;
                Function0 function0 = (Function0) obj4;
                androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((androidx.compose.foundation.lazy.d) obj).getClass();
                i0 i0Var4 = (i0) mVar4;
                if (i0Var4.Z(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    String str = eVar.f76372a;
                    boolean zG2 = i0Var4.g(function1) | i0Var4.g(eVar);
                    Object objU3 = i0Var4.U();
                    if (zG2 || objU3 == w0Var) {
                        objU3 = new in.swiggy.android.widget.menu.filter.badge.compose.b(5, function1, eVar);
                        i0Var4.t0(objU3);
                    }
                    androidx.compose.ui.q qVarC2 = in.swiggy.android.widget.compose.kit.d0.c(nVar, str, null, (Function0) objU3, 6);
                    z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode = Long.hashCode(i0Var4.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var4.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var4, qVarC2);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function2 = androidx.compose.ui.node.f.b;
                    i0Var4.n0();
                    if (i0Var4.S) {
                        i0Var4.l(function2);
                    } else {
                        i0Var4.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var4, z0VarD, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var4, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var4, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var4, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var4, qVarD, androidx.compose.ui.node.f.f7794d);
                    in.swiggy.android.widget.primary.filters.compose.l.g(eVar, function0, f2, i0Var4, 0);
                    i0Var4.s(true);
                } else {
                    i0Var4.c0();
                }
                break;
            default:
                c1 c1Var = (c1) obj6;
                Function1 function3 = (Function1) obj5;
                h1 h1Var = (h1) obj4;
                androidx.compose.foundation.layout.y yVar2 = (androidx.compose.foundation.layout.y) obj;
                androidx.compose.runtime.m mVar5 = (androidx.compose.runtime.m) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                yVar2.getClass();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= ((i0) mVar5).g(yVar2) ? 4 : 2;
                }
                i0 i0Var5 = (i0) mVar5;
                if (i0Var5.Z(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var5, 0);
                    int iHashCode2 = Long.hashCode(i0Var5.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var5.m();
                    androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var5, nVar);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function4 = androidx.compose.ui.node.f.b;
                    i0Var5.n0();
                    if (i0Var5.S) {
                        i0Var5.l(function4);
                    } else {
                        i0Var5.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var5, a0VarA, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var5, kVarM2, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var5, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var5, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var5, qVarD2, androidx.compose.ui.node.f.f7794d);
                    t0.j(c1Var, ((Number) h1Var.getValue()).intValue(), function3, i0Var5, 0);
                    t0.d(c1Var.f77660d, f2, i0Var5, 0);
                    i0Var5.s(true);
                    in.swiggy.android.widget.rig.compose.kit.d0 d0Var2 = c1Var.f77660d.b;
                    if (d0Var2 == null) {
                        i0Var5.j0(688021807);
                    } else {
                        i0Var5.j0(688021808);
                        float fD = yVar2.d() * c1Var.f77661e.f77633c;
                        boolean zG3 = i0Var5.g(h1Var);
                        Object objU4 = i0Var5.U();
                        if (zG3 || objU4 == w0Var) {
                            objU4 = new f0(2, h1Var);
                            i0Var5.t0(objU4);
                        }
                        Function1 function5 = (Function1) objU4;
                        androidx.compose.ui.q qVarA = androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.f6880c);
                        boolean zD = i0Var5.d(fD);
                        Object objU5 = i0Var5.U();
                        if (zD || objU5 == w0Var) {
                            objU5 = new u(fD, 15);
                            i0Var5.t0(objU5);
                        }
                        t0.b(d0Var2, function5, androidx.compose.ui.graphics.i0.h(qVarA, (Function1) objU5), i0Var5, 0);
                    }
                    i0Var5.s(false);
                } else {
                    i0Var5.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ l(n0 n0Var, float f2, Function0 function0, Function0 function1) {
        this.f25629a = 2;
        this.f25630c = n0Var;
        this.b = f2;
        this.f25631d = function0;
        this.f25632e = function1;
    }

    public /* synthetic */ l(c1 c1Var, Function1 function1, float f2, h1 h1Var) {
        this.f25629a = 4;
        this.f25630c = c1Var;
        this.f25631d = function1;
        this.b = f2;
        this.f25632e = h1Var;
    }

    public /* synthetic */ l(Object obj, Object obj2, Object obj3, float f2, int i2) {
        this.f25629a = i2;
        this.f25630c = obj;
        this.f25631d = obj2;
        this.f25632e = obj3;
        this.b = f2;
    }
}
