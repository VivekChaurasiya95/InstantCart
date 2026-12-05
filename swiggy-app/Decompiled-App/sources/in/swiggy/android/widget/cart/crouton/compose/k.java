package in.swiggy.android.widget.cart.crouton.compose;

import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.z2;
import androidx.compose.ui.layout.z0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class k implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f69168a = 0;
    public final /* synthetic */ in.swiggy.android.widget.cart.crouton.compose.kit.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f69169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f69170d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f69171e;

    public /* synthetic */ k(androidx.compose.ui.q qVar, Function0 function0, in.swiggy.android.widget.cart.crouton.compose.kit.d dVar, Function1 function1) {
        this.f69171e = qVar;
        this.f69170d = function0;
        this.b = dVar;
        this.f69169c = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v19 */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ?? r3;
        switch (this.f69168a) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    androidx.compose.ui.q qVarE = n1.e(n2.e(this.f69171e, 1.0f), IntrinsicSize.Min);
                    z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarE);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    Function2 function2 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
                    Function2 function3 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var, kVarM, function3);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    Function2 function4 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
                    Function1 function1 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var, function1);
                    Function2 function5 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var, qVarD, function5);
                    androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                    androidx.compose.ui.q qVarE2 = n2.e(nVar, 1.0f);
                    i0Var.j0(468356887);
                    z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
                    in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                    i0Var.s(false);
                    long jX = wVar.X();
                    float f2 = d.x;
                    androidx.compose.ui.q qVarD2 = androidx.compose.foundation.p.d(qVarE2, jX, androidx.compose.foundation.shape.g.b(f2));
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                    i0Var.s(false);
                    androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(androidx.compose.foundation.p.f(qVarD2, 1.0f, wVar2.I(), androidx.compose.foundation.shape.g.b(f2)), d.v, d.w);
                    androidx.compose.ui.f fVar = androidx.compose.ui.b.f6887j;
                    androidx.compose.foundation.layout.f fVar2 = androidx.compose.foundation.layout.k.f3586a;
                    i2 i2VarA = g2.a(fVar2, fVar, i0Var, 0);
                    int iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                    androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarL);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
                    androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
                    androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
                    androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(com.swiggy.gandalf.widgets.v2.h.h(i0Var, qVarD3, function5, 1.0f, true), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, d.z, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                    a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                    int iHashCode3 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                    androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarO);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
                    androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
                    androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
                    androidx.compose.runtime.j.r(i0Var, qVarD4, function5);
                    in.swiggy.android.widget.cart.crouton.compose.kit.d dVar = this.b;
                    com.google.android.play.core.splitinstall.l.b(dVar.f69174a, TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 2, 2, null, i0Var, 221616, 72);
                    androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, d.A, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, d.B, 5);
                    boolean zG = i0Var.g(dVar);
                    Function1 function6 = this.f69169c;
                    boolean zG2 = zG | i0Var.g(function6);
                    Object objU = i0Var.U();
                    if (zG2 || objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.payment.utility.placeorder.e(29, dVar, function6);
                        i0Var.t0(objU);
                    }
                    androidx.compose.ui.q qVarK = androidx.compose.foundation.p.k(qVarO2, false, null, null, null, (Function0) objU, 15);
                    i2 i2VarA2 = g2.a(fVar2, androidx.compose.ui.b.f6888k, i0Var, 48);
                    int iHashCode4 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                    androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var, qVarK);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, i2VarA2, function2);
                    androidx.compose.runtime.j.r(i0Var, kVarM4, function3);
                    androidx.activity.a.u(iHashCode4, i0Var, function4, i0Var, function1);
                    androidx.compose.runtime.j.r(i0Var, qVarD5, function5);
                    com.google.android.play.core.splitinstall.l.c(dVar.b, TextStyleV2.BODY3_NEUTRAL_BOLD, TextColor.COLOR_PRIMARY, null, 0, 0, null, i0Var, 432);
                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(y.ic_couponless_nudge_chevron, i0Var, 0), null, n2.o(androidx.compose.foundation.layout.k.o(nVar, d.D, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), d.C), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
                    i0Var.s(true);
                    i0Var.s(true);
                    in.swiggy.android.widget.cart.crouton.compose.kit.f fVar3 = dVar.f69176d;
                    if (fVar3 == null) {
                        i0Var.j0(134168249);
                        r3 = 0;
                    } else {
                        r3 = 0;
                        i0Var.j0(134168250);
                        androidx.transition.h.f(fVar3, n2.o(n2.c(nVar, 1.0f), d.y), i0Var, 48);
                    }
                    i0Var.s(r3);
                    i0Var.s(true);
                    androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(y.ic_couponless_nudge_close, i0Var, r3);
                    androidx.compose.ui.q qVarK2 = androidx.compose.foundation.p.k(androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.f6880c), false, null, null, null, this.f69170d, 15);
                    float f3 = d.F;
                    androidx.compose.foundation.p.a(cVarA0, null, n2.o(androidx.compose.foundation.layout.k.k(qVarK2, f3), d.E - (f3 * 2.0f)), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                androidx.transition.h.e(this.b, this.f69169c, this.f69170d, this.f69171e, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(3073));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ k(in.swiggy.android.widget.cart.crouton.compose.kit.d dVar, Function1 function1, Function0 function0, androidx.compose.ui.q qVar, int i2) {
        this.b = dVar;
        this.f69169c = function1;
        this.f69170d = function0;
        this.f69171e = qVar;
    }
}
