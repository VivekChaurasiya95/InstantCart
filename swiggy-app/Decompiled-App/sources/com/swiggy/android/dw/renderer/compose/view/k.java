package com.swiggy.android.dw.renderer.compose.view;

import android.content.Context;
import androidx.compose.foundation.layout.c2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.material.k1;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.y2;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.b1;
import com.swiggy.android.dw.schema.model.v2.a1;
import in.swiggy.android.composer.feature.referral.data.c0;
import in.swiggy.android.composer.feature.referral.data.z0;
import in.swiggy.android.composer.feature.referral.ui.s0;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.theme.g0;
import in.swiggy.android.dls.compose.theme.l0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.instamart.discovery.landing.compose.screen.t1;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.HalfCardPopUpInfoData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.HalfCardSectionInfoData;
import in.swiggy.android.widget.compose.kit.k0;
import in.swiggy.android.widget.grid.compose.i1;
import in.swiggy.android.widget.grid.dish.first.compose.d0;
import in.swiggy.android.widget.grid.dish.first.compose.kit.j0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25624a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f25625c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f25626d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f25627e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f25628f;

    public /* synthetic */ k(in.swiggy.android.widget.tooltip.compose.kit.e eVar, androidx.compose.ui.q qVar, Function0 function0, Function0 function1, Function1 function2, int i2) {
        this.f25624a = 25;
        this.f25625c = eVar;
        this.b = qVar;
        this.f25626d = function0;
        this.f25627e = function1;
        this.f25628f = function2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v9 */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String imageId;
        ?? r12;
        HalfCardSectionInfoData halfCardPopUpHeader;
        String message;
        HalfCardSectionInfoData halfCardPopUpHeader2;
        int i2 = this.f25624a;
        androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
        Object obj3 = androidx.compose.runtime.l.f6605a;
        Object obj4 = this.f25628f;
        Object obj5 = this.f25627e;
        Object obj6 = this.f25626d;
        Object obj7 = this.b;
        Object obj8 = this.f25625c;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                a.a((a1) obj8, (com.swiggy.android.dw.renderer.compose.h) obj6, (b1) obj5, (androidx.compose.ui.text.style.k) obj4, (androidx.compose.ui.q) obj7, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(24577));
                break;
            case 1:
                ((Integer) obj2).getClass();
                in.swiggy.address.ui.editaddressV2.b.a((String) obj8, (String) obj6, (Integer) obj5, (Function0) obj4, (androidx.compose.ui.q) obj7, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(24577));
                break;
            case 2:
                ((Integer) obj2).getClass();
                in.swiggy.android.compose.cartcrouton.c.f((String) obj8, (TextStyleV2) obj6, (TextColor) obj5, (androidx.compose.ui.text.style.k) obj4, (androidx.compose.ui.q) obj7, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                in.swiggy.android.compose.instamart.giftcard.customization.ui.n.n((in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.b) obj8, (Function1) obj6, (Function0) obj5, (Function1) obj4, (Function1) obj7, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                in.swiggy.android.compose.instamart.giftcard.orders.ui.d.c((in.swiggy.android.compose.instamart.giftcard.orders.data.c) obj8, (Function1) obj6, (Function1) obj5, (androidx.compose.ui.q) obj7, (androidx.compose.foundation.lazy.staggeredgrid.t) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 5:
                in.swiggy.dls.componentkit.basecrouton.models.z zVar = (in.swiggy.dls.componentkit.basecrouton.models.z) obj8;
                androidx.compose.animation.core.b bVar = (androidx.compose.animation.core.b) obj6;
                androidx.compose.animation.core.b bVar2 = (androidx.compose.animation.core.b) obj5;
                h1 h1Var = (h1) obj4;
                g1 g1Var = (g1) obj7;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    boolean zBooleanValue = ((Boolean) h1Var.getValue()).booleanValue();
                    Object objU = i0Var.U();
                    if (objU == obj3) {
                        objU = new in.swiggy.android.compose.mrocart.r(g1Var, 0);
                        i0Var.t0(objU);
                    }
                    in.swiggy.android.compose.mrocart.s.d(zVar, bVar, bVar2, zBooleanValue, (Function1) objU, i0Var, 25160);
                } else {
                    i0Var.c0();
                }
                break;
            case 6:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.list.expandable.cta.di.a.b(androidx.compose.runtime.j.t(439), (androidx.compose.runtime.m) obj, (String) obj6, (String) obj5, (List) obj8, (Function0) obj7, (Function1) obj4);
                break;
            case 7:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.appBlocking.ui.c.a((y2) obj8, (Function1) obj6, (Function1) obj5, (Function0) obj4, (Function0) obj7, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 8:
                Function1 function1 = (Function1) obj8;
                HalfCardPopUpInfoData halfCardPopUpInfoData = (HalfCardPopUpInfoData) obj6;
                Function0 function0 = (Function0) obj5;
                ThemeType themeType = (ThemeType) obj4;
                Function1 function2 = (Function1) obj7;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                    androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(nVar, 1.0f));
                    androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar, androidx.compose.ui.b.f6890m, i0Var2, 0);
                    int iHashCode = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarM);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function3 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function3);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, a0VarA, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                    if (halfCardPopUpInfoData == null || (halfCardPopUpHeader2 = halfCardPopUpInfoData.getHalfCardPopUpHeader()) == null || (imageId = halfCardPopUpHeader2.getImageId()) == null) {
                        imageId = "";
                    }
                    Object objInvoke = function1.invoke(imageId);
                    i0Var2.k0(604400716);
                    coil.request.i iVar = new coil.request.i((Context) i0Var2.k(AndroidCompositionLocals_androidKt.b));
                    iVar.f13340c = objInvoke;
                    if (themeType == ThemeType.TOING) {
                        iVar.u = Integer.valueOf(in.swiggy.android.composer.c.ic_far_away_half_card_title_toing);
                    } else {
                        iVar.u = Integer.valueOf(in.swiggy.android.composer.c.ic_far_away_half_card_title);
                    }
                    coil.compose.j jVarH = coil.compose.b.h(iVar.b(), i0Var2, 8);
                    i0Var2.s(false);
                    androidx.compose.foundation.p.a(jVarH, "", n2.o(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 32.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 70.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 432, 120);
                    String str = (halfCardPopUpInfoData == null || (halfCardPopUpHeader = halfCardPopUpInfoData.getHalfCardPopUpHeader()) == null || (message = halfCardPopUpHeader.getMessage()) == null) ? "" : message;
                    i0Var2.j0(1076531830);
                    g0 g0Var = (g0) i0Var2.k(l0.f44793a);
                    i0Var2.s(false);
                    b1 b1VarK = in.swiggy.android.composer.common.g.k(g0Var.f44734c, i0Var2);
                    i0Var2.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var2.s(false);
                    in.swiggy.android.commons.utils.c.p(str, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 5), wVar.B(), 0L, null, 0L, new androidx.compose.ui.text.style.j(5), 0L, 0, false, 0, 0, null, b1VarK, false, i0Var2, 48, 0, 196088);
                    List halfCardPopUpDescription = halfCardPopUpInfoData != null ? halfCardPopUpInfoData.getHalfCardPopUpDescription() : null;
                    if (halfCardPopUpDescription == null) {
                        i0Var2.j0(-1588119409);
                    } else {
                        i0Var2.j0(-1588119408);
                        List<HalfCardSectionInfoData> list = halfCardPopUpDescription;
                        ArrayList arrayList = new ArrayList(b0.q(list, 10));
                        for (HalfCardSectionInfoData halfCardSectionInfoData : list) {
                            String message2 = halfCardSectionInfoData.getMessage();
                            if (message2 == null) {
                                message2 = "";
                            }
                            String imageId2 = halfCardSectionInfoData.getImageId();
                            if (imageId2 == null) {
                                imageId2 = "";
                            }
                            in.swiggy.android.discovery.b.c(message2, imageId2, function2, i0Var2, 0);
                            arrayList.add(Unit.f87273a);
                        }
                    }
                    i0Var2.s(false);
                    String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.es_comms_got_it);
                    androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 25.0f, 5);
                    if (function0 == null) {
                        i0Var2.j0(-1587520767);
                        Object objU2 = i0Var2.U();
                        if (objU2 == obj3) {
                            objU2 = new in.swiggy.android.compose.search.screen.m(8);
                            i0Var2.t0(objU2);
                        }
                        function0 = (Function0) objU2;
                        r12 = 0;
                    } else {
                        r12 = 0;
                        i0Var2.j0(364431122);
                    }
                    i0Var2.s(r12);
                    in.swiggy.android.instamart_widgets.di.a.b(r12, i0Var2, androidx.compose.foundation.p.k(qVarO, false, null, null, null, function0, 15), strA);
                    i0Var2.s(true);
                } else {
                    i0Var2.c0();
                }
                break;
            case 9:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.referral.ui.e.E((h1) obj8, (z0) obj6, (in.swiggy.android.composer.feature.referral.data.w) obj5, (Function2) obj4, (Function1) obj7, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(7));
                break;
            case 10:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.referral.ui.c.o((androidx.compose.ui.q) obj7, (String) obj8, (Function0) obj6, (Function0) obj5, (Function0) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 11:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.referral.ui.e.a((androidx.compose.ui.q) obj7, (h1) obj8, (String) obj6, (b1) obj5, (s0) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 12:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.referral.ui.pop.m.r((c0) obj8, (Function1) obj6, (Function2) obj5, (Function0) obj4, (Function1) obj7, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 13:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.referral.ui.pop.o.g((androidx.compose.ui.q) obj7, (String) obj8, (Function1) obj6, (Function0) obj5, (Function0) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 14:
                ((Integer) obj2).getClass();
                in.swiggy.android.nux.loginlimit.h.g((String) obj8, (String) obj6, (String) obj5, (String) obj4, (Function0) obj7, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 15:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.shoppingList.ui.a.d((in.swiggy.android.composer.feature.shoppingList.data.b) obj8, (Function0) obj6, (Function0) obj5, (Function0) obj4, (Function0) obj7, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 16:
                String str2 = (String) obj8;
                h1 h1Var2 = (h1) obj6;
                Function0 function4 = (Function0) obj5;
                Function0 function5 = (Function0) obj4;
                String str3 = (String) obj7;
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                i0 i0Var3 = (i0) mVar3;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
                    androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var3, 0);
                    int iHashCode2 = Long.hashCode(i0Var3.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
                    androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
                    androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var3, nVar2);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function6 = androidx.compose.ui.node.f.b;
                    i0Var3.n0();
                    if (i0Var3.S) {
                        i0Var3.l(function6);
                    } else {
                        i0Var3.w0();
                    }
                    Function2 function7 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var3, a0VarA2, function7);
                    Function2 function8 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var3, kVarM2, function8);
                    Integer numValueOf = Integer.valueOf(iHashCode2);
                    Function2 function9 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var3, numValueOf, function9);
                    Function1 function10 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var3, function10);
                    Function2 function11 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var3, qVarD2, function11);
                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.ds_nudge_arrow, i0Var3, 0), "", androidx.compose.foundation.layout.k.o(nVar2, 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var3, 440, 120);
                    i0Var3.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var3.s(false);
                    androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.k.k(n2.s(androidx.compose.foundation.p.d(nVar2, wVar2.r0(), androidx.compose.foundation.shape.g.b(16.0f)), 250.0f), 12.0f);
                    androidx.compose.foundation.layout.a0 a0VarA3 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var3, 0);
                    int iHashCode3 = Long.hashCode(i0Var3.T);
                    androidx.compose.runtime.internal.k kVarM3 = i0Var3.m();
                    androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var3, qVarK);
                    i0Var3.n0();
                    if (i0Var3.S) {
                        i0Var3.l(function6);
                    } else {
                        i0Var3.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var3, a0VarA3, function7);
                    androidx.compose.runtime.j.r(i0Var3, kVarM3, function8);
                    androidx.activity.a.u(iHashCode3, i0Var3, function9, i0Var3, function10);
                    androidx.compose.runtime.j.r(i0Var3, qVarD3, function11);
                    i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var3, 0);
                    int iHashCode4 = Long.hashCode(i0Var3.T);
                    androidx.compose.runtime.internal.k kVarM4 = i0Var3.m();
                    androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var3, nVar2);
                    i0Var3.n0();
                    if (i0Var3.S) {
                        i0Var3.l(function6);
                    } else {
                        i0Var3.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var3, i2VarA, function7);
                    androidx.compose.runtime.j.r(i0Var3, kVarM4, function8);
                    androidx.activity.a.u(iHashCode4, i0Var3, function9, i0Var3, function10);
                    androidx.compose.runtime.j.r(i0Var3, qVarD4, function11);
                    com.facebook.internal.x.f(str3, TextStyle.BODY3_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, new r1(1.0f, true), 0, null, 0, false, null, false, i0Var3, 432, 1008);
                    androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_generic_clear_dark_16dp, i0Var3, 0);
                    androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(nVar2, 5.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                    boolean zG = i0Var3.g(h1Var2) | i0Var3.g(function4);
                    Object objU3 = i0Var3.U();
                    if (zG || objU3 == obj3) {
                        objU3 = new in.swiggy.android.compose.search.result.overlays.s(h1Var2, function4, 3);
                        i0Var3.t0(objU3);
                    }
                    k1.b(cVarA0, "Close", androidx.compose.foundation.p.k(qVarO2, false, null, null, null, (Function0) objU3, 15), androidx.compose.ui.graphics.a0.f7015k, i0Var3, 3128, 0);
                    i0Var3.s(true);
                    in.swiggy.android.dls.compose.superbutton.p pVar = new in.swiggy.android.dls.compose.superbutton.p(226.0f, null);
                    ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.OFF;
                    boolean zG2 = i0Var3.g(h1Var2) | i0Var3.g(function4) | i0Var3.g(function5);
                    Object objU4 = i0Var3.U();
                    if (zG2 || objU4 == obj3) {
                        objU4 = new in.swiggy.android.composer.feature.referral.ui.t(h1Var2, function4, function5, 5);
                        i0Var3.t0(objU4);
                    }
                    in.swiggy.android.instamart_widgets.di.b.i(new in.swiggy.android.dls.compose.superbutton.y(pVar, in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.c.f44481c, in.swiggy.android.dls.compose.superbutton.e.f44492a, in.swiggy.android.dls.compose.superbutton.w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, buttonElevationConfig, str2, (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, (Function0) objU4, 1792), androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), null, null, null, null, i0Var3, 48, 60);
                    i0Var3.s(true);
                    i0Var3.s(true);
                } else {
                    i0Var3.c0();
                }
                break;
            case 17:
                ((Integer) obj2).getClass();
                t1.a((in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a) obj8, (androidx.compose.runtime.internal.f) obj6, (Function0) obj5, (Function1) obj4, (Function1) obj7, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 18:
                i1 i1Var = (i1) obj8;
                ArrayList arrayList2 = (ArrayList) obj6;
                k0 k0Var = (k0) obj5;
                in.swiggy.android.widget.compose.kit.y yVar = (in.swiggy.android.widget.compose.kit.y) obj4;
                in.swiggy.android.widget.grid.compose.a1 a1Var = (in.swiggy.android.widget.grid.compose.a1) obj7;
                androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                i0 i0Var4 = (i0) mVar4;
                if (i0Var4.Z(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    in.swiggy.android.widget.grid.compose.h1.a(i1Var, arrayList2, k0Var, yVar.f69998a, a1Var.f71487a, i0Var4, 0);
                } else {
                    i0Var4.c0();
                }
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.compose.h1.a((i1) obj8, (ArrayList) obj6, (k0) obj5, (Function1) obj4, (Function0) obj7, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 20:
                ((Integer) obj2).getClass();
                d0.e((j0) obj8, (Function0) obj6, (Function0) obj5, (Function0) obj4, (androidx.compose.ui.q) obj7, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(24577));
                break;
            case 21:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.menu.reorder.compose.y.h((String) obj8, (String) obj6, (TextStyleV2) obj5, (TextColor) obj4, (androidx.compose.ui.q) obj7, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(385));
                break;
            case 22:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.quick.item.compose.e.d((in.swiggy.android.widget.quick.item.compose.kit.a) obj8, (Function0) obj6, (Function0) obj5, (Function0) obj4, (Function0) obj7, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 23:
                androidx.compose.foundation.lazy.d0 d0Var = (androidx.compose.foundation.lazy.d0) obj8;
                in.swiggy.android.widget.rdg.compose.kit.j jVar = (in.swiggy.android.widget.rdg.compose.kit.j) obj6;
                in.swiggy.android.widget.compose.kit.y yVar2 = (in.swiggy.android.widget.compose.kit.y) obj5;
                Function0 function12 = (Function0) obj4;
                k0 k0Var2 = (k0) obj7;
                androidx.compose.runtime.m mVar5 = (androidx.compose.runtime.m) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                i0 i0Var5 = (i0) mVar5;
                if (i0Var5.Z(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    c2 c2VarC = androidx.compose.foundation.layout.k.c(in.swiggy.android.widget.rdg.compose.f.s, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.widget.rdg.compose.f.t, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
                    androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(n2.e(androidx.compose.ui.n.b, 1.0f), "rdg_horizontal_recycler");
                    boolean zG3 = i0Var5.g(jVar) | i0Var5.g(yVar2) | i0Var5.g(function12) | i0Var5.g(k0Var2);
                    Object objU5 = i0Var5.U();
                    if (zG3 || objU5 == obj3) {
                        objU5 = new in.swiggy.android.widget.grid.dish.first.compose.factory.j(jVar, yVar2, function12, k0Var2);
                        i0Var5.t0(objU5);
                    }
                    androidx.compose.foundation.lazy.s.c(qVarJ, d0Var, c2VarC, null, null, null, false, null, (Function1) objU5, i0Var5, 100663680, 248);
                } else {
                    i0Var5.c0();
                }
                break;
            case 24:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.restaurant.collection.header.compose.c.b((in.swiggy.android.widget.restaurant.collection.header.compose.kit.b) obj8, (String) obj6, (String) obj5, (in.swiggy.android.widget.restaurant.collection.header.compose.kit.g) obj4, (androidx.compose.ui.q) obj7, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.tooltip.compose.n.c((in.swiggy.android.widget.tooltip.compose.kit.e) obj8, (androidx.compose.ui.q) obj7, (Function0) obj6, (Function0) obj5, (Function1) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(196609));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ k(in.swiggy.android.compose.instamart.giftcard.orders.data.c cVar, Function1 function1, Function1 function2, androidx.compose.ui.q qVar, androidx.compose.foundation.lazy.staggeredgrid.t tVar, int i2) {
        this.f25624a = 4;
        this.f25625c = cVar;
        this.f25626d = function1;
        this.f25627e = function2;
        this.b = qVar;
        this.f25628f = tVar;
    }

    public /* synthetic */ k(androidx.compose.ui.q qVar, Object obj, Object obj2, Object obj3, Object obj4, int i2, int i3) {
        this.f25624a = i3;
        this.b = qVar;
        this.f25625c = obj;
        this.f25626d = obj2;
        this.f25627e = obj3;
        this.f25628f = obj4;
    }

    public /* synthetic */ k(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i2) {
        this.f25624a = i2;
        this.f25625c = obj;
        this.f25626d = obj2;
        this.f25627e = obj3;
        this.f25628f = obj4;
        this.b = obj5;
    }

    public /* synthetic */ k(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i2, int i3) {
        this.f25624a = i3;
        this.f25625c = obj;
        this.f25626d = obj2;
        this.f25627e = obj3;
        this.f25628f = obj4;
        this.b = obj5;
    }
}
