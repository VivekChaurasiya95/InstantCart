package in.swiggy.android.composer.feature.calendar;

import android.graphics.Color;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.k;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.layout.f0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.node.g;
import androidx.compose.ui.q;
import androidx.compose.ui.text.b1;
import app.rive.RiveInitializationException;
import com.facebook.appevents.iap.t;
import com.google.mlkit.genai.common.GenAiException;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.commonapp.search.compose.result.r;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.composer.feature.referral.data.b0;
import in.swiggy.android.composer.feature.referral.data.o0;
import in.swiggy.android.composer.feature.referral.data.w0;
import in.swiggy.android.composer.feature.referral.data.y0;
import in.swiggy.android.composer.feature.referral.ui.pop.o;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dls.compose.minorActionButton.i;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.docamerapaybill.fragments.PayBillDineoutFragment;
import in.swiggy.android.dosplitbill.data.model.Contact;
import in.swiggy.android.referral.k0;
import in.swiggy.android.tejas.feature.restaurant.model.s;
import in.swiggy.android.widget.compose.kit.y;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import java.text.NumberFormat;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.flow.p0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class e implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37845a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f37846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f37847d;

    public /* synthetic */ e(w0 w0Var, Function2 function2, Function1 function1, int i2) {
        this.f37845a = 5;
        this.b = w0Var;
        this.f37847d = function2;
        this.f37846c = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws RiveInitializationException {
        float f2;
        boolean z;
        int i2 = this.f37845a;
        androidx.compose.runtime.w0 w0Var = l.f6605a;
        int i3 = 0;
        Object obj3 = this.f37847d;
        Object obj4 = this.f37846c;
        Object obj5 = this.b;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                t.a((q) obj5, (in.swiggy.android.composer.feature.calendar.data.b) obj4, (Function2) obj3, (m) obj, j.t(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.deliveryInstructions.ui.a.b((in.swiggy.android.composer.feature.deliveryInstructions.data.d) obj5, (ThemeType) obj4, (Function1) obj3, (m) obj, j.t(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                in.swiggy.android.discovery.b.c((String) obj5, (String) obj4, (Function1) obj3, (m) obj, j.t(1));
                break;
            case 3:
                in.swiggy.android.tejas.feature.restaurant.model.t tVar = (in.swiggy.android.tejas.feature.restaurant.model.t) obj5;
                Function0 function0 = (Function0) obj4;
                y2 y2Var = (y2) obj3;
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    n nVar = n.b;
                    q qVarW = n2.w(n2.e(nVar, 1.0f), null, 3);
                    String strA = tVar.a();
                    a0 a0Var = (strA == null || strA.length() == 0 || !in.swiggy.android.composer.common.e.a(strA)) ? null : new a0(androidx.compose.ui.graphics.i0.b(Color.parseColor(strA)));
                    q qVarD = p.d(qVarW, a0Var != null ? a0Var.f7017a : in.swiggy.android.composer.feature.deliveryInstructions.a.b, androidx.compose.ui.graphics.i0.b);
                    boolean zI = i0Var.i(tVar) | i0Var.g(function0);
                    Object objU = i0Var.U();
                    if (zI || objU == w0Var) {
                        objU = new r(27, tVar, function0);
                        i0Var.t0(objU);
                    }
                    q qVarK = p.k(qVarD, false, null, null, null, (Function0) objU, 15);
                    z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode = Long.hashCode(i0Var.T);
                    k kVarM = i0Var.m();
                    q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarK);
                    g.N0.getClass();
                    Function0 function1 = f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function1);
                    } else {
                        i0Var.w0();
                    }
                    Function2 function2 = f.f7797g;
                    j.r(i0Var, z0VarD, function2);
                    Function2 function3 = f.f7796f;
                    j.r(i0Var, kVarM, function3);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    Function2 function4 = f.f7800j;
                    j.r(i0Var, numValueOf, function4);
                    Function1 function5 = f.f7801k;
                    j.q(i0Var, function5);
                    Function2 function6 = f.f7794d;
                    j.r(i0Var, qVarD2, function6);
                    if (tVar.c() != null) {
                        i0Var.j0(1663347913);
                        i0Var.s(false);
                        f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    } else {
                        i0Var.j0(1663406131);
                        i0Var.j0(1043118094);
                        h.u(i0Var, false, (d0) i0Var.k(e0.f44707a), false);
                        f2 = 16.0f;
                    }
                    q qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, 7);
                    androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                    int iHashCode2 = Long.hashCode(i0Var.T);
                    k kVarM2 = i0Var.m();
                    q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarO);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function1);
                    } else {
                        i0Var.w0();
                    }
                    j.r(i0Var, a0VarA, function2);
                    j.r(i0Var, kVarM2, function3);
                    androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
                    j.r(i0Var, qVarD3, function6);
                    androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
                    i0Var.j0(1043118094);
                    z2 z2Var = e0.f44707a;
                    d0 d0Var = (d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (d0) i0Var.k(z2Var), 1043118094, z2Var), 1043118094, z2Var);
                    i0Var.s(false);
                    d0Var.getClass();
                    q qVarE = n2.e(androidx.compose.foundation.layout.k.o(nVar, 16.0f, 16.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), 1.0f);
                    i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var, 48);
                    int iHashCode3 = Long.hashCode(i0Var.T);
                    k kVarM3 = i0Var.m();
                    q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarE);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function1);
                    } else {
                        i0Var.w0();
                    }
                    j.r(i0Var, i2VarA, function2);
                    j.r(i0Var, kVarM3, function3);
                    androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function5);
                    j.r(i0Var, qVarD4, function6);
                    String strH = tVar.h();
                    StringBuilder sb = new StringBuilder();
                    int length = strH.length();
                    for (int i4 = 0; i4 < length; i4++) {
                        char cCharAt = strH.charAt(i4);
                        if (Character.isDigit(cCharAt)) {
                            sb.append(cCharAt);
                        }
                    }
                    int i5 = Integer.parseInt(sb.toString());
                    q qVarG = f0.g(nVar, "savings_title");
                    String strH2 = tVar.h();
                    String strValueOf = StringsKt.K(tVar.h(), String.valueOf(i5), false) ? String.valueOf(i5) : NumberFormat.getNumberInstance(new Locale("en", "in")).format(Integer.valueOf(i5));
                    strValueOf.getClass();
                    String str = NumberFormat.getNumberInstance(new Locale("en", "in")).format(Integer.valueOf(((Number) y2Var.getValue()).intValue()));
                    str.getClass();
                    String strT = x.t(strH2, strValueOf, str, false);
                    b1 b1Var = com.google.android.gms.dynamite.f.q0(i0Var).f44734c;
                    a0 a0VarI = in.swiggy.android.instamart_widgets.di.b.I(tVar.i());
                    in.swiggy.android.commons.utils.c.p(strT, qVarG, 0L, 0L, null, 0L, new androidx.compose.ui.text.style.j(5), 0L, 2, false, 1, 0, null, b1.b(b1Var, a0VarI != null ? a0VarI.f7017a : a0.f7011g, 0L, null, null, 0L, 0, 0L, null, null, 16777214), false, i0Var, 48, 3120, 185852);
                    q qVarG2 = n2.g(nVar, 20.0f);
                    z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6884g, false);
                    int iHashCode4 = Long.hashCode(i0Var.T);
                    k kVarM4 = i0Var.m();
                    q qVarD5 = androidx.compose.ui.j.d(i0Var, qVarG2);
                    g.N0.getClass();
                    Function0 function7 = f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function7);
                    } else {
                        i0Var.w0();
                    }
                    j.r(i0Var, z0VarD2, f.f7797g);
                    j.r(i0Var, kVarM4, f.f7796f);
                    j.r(i0Var, Integer.valueOf(iHashCode4), f.f7800j);
                    j.q(i0Var, f.f7801k);
                    j.r(i0Var, qVarD5, f.f7794d);
                    q qVarG3 = f0.g(nVar, "savings_sub_title");
                    com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                    q qVarO2 = androidx.compose.foundation.layout.k.o(qVarG3, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                    String strF = tVar.f();
                    b1 b1Var2 = com.google.android.gms.dynamite.f.q0(i0Var).p;
                    a0 a0VarI2 = in.swiggy.android.instamart_widgets.di.b.I(tVar.g());
                    in.swiggy.android.commons.utils.c.p(strF, qVarO2, 0L, 0L, null, 0L, new androidx.compose.ui.text.style.j(5), 0L, 2, false, 2, 0, null, b1.b(b1Var2, a0VarI2 != null ? a0VarI2.f7017a : a0.f7011g, 0L, null, null, 0L, 0, 0L, null, null, 16777214), false, i0Var, 0, 3120, 185852);
                    i0Var.s(true);
                    n1.a(i0Var, new r1(1.0f, true));
                    if (tVar.b() == null) {
                        i0Var.j0(-1874795036);
                        z = false;
                    } else {
                        z = false;
                        i0Var.j0(-1874795035);
                        p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.ic_view_details, i0Var, 0), "savings_view_all_cta", null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 124);
                    }
                    i0Var.s(z);
                    i0Var.s(true);
                    i0Var.j0(2069567642);
                    String strD = tVar.d();
                    if (com.google.android.play.core.appupdate.b.v0(tVar.d())) {
                        q qVarG4 = f0.g(nVar, "savings_title");
                        com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var, i0Var);
                        q qVarO3 = androidx.compose.foundation.layout.k.o(qVarG4, 16.0f, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12);
                        b1 b1Var3 = com.google.android.gms.dynamite.f.q0(i0Var).q;
                        a0 a0VarI3 = in.swiggy.android.instamart_widgets.di.b.I(tVar.e());
                        in.swiggy.android.commons.utils.c.p(strD, qVarO3, 0L, 0L, null, 0L, new androidx.compose.ui.text.style.j(5), 0L, 2, false, 2, 0, null, b1.b(b1Var3, a0VarI3 != null ? a0VarI3.f7017a : a0.f7011g, 0L, null, null, 0L, 0, 0L, null, null, 16777214), false, i0Var, 0, 3120, 185852);
                    }
                    boolean z2 = false;
                    i0Var.s(false);
                    s sVarC = tVar.c();
                    if (sVarC == null) {
                        i0Var.j0(-266845982);
                    } else {
                        i0Var.j0(-266845981);
                        com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                        androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(12.0f);
                        q qVarG5 = f0.g(n2.w(n2.e(nVar, 1.0f), null, 3), "card_savings");
                        com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                        com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                        com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                        com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                        androidx.compose.material.f0.c(androidx.compose.foundation.layout.k.n(qVarG5, 8.0f, 12.0f, 8.0f, 8.0f), fVarB, 0L, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.runtime.internal.g.d(149155249, new in.swiggy.android.commonsui.ui.view.quickfilter.d(sVarC, 15), i0Var), i0Var, 1769472, 28);
                        z2 = false;
                    }
                    i0Var.s(z2);
                    i0Var.s(true);
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                break;
            case 4:
                ((Integer) obj2).getClass();
                in.swiggy.android.notificationkit.processors.b.e((Function0) obj5, (Function0) obj4, (y2) obj3, (m) obj, j.t(1573303));
                break;
            case 5:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.referral.ui.e.n((w0) obj5, (Function2) obj3, (Function1) obj4, (m) obj, j.t(1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.referral.ui.e.r((o0) obj5, (Function1) obj4, (Function1) obj3, (m) obj, j.t(1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.referral.ui.e.H((y0) obj5, (in.swiggy.android.composer.feature.referral.data.z0) obj4, (h1) obj3, (m) obj, j.t(385));
                break;
            case 8:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.referral.ui.e.I((q) obj5, (androidx.compose.foundation.shape.f) obj4, (androidx.compose.runtime.internal.f) obj3, (m) obj, j.t(385));
                break;
            case 9:
                ((Integer) obj2).getClass();
                o.e((b0) obj5, (Function1) obj4, (Function0) obj3, (m) obj, j.t(1));
                break;
            case 10:
                ((Integer) obj2).getClass();
                o.a((String) obj5, (in.swiggy.android.composer.feature.referral.data.a) obj4, (Function0) obj3, (m) obj, j.t(1));
                break;
            case 11:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.referral.ui.toing.l.b((in.swiggy.android.composer.feature.referral.data.i0) obj5, (k0) obj4, (Function1) obj3, (m) obj, j.t(1));
                break;
            case 12:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.settings.ui.f.i((String) obj5, (Function0) obj4, (Function0) obj3, (m) obj, j.t(1));
                break;
            case 13:
                ((Integer) obj2).getClass();
                in.swiggy.android.feature.home.bookinghud.f.c((in.swiggy.android.composer.feature.swiggyOneDeviceLimit.state.a) obj4, (q) obj5, (AppType) obj3, (m) obj, j.t(1));
                break;
            case 14:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.rxcards.view.di.b.e((String) obj5, (Function0) obj4, (ThemeType) obj3, (m) obj, j.t(1));
                break;
            case 15:
                ((Integer) obj2).getClass();
                androidx.transition.o.i((in.swiggy.android.discovery.offer.halfcard.d) obj5, (Function0) obj4, (Function0) obj3, (m) obj, j.t(1));
                break;
            case 16:
                ((Integer) obj2).getClass();
                in.swiggy.android.dls.compose.addbutton.n.a((in.swiggy.android.dls.addbutton.a) obj4, (q) obj5, (Function0) obj3, (m) obj, j.t(1));
                break;
            case 17:
                ((Integer) obj2).getClass();
                com.payu.otpparser.d.r((in.swiggy.android.dls.compose.filterchip.dropdown.h) obj5, (in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a) obj4, (Function0) obj3, (m) obj, j.t(1));
                break;
            case 18:
                ((Integer) obj2).getClass();
                in.swiggy.android.discovery.services.b0.g((q) obj5, (i) obj4, (in.swiggy.android.dls.compose.minorActionButton.e) obj3, (m) obj, j.t(1));
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                y2 y2Var2 = (y2) obj5;
                PayBillDineoutFragment payBillDineoutFragment = (PayBillDineoutFragment) obj4;
                ThemeColorMode themeColorMode = (ThemeColorMode) obj3;
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i6 = PayBillDineoutFragment.C0;
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    in.swiggy.android.widget.paybill.generation.compose.p pVar = (in.swiggy.android.widget.paybill.generation.compose.p) y2Var2.getValue();
                    if (pVar == null) {
                        i0Var2.j0(1276468205);
                    } else {
                        i0Var2.j0(1276468206);
                        boolean zI2 = i0Var2.i(payBillDineoutFragment);
                        Object objU2 = i0Var2.U();
                        if (zI2 || objU2 == w0Var) {
                            objU2 = new in.swiggy.android.docamerapaybill.fragments.f(payBillDineoutFragment, i3);
                            i0Var2.t0(objU2);
                        }
                        in.swiggy.android.widget.clustercard.di.a.d(pVar, new y((Function1) objU2, null, null, 14), null, themeColorMode, i0Var2, 0, 4);
                    }
                    i0Var2.s(false);
                } else {
                    i0Var2.c0();
                }
                break;
            case 20:
                ((Integer) obj2).getClass();
                in.swiggy.android.dodigitalmenu.ui.compose.b.e((String) obj5, (String) obj4, (Function0) obj3, (m) obj, j.t(1));
                break;
            case 21:
                in.swiggy.android.dodigitalmenu.ui.compose.m mVar3 = (in.swiggy.android.dodigitalmenu.ui.compose.m) obj5;
                DoTextInfoV2 doTextInfoV2 = (DoTextInfoV2) obj4;
                Function0 function8 = (Function0) obj3;
                m mVar4 = (m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                i0 i0Var3 = (i0) mVar4;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    in.swiggy.android.dodigitalmenu.ui.compose.b.d(mVar3.f46185a, doTextInfoV2, function8, i0Var3, 0);
                } else {
                    i0Var3.c0();
                }
                break;
            case 22:
                ((Integer) obj2).getClass();
                in.swiggy.android.dodigitalmenu.ui.compose.b.d((in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.d) obj5, (DoTextInfoV2) obj4, (Function0) obj3, (m) obj, j.t(1));
                break;
            case 23:
                ((Integer) obj2).getClass();
                in.swiggy.android.dosplitbill.presentation.ui.e.b((in.swiggy.android.dosplitbill.presentation.mvi.j) obj5, (Function1) obj4, (Function0) obj3, (m) obj, j.t(1));
                break;
            case 24:
                ((Integer) obj2).getClass();
                com.google.common.util.concurrent.c.a((String) obj4, (Function1) obj3, (q) obj5, (m) obj, j.t(1));
                break;
            case 25:
                ((Integer) obj2).getClass();
                in.swiggy.android.dosplitbill.presentation.ui.components.c.c((Contact) obj4, (Function0) obj3, (q) obj5, (m) obj, j.t(1));
                break;
            case 26:
                ((Integer) obj2).getClass();
                in.swiggy.android.feature.chatbubble.v2.ui.c.d((in.swiggy.android.commonsFeature.floatingbubble.b) obj5, (Function0) obj4, (Function0) obj3, (m) obj, j.t(1));
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((Integer) obj2).getClass();
                in.swiggy.android.feature.chatbubble.v2.ui.a.a((q) obj5, (p0) obj4, (Function1) obj3, (m) obj, j.t(1));
                break;
            case 28:
                androidx.compose.ui.text.h hVar = (androidx.compose.ui.text.h) obj5;
                in.swiggy.android.tejas.feature.listing.collection.model.g gVar = (in.swiggy.android.tejas.feature.listing.collection.model.g) obj4;
                in.swiggy.android.feature.landing.service.d dVar = (in.swiggy.android.feature.landing.service.d) obj3;
                m mVar5 = (m) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                i0 i0Var4 = (i0) mVar5;
                if (i0Var4.Z(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    h0.c(hVar, gVar, dVar, i0Var4, 0);
                } else {
                    i0Var4.c0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.orderdetails.utils.b.b((String) obj5, (String) obj4, (in.swiggy.android.feature.kycDownloader.g) obj3, (m) obj, j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ e(int i2, int i3, q qVar, Object obj, kotlin.f fVar) {
        this.f37845a = i3;
        this.f37846c = obj;
        this.f37847d = fVar;
        this.b = qVar;
    }

    public /* synthetic */ e(int i2, Object obj, Object obj2, Object obj3) {
        this.f37845a = i2;
        this.b = obj;
        this.f37846c = obj2;
        this.f37847d = obj3;
    }

    public /* synthetic */ e(int i2, int i3, q qVar, Object obj, Object obj2) {
        this.f37845a = i3;
        this.f37846c = obj;
        this.b = qVar;
        this.f37847d = obj2;
    }

    public /* synthetic */ e(Object obj, Object obj2, Object obj3, int i2, int i3) {
        this.f37845a = i3;
        this.b = obj;
        this.f37846c = obj2;
        this.f37847d = obj3;
    }
}
