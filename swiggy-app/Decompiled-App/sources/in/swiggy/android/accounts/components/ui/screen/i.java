package in.swiggy.android.accounts.components.ui.screen;

import android.content.Context;
import android.os.Bundle;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.a1;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.w;
import androidx.compose.foundation.layout.y2;
import androidx.compose.foundation.layout.z;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.z2;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.f0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.c0;
import androidx.compose.ui.text.input.y;
import androidx.compose.ui.text.s0;
import coil.request.CachePolicy;
import com.facebook.internal.x;
import com.google.mlkit.common.MlKitException;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.search.result.l0;
import in.swiggy.android.compose.search.result.overlays.p0;
import in.swiggy.android.compose.search.result.overlays.r0;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.widget.grid.dish.first.compose.b0;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29533a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f29534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f29535d;

    public /* synthetic */ i(r0 r0Var, Function1 function1, Function0 function0) {
        this.f29533a = 2;
        this.f29534c = r0Var;
        this.f29535d = function1;
        this.b = function0;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean z;
        boolean z2;
        androidx.compose.ui.n nVar;
        int i2 = this.f29533a;
        androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
        w wVar = w.f3660a;
        androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        int i3 = 14;
        Object obj4 = this.f29535d;
        Object obj5 = this.f29534c;
        Object obj6 = this.b;
        switch (i2) {
            case 0:
                Function0 function0 = (Function0) obj6;
                Function0 function1 = (Function0) obj5;
                Function0 function2 = (Function0) obj4;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((a1) obj).getClass();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(1 & iIntValue, (iIntValue & 17) != 16)) {
                    x.g(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.by_tapping_in_accept), TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8184);
                    i0Var.j0(964226944);
                    v.b(function0, function1, function2, i0Var, 0);
                    i0Var.s(false);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                ArrayList arrayList = (ArrayList) obj6;
                AnalyticsData analyticsData = (AnalyticsData) obj5;
                androidx.camera.core.imagecapture.k kVar = (androidx.camera.core.imagecapture.k) obj4;
                String str = (String) obj;
                Function2 function3 = (Function2) obj2;
                Function0 function4 = (Function0) obj3;
                str.getClass();
                function3.getClass();
                function4.getClass();
                Iterator it = arrayList.iterator();
                int i4 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i4 = -1;
                    } else if (!Intrinsics.e(((in.swiggy.android.tejas.feature.listing.facets.model.d) it.next()).a().getId(), str)) {
                        i4++;
                    }
                }
                Integer numValueOf = i4 >= 0 ? Integer.valueOf(i4) : null;
                if (numValueOf != null) {
                    int iIntValue2 = numValueOf.intValue();
                    androidx.camera.core.imagecapture.k.z(analyticsData, kVar, (in.swiggy.android.tejas.feature.listing.facets.model.d) arrayList.get(iIntValue2), iIntValue2 + 1, false, function3, function4);
                }
                break;
            case 2:
                ((Integer) obj3).getClass();
                ((androidx.compose.animation.p) obj).getClass();
                p0.c((r0) obj5, (Function1) obj4, (Function0) obj6, null, (androidx.compose.runtime.m) obj2, 0);
                break;
            case 3:
                androidx.compose.ui.q qVar = (androidx.compose.ui.q) obj6;
                String str2 = (String) obj5;
                h1 h1Var = (h1) obj4;
                ((Integer) obj3).getClass();
                ((androidx.compose.animation.p) obj).getClass();
                i0 i0Var2 = (i0) ((androidx.compose.runtime.m) obj2);
                i0Var2.j0(-197510106);
                androidx.compose.ui.text.d dVar2 = new androidx.compose.ui.text.d();
                String strO = androidx.camera.camera2.internal.l.o(str2, "...Read More");
                dVar2.b(androidx.compose.ui.text.i.a(strO, new s0(com.google.android.gms.dynamite.f.b0(i0Var2).f(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534), new c0(3, 0L, null, 510)));
                b1 b1VarK = in.swiggy.android.composer.common.g.k(com.google.android.gms.dynamite.f.q0(i0Var2).q, i0Var2);
                long jF = com.google.android.gms.dynamite.f.b0(i0Var2).f();
                s0 s0Var = b1VarK.f8379a;
                dVar2.a(new s0(jF, s0Var.b, s0Var.f8634c, s0Var.f8635d, null, null, null, s0Var.f8639h, null, null, null, 0L, null, null, 65392), strO.length() - 9, strO.length());
                androidx.compose.ui.text.h hVarJ = dVar2.j();
                i0Var2.s(false);
                b1 b1VarK2 = in.swiggy.android.composer.common.g.k(com.google.android.gms.dynamite.f.q0(i0Var2).f44743l, i0Var2);
                boolean zG = i0Var2.g(str2);
                Object objU = i0Var2.U();
                if (zG || objU == w0Var) {
                    objU = new l0(i3, str2, h1Var);
                    i0Var2.t0(objU);
                }
                in.swiggy.android.restaurantlistingpage.repeatitems.e.b(hVarJ, qVar, b1VarK2, false, 0, 0, null, (Function1) objU, i0Var2, 0, 120);
                break;
            case 4:
                String str3 = (String) obj6;
                TextStyle textStyle = (TextStyle) obj5;
                TextColor textColor = (TextColor) obj4;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((j2) obj).getClass();
                i0 i0Var3 = (i0) mVar2;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    a0 a0VarA = z.a(dVar, androidx.compose.ui.b.f6890m, i0Var3, 0);
                    int iHashCode = Long.hashCode(i0Var3.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var3.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, nVar2);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function5 = androidx.compose.ui.node.f.b;
                    i0Var3.n0();
                    if (i0Var3.S) {
                        i0Var3.l(function5);
                    } else {
                        i0Var3.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var3, a0VarA, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var3, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var3, qVarD, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.ui.q qVarE = n2.e(nVar2, 1.0f);
                    i0Var3.j0(-1350250094);
                    i0Var3.s(false);
                    i0Var3.j0(1757561971);
                    i0Var3.j0(1043118094);
                    d0 d0Var = (d0) i0Var3.k(e0.f44707a);
                    i0Var3.s(false);
                    d0Var.getClass();
                    i0Var3.s(false);
                    i0Var3.j0(1757565139);
                    i0Var3.j0(1043118094);
                    com.swiggy.gandalf.widgets.v2.h.u(i0Var3, false, (d0) i0Var3.k(e0.f44707a), false);
                    x.f(str3, textStyle, textColor, androidx.compose.foundation.layout.k.o(qVarE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 5), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, i0Var3, 0, 976);
                    i0Var3.j0(-1349764107);
                    i0Var3.s(false);
                    i0Var3.s(true);
                } else {
                    i0Var3.c0();
                }
                break;
            case 5:
                String str4 = (String) obj5;
                ArrayList arrayList2 = (ArrayList) obj4;
                Bundle bundle = (Bundle) obj;
                Integer num = (Integer) obj2;
                num.getClass();
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                ((in.swiggy.android.feature.bottombar.l1bottombar.e) obj6).f47793d.c(str4, arrayList2, bundle != null ? kotlin.collections.p0.e(new Pair("BOTD_TRANSITION", bundle), new Pair(ComposeSessionReplayConstants.CSS.HEIGHT, num), new Pair("is_botd_flow", "true"), new Pair("is_fall_back_image", String.valueOf(zBooleanValue))) : kotlin.collections.p0.e(new Pair(ComposeSessionReplayConstants.CSS.HEIGHT, num), new Pair("is_botd_flow", "true"), new Pair("is_fall_back_image", String.valueOf(zBooleanValue))));
                break;
            case 6:
                in.swiggy.android.commonsFeature.floatingbubble.b bVar = (in.swiggy.android.commonsFeature.floatingbubble.b) obj6;
                androidx.compose.animation.core.b bVar2 = (androidx.compose.animation.core.b) obj5;
                androidx.compose.animation.core.b bVar3 = (androidx.compose.animation.core.b) obj4;
                ((Integer) obj3).getClass();
                ((androidx.compose.animation.p) obj).getClass();
                i0 i0Var4 = (i0) ((androidx.compose.runtime.m) obj2);
                boolean zI = i0Var4.i(bVar2);
                Object objU2 = i0Var4.U();
                if (zI || objU2 == w0Var) {
                    objU2 = new in.swiggy.android.composer.feature.landing.plan.benefittracker.a(bVar2, 4);
                    i0Var4.t0(objU2);
                }
                Function0 function6 = (Function0) objU2;
                boolean zI2 = i0Var4.i(bVar3);
                Object objU3 = i0Var4.U();
                if (zI2 || objU3 == w0Var) {
                    objU3 = new in.swiggy.android.composer.feature.landing.plan.benefittracker.a(bVar3, 4);
                    i0Var4.t0(objU3);
                }
                in.swiggy.android.feature.chatbubble.v2.ui.c.d(bVar, function6, (Function0) objU3, i0Var4, 0);
                break;
            case 7:
                in.swiggy.android.search.query.compose.r rVar = (in.swiggy.android.search.query.compose.r) obj6;
                boolean z3 = rVar.f63476c;
                h1 h1Var2 = (h1) obj5;
                h1 h1Var3 = (h1) obj4;
                Function2 function7 = (Function2) obj;
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                androidx.compose.ui.g gVar = androidx.compose.ui.b.f6881d;
                function7.getClass();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= ((i0) mVar3).i(function7) ? 4 : 2;
                }
                i0 i0Var5 = (i0) mVar3;
                if (i0Var5.Z(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    k0 k0Var = n2.f3607c;
                    z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode2 = Long.hashCode(i0Var5.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var5.m();
                    androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var5, k0Var);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function8 = androidx.compose.ui.node.f.b;
                    i0Var5.n0();
                    if (i0Var5.S) {
                        i0Var5.l(function8);
                    } else {
                        i0Var5.w0();
                    }
                    Function2 function9 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var5, z0VarD, function9);
                    Function2 function10 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var5, kVarM2, function10);
                    Integer numValueOf2 = Integer.valueOf(iHashCode2);
                    Function2 function11 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var5, numValueOf2, function11);
                    Function1 function12 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var5, function12);
                    Function2 function13 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var5, qVarD2, function13);
                    int i5 = iIntValue4;
                    if (((y) h1Var3.getValue()).f8540a.b.length() == 0) {
                        i0Var5.j0(243015672);
                        i0Var5.j0(1043118094);
                        z2 z2Var = e0.f44707a;
                        d0 d0Var2 = (d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var5, false, (d0) i0Var5.k(z2Var), 1043118094, z2Var);
                        i0Var5.s(false);
                        d0Var2.getClass();
                        androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(k0Var, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
                        Object objU4 = i0Var5.U();
                        if (objU4 == w0Var) {
                            objU4 = new in.swiggy.android.referral.c(9);
                            i0Var5.t0(objU4);
                        }
                        androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.semantics.r.a(qVarO, (Function1) objU4), "searchHintLayout");
                        z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
                        int iHashCode3 = Long.hashCode(i0Var5.T);
                        androidx.compose.runtime.internal.k kVarM3 = i0Var5.m();
                        androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var5, qVarJ);
                        i0Var5.n0();
                        if (i0Var5.S) {
                            i0Var5.l(function8);
                        } else {
                            i0Var5.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var5, z0VarD2, function9);
                        androidx.compose.runtime.j.r(i0Var5, kVarM3, function10);
                        androidx.activity.a.u(iHashCode3, i0Var5, function11, i0Var5, function12);
                        androidx.compose.runtime.j.r(i0Var5, qVarD3, function13);
                        z = false;
                        in.swiggy.android.search.query.compose.a.c(rVar.f63478e, i0Var5, 0);
                        i0Var5.s(true);
                    } else {
                        z = false;
                        i0Var5.j0(229183224);
                    }
                    i0Var5.s(z);
                    i0Var5.j0(1043118094);
                    d0 d0Var3 = (d0) i0Var5.k(e0.f44707a);
                    i0Var5.s(z);
                    d0Var3.getClass();
                    androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(k0Var, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 40.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
                    z0 z0VarD3 = androidx.compose.foundation.layout.r.d(gVar, z);
                    int iHashCode4 = Long.hashCode(i0Var5.T);
                    androidx.compose.runtime.internal.k kVarM4 = i0Var5.m();
                    androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var5, qVarO2);
                    i0Var5.n0();
                    if (i0Var5.S) {
                        i0Var5.l(function8);
                    } else {
                        i0Var5.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var5, z0VarD3, function9);
                    androidx.compose.runtime.j.r(i0Var5, kVarM4, function10);
                    androidx.activity.a.u(iHashCode4, i0Var5, function11, i0Var5, function12);
                    androidx.compose.runtime.j.r(i0Var5, qVarD4, function13);
                    function7.invoke(i0Var5, Integer.valueOf(i5 & 14));
                    i0Var5.s(true);
                    androidx.compose.ui.q qVarO3 = androidx.compose.foundation.layout.k.o(k0Var, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, z3 ? 48.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                    Unit unit = Unit.f87273a;
                    boolean zG2 = i0Var5.g(h1Var2);
                    Object objU5 = i0Var5.U();
                    if (zG2 || objU5 == w0Var) {
                        objU5 = new in.swiggy.android.search.query.compose.o(h1Var2);
                        i0Var5.t0(objU5);
                    }
                    androidx.compose.foundation.layout.r.a(f0.a(qVarO3, unit, (PointerInputEventHandler) objU5), i0Var5, 0);
                    if (z3) {
                        i0Var5.j0(245966593);
                        boolean zG3 = i0Var5.g(h1Var2);
                        Object objU6 = i0Var5.U();
                        if (zG3 || objU6 == w0Var) {
                            objU6 = new androidx.compose.foundation.lazy.o(28, h1Var2);
                            i0Var5.t0(objU6);
                        }
                        z2 = false;
                        in.swiggy.android.search.query.compose.a.a(0, i0Var5, wVar.a(nVar2, androidx.compose.ui.b.f6883f), (Function0) objU6);
                    } else {
                        z2 = false;
                        i0Var5.j0(229183224);
                    }
                    i0Var5.s(z2);
                    i0Var5.s(true);
                } else {
                    i0Var5.c0();
                }
                break;
            case 8:
                Context context = (Context) obj6;
                in.swiggy.android.widget.background.layout.compose.f fVar = (in.swiggy.android.widget.background.layout.compose.f) obj5;
                String str5 = (String) obj4;
                androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                yVar.getClass();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= ((i0) mVar4).g(yVar) ? 4 : 2;
                }
                i0 i0Var6 = (i0) mVar4;
                if (i0Var6.Z(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    z2 z2Var2 = i1.f8066h;
                    int iS = ((androidx.compose.ui.unit.d) i0Var6.k(z2Var2)).S(yVar.d());
                    int iS2 = ((androidx.compose.ui.unit.d) i0Var6.k(z2Var2)).S(yVar.c());
                    coil.request.i iVar = new coil.request.i(context);
                    iVar.f13340c = fVar.b.invoke(str5, Integer.valueOf(iS), Integer.valueOf(iS2));
                    iVar.j(iS, iS2);
                    CachePolicy cachePolicy = CachePolicy.ENABLED;
                    iVar.q = cachePolicy;
                    iVar.p = cachePolicy;
                    coil.compose.l.a(iVar.b(), null, n2.f3607c, null, null, androidx.compose.ui.layout.o.f7679a, null, i0Var6, 1573296, 952);
                } else {
                    i0Var6.c0();
                }
                break;
            case 9:
                androidx.compose.runtime.internal.f fVar2 = (androidx.compose.runtime.internal.f) obj6;
                in.swiggy.android.widget.im.cross.sell.compose.kit.d dVar3 = (in.swiggy.android.widget.im.cross.sell.compose.kit.d) obj5;
                in.swiggy.android.widget.compose.kit.y yVar2 = (in.swiggy.android.widget.compose.kit.y) obj4;
                ((Integer) obj3).getClass();
                ((androidx.compose.animation.p) obj).getClass();
                androidx.compose.ui.q qVarJ2 = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.k.o(n2.e(nVar2, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 7), "items_recycler_view");
                i0 i0Var7 = (i0) ((androidx.compose.runtime.m) obj2);
                Object objU7 = i0Var7.U();
                if (objU7 == w0Var) {
                    objU7 = new b0(15);
                    i0Var7.t0(objU7);
                }
                androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarJ2, false, (Function1) objU7);
                z0 z0VarD4 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode5 = Long.hashCode(i0Var7.T);
                androidx.compose.runtime.internal.k kVarM5 = i0Var7.m();
                androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var7, qVarB);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function14 = androidx.compose.ui.node.f.b;
                i0Var7.n0();
                if (i0Var7.S) {
                    i0Var7.l(function14);
                } else {
                    i0Var7.w0();
                }
                androidx.compose.runtime.j.r(i0Var7, z0VarD4, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var7, kVarM5, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var7, Integer.valueOf(iHashCode5), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var7, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var7, qVarD5, androidx.compose.ui.node.f.f7794d);
                fVar2.invoke(dVar3, yVar2, i0Var7, 0);
                i0Var7.s(true);
                break;
            case 10:
                Context context2 = (Context) obj6;
                String str6 = (String) obj5;
                String str7 = (String) obj4;
                androidx.compose.foundation.layout.y yVar3 = (androidx.compose.foundation.layout.y) obj;
                androidx.compose.runtime.m mVar5 = (androidx.compose.runtime.m) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                yVar3.getClass();
                if ((iIntValue6 & 6) == 0) {
                    iIntValue6 |= ((i0) mVar5).g(yVar3) ? 4 : 2;
                }
                i0 i0Var8 = (i0) mVar5;
                if (i0Var8.Z(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                    z2 z2Var3 = i1.f8066h;
                    int iS3 = ((androidx.compose.ui.unit.d) i0Var8.k(z2Var3)).S(yVar3.d());
                    int iS4 = ((androidx.compose.ui.unit.d) i0Var8.k(z2Var3)).S(yVar3.c());
                    coil.request.i iVar2 = new coil.request.i(context2);
                    iVar2.f13340c = in.swiggy.android.widget.compose.kit.r.a(iS3, iS4, 248, null, str6, false, false, false, false);
                    iVar2.c(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE);
                    iVar2.n = Boolean.TRUE;
                    CachePolicy cachePolicy2 = CachePolicy.ENABLED;
                    iVar2.q = cachePolicy2;
                    iVar2.p = cachePolicy2;
                    coil.compose.l.a(iVar2.b(), str7, n2.f3607c, null, null, androidx.compose.ui.layout.o.f7679a, null, i0Var8, 1573248, 952);
                } else {
                    i0Var8.c0();
                }
                break;
            case 11:
                in.swiggy.android.widget.paybill.generation.compose.p pVar = (in.swiggy.android.widget.paybill.generation.compose.p) obj6;
                in.swiggy.android.widget.compose.kit.y yVar4 = (in.swiggy.android.widget.compose.kit.y) obj5;
                ThemeColorMode themeColorMode = (ThemeColorMode) obj4;
                androidx.compose.foundation.layout.y yVar5 = (androidx.compose.foundation.layout.y) obj;
                androidx.compose.runtime.m mVar6 = (androidx.compose.runtime.m) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                yVar5.getClass();
                if ((iIntValue7 & 6) == 0) {
                    iIntValue7 |= ((i0) mVar6).g(yVar5) ? 4 : 2;
                }
                i0 i0Var9 = (i0) mVar6;
                if (i0Var9.Z(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                    float fD = yVar5.d();
                    WeakHashMap weakHashMap = y2.v;
                    float fD2 = androidx.compose.foundation.layout.z2.h(com.moengage.core.internal.utils.a.q(i0Var9).f3697f, i0Var9).d();
                    Float f2 = pVar.f76138m;
                    float fFloatValue = f2 != null ? f2.floatValue() * fD : pVar.f76137l;
                    androidx.compose.foundation.shape.f fVarD = androidx.compose.foundation.shape.g.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12);
                    androidx.compose.ui.unit.d dVar4 = (androidx.compose.ui.unit.d) i0Var9.k(i1.f8066h);
                    int iS5 = dVar4.S(fD);
                    int iS6 = dVar4.S(fFloatValue);
                    androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(n2.g(n2.e(nVar2, 1.0f), fFloatValue), fVarD);
                    androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6879a;
                    z0 z0VarD5 = androidx.compose.foundation.layout.r.d(gVar2, false);
                    int iHashCode6 = Long.hashCode(i0Var9.T);
                    androidx.compose.runtime.internal.k kVarM6 = i0Var9.m();
                    androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var9, qVarA);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function15 = androidx.compose.ui.node.f.b;
                    i0Var9.n0();
                    if (i0Var9.S) {
                        i0Var9.l(function15);
                    } else {
                        i0Var9.w0();
                    }
                    Function2 function16 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var9, z0VarD5, function16);
                    Function2 function17 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var9, kVarM6, function17);
                    Integer numValueOf3 = Integer.valueOf(iHashCode6);
                    Function2 function18 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var9, numValueOf3, function18);
                    Function1 function19 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var9, function19);
                    Function2 function20 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var9, qVarD6, function20);
                    String str8 = pVar.f76131f;
                    String str9 = (str8 == null || StringsKt.T(str8)) ? null : str8;
                    if (str9 == null) {
                        i0Var9.j0(-1834053380);
                    } else {
                        i0Var9.j0(-1834053379);
                        coil.compose.l.a(in.swiggy.android.widget.compose.kit.r.a(iS5, iS6, 32, BusinessLine.Dineout, str9, true, false, pVar.f76132g, pVar.f76133h), null, n2.f3607c, null, null, androidx.compose.ui.layout.o.f7679a, null, i0Var9, 1573296, 952);
                    }
                    i0Var9.s(false);
                    androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(n2.c(n2.e(wVar.a(nVar2, gVar2), 1.0f), 1.0f), pVar.n, fD2 + 8.0f, pVar.o, pVar.q);
                    a0 a0VarA2 = z.a(dVar, androidx.compose.ui.b.f6890m, i0Var9, 0);
                    int iHashCode7 = Long.hashCode(i0Var9.T);
                    androidx.compose.runtime.internal.k kVarM7 = i0Var9.m();
                    androidx.compose.ui.q qVarD7 = androidx.compose.ui.j.d(i0Var9, qVarN);
                    i0Var9.n0();
                    if (i0Var9.S) {
                        i0Var9.l(function15);
                    } else {
                        i0Var9.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var9, a0VarA2, function16);
                    androidx.compose.runtime.j.r(i0Var9, kVarM7, function17);
                    androidx.activity.a.u(iHashCode7, i0Var9, function18, i0Var9, function19);
                    androidx.compose.runtime.j.r(i0Var9, qVarD7, function20);
                    boolean zG4 = i0Var9.g(yVar4);
                    Object objU8 = i0Var9.U();
                    if (zG4 || objU8 == w0Var) {
                        objU8 = new in.swiggy.android.widget.menu.header.compose.e0(yVar4, 10);
                        i0Var9.t0(objU8);
                    }
                    in.swiggy.android.widget.clustercard.di.a.b((Function0) objU8, i0Var9, 6);
                    n1.a(i0Var9, new r1(1.0f, true));
                    DoTextInfoV2 doTextInfoV2 = pVar.f76130e;
                    DoTextInfoV2 doTextInfoV3 = (doTextInfoV2 == null || !doTextInfoV2.f79603d || StringsKt.T(doTextInfoV2.f79601a)) ? null : doTextInfoV2;
                    if (doTextInfoV3 == null) {
                        i0Var9.j0(1489372893);
                        i0Var9.s(false);
                        nVar = nVar2;
                    } else {
                        i0Var9.j0(1489372894);
                        nVar = nVar2;
                        androidx.compose.ui.q qVarE2 = n2.e(nVar, 0.55f);
                        String str10 = doTextInfoV3.f79601a;
                        TextStyleV2 textStyleV2 = doTextInfoV3.f79602c;
                        if (textStyleV2 == null) {
                            textStyleV2 = TextStyleV2.HEADER2_NEUTRAL_BOLD;
                        }
                        x.g(str10, textStyleV2, doTextInfoV3.b, qVarE2, 3, null, 2, false, null, false, null, null, null, i0Var9, 1600512, 0, 8096);
                        i0Var9.s(false);
                    }
                    in.swiggy.android.widget.clustercard.di.a.c(pVar, yVar4, themeColorMode, com.swiggy.gandalf.widgets.v2.h.l(nVar, 12.0f, i0Var9, nVar, 1.0f), i0Var9, 3072);
                    i0Var9.s(true);
                    i0Var9.s(true);
                } else {
                    i0Var9.c0();
                }
                break;
            case 12:
                Context context3 = (Context) obj6;
                String str11 = (String) obj5;
                BusinessLine businessLine = (BusinessLine) obj4;
                androidx.compose.foundation.layout.y yVar6 = (androidx.compose.foundation.layout.y) obj;
                androidx.compose.runtime.m mVar7 = (androidx.compose.runtime.m) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                yVar6.getClass();
                if ((iIntValue8 & 6) == 0) {
                    iIntValue8 |= ((i0) mVar7).g(yVar6) ? 4 : 2;
                }
                i0 i0Var10 = (i0) mVar7;
                if (i0Var10.Z(iIntValue8 & 1, (iIntValue8 & 19) != 18)) {
                    z2 z2Var4 = i1.f8066h;
                    int iS7 = ((androidx.compose.ui.unit.d) i0Var10.k(z2Var4)).S(yVar6.d());
                    int iS8 = ((androidx.compose.ui.unit.d) i0Var10.k(z2Var4)).S(yVar6.c());
                    coil.request.i iVar3 = new coil.request.i(context3);
                    iVar3.f13340c = in.swiggy.android.widget.compose.kit.r.a(iS7, iS8, 240, businessLine, str11, false, false, false, false);
                    iVar3.d(true);
                    coil.compose.l.a(iVar3.b(), null, n2.f3607c, null, null, androidx.compose.ui.layout.o.f7679a, null, i0Var10, 1573296, 952);
                } else {
                    i0Var10.c0();
                }
                break;
            default:
                kotlinx.coroutines.channels.b bVar4 = (kotlinx.coroutines.channels.b) obj5;
                kotlinx.coroutines.selects.e eVar = (kotlinx.coroutines.selects.e) obj4;
                if (obj6 != kotlinx.coroutines.channels.c.f87758l) {
                    coil3.svg.internal.a.n(bVar4.b, obj6, ((kotlinx.coroutines.selects.d) eVar).f88252a);
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ i(int i2, Object obj, Object obj2, Object obj3) {
        this.f29533a = i2;
        this.b = obj;
        this.f29534c = obj2;
        this.f29535d = obj3;
    }
}
