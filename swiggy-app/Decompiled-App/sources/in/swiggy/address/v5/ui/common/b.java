package in.swiggy.address.v5.ui.common;

import android.content.Context;
import androidx.compose.animation.h;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.f;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.v;
import androidx.compose.foundation.layout.v2;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.g;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.q;
import androidx.compose.ui.semantics.r;
import androidx.compose.ui.text.b1;
import com.facebook.appevents.codeless.i;
import com.facebook.internal.x;
import in.swiggy.android.compose.search.result.overlays.s;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.superbutton.e;
import in.swiggy.android.dls.compose.superbutton.o;
import in.swiggy.android.dls.compose.superbutton.w;
import in.swiggy.android.dls.compose.superbutton.y;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.supertooltips.ToolTipRelativeLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.d;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29024a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f29025c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f29026d;

    public /* synthetic */ b(int i2, Object obj, Object obj2, Object obj3) {
        this.f29024a = i2;
        this.b = obj;
        this.f29025c = obj2;
        this.f29026d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v33, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v37 */
    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean z;
        ArrayList arrayList;
        int i2 = this.f29024a;
        f fVar = k.f3586a;
        u0 u0Var = i0.b;
        int i3 = 2;
        androidx.compose.foundation.layout.d dVar = k.f3587c;
        Object obj5 = l.f6605a;
        Object obj6 = this.f29026d;
        Object obj7 = this.f29025c;
        Object obj8 = this.b;
        switch (i2) {
            case 0:
                TextStyleV2 textStyleV2 = (TextStyleV2) obj7;
                TextColor textColor = (TextColor) obj6;
                int iIntValue = ((Integer) obj2).intValue();
                m mVar = (m) obj3;
                ((Integer) obj4).intValue();
                ((h) obj).getClass();
                String str = (String) CollectionsKt.W(iIntValue, (List) obj8);
                x.g(str == null ? "" : str, textStyleV2, textColor, null, 0, null, 2, false, null, false, null, null, null, mVar, 1572864, 0, 8120);
                break;
            case 1:
                String str2 = (String) obj8;
                String str3 = (String) obj7;
                Function0 function0 = (Function0) obj6;
                ((Boolean) obj2).getClass();
                m mVar2 = (m) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                ((v) obj).getClass();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar2;
                if (i0Var.Z(iIntValue2 & 1, (iIntValue2 & 129) != 128)) {
                    n nVar = n.b;
                    q qVarW = n2.w(n2.e(nVar, 1.0f), null, 3);
                    com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                    q qVarK = k.k(qVarW, 16.0f);
                    Object objU = i0Var.U();
                    if (objU == obj5) {
                        objU = new in.swiggy.android.compose.search.result.overlays.x(20);
                        i0Var.t0(objU);
                    }
                    q qVarB = r.b(qVarK, false, (Function1) objU);
                    a0 a0VarA = z.a(dVar, androidx.compose.ui.b.f6890m, i0Var, 0);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    q qVarD = j.d(i0Var, qVarB);
                    g.N0.getClass();
                    Function0 function1 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function1);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                    p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.item_pass_coupon, i0Var, 0), "", n2.o(nVar, 40.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
                    n1.a(i0Var, n2.g(nVar, 8.0f));
                    x.g(str2, TextStyleV2.SUBHEADING1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, null, 0, new androidx.compose.ui.text.style.j(1), 0, false, null, false, null, null, null, i0Var, 432, 0, 8152);
                    n1.a(i0Var, n2.g(nVar, 8.0f));
                    i.a(str3, null, b1.b(com.google.android.gms.dynamite.f.r0(i0Var).o, com.google.android.gms.dynamite.f.b0(i0Var).f(), 0L, null, null, 0L, 0, 0L, null, null, 16777214), 0, new androidx.compose.ui.text.style.j(1), 0, false, i0Var, 0, 234);
                    n1.a(i0Var, n2.g(nVar, 30.0f));
                    in.swiggy.android.instamart_widgets.di.b.i(new y(new o(null), in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.a.f44472c, e.f44492a, w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, ButtonElevationConfig.OFF, in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.add_item), (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, function0, 1792), in.swiggy.android.composer.utils.a.d(nVar, "item_pass_invalid_half_card_cta"), null, null, null, null, i0Var, 0, 60);
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                break;
            case 2:
                List list = (List) obj8;
                Function2 function2 = (Function2) obj7;
                String str4 = (String) obj6;
                int iIntValue3 = ((Integer) obj2).intValue();
                m mVar3 = (m) obj3;
                int iIntValue4 = ((Integer) obj4).intValue();
                ((androidx.compose.foundation.lazy.d) obj).getClass();
                if ((iIntValue4 & 48) == 0) {
                    iIntValue4 |= ((androidx.compose.runtime.i0) mVar3).e(iIntValue3) ? 32 : 16;
                }
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar3;
                if (i0Var2.Z(1 & iIntValue4, (iIntValue4 & 145) != 144)) {
                    i0Var2.j0(1043118094);
                    z2 z2Var = e0.f44707a;
                    d0 d0Var = (d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var2, false, (d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var2, false, (d0) i0Var2.k(z2Var), 1043118094, z2Var), 1043118094, z2Var);
                    i0Var2.s(false);
                    d0Var.getClass();
                    in.swiggy.android.composer.feature.referral.ui.e.b(n2.e(k.o(n.b, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 16.0f, 2), 1.0f), (in.swiggy.android.composer.feature.referral.data.b) list.get(iIntValue3), function2, str4, i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                break;
            case 3:
                in.swiggy.android.discovery.offer.halfcard.d dVar2 = (in.swiggy.android.discovery.offer.halfcard.d) obj8;
                Function0 function3 = (Function0) obj7;
                h1 h1Var = (h1) obj6;
                ((Boolean) obj2).getClass();
                m mVar4 = (m) obj3;
                int iIntValue5 = ((Integer) obj4).intValue();
                androidx.compose.ui.f fVar2 = androidx.compose.ui.b.f6887j;
                ((v) obj).getClass();
                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar4;
                if (i0Var3.Z(iIntValue5 & 1, (iIntValue5 & 129) != 128)) {
                    n nVar2 = n.b;
                    q qVarG = f2.g(n2.e(nVar2, 1.0f), f2.f(i0Var3), true);
                    com.swiggy.gandalf.widgets.v2.h.t(i0Var3, i0Var3, i0Var3);
                    q qVarO = k.o(qVarG, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 16.0f, 2);
                    boolean zI = i0Var3.i(dVar2);
                    Object objU2 = i0Var3.U();
                    if (zI || objU2 == obj5) {
                        objU2 = new in.swiggy.android.dinersone.ui.scenes.a(dVar2, 5);
                        i0Var3.t0(objU2);
                    }
                    q qVarB2 = r.b(qVarO, false, (Function1) objU2);
                    a0 a0VarA2 = z.a(dVar, androidx.compose.ui.b.f6890m, i0Var3, 0);
                    int iHashCode2 = Long.hashCode(i0Var3.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
                    q qVarD2 = j.d(i0Var3, qVarB2);
                    g.N0.getClass();
                    Function0 function4 = androidx.compose.ui.node.f.b;
                    i0Var3.n0();
                    if (i0Var3.S) {
                        i0Var3.l(function4);
                    } else {
                        i0Var3.w0();
                    }
                    Function2 function5 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var3, a0VarA2, function5);
                    Function2 function6 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var3, kVarM2, function6);
                    Integer numValueOf = Integer.valueOf(iHashCode2);
                    Function2 function7 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var3, numValueOf, function7);
                    Function1 function8 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var3, function8);
                    Function2 function9 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var3, qVarD2, function9);
                    com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
                    q qVarE = n2.e(n2.g(nVar2, 32.0f), 1.0f);
                    i2 i2VarA = g2.a(fVar, fVar2, i0Var3, 6);
                    int iHashCode3 = Long.hashCode(i0Var3.T);
                    androidx.compose.runtime.internal.k kVarM3 = i0Var3.m();
                    q qVarD3 = j.d(i0Var3, qVarE);
                    i0Var3.n0();
                    if (i0Var3.S) {
                        i0Var3.l(function4);
                    } else {
                        i0Var3.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var3, i2VarA, function5);
                    androidx.compose.runtime.j.r(i0Var3, kVarM3, function6);
                    androidx.activity.a.u(iHashCode3, i0Var3, function7, i0Var3, function8);
                    androidx.compose.runtime.j.r(i0Var3, qVarD3, function9);
                    androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
                    z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
                    int iHashCode4 = Long.hashCode(i0Var3.T);
                    androidx.compose.runtime.internal.k kVarM4 = i0Var3.m();
                    q qVarD4 = j.d(i0Var3, nVar2);
                    i0Var3.n0();
                    if (i0Var3.S) {
                        i0Var3.l(function4);
                    } else {
                        i0Var3.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var3, z0VarD, function5);
                    androidx.compose.runtime.j.r(i0Var3, kVarM4, function6);
                    androidx.activity.a.u(iHashCode4, i0Var3, function7, i0Var3, function8);
                    androidx.compose.runtime.j.r(i0Var3, qVarD4, function9);
                    p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.commonapp.g.offer_bg_lhs, i0Var3, 0), "", n2.g(nVar2, 34.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var3, 440, 120);
                    coil.compose.j jVarH = coil.compose.b.h(in.swiggy.android.commons.utils.imageutil.g.j((Context) i0Var3.k(AndroidCompositionLocals_androidKt.b), dVar2.f42018d, 34, 34, false, true, false, dVar2.f42021g, false, false, 1664), i0Var3, 0);
                    com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
                    q qVarG2 = n2.g(nVar2, 24.0f);
                    com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
                    q qVarS = n2.s(qVarG2, 24.0f);
                    androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6882e;
                    androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
                    p.a(jVarH, null, wVar.a(qVarS, gVar2), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var3, 48, 120);
                    i0Var3.s(true);
                    q qVarM = k.m(20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.ui.draw.n.c(nVar2, com.google.android.play.core.appupdate.b.A0(in.swiggy.android.commonapp.g.offer_bg_rhs, i0Var3, 0), null, androidx.compose.ui.layout.o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 54));
                    z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
                    int iHashCode5 = Long.hashCode(i0Var3.T);
                    androidx.compose.runtime.internal.k kVarM5 = i0Var3.m();
                    q qVarD5 = j.d(i0Var3, qVarM);
                    i0Var3.n0();
                    if (i0Var3.S) {
                        i0Var3.l(function4);
                    } else {
                        i0Var3.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var3, z0VarD2, function5);
                    androidx.compose.runtime.j.r(i0Var3, kVarM5, function6);
                    androidx.activity.a.u(iHashCode5, i0Var3, function7, i0Var3, function8);
                    androidx.compose.runtime.j.r(i0Var3, qVarD5, function9);
                    q qVarA = wVar.a(nVar2, gVar2);
                    String str5 = dVar2.f42017c;
                    String str6 = str5 == null ? "" : str5;
                    TextStyleV2 textStyleV3 = TextStyleV2.BODY1_NEUTRAL_BOLD;
                    TextColor textColor2 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                    x.g(str6, textStyleV3, textColor2, qVarA, 0, null, 0, false, null, false, null, null, null, i0Var3, 432, 0, 8176);
                    i0Var3.s(true);
                    q qVarJ = com.google.android.gms.ads.y.j(n2.e(nVar2, 1.0f).then(new v2(androidx.compose.ui.b.f6888k)), ((Boolean) h1Var.getValue()).booleanValue() ? 0.65f : 1.0f);
                    boolean zG = i0Var3.g(function3);
                    Object objU3 = i0Var3.U();
                    if (zG || objU3 == obj5) {
                        objU3 = new s(function3, h1Var, 4);
                        i0Var3.t0(objU3);
                    }
                    x.g(((in.swiggy.android.discovery.offer.halfcard.a) dVar2.f42022h.getValue()).f42013a, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.COLOR_PRIMARY, in.swiggy.android.network.interceptors.v.v(qVarJ, (Function0) objU3), 0, new androidx.compose.ui.text.style.j(6), 0, false, null, false, null, null, null, i0Var3, 432, 0, 8144);
                    i0Var3.s(true);
                    com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
                    q qVarO2 = k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                    String str7 = dVar2.f42016a;
                    x.g(str7 == null ? "" : str7, TextStyleV2.HEADER2_NEUTRAL_BLACK, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, qVarO2, 0, null, 0, false, null, false, null, null, null, i0Var3, 432, 0, 8176);
                    com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
                    q qVarO3 = k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                    String str8 = dVar2.b;
                    x.g(str8 == null ? "" : str8, TextStyleV2.BODY1_NEUTRAL_REGULAR, textColor2, qVarO3, 0, null, 0, false, null, false, null, null, null, i0Var3, 432, 0, 8176);
                    com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
                    n1.a(i0Var3, n2.g(nVar2, 16.0f));
                    q qVarE2 = n2.e(n2.g(p.d(nVar2, i0.b(637666828), u0Var), 1.0f), 1.0f);
                    i2 i2VarA2 = g2.a(fVar, fVar2, i0Var3, 0);
                    int iHashCode6 = Long.hashCode(i0Var3.T);
                    androidx.compose.runtime.internal.k kVarM6 = i0Var3.m();
                    q qVarD6 = j.d(i0Var3, qVarE2);
                    i0Var3.n0();
                    if (i0Var3.S) {
                        i0Var3.l(function4);
                    } else {
                        i0Var3.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var3, i2VarA2, function5);
                    androidx.compose.runtime.j.r(i0Var3, kVarM6, function6);
                    androidx.activity.a.u(iHashCode6, i0Var3, function7, i0Var3, function8);
                    androidx.compose.runtime.j.r(i0Var3, qVarD6, function9);
                    i0Var3.s(true);
                    com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
                    n1.a(i0Var3, n2.g(nVar2, 16.0f));
                    com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
                    q qVarO4 = k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 7);
                    String str9 = dVar2.f42019e;
                    x.g(str9 == null ? "" : str9, TextStyleV2.BODY1_NEUTRAL_MEDIUM, textColor2, qVarO4, 0, null, 0, false, null, false, null, null, null, i0Var3, 432, 0, 8176);
                    List<String> list2 = dVar2.f42020f;
                    if (list2 == null) {
                        i0Var3.j0(-740227417);
                        i0Var3.s(false);
                        z = true;
                    } else {
                        ?? r7 = 0;
                        i0Var3.j0(-740227416);
                        for (String str10 : list2) {
                            i2 i2VarA3 = g2.a(fVar, fVar2, i0Var3, r7);
                            int iHashCode7 = Long.hashCode(i0Var3.T);
                            androidx.compose.runtime.internal.k kVarM7 = i0Var3.m();
                            q qVarD7 = j.d(i0Var3, nVar2);
                            g.N0.getClass();
                            Function0 function10 = androidx.compose.ui.node.f.b;
                            i0Var3.n0();
                            if (i0Var3.S) {
                                i0Var3.l(function10);
                            } else {
                                i0Var3.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var3, i2VarA3, androidx.compose.ui.node.f.f7797g);
                            androidx.compose.runtime.j.r(i0Var3, kVarM7, androidx.compose.ui.node.f.f7796f);
                            androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode7), androidx.compose.ui.node.f.f7800j);
                            androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
                            androidx.compose.runtime.j.r(i0Var3, qVarD7, androidx.compose.ui.node.f.f7794d);
                            TextStyleV2 textStyleV4 = TextStyleV2.BODY1_NEUTRAL_MEDIUM;
                            TextColor textColor3 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                            x.g("•", textStyleV4, textColor3, null, 0, null, 0, false, null, false, null, null, null, i0Var3, 438, 0, 8184);
                            i0Var3.j0(1043118094);
                            z2 z2Var2 = e0.f44707a;
                            d0 d0Var2 = (d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var3, false, (d0) i0Var3.k(z2Var2), 1043118094, z2Var2);
                            i0Var3.s(false);
                            d0Var2.getClass();
                            x.g(str10, TextStyleV2.BODY1_NEUTRAL_REGULAR, textColor3, k.o(nVar2, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 6), 0, null, 0, false, null, false, null, null, null, i0Var3, 432, 0, 8176);
                            i0Var3.s(true);
                            r7 = 0;
                        }
                        z = true;
                        i0Var3.s(r7);
                    }
                    i0Var3.s(z);
                } else {
                    i0Var3.c0();
                }
                break;
            case 4:
                in.swiggy.android.feature.collection.service.g gVar3 = (in.swiggy.android.feature.collection.service.g) obj8;
                Function2 function11 = (Function2) obj7;
                HashMap map = (HashMap) obj6;
                in.swiggy.android.tejas.feature.listing.facets.model.n nVar3 = (in.swiggy.android.tejas.feature.listing.facets.model.n) obj;
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                ((Boolean) obj4).getClass();
                if (!zBooleanValue && nVar3 != null) {
                    function11.invoke(nVar3, map);
                }
                ToolTipRelativeLayout toolTipRelativeLayout = gVar3.a().Z1;
                toolTipRelativeLayout.setVisibility(8);
                toolTipRelativeLayout.setOnClickListener(null);
                break;
            case 5:
                String str11 = (String) obj8;
                String str12 = (String) obj7;
                final in.swiggy.android.feature.kycDownloader.g gVar4 = (in.swiggy.android.feature.kycDownloader.g) obj6;
                ((Boolean) obj2).getClass();
                m mVar5 = (m) obj3;
                int iIntValue6 = ((Integer) obj4).intValue();
                ((v) obj).getClass();
                androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar5;
                if (i0Var4.Z(iIntValue6 & 1, (iIntValue6 & 129) != 128)) {
                    n nVar4 = n.b;
                    q qVarO5 = k.o(nVar4, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 24.0f, 2);
                    a0 a0VarA3 = z.a(dVar, androidx.compose.ui.b.f6890m, i0Var4, 0);
                    int iHashCode8 = Long.hashCode(i0Var4.T);
                    androidx.compose.runtime.internal.k kVarM8 = i0Var4.m();
                    q qVarD8 = j.d(i0Var4, qVarO5);
                    g.N0.getClass();
                    Function0 function12 = androidx.compose.ui.node.f.b;
                    i0Var4.n0();
                    if (i0Var4.S) {
                        i0Var4.l(function12);
                    } else {
                        i0Var4.w0();
                    }
                    Function2 function13 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var4, a0VarA3, function13);
                    Function2 function14 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var4, kVarM8, function14);
                    Integer numValueOf2 = Integer.valueOf(iHashCode8);
                    Function2 function15 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var4, numValueOf2, function15);
                    Function1 function16 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var4, function16);
                    Function2 function17 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var4, qVarD8, function17);
                    TextStyle textStyle = TextStyle.SUBHEADER1_BOLD;
                    TextColor textColor4 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                    com.google.android.gms.dynamite.f.p0(i0Var4).getClass();
                    x.f(str11, textStyle, textColor4, k.o(nVar4, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), 0, null, 0, false, null, false, i0Var4, 432, 1008);
                    TextStyle textStyle2 = TextStyle.BODY2_REGULAR;
                    TextColor textColor5 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                    com.google.android.gms.dynamite.f.p0(i0Var4).getClass();
                    x.f(str12, textStyle2, textColor5, k.o(nVar4, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), 0, null, 0, false, null, false, i0Var4, 432, 1008);
                    com.google.android.gms.dynamite.f.p0(i0Var4).getClass();
                    q qVarO6 = k.o(nVar4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                    i2 i2VarA4 = g2.a(fVar, androidx.compose.ui.b.f6887j, i0Var4, 0);
                    int iHashCode9 = Long.hashCode(i0Var4.T);
                    androidx.compose.runtime.internal.k kVarM9 = i0Var4.m();
                    q qVarD9 = j.d(i0Var4, qVarO6);
                    i0Var4.n0();
                    if (i0Var4.S) {
                        i0Var4.l(function12);
                    } else {
                        i0Var4.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var4, i2VarA4, function13);
                    androidx.compose.runtime.j.r(i0Var4, kVarM9, function14);
                    androidx.activity.a.u(iHashCode9, i0Var4, function15, i0Var4, function16);
                    androidx.compose.runtime.j.r(i0Var4, qVarD9, function17);
                    o oVar = new o(null);
                    ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.OFF;
                    z2 z2Var3 = AndroidCompositionLocals_androidKt.b;
                    String string = ((Context) i0Var4.k(z2Var3)).getString(in.swiggy.android.w.download_cancel);
                    string.getClass();
                    boolean zI2 = i0Var4.i(gVar4);
                    Object objU4 = i0Var4.U();
                    if (zI2 || objU4 == obj5) {
                        final int i4 = 0;
                        objU4 = new Function0() { // from class: in.swiggy.android.feature.kycDownloader.ui.a
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i5 = i4;
                                in.swiggy.android.feature.kycDownloader.g gVar5 = gVar4;
                                switch (i5) {
                                    case 0:
                                        if (gVar5 != null) {
                                            q0 q0Var = gVar5.f49224a.f49234f;
                                            in.swiggy.android.feature.kycDownloader.a aVar = in.swiggy.android.feature.kycDownloader.a.f49216c;
                                            q0Var.getClass();
                                            q0Var.l(null, aVar);
                                            q0Var.l(null, in.swiggy.android.feature.kycDownloader.a.b);
                                        }
                                        break;
                                    default:
                                        if (gVar5 != null) {
                                            q0 q0Var2 = gVar5.f49224a.f49234f;
                                            in.swiggy.android.feature.kycDownloader.a aVar2 = in.swiggy.android.feature.kycDownloader.a.f49216c;
                                            q0Var2.getClass();
                                            q0Var2.l(null, aVar2);
                                            q0Var2.l(null, in.swiggy.android.feature.kycDownloader.a.f49217d);
                                        }
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var4.t0(objU4);
                    }
                    in.swiggy.android.dls.compose.superbutton.l lVar = in.swiggy.android.dls.compose.superbutton.l.b;
                    in.swiggy.android.dls.compose.superbutton.b bVar = in.swiggy.android.dls.compose.superbutton.b.f44479c;
                    e eVar = e.f44492a;
                    w wVar2 = w.f44519a;
                    in.swiggy.android.dls.compose.superbutton.r rVar = in.swiggy.android.dls.compose.superbutton.r.b;
                    in.swiggy.android.instamart_widgets.di.b.i(new y(oVar, lVar, bVar, eVar, wVar2, rVar, buttonElevationConfig, string, (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, (Function0) objU4, 1792), j2.a(nVar4, 1.0f), null, null, null, null, i0Var4, 0, 60);
                    com.google.android.gms.dynamite.f.p0(i0Var4).getClass();
                    n1.a(i0Var4, n2.s(nVar4, 8.0f));
                    o oVar2 = new o(null);
                    String string2 = ((Context) i0Var4.k(z2Var3)).getString(in.swiggy.android.w.download_retry);
                    string2.getClass();
                    boolean zI3 = i0Var4.i(gVar4);
                    Object objU5 = i0Var4.U();
                    if (zI3 || objU5 == obj5) {
                        final int i5 = 1;
                        objU5 = new Function0() { // from class: in.swiggy.android.feature.kycDownloader.ui.a
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i6 = i5;
                                in.swiggy.android.feature.kycDownloader.g gVar5 = gVar4;
                                switch (i6) {
                                    case 0:
                                        if (gVar5 != null) {
                                            q0 q0Var = gVar5.f49224a.f49234f;
                                            in.swiggy.android.feature.kycDownloader.a aVar = in.swiggy.android.feature.kycDownloader.a.f49216c;
                                            q0Var.getClass();
                                            q0Var.l(null, aVar);
                                            q0Var.l(null, in.swiggy.android.feature.kycDownloader.a.b);
                                        }
                                        break;
                                    default:
                                        if (gVar5 != null) {
                                            q0 q0Var2 = gVar5.f49224a.f49234f;
                                            in.swiggy.android.feature.kycDownloader.a aVar2 = in.swiggy.android.feature.kycDownloader.a.f49216c;
                                            q0Var2.getClass();
                                            q0Var2.l(null, aVar2);
                                            q0Var2.l(null, in.swiggy.android.feature.kycDownloader.a.f49217d);
                                        }
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var4.t0(objU5);
                    }
                    in.swiggy.android.instamart_widgets.di.b.i(new y(oVar2, in.swiggy.android.dls.compose.superbutton.k.b, bVar, eVar, wVar2, rVar, buttonElevationConfig, string2, (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, (Function0) objU5, 1792), j2.a(nVar4, 1.0f), null, null, null, null, i0Var4, 0, 60);
                    i0Var4.s(true);
                    i0Var4.s(true);
                } else {
                    i0Var4.c0();
                }
                break;
            case 6:
                in.swiggy.android.food.services.a aVar = (in.swiggy.android.food.services.a) obj8;
                Function2 function18 = (Function2) obj7;
                HashMap map2 = (HashMap) obj6;
                in.swiggy.android.tejas.feature.listing.facets.model.n nVar5 = (in.swiggy.android.tejas.feature.listing.facets.model.n) obj;
                boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
                ((Boolean) obj4).getClass();
                if (!zBooleanValue2 && nVar5 != null) {
                    function18.invoke(nVar5, map2);
                }
                aVar.s();
                break;
            case 7:
                Function0 function19 = (Function0) obj8;
                in.swiggy.android.instamart_widgets.featuredproducts.m mVar6 = (in.swiggy.android.instamart_widgets.featuredproducts.m) obj7;
                HashMap map3 = (HashMap) obj6;
                String str13 = (String) obj;
                String str14 = (String) obj2;
                HashMap map4 = (HashMap) obj3;
                ArrayList arrayList2 = (ArrayList) obj4;
                str13.getClass();
                ArrayList arrayList3 = function19 != null ? (ArrayList) function19.invoke() : null;
                if (arrayList3 != null) {
                    if (arrayList2 != null) {
                        arrayList3.addAll(arrayList2);
                    }
                    arrayList = arrayList3;
                } else {
                    arrayList = arrayList2;
                }
                mVar6.f54572d.r(str13, str14, map4, arrayList, map3);
                break;
            default:
                String str15 = (String) obj8;
                String str16 = (String) obj7;
                in.swiggy.android.track.editreceiverdetails.handlers.a aVar2 = (in.swiggy.android.track.editreceiverdetails.handlers.a) obj6;
                ((Boolean) obj2).getClass();
                m mVar7 = (m) obj3;
                int iIntValue7 = ((Integer) obj4).intValue();
                ((v) obj).getClass();
                androidx.compose.runtime.i0 i0Var5 = (androidx.compose.runtime.i0) mVar7;
                if (i0Var5.Z(iIntValue7 & 1, (iIntValue7 & 129) != 128)) {
                    n nVar6 = n.b;
                    q qVarD10 = p.d(k.o(k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar6), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, 7), androidx.compose.ui.graphics.a0.f7009e, u0Var);
                    a0 a0VarA4 = z.a(dVar, androidx.compose.ui.b.n, i0Var5, 48);
                    int iHashCode10 = Long.hashCode(i0Var5.T);
                    androidx.compose.runtime.internal.k kVarM10 = i0Var5.m();
                    q qVarD11 = j.d(i0Var5, qVarD10);
                    g.N0.getClass();
                    Function0 function20 = androidx.compose.ui.node.f.b;
                    i0Var5.n0();
                    if (i0Var5.S) {
                        i0Var5.l(function20);
                    } else {
                        i0Var5.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var5, a0VarA4, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var5, kVarM10, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var5, Integer.valueOf(iHashCode10), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var5, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var5, qVarD11, androidx.compose.ui.node.f.f7794d);
                    if (str15 == null) {
                        str15 = "https://media-assets.swiggy.com/android/static-assets/images/edit_declined_illustation.png";
                    }
                    coil.compose.l.a(str15, "Error Illustration Image", p.d(n2.w(n2.s(nVar6, 70.0f), null, 1), androidx.compose.ui.graphics.a0.f7014j, u0Var), null, null, null, null, i0Var5, 432, 1016);
                    if (str16 == null) {
                        str16 = "Sorry! receiver name and phone number can be changed only one time.";
                    }
                    TextStyleV2 textStyleV5 = TextStyleV2.SUBHEADING1_NEUTRAL_BOLD;
                    x.g(str16, textStyleV5, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, k.o(k.m(52.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar6), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var5, 3504, 0, 8144);
                    q qVarO7 = k.o(n2.e(nVar6, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 34.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                    o oVar3 = new o(null);
                    ButtonElevationConfig buttonElevationConfig2 = ButtonElevationConfig.OFF;
                    boolean zI4 = i0Var5.i(aVar2);
                    Object objU6 = i0Var5.U();
                    if (zI4 || objU6 == obj5) {
                        objU6 = new in.swiggy.android.track.editreceiverdetails.ui.a(aVar2, i3);
                        i0Var5.t0(objU6);
                    }
                    in.swiggy.android.instamart_widgets.di.b.i(new y(oVar3, in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.a.f44472c, e.f44492a, w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, buttonElevationConfig2, "Okay", (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, (Function0) objU6, 1536), qVarO7, null, null, null, null, i0Var5, 48, 60);
                    TextColor textColor6 = TextColor.TEXT_COLOR_BUTTON_SECONDARY;
                    q qVarO8 = k.o(nVar6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                    boolean zI5 = i0Var5.i(aVar2);
                    Object objU7 = i0Var5.U();
                    if (zI5 || objU7 == obj5) {
                        objU7 = new in.swiggy.android.track.editreceiverdetails.ui.a(aVar2, 3);
                        i0Var5.t0(objU7);
                    }
                    x.g("Reach out to help", textStyleV5, textColor6, p.k(qVarO8, false, null, null, null, (Function0) objU7, 15), 0, null, 0, false, null, false, null, null, null, i0Var5, 438, 0, 8176);
                    i0Var5.s(true);
                } else {
                    i0Var5.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
