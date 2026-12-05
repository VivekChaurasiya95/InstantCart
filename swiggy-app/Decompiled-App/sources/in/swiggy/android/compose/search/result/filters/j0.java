package in.swiggy.android.compose.search.result.filters;

import androidx.appcompat.widget.a1;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.material.k1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.z2;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.h2;
import androidx.compose.ui.text.b1;
import com.google.mlkit.genai.common.GenAiException;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.composer.feature.appBlocking.data.ClonedAppScreenState;
import in.swiggy.android.composer.feature.referral.data.g1;
import in.swiggy.android.couponlessoffers.ui.CouponLessOfferSuccessFragment;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.discovery.facets.compose.kit.DiscoveryFacetsRowType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class j0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36755a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f36756c;

    public /* synthetic */ j0(int i2, Object obj, Object obj2) {
        this.f36755a = i2;
        this.b = obj;
        this.f36756c = obj2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws JSONException {
        Long l2;
        Object obj3;
        int i2 = this.f36755a;
        androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
        Object obj4 = "";
        androidx.compose.foundation.layout.f fVar = androidx.compose.foundation.layout.k.f3586a;
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        Object obj5 = this.f36756c;
        Object obj6 = this.b;
        switch (i2) {
            case 0:
                h1 h1Var = (h1) obj5;
                String str = (String) obj2;
                ((DiscoveryFacetsRowType) obj).getClass();
                str.getClass();
                if (((Boolean) ((Function0) ((h1) obj6).getValue()).invoke()).booleanValue()) {
                    ((Function1) h1Var.getValue()).invoke(str);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                z.c((t0) obj6, (androidx.compose.ui.q) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(49));
                break;
            case 2:
                ((Integer) obj2).getClass();
                in.swiggy.android.compose.search.result.overlays.l.a((in.swiggy.android.compose.search.result.overlays.m) obj6, (androidx.compose.ui.q) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                in.swiggy.android.compose.search.result.overlays.p0.a((androidx.compose.ui.q) obj6, (androidx.compose.runtime.internal.f) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(49));
                break;
            case 4:
                in.swiggy.android.compose.search.screen.w wVar = (in.swiggy.android.compose.search.screen.w) obj6;
                t0 t0Var = (t0) obj5;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
                    androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(k0Var, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, ((androidx.compose.ui.unit.g) wVar.f37445k.getValue()).f8729a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                    z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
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
                    z.c(t0Var, k0Var, i0Var, 48);
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                break;
            case 5:
                in.swiggy.android.dls.compose.superbutton.y yVar = (in.swiggy.android.dls.compose.superbutton.y) obj6;
                in.swiggy.android.composer.dls.superbutton.a aVar = (in.swiggy.android.composer.dls.superbutton.a) obj5;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    Object objU = i0Var2.U();
                    if (objU == w0Var) {
                        objU = new in.swiggy.android.compose.search.result.overlays.x(12);
                        i0Var2.t0(objU);
                    }
                    in.swiggy.android.instamart_widgets.di.b.i(yVar, h2.g(androidx.compose.ui.semantics.r.b(nVar, false, (Function1) objU), aVar.f37781c), null, null, null, null, i0Var2, 0, 60);
                } else {
                    i0Var2.c0();
                }
                break;
            case 6:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.appBlocking.ui.c.b((ClonedAppScreenState) obj6, (Function0) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                androidx.transition.o.h((in.swiggy.android.composer.feature.bundlevalueoffercomms.data.a) obj6, (Function0) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 8:
                Function1 function1 = (Function1) obj6;
                ThemeType themeType = (ThemeType) obj5;
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar3;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    boolean zG = i0Var3.g(function1);
                    Object objU2 = i0Var3.U();
                    if (zG || objU2 == w0Var) {
                        objU2 = new in.swiggy.address.formV2.ui.common.d(20, function1);
                        i0Var3.t0(objU2);
                    }
                    androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
                    androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.k(nVar2, false, null, null, null, (Function0) objU2, 15), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                    i0Var3.j0(468356887);
                    z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
                    in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(z2Var);
                    i0Var3.s(false);
                    androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(androidx.compose.foundation.p.d(qVarO2, wVar2.X(), androidx.compose.foundation.shape.g.b(10.0f)), 12.0f, 7.5f, 12.0f, 7.5f);
                    z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode2 = Long.hashCode(i0Var3.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
                    androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var3, qVarN);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function2 = androidx.compose.ui.node.f.b;
                    i0Var3.n0();
                    if (i0Var3.S) {
                        i0Var3.l(function2);
                    } else {
                        i0Var3.w0();
                    }
                    Function2 function3 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var3, z0VarD2, function3);
                    Function2 function4 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var3, kVarM2, function4);
                    Integer numValueOf = Integer.valueOf(iHashCode2);
                    Function2 function5 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var3, numValueOf, function5);
                    Function1 function6 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var3, function6);
                    Function2 function7 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var3, qVarD2, function7);
                    i2 i2VarA = g2.a(fVar, androidx.compose.ui.b.f6888k, i0Var3, 48);
                    int iHashCode3 = Long.hashCode(i0Var3.T);
                    androidx.compose.runtime.internal.k kVarM3 = i0Var3.m();
                    androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var3, nVar2);
                    i0Var3.n0();
                    if (i0Var3.S) {
                        i0Var3.l(function2);
                    } else {
                        i0Var3.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var3, i2VarA, function3);
                    androidx.compose.runtime.j.r(i0Var3, kVarM3, function4);
                    androidx.activity.a.u(iHashCode3, i0Var3, function5, i0Var3, function6);
                    androidx.compose.runtime.j.r(i0Var3, qVarD3, function7);
                    String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var3, in.swiggy.android.composer.d.label_play_voice_directions);
                    i0Var3.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(z2Var);
                    i0Var3.s(false);
                    long jI = wVar3.I();
                    i0Var3.j0(1076531830);
                    in.swiggy.android.dls.compose.theme.g0 g0Var = (in.swiggy.android.dls.compose.theme.g0) i0Var3.k(in.swiggy.android.dls.compose.theme.l0.f44793a);
                    i0Var3.s(false);
                    in.swiggy.android.commons.utils.c.p(strA, null, jI, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, in.swiggy.android.composer.common.g.k(g0Var.z, i0Var3), false, i0Var3, 0, 0, 196602);
                    androidx.compose.ui.q qVarO3 = androidx.compose.foundation.layout.k.o(nVar2, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                    themeType.getClass();
                    int i3 = in.swiggy.android.composer.utils.b.f39026a[themeType.ordinal()];
                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i3 != 1 ? i3 != 2 ? in.swiggy.android.composer.c.ic_mic_with_bg : in.swiggy.android.composer.c.ic_mic_with_bg_toing : in.swiggy.android.composer.c.ic_mic_with_bg_im, i0Var3, 0), "Voice Directions Available", qVarO3, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var3, 440, 120);
                    i0Var3.s(true);
                    i0Var3.s(true);
                } else {
                    i0Var3.c0();
                }
                break;
            case 9:
                ((Integer) obj2).getClass();
                com.payu.otpparser.d.u((in.swiggy.android.composer.feature.deliveryInstructions.data.a) obj6, (androidx.compose.ui.q) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 10:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.manageAddress.ui.c.b((androidx.compose.ui.q) obj6, (in.swiggy.android.composer.feature.manageAddress.state.d) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 11:
                androidx.compose.foundation.shape.d dVar2 = (androidx.compose.foundation.shape.d) obj6;
                in.swiggy.android.composer.feature.menustuboneoffer.a aVar2 = (in.swiggy.android.composer.feature.menustuboneoffer.a) obj5;
                androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar4;
                if (i0Var4.Z(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
                    androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
                    androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var4, 0);
                    int iHashCode4 = Long.hashCode(i0Var4.T);
                    androidx.compose.runtime.internal.k kVarM4 = i0Var4.m();
                    androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var4, qVarE);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function8 = androidx.compose.ui.node.f.b;
                    i0Var4.n0();
                    if (i0Var4.S) {
                        i0Var4.l(function8);
                    } else {
                        i0Var4.w0();
                    }
                    Function2 function9 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var4, a0VarA, function9);
                    Function2 function10 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var4, kVarM4, function10);
                    Integer numValueOf2 = Integer.valueOf(iHashCode4);
                    Function2 function11 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var4, numValueOf2, function11);
                    Function1 function12 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var4, function12);
                    Function2 function13 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var4, qVarD4, function13);
                    androidx.compose.ui.q qVarC = androidx.compose.foundation.p.c(androidx.compose.ui.draw.n.a(n2.e(nVar, 1.0f), dVar2), com.moengage.pushbase.a.X(new Pair[]{new Pair(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.c(4294962157L))), new Pair(Float.valueOf(0.67f), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(1040181483))), new Pair(Float.valueOf(1.0f), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(16768481)))}), null, 6);
                    androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var4, 0);
                    int iHashCode5 = Long.hashCode(i0Var4.T);
                    androidx.compose.runtime.internal.k kVarM5 = i0Var4.m();
                    androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var4, qVarC);
                    i0Var4.n0();
                    if (i0Var4.S) {
                        i0Var4.l(function8);
                    } else {
                        i0Var4.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var4, a0VarA2, function9);
                    androidx.compose.runtime.j.r(i0Var4, kVarM5, function10);
                    androidx.activity.a.u(iHashCode5, i0Var4, function11, i0Var4, function12);
                    androidx.compose.runtime.j.r(i0Var4, qVarD5, function13);
                    androidx.compose.ui.q qVarY = n2.y(nVar, null, 3);
                    com.google.android.gms.dynamite.f.p0(i0Var4).getClass();
                    k1.b(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.ic_plus_one_cross, i0Var4, 0), "", androidx.compose.foundation.layout.k.o(qVarY, 28.0f, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), androidx.compose.ui.graphics.i0.c(4294007890L), i0Var4, 3128, 0);
                    androidx.compose.ui.q qVarY2 = n2.y(nVar, null, 3);
                    com.swiggy.gandalf.widgets.v2.h.t(i0Var4, i0Var4, i0Var4);
                    androidx.compose.ui.q qVarN2 = androidx.compose.foundation.layout.k.n(qVarY2, 16.0f, 5.0f, 16.0f, 12.0f);
                    i2 i2VarA2 = g2.a(fVar, androidx.compose.ui.b.f6888k, i0Var4, 48);
                    int iHashCode6 = Long.hashCode(i0Var4.T);
                    androidx.compose.runtime.internal.k kVarM6 = i0Var4.m();
                    androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var4, qVarN2);
                    i0Var4.n0();
                    if (i0Var4.S) {
                        i0Var4.l(function8);
                    } else {
                        i0Var4.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var4, i2VarA2, function9);
                    androidx.compose.runtime.j.r(i0Var4, kVarM6, function10);
                    androidx.activity.a.u(iHashCode6, i0Var4, function11, i0Var4, function12);
                    androidx.compose.runtime.j.r(i0Var4, qVarD6, function13);
                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(aVar2 != null ? aVar2.b : in.swiggy.android.composer.c.ic_onelite_logo_menu, i0Var4, 0), "", n2.y(nVar, null, 3), null, androidx.compose.ui.layout.o.f7682e, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var4, 25016, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    n1.a(i0Var4, n2.s(nVar, 6.0f));
                    com.facebook.internal.x.g(aVar2 != null ? aVar2.f38011a : "", TextStyleV2.BODY1_NEUTRAL_MEDIUM, TextColor.COLOR_SWIGGY_ONE, null, 1, null, 2, false, null, false, null, null, null, i0Var4, 1597872, 0, 8104);
                    a1.x(i0Var4, true, true, true);
                } else {
                    i0Var4.c0();
                }
                break;
            case 12:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.onboarding.compose.giftreveal.g.h((androidx.compose.ui.q) obj6, (in.swiggy.android.composer.feature.onboarding.data.c) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 13:
                ((Integer) obj2).getClass();
                in.swiggy.android.feature.egregiouscart.d.c((in.swiggy.android.composer.feature.pockethero.a) obj6, (Function0) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(9));
                break;
            case 14:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.referral.ui.e.l((ArrayList) obj6, (String) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 15:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.referral.ui.c.j((in.swiggy.android.composer.feature.referral.data.v) obj6, (Function1) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 16:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.referral.ui.c.r((in.swiggy.android.composer.feature.referral.data.l) obj6, (Function0) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 17:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.referral.ui.toing.b.b((androidx.compose.ui.q) obj6, (in.swiggy.android.composer.feature.referral.data.u) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 18:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.referral.ui.toing.b.a((androidx.compose.ui.q) obj6, (g1) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(7));
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.referral.ui.toing.a.a((androidx.compose.ui.q) obj6, (in.swiggy.android.composer.feature.referral.data.t0) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 20:
                final in.swiggy.android.composer.feature.remindNudge.data.a aVar3 = (in.swiggy.android.composer.feature.remindNudge.data.a) obj6;
                final Function1 function14 = (Function1) obj5;
                androidx.compose.runtime.m mVar5 = (androidx.compose.runtime.m) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var5 = (androidx.compose.runtime.i0) mVar5;
                if (i0Var5.Z(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    i0Var5.j0(1043118094);
                    z2 z2Var2 = in.swiggy.android.dls.compose.theme.e0.f44707a;
                    in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var5, false, (in.swiggy.android.dls.compose.theme.d0) i0Var5.k(z2Var2), 1043118094, z2Var2);
                    i0Var5.s(false);
                    d0Var.getClass();
                    androidx.compose.ui.q qVarO4 = androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 32.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 5);
                    in.swiggy.android.dls.compose.superbutton.o oVar = new in.swiggy.android.dls.compose.superbutton.o(null);
                    long jLongValue = (aVar3 == null || (l2 = aVar3.f38832f) == null) ? 0L : l2.longValue();
                    boolean zI = i0Var5.i(aVar3) | i0Var5.g(function14);
                    Object objU3 = i0Var5.U();
                    if (zI || objU3 == w0Var) {
                        final int i4 = 0;
                        objU3 = new Function0() { // from class: in.swiggy.android.composer.feature.remindNudge.e
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                String str2;
                                String str3;
                                int i5 = i4;
                                Function1 function15 = function14;
                                in.swiggy.android.composer.feature.remindNudge.data.a aVar4 = aVar3;
                                switch (i5) {
                                    case 0:
                                        if (aVar4 != null && (str2 = aVar4.f38831e) != null) {
                                            function15.invoke(str2);
                                        }
                                        break;
                                    default:
                                        if (aVar4 != null) {
                                            aVar4.f38835i.invoke();
                                        }
                                        if (aVar4 != null && (str3 = aVar4.f38831e) != null) {
                                            function15.invoke(str3);
                                        }
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var5.t0(objU3);
                    }
                    in.swiggy.android.dls.compose.superbutton.u uVar = new in.swiggy.android.dls.compose.superbutton.u(jLongValue, (Function0) objU3);
                    ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.OFF;
                    String str2 = aVar3 != null ? aVar3.f38830d : null;
                    String str3 = str2 == null ? "" : str2;
                    boolean zI2 = i0Var5.i(aVar3) | i0Var5.g(function14);
                    Object objU4 = i0Var5.U();
                    if (zI2 || objU4 == w0Var) {
                        final int i5 = 1;
                        objU4 = new Function0() { // from class: in.swiggy.android.composer.feature.remindNudge.e
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                String str4;
                                String str5;
                                int i6 = i5;
                                Function1 function15 = function14;
                                in.swiggy.android.composer.feature.remindNudge.data.a aVar4 = aVar3;
                                switch (i6) {
                                    case 0:
                                        if (aVar4 != null && (str4 = aVar4.f38831e) != null) {
                                            function15.invoke(str4);
                                        }
                                        break;
                                    default:
                                        if (aVar4 != null) {
                                            aVar4.f38835i.invoke();
                                        }
                                        if (aVar4 != null && (str5 = aVar4.f38831e) != null) {
                                            function15.invoke(str5);
                                        }
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var5.t0(objU4);
                    }
                    in.swiggy.android.instamart_widgets.di.b.i(new in.swiggy.android.dls.compose.superbutton.y(oVar, in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.a.f44472c, in.swiggy.android.dls.compose.superbutton.e.f44492a, uVar, in.swiggy.android.dls.compose.superbutton.r.b, buttonElevationConfig, str3, (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, (Function0) objU4, 1792), qVarO4, null, null, null, null, i0Var5, 0, 60);
                } else {
                    i0Var5.c0();
                }
                break;
            case 21:
                androidx.compose.ui.q qVar = (androidx.compose.ui.q) obj6;
                in.swiggy.android.composer.feature.restaurantclosing.b bVar = (in.swiggy.android.composer.feature.restaurantclosing.b) obj5;
                androidx.compose.runtime.m mVar6 = (androidx.compose.runtime.m) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var6 = (androidx.compose.runtime.i0) mVar6;
                if (i0Var6.Z(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    androidx.compose.ui.q qVarD7 = androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(n2.g(n2.e(n2.u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 328.0f, 1, qVar), 1.0f), 40.0f), androidx.compose.foundation.shape.g.b(20.0f)), in.swiggy.android.composer.feature.restaurantclosing.a.f38841a, androidx.compose.ui.graphics.i0.b);
                    boolean zG2 = i0Var6.g(bVar);
                    Object objU5 = i0Var6.U();
                    if (zG2 || objU5 == w0Var) {
                        objU5 = new in.swiggy.android.commonsui.ui.arch.c(bVar, 17);
                        i0Var6.t0(objU5);
                    }
                    androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.ui.semantics.r.b(qVarD7, false, (Function1) objU5));
                    i2 i2VarA3 = g2.a(fVar, androidx.compose.ui.b.f6888k, i0Var6, 54);
                    int iHashCode7 = Long.hashCode(i0Var6.T);
                    androidx.compose.runtime.internal.k kVarM7 = i0Var6.m();
                    androidx.compose.ui.q qVarD8 = androidx.compose.ui.j.d(i0Var6, qVarM);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function15 = androidx.compose.ui.node.f.b;
                    i0Var6.n0();
                    if (i0Var6.S) {
                        i0Var6.l(function15);
                    } else {
                        i0Var6.w0();
                    }
                    Function2 function16 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var6, i2VarA3, function16);
                    Function2 function17 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var6, kVarM7, function17);
                    Integer numValueOf3 = Integer.valueOf(iHashCode7);
                    Function2 function18 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var6, numValueOf3, function18);
                    Function1 function19 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var6, function19);
                    Function2 function20 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var6, qVarD8, function20);
                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.ic_restaurant_closing_warning, i0Var6, 0), null, n2.o(nVar, 20.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var6, 440, 120);
                    n1.a(i0Var6, n2.s(nVar, 8.0f));
                    String str4 = bVar.f38843a;
                    r1 r1Var = new r1(1.0f, true);
                    i0Var6.j0(1076531830);
                    z2 z2Var3 = in.swiggy.android.dls.compose.theme.l0.f44793a;
                    in.swiggy.android.dls.compose.theme.g0 g0Var2 = (in.swiggy.android.dls.compose.theme.g0) i0Var6.k(z2Var3);
                    i0Var6.s(false);
                    b1 b1Var = g0Var2.p;
                    long j2 = in.swiggy.android.composer.feature.restaurantclosing.a.f38842c;
                    in.swiggy.android.commons.utils.c.p(str4, r1Var, j2, 0L, null, 0L, null, 0L, 2, false, 1, 0, null, b1Var, false, i0Var6, 384, 3120, 186360);
                    n1.a(i0Var6, n2.s(nVar, 6.0f));
                    androidx.compose.ui.q qVarF = androidx.compose.foundation.p.f(androidx.compose.ui.draw.n.a(n2.p(nVar, 62.0f, 24.0f), androidx.compose.foundation.shape.g.b(12.0f)), 1.0f, in.swiggy.android.composer.feature.restaurantclosing.a.b, androidx.compose.foundation.shape.g.b(12.0f));
                    z0 z0VarD3 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
                    int iHashCode8 = Long.hashCode(i0Var6.T);
                    androidx.compose.runtime.internal.k kVarM8 = i0Var6.m();
                    androidx.compose.ui.q qVarD9 = androidx.compose.ui.j.d(i0Var6, qVarF);
                    i0Var6.n0();
                    if (i0Var6.S) {
                        i0Var6.l(function15);
                    } else {
                        i0Var6.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var6, z0VarD3, function16);
                    androidx.compose.runtime.j.r(i0Var6, kVarM8, function17);
                    androidx.activity.a.u(iHashCode8, i0Var6, function18, i0Var6, function19);
                    androidx.compose.runtime.j.r(i0Var6, qVarD9, function20);
                    String str5 = bVar.b;
                    i0Var6.j0(1076531830);
                    in.swiggy.android.dls.compose.theme.g0 g0Var3 = (in.swiggy.android.dls.compose.theme.g0) i0Var6.k(z2Var3);
                    i0Var6.s(false);
                    in.swiggy.android.commons.utils.c.p(str5, null, j2, 0L, null, 0L, null, 0L, 0, false, 1, 0, null, g0Var3.q, false, i0Var6, 384, 3072, 188410);
                    i0Var6.s(true);
                    i0Var6.s(true);
                } else {
                    i0Var6.c0();
                }
                break;
            case 22:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.settings.ui.f.b((List) obj6, (Function2) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 23:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.shoppingList.ui.b.e((in.swiggy.android.composer.feature.shoppingList.data.c) obj6, (in.swiggy.android.composer.feature.shoppingList.data.a) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(9));
                break;
            case 24:
                h1 h1Var2 = (h1) obj6;
                Function1 function21 = (Function1) obj5;
                androidx.compose.runtime.m mVar7 = (androidx.compose.runtime.m) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var7 = (androidx.compose.runtime.i0) mVar7;
                if (i0Var7.Z(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    androidx.compose.ui.e eVar2 = androidx.compose.ui.b.f6890m;
                    androidx.compose.foundation.layout.a0 a0VarA3 = androidx.compose.foundation.layout.z.a(dVar, eVar2, i0Var7, 0);
                    int iHashCode9 = Long.hashCode(i0Var7.T);
                    androidx.compose.runtime.internal.k kVarM9 = i0Var7.m();
                    androidx.compose.ui.n nVar3 = androidx.compose.ui.n.b;
                    androidx.compose.ui.q qVarD10 = androidx.compose.ui.j.d(i0Var7, nVar3);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function22 = androidx.compose.ui.node.f.b;
                    i0Var7.n0();
                    if (i0Var7.S) {
                        i0Var7.l(function22);
                    } else {
                        i0Var7.w0();
                    }
                    Function2 function23 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var7, a0VarA3, function23);
                    Function2 function24 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var7, kVarM9, function24);
                    Integer numValueOf4 = Integer.valueOf(iHashCode9);
                    Function2 function25 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var7, numValueOf4, function25);
                    Function1 function26 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var7, function26);
                    Function2 function27 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var7, qVarD10, function27);
                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.ds_nudge_arrow, i0Var7, 0), "", androidx.compose.foundation.layout.k.o(nVar3, 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var7, 440, 120);
                    i0Var7.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar4 = (in.swiggy.android.dls.compose.theme.w) i0Var7.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var7.s(false);
                    androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.k.k(n2.s(androidx.compose.foundation.p.d(nVar3, wVar4.r0(), androidx.compose.foundation.shape.g.b(16.0f)), 240.0f), 12.0f);
                    androidx.compose.foundation.layout.a0 a0VarA4 = androidx.compose.foundation.layout.z.a(dVar, eVar2, i0Var7, 0);
                    int iHashCode10 = Long.hashCode(i0Var7.T);
                    androidx.compose.runtime.internal.k kVarM10 = i0Var7.m();
                    androidx.compose.ui.q qVarD11 = androidx.compose.ui.j.d(i0Var7, qVarK);
                    i0Var7.n0();
                    if (i0Var7.S) {
                        i0Var7.l(function22);
                    } else {
                        i0Var7.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var7, a0VarA4, function23);
                    androidx.compose.runtime.j.r(i0Var7, kVarM10, function24);
                    androidx.activity.a.u(iHashCode10, i0Var7, function25, i0Var7, function26);
                    androidx.compose.runtime.j.r(i0Var7, qVarD11, function27);
                    i2 i2VarA4 = g2.a(fVar, androidx.compose.ui.b.f6887j, i0Var7, 0);
                    int iHashCode11 = Long.hashCode(i0Var7.T);
                    androidx.compose.runtime.internal.k kVarM11 = i0Var7.m();
                    androidx.compose.ui.q qVarD12 = androidx.compose.ui.j.d(i0Var7, nVar3);
                    i0Var7.n0();
                    if (i0Var7.S) {
                        i0Var7.l(function22);
                    } else {
                        i0Var7.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var7, i2VarA4, function23);
                    androidx.compose.runtime.j.r(i0Var7, kVarM11, function24);
                    androidx.activity.a.u(iHashCode11, i0Var7, function25, i0Var7, function26);
                    androidx.compose.runtime.j.r(i0Var7, qVarD12, function27);
                    com.facebook.internal.x.g("We have updated the app location based on your current location!", TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, new r1(1.0f, true), 0, null, 0, false, null, false, null, null, null, i0Var7, 438, 0, 8176);
                    androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_generic_clear_dark_16dp, i0Var7, 0);
                    androidx.compose.ui.q qVarO5 = androidx.compose.foundation.layout.k.o(nVar3, 5.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                    boolean zG3 = i0Var7.g(h1Var2) | i0Var7.g(function21);
                    Object objU6 = i0Var7.U();
                    if (zG3 || objU6 == w0Var) {
                        objU6 = new in.swiggy.android.composer.feature.referral.ui.i0(h1Var2, function21, 2);
                        i0Var7.t0(objU6);
                    }
                    k1.b(cVarA0, "Close", androidx.compose.foundation.p.k(qVarO5, false, null, null, null, (Function0) objU6, 15), androidx.compose.ui.graphics.a0.f7015k, i0Var7, 3128, 0);
                    a1.x(i0Var7, true, true, true);
                } else {
                    i0Var7.c0();
                }
                break;
            case 25:
                ((Integer) obj2).getClass();
                in.swiggy.android.feature.home.bookinghud.f.g((String) obj6, (androidx.compose.ui.text.h) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 26:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.utils.a.a((androidx.compose.foundation.lazy.d0) obj6, (Function1) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                CouponLessOfferSuccessFragment couponLessOfferSuccessFragment = (CouponLessOfferSuccessFragment) obj6;
                ComposeView composeView = (ComposeView) obj5;
                androidx.compose.runtime.m mVar8 = (androidx.compose.runtime.m) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var8 = (androidx.compose.runtime.i0) mVar8;
                if (i0Var8.Z(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    com.facebook.appevents.internal.e.e(ThemeColorMode.InstamartLight, androidx.compose.runtime.internal.g.d(-1079897769, new in.swiggy.android.commonsui.ui.view.quickfilter.d(couponLessOfferSuccessFragment, composeView), i0Var8), i0Var8, 54);
                } else {
                    i0Var8.c0();
                }
                break;
            case 28:
                ((Integer) obj2).getClass();
                in.swiggy.android.couponlessoffers.ui.c.b((in.swiggy.android.couponlessoffers.dataclass.a) obj6, (Function0) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            default:
                in.swiggy.android.customisationsheets.sheets.viewmodels.k kVar = (in.swiggy.android.customisationsheets.sheets.viewmodels.k) obj6;
                List<List> list = (List) obj5;
                String str6 = (String) obj;
                MenuItem menuItem = (MenuItem) obj2;
                str6.getClass();
                menuItem.getClass();
                in.swiggy.android.customisationsheets.analytics.interfaces.a aVar4 = kVar.f39254a;
                Object string = kVar.b.getString(in.swiggy.android.composer.d.your_customisations);
                String str7 = menuItem.mId;
                str7.getClass();
                Restaurant restaurant = kVar.q;
                if (restaurant != null && (obj3 = restaurant.mId) != null) {
                    obj4 = obj3;
                }
                aVar4.getClass();
                string.getClass();
                list.getClass();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(EntityTileTextContainer.TITLE, string);
                if (str6.equals("isp-explore-similar-carts-page")) {
                    jSONObject.put(CollectionLinkProcessor.QUERY_PARAM_REST_ID, obj4);
                }
                JSONArray jSONArray = new JSONArray();
                for (List list2 : list) {
                    JSONArray jSONArray2 = new JSONArray();
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        jSONArray2.put((String) it.next());
                    }
                    jSONArray.put(jSONArray2);
                }
                jSONObject.put("customization", jSONArray);
                aVar4.f39206a.a(aVar4.f39206a.q(str6, "impression-customization-half-card", str7, "-", JSONObjectInstrumentation.toString(jSONObject)));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ j0(Object obj, Object obj2, int i2, int i3) {
        this.f36755a = i3;
        this.b = obj;
        this.f36756c = obj2;
    }
}
