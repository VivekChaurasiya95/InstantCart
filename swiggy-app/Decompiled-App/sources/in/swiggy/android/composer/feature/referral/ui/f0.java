package in.swiggy.android.composer.feature.referral.ui;

import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.material.b2;
import androidx.compose.runtime.y2;
import androidx.compose.ui.layout.z0;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38402a = 1;
    public final /* synthetic */ androidx.compose.foundation.interaction.l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f38403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f38404d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f38405e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f38406f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f38407g;

    public /* synthetic */ f0(androidx.compose.foundation.interaction.l lVar, Function0 function0, in.swiggy.android.widget.menu.filter.badge.compose.kit.l lVar2, String str, float f2, long j2) {
        this.b = lVar;
        this.f38405e = function0;
        this.f38406f = lVar2;
        this.f38407g = str;
        this.f38403c = f2;
        this.f38404d = j2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        in.swiggy.android.composer.feature.referral.data.k kVar;
        boolean z;
        Unit unit;
        int i2 = this.f38402a;
        androidx.compose.foundation.layout.f fVar = androidx.compose.foundation.layout.k.f3586a;
        androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
        Object obj3 = this.f38407g;
        Object obj4 = this.f38406f;
        Object obj5 = this.f38405e;
        switch (i2) {
            case 0:
                in.swiggy.android.composer.feature.referral.data.o0 o0Var = (in.swiggy.android.composer.feature.referral.data.o0) obj5;
                y2 y2Var = (y2) obj4;
                Function1 function1 = (Function1) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, nVar);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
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
                    androidx.compose.runtime.j.r(i0Var, qVarD, function6);
                    i2 i2VarA = g2.a(fVar, androidx.compose.ui.b.f6887j, i0Var, 0);
                    int iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                    androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, nVar);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
                    androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
                    androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
                    androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
                    String str = o0Var.b;
                    androidx.compose.ui.q qVarD3 = in.swiggy.android.composer.utils.a.d(nVar, "referral_progress_card_title");
                    com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var, i0Var);
                    androidx.compose.ui.q qVarD4 = in.swiggy.android.composer.utils.a.d(androidx.compose.foundation.layout.k.o(qVarD3, 16.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12).then(new r1(1.0f, true)), "referral_progress_card_title");
                    TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                    com.facebook.internal.x.f(str, TextStyle.HEADER5, textColor, qVarD4, 0, null, 0, false, null, false, i0Var, 432, 1008);
                    String str2 = o0Var.f38262a;
                    androidx.compose.ui.q qVarD5 = in.swiggy.android.composer.utils.a.d(nVar, "referral_progress_card_balance");
                    com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                    com.facebook.internal.x.f(str2, TextStyle.HEADER3, textColor, in.swiggy.android.composer.utils.a.d(androidx.compose.foundation.layout.k.o(qVarD5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9), "referral_progress_card_balance"), 0, null, 0, false, null, false, i0Var, 432, 1008);
                    i0Var.s(true);
                    float fFloatValue = ((Number) y2Var.getValue()).floatValue();
                    long jR0 = com.google.android.gms.dynamite.f.b0(i0Var).r0();
                    long jK = com.google.android.gms.dynamite.f.b0(i0Var).k();
                    com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                    androidx.compose.ui.q qVarD6 = in.swiggy.android.composer.utils.a.d(nVar, "referral_progress_card_progress_bar");
                    com.swiggy.gandalf.widgets.v2.h.t(i0Var, i0Var, i0Var);
                    in.swiggy.android.nux.loginlimit.h.f(fFloatValue, jR0, jK, 16.0f, in.swiggy.android.composer.utils.a.d(n2.g(n2.e(androidx.compose.foundation.layout.k.o(qVarD6, 16.0f, 4.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), 1.0f), 10.0f), "referral_progress_card_progress_bar"), i0Var, 0);
                    String str3 = o0Var.f38263c;
                    androidx.compose.ui.q qVarD7 = in.swiggy.android.composer.utils.a.d(nVar, "referral_progress_card_subtitle");
                    com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var, i0Var);
                    androidx.compose.ui.q qVarD8 = in.swiggy.android.composer.utils.a.d(androidx.compose.foundation.layout.k.o(qVarD7, 16.0f, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), "referral_progress_card_subtitle");
                    TextColor textColor2 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                    com.facebook.internal.x.f(str3, TextStyle.BODY3_REGULAR, textColor2, qVarD8, 0, null, 0, false, null, false, i0Var, 432, 1008);
                    in.swiggy.android.composer.feature.referral.data.k kVar2 = o0Var.f38265e;
                    if (kVar2 == null) {
                        i0Var.j0(-346467721);
                        i0Var.s(false);
                        unit = null;
                        nVar = nVar;
                        z = false;
                    } else {
                        i0Var.j0(-346467720);
                        androidx.compose.ui.q qVarD9 = in.swiggy.android.composer.utils.a.d(nVar, "referral_progress_card_swiggy_money_widget_line");
                        com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var, i0Var);
                        androidx.compose.ui.q qVarE = n2.e(androidx.compose.foundation.layout.k.o(qVarD9, 8.0f, 20.0f, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), 1.0f);
                        long j2 = this.f38404d;
                        boolean zF = i0Var.f(j2);
                        Object objU = i0Var.U();
                        if (zF || objU == w0Var) {
                            objU = new androidx.compose.foundation.text.c(j2, 12);
                            i0Var.t0(objU);
                        }
                        f2.c(qVarE, (Function1) objU, i0Var, 0);
                        androidx.compose.ui.q qVarE2 = n2.e(in.swiggy.android.composer.utils.a.d(nVar, "referral_progress_card_swiggy_money_widget_row"), 1.0f);
                        com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                        com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                        com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                        com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                        androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(qVarE2, 16.0f, 16.0f, 16.0f, 16.0f);
                        i2 i2VarA2 = g2.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.f6888k, i0Var, 54);
                        int iHashCode3 = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                        androidx.compose.ui.q qVarD10 = androidx.compose.ui.j.d(i0Var, qVarN);
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, i2VarA2, function2);
                        androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
                        androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function5);
                        androidx.compose.runtime.j.r(i0Var, qVarD10, function6);
                        String str4 = kVar2.f38241a;
                        if (str4 == null) {
                            str4 = "";
                        }
                        String str5 = str4;
                        androidx.compose.ui.q qVarD11 = in.swiggy.android.composer.utils.a.d(nVar, "referral_progress_card_swiggy_money_widget_text");
                        boolean zG = i0Var.g(kVar2) | i0Var.i(o0Var) | i0Var.g(function1);
                        Object objU2 = i0Var.U();
                        if (zG || objU2 == w0Var) {
                            kVar = kVar2;
                            t tVar = new t(kVar, o0Var, function1, false, 2);
                            i0Var.t0(tVar);
                            objU2 = tVar;
                        } else {
                            kVar = kVar2;
                        }
                        Function0 function7 = (Function0) objU2;
                        androidx.compose.foundation.interaction.l lVar = this.b;
                        com.facebook.internal.x.f(str5, TextStyle.BODY2_BOLD, textColor2, in.swiggy.android.composer.utils.a.d(n2.u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, this.f38403c, 1, androidx.compose.foundation.p.i(qVarD11, lVar, null, false, null, null, function7, 28)), "referral_progress_card_navigate_text"), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, i0Var, 432, 976);
                        String str6 = kVar.b;
                        if (str6 == null) {
                            i0Var.j0(-1079576210);
                        } else {
                            i0Var.j0(-1079576209);
                            in.swiggy.android.dls.icon.compose.b bVar = androidx.transition.o.f12124c;
                            if (bVar == null) {
                                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_chevron_down_12dp);
                                androidx.transition.o.f12124c = bVar;
                            }
                            in.swiggy.android.dls.icon.compose.b bVar2 = bVar;
                            IconColor iconColor = IconColor.COLOR_PRIMARY;
                            androidx.compose.ui.q qVarD12 = in.swiggy.android.composer.utils.a.d(nVar, "referral_progress_card_swiggy_money_widget_icon");
                            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                            androidx.compose.ui.q qVarD13 = androidx.compose.ui.draw.h.d(androidx.compose.foundation.layout.k.o(qVarD12, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 270.0f);
                            boolean zI = i0Var.i(o0Var) | i0Var.g(function1) | i0Var.g(str6);
                            Object objU3 = i0Var.U();
                            if (zI || objU3 == w0Var) {
                                objU3 = new t(3, o0Var, function1, str6);
                                i0Var.t0(objU3);
                            }
                            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar2, "", in.swiggy.android.composer.utils.a.d(androidx.compose.foundation.p.i(qVarD13, lVar, null, false, null, null, (Function0) objU3, 28), "referral_progress_card_navigate_icon"), iconColor, false, i0Var, 3120, 16);
                        }
                        z = false;
                        i0Var.s(false);
                        i0Var.s(true);
                        i0Var.s(false);
                        unit = Unit.f87273a;
                    }
                    if (unit == null) {
                        x0.D(i0Var, 127486133, nVar, 21.0f, i0Var);
                        i0Var.s(z);
                    } else {
                        i0Var.j0(127370255);
                        i0Var.s(z);
                    }
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                Function0 function8 = (Function0) obj5;
                in.swiggy.android.widget.menu.filter.badge.compose.kit.l lVar2 = (in.swiggy.android.widget.menu.filter.badge.compose.kit.l) obj4;
                String str7 = (String) obj3;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    i2 i2VarA3 = g2.a(fVar, androidx.compose.ui.b.f6888k, i0Var2, 48);
                    int iHashCode4 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM4 = i0Var2.m();
                    androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
                    androidx.compose.ui.q qVarD14 = androidx.compose.ui.j.d(i0Var2, nVar2);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function9 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function9);
                    } else {
                        i0Var2.w0();
                    }
                    Function2 function10 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var2, i2VarA3, function10);
                    Function2 function11 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var2, kVarM4, function11);
                    Integer numValueOf2 = Integer.valueOf(iHashCode4);
                    Function2 function12 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var2, numValueOf2, function12);
                    Function1 function13 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var2, function13);
                    Function2 function14 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var2, qVarD14, function14);
                    androidx.compose.ui.semantics.k kVar3 = new androidx.compose.ui.semantics.k(2);
                    boolean zG2 = i0Var2.g(function8);
                    Object objU4 = i0Var2.U();
                    if (zG2 || objU4 == w0Var) {
                        objU4 = new b2(26, function8);
                        i0Var2.t0(objU4);
                    }
                    androidx.compose.ui.q qVarA = androidx.compose.foundation.selection.g.a(nVar2, true, this.b, kVar3, (Function1) objU4);
                    boolean zG3 = i0Var2.g(lVar2) | i0Var2.g(str7);
                    Object objU5 = i0Var2.U();
                    if (zG3 || objU5 == w0Var) {
                        objU5 = new in.swiggy.android.widget.menu.filter.badge.compose.d(lVar2, str7, 1);
                        i0Var2.t0(objU5);
                    }
                    androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarA, true, (Function1) objU5);
                    z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode5 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM5 = i0Var2.m();
                    androidx.compose.ui.q qVarD15 = androidx.compose.ui.j.d(i0Var2, qVarB);
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function9);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, z0VarD, function10);
                    androidx.compose.runtime.j.r(i0Var2, kVarM5, function11);
                    androidx.activity.a.u(iHashCode5, i0Var2, function12, i0Var2, function13);
                    androidx.compose.runtime.j.r(i0Var2, qVarD15, function14);
                    in.swiggy.android.widget.menu.filter.badge.compose.p.c(lVar2, this.f38403c, this.f38404d, i0Var2, 0);
                    i0Var2.s(true);
                    androidx.compose.ui.q qVarG = n2.g(n2.s(androidx.compose.foundation.layout.k.o(nVar2, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), 2.0f), 20.0f);
                    i0Var2.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var2.s(false);
                    androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarG, wVar.X1(), androidx.compose.ui.graphics.i0.b), i0Var2, 0);
                    i0Var2.s(true);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ f0(in.swiggy.android.composer.feature.referral.data.o0 o0Var, y2 y2Var, long j2, androidx.compose.foundation.interaction.l lVar, Function1 function1, float f2) {
        this.f38405e = o0Var;
        this.f38406f = y2Var;
        this.f38404d = j2;
        this.b = lVar;
        this.f38407g = function1;
        this.f38403c = f2;
    }
}
