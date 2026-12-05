package in.swiggy.android.compose.search.result.filters;

import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.u0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class w implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36851a = 2;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f36852c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f36853d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f36854e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f36855f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f36856g;

    public /* synthetic */ w(float f2, androidx.compose.foundation.lazy.d0 d0Var, in.swiggy.android.widget.rdg.compose.kit.j jVar, in.swiggy.android.widget.compose.kit.y yVar, Function0 function0, in.swiggy.android.widget.compose.kit.k0 k0Var) {
        this.b = f2;
        this.f36855f = d0Var;
        this.f36852c = jVar;
        this.f36853d = yVar;
        this.f36854e = function0;
        this.f36856g = k0Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function0 function0;
        char c2;
        long jE;
        int i2 = this.f36851a;
        u0 u0Var = androidx.compose.ui.graphics.i0.b;
        Object obj3 = this.f36856g;
        Object obj4 = this.f36853d;
        Object obj5 = this.f36852c;
        Object obj6 = this.f36855f;
        float f2 = this.b;
        switch (i2) {
            case 0:
                u uVar = (u) obj6;
                h1 h1Var = (h1) obj5;
                h1 h1Var2 = (h1) obj4;
                in.swiggy.android.widget.discovery.facets.compose.kit.b bVar = (in.swiggy.android.widget.discovery.facets.compose.kit.b) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.dimen_16dp));
                    androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                    androidx.compose.ui.q qVarE = androidx.compose.ui.draw.n.e(n2.s(nVar, f2), kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_xx_small), fVarB, false, 0L, 0L, 28);
                    i0Var.j0(468356887);
                    z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
                    in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                    i0Var.s(false);
                    androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarE, wVar.Q1(), fVarB);
                    float fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.dimen_1dp);
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                    i0Var.s(false);
                    androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(androidx.compose.foundation.p.f(qVarD, fJ, wVar2.X1(), fVarB), kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.dimen_16dp), kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_x_small), kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.dimen_16dp), kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.dimen_16dp));
                    androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarN);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function1 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function1);
                    } else {
                        i0Var.w0();
                    }
                    Function2 function2 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
                    Function2 function3 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var, kVarM, function3);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    Function2 function4 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
                    Function1 function5 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var, function5);
                    Function2 function6 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
                    androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar, 1.0f), "action_button"), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.dimen_12dp), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                    Function0 function7 = this.f36854e;
                    boolean zG = i0Var.g(function7) | i0Var.i(uVar) | i0Var.g(h1Var) | i0Var.g(h1Var2);
                    Object objU = i0Var.U();
                    w0 w0Var = androidx.compose.runtime.l.f6605a;
                    if (zG || objU == w0Var) {
                        objU = new j(function7, uVar, h1Var, h1Var2);
                        i0Var.t0(objU);
                    }
                    androidx.compose.ui.q qVarK = androidx.compose.foundation.p.k(qVarO, false, null, null, null, (Function0) objU, 15);
                    w0 w0Var2 = w0Var;
                    h1 h1Var3 = h1Var2;
                    i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3591g, androidx.compose.ui.b.f6888k, i0Var, 54);
                    h1 h1Var4 = h1Var;
                    int iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                    androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarK);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function1);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
                    androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
                    androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
                    androidx.compose.runtime.j.r(i0Var, qVarD3, function6);
                    String str = bVar.o;
                    if (str == null) {
                        str = "";
                    }
                    com.facebook.internal.x.g(str, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.COLOR_PRIMARY, in.swiggy.android.widget.compose.kit.e.j(nVar, "action_button_text"), 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8176);
                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_ic_cancel_12dp, i0Var, 0), null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 124);
                    int i3 = 56;
                    i0Var.s(true);
                    n1.a(i0Var, n2.g(nVar, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_x_small)));
                    androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(n2.g(n2.e(nVar, 1.0f), kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.dimen_1dp)), "quick_filter_action_button_divider");
                    char c3 = 36631;
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                    i0Var.s(false);
                    n1.a(i0Var, androidx.compose.foundation.p.d(qVarJ, wVar3.w1(), u0Var));
                    i0Var.j0(-1648989902);
                    Iterator it = bVar.n.iterator();
                    while (it.hasNext()) {
                        in.swiggy.android.widget.discovery.facets.compose.kit.c cVar = (in.swiggy.android.widget.discovery.facets.compose.kit.c) it.next();
                        boolean z = cVar.f70654c;
                        String strZ = in.swiggy.android.widget.instamart.grid.di.a.z(z ? in.swiggy.android.dls.p.dropdown_popup_content_description_checked : in.swiggy.android.dls.p.dropdown_popup_content_description_unchecked, new Object[]{cVar.b}, i0Var);
                        String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.dls.p.dropdown_popup_click_action_label);
                        h1 h1Var5 = h1Var4;
                        h1 h1Var6 = h1Var3;
                        boolean zG2 = i0Var.g(function7) | i0Var.g(cVar) | i0Var.i(uVar) | i0Var.g(h1Var5) | i0Var.g(h1Var6);
                        Object objU2 = i0Var.U();
                        w0 w0Var3 = w0Var2;
                        if (zG2 || objU2 == w0Var3) {
                            function0 = function7;
                            v vVar = new v(function0, cVar, uVar, h1Var5, h1Var6);
                            i0Var.t0(vVar);
                            objU2 = vVar;
                        } else {
                            function0 = function7;
                        }
                        Function0 function8 = (Function0) objU2;
                        androidx.compose.ui.q qVarK2 = androidx.compose.foundation.p.k(androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), !z, null, null, null, function8, 14);
                        boolean zG3 = i0Var.g(strZ) | i0Var.g(cVar) | i0Var.g(strA) | i0Var.g(function8);
                        Object objU3 = i0Var.U();
                        if (zG3 || objU3 == w0Var3) {
                            objU3 = new x(strZ, cVar, strA, function8);
                            i0Var.t0(objU3);
                        }
                        androidx.compose.ui.q qVarA = androidx.compose.ui.semantics.r.a(qVarK2, (Function1) objU3);
                        i2 i2VarA2 = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 48);
                        Iterator it2 = it;
                        int iHashCode3 = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                        androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarA);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function9 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function9);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, i2VarA2, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var, kVarM3, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode3), androidx.compose.ui.node.f.f7800j);
                        androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var, qVarD4, androidx.compose.ui.node.f.f7794d);
                        com.facebook.internal.x.g(cVar.b, z ? TextStyleV2.BODY1_NEUTRAL_MEDIUM : TextStyleV2.BODY1_NEUTRAL_REGULAR, z ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : TextColor.TEXT_COLOR_MED_EMPHASIS, new r1(1.0f, true), 2, null, 2, false, null, false, null, null, null, i0Var, 1597440, 0, 8096);
                        androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(z ? in.swiggy.android.dls.i.ic_dropdown_radio_selected : in.swiggy.android.dls.i.ic_dropdown_radio_unselected, i0Var, 0);
                        if (z) {
                            i0Var.j0(1487964085);
                            c2 = 36631;
                            i0Var.j0(468356887);
                            jE = com.airbnb.lottie.compose.a.D(i0Var, false, (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), false);
                        } else {
                            c2 = 36631;
                            i0Var.j0(1487965591);
                            jE = androidx.compose.ui.text.android.k.e(TextColor.TEXT_COLOR_MED_EMPHASIS, i0Var);
                            i0Var.s(false);
                        }
                        int i4 = i3;
                        androidx.compose.foundation.p.a(cVarA0, null, androidx.compose.foundation.layout.k.o(nVar, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_xxx_small), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(jE, 5), i0Var, i4, 56);
                        i0Var.s(true);
                        char c4 = c2;
                        it = it2;
                        w0Var2 = w0Var3;
                        function7 = function0;
                        c3 = c4;
                        h1Var4 = h1Var5;
                        h1Var3 = h1Var6;
                        i3 = i4;
                    }
                    i0Var.s(false);
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                h1 h1Var7 = (h1) obj5;
                h1 h1Var8 = (h1) obj4;
                h1 h1Var9 = (h1) obj6;
                String str2 = (String) obj3;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                    androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
                    androidx.compose.ui.q qVarE2 = n2.e(nVar2, 1.0f);
                    float f3 = f2 + 6.0f;
                    i0Var2.j0(1043118094);
                    in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var2.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                    i0Var2.s(false);
                    d0Var.getClass();
                    n1.a(i0Var2, androidx.compose.foundation.p.d(n2.g(qVarE2, 50.0f + f3 + 16.0f), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, in.swiggy.android.commonsui.ui.f.contact_syn_mast_header), u0Var));
                    in.swiggy.android.composer.feature.referral.ui.e.v(h1Var7, androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), h1Var8, h1Var9, str2, this.f36854e, i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                break;
            default:
                androidx.compose.foundation.lazy.d0 d0Var2 = (androidx.compose.foundation.lazy.d0) obj6;
                in.swiggy.android.widget.rdg.compose.kit.j jVar = (in.swiggy.android.widget.rdg.compose.kit.j) obj5;
                in.swiggy.android.widget.compose.kit.y yVar = (in.swiggy.android.widget.compose.kit.y) obj4;
                in.swiggy.android.widget.compose.kit.k0 k0Var = (in.swiggy.android.widget.compose.kit.k0) obj3;
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar3;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    androidx.compose.runtime.j.a(in.swiggy.android.widget.rdg.compose.c.f76590a.a(new androidx.compose.ui.unit.g(f2)), androidx.compose.runtime.internal.g.d(1880131445, new com.swiggy.android.dw.renderer.compose.view.k(d0Var2, jVar, yVar, this.f36854e, k0Var, 23), i0Var3), i0Var3, 56);
                } else {
                    i0Var3.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ w(float f2, h1 h1Var, h1 h1Var2, h1 h1Var3, String str, Function0 function0) {
        this.b = f2;
        this.f36852c = h1Var;
        this.f36853d = h1Var2;
        this.f36855f = h1Var3;
        this.f36856g = str;
        this.f36854e = function0;
    }

    public /* synthetic */ w(float f2, Function0 function0, u uVar, h1 h1Var, h1 h1Var2, in.swiggy.android.widget.discovery.facets.compose.kit.b bVar) {
        this.b = f2;
        this.f36854e = function0;
        this.f36855f = uVar;
        this.f36852c = h1Var;
        this.f36853d = h1Var2;
        this.f36856g = bVar;
    }
}
