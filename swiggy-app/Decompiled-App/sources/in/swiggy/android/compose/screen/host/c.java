package in.swiggy.android.compose.screen.host;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34708a;
    public final /* synthetic */ kotlin.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f34709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f34710d;

    public /* synthetic */ c(Function2 function2, View view, Function0 function0) {
        this.f34708a = 1;
        this.f34709c = function2;
        this.f34710d = view;
        this.b = function0;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String str;
        Object aipPartialCartOverlaysKt$AipSavingsMedia$1$1$1$1;
        float f2;
        androidx.compose.ui.g gVar;
        com.airbnb.lottie.compose.f fVar;
        int i2 = this.f34708a;
        androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
        Object obj4 = this.f34710d;
        kotlin.f fVar2 = this.b;
        Object obj5 = this.f34709c;
        switch (i2) {
            case 0:
                b1 b1Var = (b1) obj5;
                Function0 function0 = (Function0) fVar2;
                Function0 function1 = (Function0) obj4;
                androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                yVar.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((androidx.compose.runtime.i0) mVar).g(yVar) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                    androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                    androidx.compose.ui.q qVarG = androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.e(nVar, 1.0f), yVar.c() * 0.3f);
                    androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6885h;
                    androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar2, false);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarG);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function2 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function2);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                    boolean z = b1Var.f34661a;
                    String str2 = b1Var.b;
                    androidx.compose.ui.layout.n nVar2 = androidx.compose.ui.layout.o.f7679a;
                    if (!z || str2 == null || StringsKt.T(str2)) {
                        if (!b1Var.f34662c || (str = b1Var.f34663d) == null || StringsKt.T(str)) {
                            i0Var.j0(230190966);
                        } else {
                            i0Var.j0(236895770);
                            coil.compose.l.a(b1Var.f34663d, null, androidx.compose.foundation.layout.n2.e(nVar, 1.0f), null, null, nVar2, null, i0Var, 1573296, 952);
                        }
                        i0Var.s(false);
                    } else {
                        i0Var.j0(235802927);
                        i0Var.g0(1115985627, str2);
                        com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(str2), null, i0Var, 0, 62);
                        com.airbnb.lottie.j value = lVarG.getValue();
                        com.airbnb.lottie.compose.f fVarA = com.airbnb.lottie.compose.b.a(value, false, false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1, i0Var, 958);
                        Boolean boolValueOf = Boolean.valueOf(value != null);
                        Float fValueOf = Float.valueOf(((Number) fVarA.getValue()).floatValue());
                        boolean zI = i0Var.i(value) | i0Var.g(fVarA) | i0Var.g(function0) | i0Var.g(lVarG) | i0Var.g(function1);
                        Object objU = i0Var.U();
                        if (zI || objU == w0Var) {
                            f2 = 1.0f;
                            gVar = gVar2;
                            aipPartialCartOverlaysKt$AipSavingsMedia$1$1$1$1 = new AipPartialCartOverlaysKt$AipSavingsMedia$1$1$1$1(value, function0, lVarG, function1, fVarA, null);
                            value = value;
                            fVar = fVarA;
                            i0Var.t0(aipPartialCartOverlaysKt$AipSavingsMedia$1$1$1$1);
                        } else {
                            fVar = fVarA;
                            gVar = gVar2;
                            f2 = 1.0f;
                            aipPartialCartOverlaysKt$AipSavingsMedia$1$1$1$1 = objU;
                        }
                        androidx.compose.runtime.j.i(boolValueOf, fValueOf, (Function2) aipPartialCartOverlaysKt$AipSavingsMedia$1$1$1$1, i0Var);
                        boolean zG = i0Var.g(fVar);
                        Object objU2 = i0Var.U();
                        if (zG || objU2 == w0Var) {
                            objU2 = new d(fVar, 0);
                            i0Var.t0(objU2);
                        }
                        com.airbnb.lottie.compose.c.c(value, (Function0) objU2, androidx.compose.foundation.layout.w.f3660a.a(androidx.compose.foundation.layout.n2.e(nVar, f2), gVar), false, false, false, false, null, false, null, null, nVar2, false, false, null, null, false, i0Var, 0, 48, 129016);
                        i0Var.s(false);
                        i0Var.s(false);
                    }
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                Function2 function3 = (Function2) obj5;
                View view = (View) obj4;
                Function0 function4 = (Function0) fVar2;
                ((Integer) obj3).getClass();
                ((androidx.compose.animation.p) obj).getClass();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj2);
                boolean zG2 = i0Var2.g(function3);
                Object objU3 = i0Var2.U();
                if (zG2 || objU3 == w0Var) {
                    objU3 = new ka(3, function3);
                    i0Var2.t0(objU3);
                }
                androidx.compose.ui.q qVarThen = androidx.compose.foundation.layout.n2.f3607c.then(in.swiggy.android.widget.compose.kit.e.g(true, (Function1) objU3, i0Var2, 6));
                i0Var2.j0(468356887);
                androidx.compose.ui.q qVarD2 = androidx.compose.foundation.p.d(qVarThen, com.swiggy.gandalf.widgets.v2.h.f(i0Var2, false, (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b), 0.64f, 14), androidx.compose.ui.graphics.i0.b);
                boolean zI2 = i0Var2.i(view) | i0Var2.g(function4);
                Object objU4 = i0Var2.U();
                if (zI2 || objU4 == w0Var) {
                    objU4 = new t8(3, view, function4);
                    i0Var2.t0(objU4);
                }
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.k(qVarD2, false, null, null, null, (Function0) objU4, 15), i0Var2, 0);
                break;
            default:
                ((Integer) obj3).intValue();
                ((androidx.compose.animation.p) obj).getClass();
                hc.c((wb) obj5, (Function1) fVar2, (androidx.compose.foundation.lazy.d0) obj4, (androidx.compose.runtime.m) obj2, 0);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ c(Object obj, kotlin.f fVar, Object obj2, int i2) {
        this.f34708a = i2;
        this.f34709c = obj;
        this.b = fVar;
        this.f34710d = obj2;
    }
}
