package in.swiggy.android.composer.feature.referral.ui.pop;

import android.view.View;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z2;
import androidx.compose.runtime.i0;
import androidx.compose.ui.text.b1;
import in.swiggy.android.composer.feature.referral.data.v;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.widget.grid.compose.DotState;
import in.swiggy.dls.componentkit.checkbox.DlsCheckBoxSize;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class r implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38553a;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f38554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f38555d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f38556e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f38557f;

    public /* synthetic */ r(float f2, androidx.compose.foundation.interaction.l lVar, View view, Haptic haptic, Function0 function0) {
        this.f38553a = 1;
        this.b = f2;
        this.f38555d = lVar;
        this.f38556e = view;
        this.f38557f = haptic;
        this.f38554c = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f38553a;
        Object obj3 = this.f38557f;
        Object obj4 = this.f38556e;
        Object obj5 = this.f38555d;
        Object obj6 = this.f38554c;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                o.f((Function0) obj6, (v) obj5, (Function1) obj4, this.b, (Function1) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 1:
                final androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) obj5;
                final View view = (View) obj4;
                final Haptic haptic = (Haptic) obj3;
                final Function0 function0 = (Function0) obj6;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(1 & iIntValue, (iIntValue & 3) != 2)) {
                    androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(in.swiggy.android.composer.utils.a.d(androidx.compose.ui.n.b, "referral_loading_shimmer").then(n2.f3607c), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.composer.a.toing_color_referral_shimmer_background), androidx.compose.ui.graphics.i0.b);
                    final float f2 = this.b;
                    z2.a(qVarD, null, false, androidx.compose.runtime.internal.g.d(1842942346, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.composer.feature.referral.ui.toing.x
                        @Override // kotlin.jvm.functions.c
                        public final Object invoke(Object obj7, Object obj8, Object obj9) {
                            androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj7;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj8;
                            int iIntValue2 = ((Integer) obj9).intValue();
                            yVar.getClass();
                            if ((iIntValue2 & 6) == 0) {
                                iIntValue2 |= ((i0) mVar2).g(yVar) ? 4 : 2;
                            }
                            i0 i0Var2 = (i0) mVar2;
                            if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                float fC = yVar.c();
                                float fD = yVar.d();
                                androidx.compose.ui.q qVarG = f2.g(n2.f3607c, f2.f(i0Var2), true);
                                a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var2, 48);
                                int iHashCode = Long.hashCode(i0Var2.T);
                                androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarG);
                                androidx.compose.ui.node.g.N0.getClass();
                                Function0 function1 = androidx.compose.ui.node.f.b;
                                i0Var2.n0();
                                if (i0Var2.S) {
                                    i0Var2.l(function1);
                                } else {
                                    i0Var2.w0();
                                }
                                Function2 function2 = androidx.compose.ui.node.f.f7797g;
                                androidx.compose.runtime.j.r(i0Var2, a0VarA, function2);
                                Function2 function3 = androidx.compose.ui.node.f.f7796f;
                                androidx.compose.runtime.j.r(i0Var2, kVarM, function3);
                                Integer numValueOf = Integer.valueOf(iHashCode);
                                Function2 function4 = androidx.compose.ui.node.f.f7800j;
                                androidx.compose.runtime.j.r(i0Var2, numValueOf, function4);
                                Function1 function5 = androidx.compose.ui.node.f.f7801k;
                                androidx.compose.runtime.j.q(i0Var2, function5);
                                Function2 function6 = androidx.compose.ui.node.f.f7794d;
                                androidx.compose.runtime.j.r(i0Var2, qVarD2, function6);
                                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                                float f3 = f2;
                                androidx.compose.ui.q qVarE = n2.e(androidx.compose.foundation.layout.k.l(nVar, 16.0f, f3), 1.0f);
                                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3591g, androidx.compose.ui.b.f6888k, i0Var2, 54);
                                int iHashCode2 = Long.hashCode(i0Var2.T);
                                androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarE);
                                i0Var2.n0();
                                if (i0Var2.S) {
                                    i0Var2.l(function1);
                                } else {
                                    i0Var2.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var2, i2VarA, function2);
                                androidx.compose.runtime.j.r(i0Var2, kVarM2, function3);
                                androidx.activity.a.u(iHashCode2, i0Var2, function4, i0Var2, function5);
                                androidx.compose.runtime.j.r(i0Var2, qVarD3, function6);
                                in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.feature.egregiouscart.d.f48649c;
                                if (bVar == null) {
                                    bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_nav_arrow_back_20dp);
                                    in.swiggy.android.feature.egregiouscart.d.f48649c = bVar;
                                }
                                in.swiggy.android.dls.icon.compose.b bVar2 = bVar;
                                androidx.compose.ui.q qVarD4 = in.swiggy.android.composer.utils.a.d(nVar, "referral_loading_shimmer_back_button");
                                View view2 = view;
                                boolean zI = i0Var2.i(view2);
                                Haptic haptic2 = haptic;
                                boolean zE = zI | i0Var2.e(haptic2.ordinal());
                                Function0 function7 = function0;
                                boolean zG = zE | i0Var2.g(function7);
                                Object objU = i0Var2.U();
                                if (zG || objU == androidx.compose.runtime.l.f6605a) {
                                    objU = new defpackage.s(view2, haptic2, function7, 3);
                                    i0Var2.t0(objU);
                                }
                                in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar2, "", androidx.compose.foundation.p.i(qVarD4, lVar, null, false, null, null, (Function0) objU, 28), IconColor.TEXT_COLOR_HIGHEST_EMPHASIS, false, i0Var2, 3120, 16);
                                float f4 = 0.033f * fC;
                                b.c(f4, 0, i0Var2, n2.s(androidx.compose.foundation.layout.k.m(4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), 0.5f * fD));
                                n1.a(i0Var2, n2.o(nVar, 16.0f));
                                i0Var2.s(true);
                                b.c(0.081f * fC, 0, i0Var2, n2.e(androidx.compose.foundation.layout.k.n(nVar, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 20.0f), 1.0f));
                                b.c(f4, 0, i0Var2, n2.e(androidx.compose.foundation.layout.k.n(nVar, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, f3), 1.0f));
                                b.c(fC * 0.4f, 0, i0Var2, n2.s(androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, 1, nVar), 0.6f * fD));
                                i0Var2.s(true);
                            } else {
                                i0Var2.c0();
                            }
                            return Unit.f87273a;
                        }
                    }, i0Var), i0Var, 3072, 6);
                } else {
                    i0Var.c0();
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.cart.crouton.compose.g.d((List) obj6, this.b, (in.swiggy.android.widget.cart.crouton.compose.kit.c) obj5, (Function1) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.compose.f.k((in.swiggy.android.widget.grid.compose.b) obj6, (String) obj5, (DotState) obj4, this.b, (b1) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(196617));
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.griddishfirst.view.di.a.i((com.airbnb.lottie.j) obj6, this.b, (com.airbnb.lottie.compose.j) obj5, (DlsCheckBoxSize) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ r(Object obj, float f2, Object obj2, Object obj3, androidx.compose.ui.q qVar, int i2, int i3) {
        this.f38553a = i3;
        this.f38554c = obj;
        this.b = f2;
        this.f38555d = obj2;
        this.f38556e = obj3;
        this.f38557f = qVar;
    }

    public /* synthetic */ r(Object obj, Object obj2, Object obj3, float f2, Object obj4, int i2, int i3) {
        this.f38553a = i3;
        this.f38554c = obj;
        this.f38555d = obj2;
        this.f38556e = obj3;
        this.b = f2;
        this.f38557f = obj4;
    }
}
