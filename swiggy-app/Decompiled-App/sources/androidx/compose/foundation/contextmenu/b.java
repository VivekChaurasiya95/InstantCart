package androidx.compose.foundation.contextmenu;

import androidx.compose.animation.core.RepeatMode;
import androidx.compose.animation.core.h0;
import androidx.compose.animation.core.u1;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.y;
import androidx.compose.foundation.layout.y2;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.layout.z2;
import androidx.compose.foundation.p;
import androidx.compose.material.p3;
import androidx.compose.material.r5;
import androidx.compose.material.s2;
import androidx.compose.material.s3;
import androidx.compose.material.s5;
import androidx.compose.material.t2;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.b1;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.layout.y0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.compose.screen.host.ComposeHostRoute;
import in.swiggy.android.compose.screen.host.kc;
import in.swiggy.android.compose.screen.host.le;
import in.swiggy.android.compose.screen.host.r0;
import in.swiggy.android.compose.screen.host.r1;
import in.swiggy.android.compose.screen.host.s7;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.feature.offers.newsortfilter.FilterBottomSheetDiscoveryFragment;
import in.swiggy.android.network.interceptors.v;
import java.util.HashMap;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2979a;

    public /* synthetic */ b(int i2) {
        this.f2979a = i2;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean z;
        int i2 = this.f2979a;
        u0 u0Var = i0.b;
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        n nVar = n.b;
        int i3 = 1;
        switch (i2) {
            case 0:
                d dVar = (d) obj;
                m mVar = (m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((androidx.compose.runtime.i0) mVar).g(dVar) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                    r.a(p.d(n2.g(n2.e(androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, h.f2997g, 1, nVar), 1.0f), h.f2996f), dVar.f2982c, u0Var), i0Var, 0);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 1:
                Function2 function2 = (Function2) obj;
                m mVar2 = (m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((androidx.compose.runtime.i0) mVar2).i(function2) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    function2.invoke(i0Var2, Integer.valueOf(iIntValue2 & 14));
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            case 2:
                ((Integer) obj3).getClass();
                ((androidx.compose.animation.p) obj).getClass();
                androidx.compose.material3.i.a(2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 438, a0.f7009e, 0L, (m) obj2, n2.o(nVar, 24.0f));
                return Unit.f87273a;
            case 3:
                ((Integer) obj3).getClass();
                ((androidx.compose.animation.p) obj).getClass();
                r.a(p.d(n2.f3607c, a0.c(0.6f, a0.b, 14), u0Var), (m) obj2, 6);
                return Unit.f87273a;
            case 4:
                m mVar3 = (m) obj2;
                ((Integer) obj3).getClass();
                ((androidx.compose.animation.p) obj).getClass();
                q qVarD = p.d(n2.f3607c, in.swiggy.android.widget.griddishfirst.view.di.a.n(mVar3, in.swiggy.android.address.a.white_50), u0Var);
                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar3;
                Object objU = i0Var3.U();
                if (objU == w0Var) {
                    objU = new com.swiggy.sand.badges.v1.a(17);
                    i0Var3.t0(objU);
                }
                r.a(v.v(qVarD, (Function0) objU), i0Var3, 0);
                return Unit.f87273a;
            case 5:
                m mVar4 = (m) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((androidx.compose.foundation.layout.v) obj).getClass();
                androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar4;
                if (i0Var4.Z(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    in.swiggy.android.dls.icon.compose.b bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_home_outlined_16dp);
                    Object objU2 = i0Var4.U();
                    if (objU2 == w0Var) {
                        objU2 = new com.swiggy.sand.badges.v1.a(28);
                        i0Var4.t0(objU2);
                    }
                    in.swiggy.android.instamart_widgets.di.b.b("Home Looooooooooooooooooooong", "Gurgaon, Sector 63\nHaryana", true, "10.5km", bVar, true, 16.0f, 16.0f, (Function0) objU2, 1, null, null, null, null, null, i0Var4, 920325558, 0, 31744);
                } else {
                    i0Var4.c0();
                }
                return Unit.f87273a;
            case 6:
                m mVar5 = (m) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((androidx.compose.foundation.layout.v) obj).getClass();
                androidx.compose.runtime.i0 i0Var5 = (androidx.compose.runtime.i0) mVar5;
                if (i0Var5.Z(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    in.swiggy.android.dls.icon.compose.b bVar2 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_home_outlined_16dp);
                    in.swiggy.address.searchLocation.sources.data.a aVar = new in.swiggy.address.searchLocation.sources.data.a(7);
                    Object objU3 = i0Var5.U();
                    if (objU3 == w0Var) {
                        objU3 = new com.swiggy.sand.badges.v1.a(29);
                        i0Var5.t0(objU3);
                    }
                    in.swiggy.android.instamart_widgets.di.b.b("Home", "Gurgaon, Sector 63", true, "10.5km", bVar2, true, 16.0f, 12.0f, (Function0) objU3, 3, aVar, null, null, null, null, i0Var5, 920325558, 6, 30720);
                } else {
                    i0Var5.c0();
                }
                return Unit.f87273a;
            case 7:
                m mVar6 = (m) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((androidx.compose.foundation.layout.v) obj).getClass();
                androidx.compose.runtime.i0 i0Var6 = (androidx.compose.runtime.i0) mVar6;
                if (i0Var6.Z(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    in.swiggy.android.dls.icon.compose.b bVar3 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_home_outlined_16dp);
                    Object objU4 = i0Var6.U();
                    if (objU4 == w0Var) {
                        objU4 = new in.swiggy.address.searchLocation.ui.addressComponent.e(0);
                        i0Var6.t0(objU4);
                    }
                    in.swiggy.android.instamart_widgets.di.b.b("Home", "Gurgaon, Sector 63", true, "10.5km", bVar3, false, 20.0f, 12.0f, (Function0) objU4, 3, null, null, null, null, null, i0Var6, 920325558, 0, 31744);
                } else {
                    i0Var6.c0();
                }
                return Unit.f87273a;
            case 8:
                in.swiggy.android.dls.compose.textview.a aVar2 = (in.swiggy.android.dls.compose.textview.a) obj;
                m mVar7 = (m) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                aVar2.getClass();
                if ((iIntValue6 & 6) == 0) {
                    iIntValue6 |= (iIntValue6 & 8) == 0 ? ((androidx.compose.runtime.i0) mVar7).g(aVar2) : ((androidx.compose.runtime.i0) mVar7).i(aVar2) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var7 = (androidx.compose.runtime.i0) mVar7;
                if (i0Var7.Z(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                    aVar2.f44532a.c("You can update order address only once.");
                    aVar2.a(TextStyleV2.BODY1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_MED_EMPHASIS, 29, 38, i0Var7, 32822 | ((iIntValue6 << 12) & 57344));
                } else {
                    i0Var7.c0();
                }
                return Unit.f87273a;
            case 9:
                m mVar8 = (m) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((androidx.compose.foundation.lazy.d) obj).getClass();
                androidx.compose.runtime.i0 i0Var8 = (androidx.compose.runtime.i0) mVar8;
                if (i0Var8.Z(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    in.swiggy.address.ui.editaddressV2.n.f(null, i0Var8, 0);
                } else {
                    i0Var8.c0();
                }
                return Unit.f87273a;
            case 10:
                b1 b1Var = (b1) obj;
                y0 y0Var = (y0) obj2;
                b1Var.getClass();
                y0Var.getClass();
                t1 t1VarR = y0Var.R(((androidx.compose.ui.unit.b) obj3).f8722a);
                return b1Var.c0(t1VarR.f7711a, 0, p0.c(), new s2(b1Var.S(2.5945f), 2, t1VarR));
            case 11:
                ((in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.b) obj).getClass();
                return Unit.f87273a;
            case 12:
                ((in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.b) obj).getClass();
                return Unit.f87273a;
            case 13:
                ((in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.b) obj).getClass();
                return Unit.f87273a;
            case 14:
                m mVar9 = (m) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((androidx.compose.foundation.lazy.d) obj).getClass();
                androidx.compose.runtime.i0 i0Var9 = (androidx.compose.runtime.i0) mVar9;
                if (i0Var9.Z(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    q qVarK = androidx.compose.foundation.layout.k.k(n2.e(nVar, 1.0f), 16.0f);
                    z0 z0VarD = r.d(androidx.compose.ui.b.f6882e, false);
                    int iHashCode = Long.hashCode(i0Var9.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var9.m();
                    q qVarD2 = androidx.compose.ui.j.d(i0Var9, qVarK);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var9.n0();
                    if (i0Var9.S) {
                        i0Var9.l(function0);
                    } else {
                        i0Var9.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var9, z0VarD, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var9, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var9, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var9, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var9, qVarD2, androidx.compose.ui.node.f.f7794d);
                    i0Var9.j0(468356887);
                    w wVar = (w) i0Var9.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var9.s(false);
                    t2.a(n2.o(nVar, 24.0f), wVar.I(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0L, 0, i0Var9, 6, 28);
                    i0Var9.s(true);
                } else {
                    i0Var9.c0();
                }
                return Unit.f87273a;
            case 15:
                androidx.navigation3.runtime.g gVar = (androidx.navigation3.runtime.g) obj;
                m mVar10 = (m) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                gVar.getClass();
                if ((iIntValue9 & 6) == 0) {
                    iIntValue9 |= ((androidx.compose.runtime.i0) mVar10).g(gVar) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var10 = (androidx.compose.runtime.i0) mVar10;
                if (i0Var10.Z(iIntValue9 & 1, (iIntValue9 & 19) != 18)) {
                    androidx.compose.runtime.j.a(s7.f35564a.a(Boolean.FALSE), androidx.compose.runtime.internal.g.d(-806032386, new r0(gVar, 0), i0Var10), i0Var10, 56);
                } else {
                    i0Var10.c0();
                }
                return Unit.f87273a;
            case 16:
                ((Integer) obj3).intValue();
                ((ComposeHostRoute) obj).getClass();
                return Unit.f87273a;
            case 17:
                y yVar = (y) obj;
                m mVar11 = (m) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                yVar.getClass();
                if ((iIntValue10 & 6) == 0) {
                    iIntValue10 |= ((androidx.compose.runtime.i0) mVar11).g(yVar) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var11 = (androidx.compose.runtime.i0) mVar11;
                if (i0Var11.Z(iIntValue10 & 1, (iIntValue10 & 19) != 18)) {
                    float fV0 = ((androidx.compose.ui.unit.d) i0Var11.k(i1.f8066h)).v0(yVar.d());
                    if (fV0 < 1.0f) {
                        fV0 = 1.0f;
                    }
                    h0 h0VarB = u1.b(u1.h("home_loading_shimmer", i0Var11, 0), -fV0, fV0 * 2.0f, androidx.compose.animation.core.c.d(4, 0L, androidx.compose.animation.core.c.i(2000, 0, androidx.compose.animation.core.a0.f2464d, 2), RepeatMode.Restart), "home_loading_shimmer_offset", i0Var11, 28680, 0);
                    long jC = i0.c(4293520626L);
                    m0 m0Var = new m0(0, (((long) Float.floatToRawIntBits(((Number) h0VarB.getValue()).floatValue())) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), (((long) Float.floatToRawIntBits(((Number) h0VarB.getValue()).floatValue() + fV0)) << 32) | (((long) Float.floatToRawIntBits(fV0 * 0.27f)) & 4294967295L), null, kotlin.collections.a0.j(new a0(a0.c(0.4f, jC, 14)), new a0(jC), new a0(a0.c(0.4f, jC, 14))));
                    float f2 = ((androidx.compose.ui.unit.g) com.swiggy.gandalf.widgets.v2.h.n(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.unit.g(yVar.d() - 32.0f))).f8729a;
                    float f3 = 0.342f * f2;
                    WeakHashMap weakHashMap = y2.v;
                    float f4 = ((androidx.compose.ui.unit.g) com.swiggy.gandalf.widgets.v2.h.n(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.unit.g(((yVar.c() - z2.h(com.moengage.core.internal.utils.a.q(i0Var11).f3697f, i0Var11).d()) - kotlin.jvm.internal.m.j(i0Var11, in.swiggy.android.commonsui.ui.g.action_bar_size)) - kotlin.jvm.internal.m.j(i0Var11, in.swiggy.android.commonsui.ui.g.bottom_bar_height)))).f8729a - ((f3 * 2.0f) + 120.0f);
                    boolean z2 = androidx.compose.ui.unit.g.b(f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) > 0;
                    boolean z3 = androidx.compose.ui.unit.g.b(f4 - 96.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) > 0;
                    int iD = ((int) ((yVar.d() - 16.0f) / 92.0f)) + 1;
                    if (iD < 1) {
                        iD = 1;
                    }
                    float f5 = ((androidx.compose.ui.unit.g) com.swiggy.gandalf.widgets.v2.h.n(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.unit.g(yVar.d() - 64.0f))).f8729a;
                    float f6 = f5 / 1.952f;
                    q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                    androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var11, 0);
                    int iHashCode2 = Long.hashCode(i0Var11.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var11.m();
                    q qVarD3 = androidx.compose.ui.j.d(i0Var11, qVarO);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function1 = androidx.compose.ui.node.f.b;
                    i0Var11.n0();
                    if (i0Var11.S) {
                        i0Var11.l(function1);
                    } else {
                        i0Var11.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var11, a0VarA, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var11, kVarM2, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var11, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var11, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var11, qVarD3, androidx.compose.ui.node.f.f7794d);
                    kc.j(m0Var, n2.g(n2.s(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), f2), f3), i0Var11, 0);
                    n1.a(i0Var11, n2.g(nVar, 16.0f));
                    kc.j(m0Var, n2.g(n2.s(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), f2), f3), i0Var11, 0);
                    n1.a(i0Var11, n2.g(nVar, 16.0f));
                    kc.j(m0Var, n2.g(n2.s(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), f2), 80.0f), i0Var11, 0);
                    n1.a(i0Var11, n2.g(nVar, 32.0f));
                    if (z2) {
                        i0Var11.j0(385078650);
                        z = false;
                        kc.j(m0Var, n2.g(n2.s(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), f2 / 2.0f), 30.0f), i0Var11, 0);
                        n1.a(i0Var11, n2.g(nVar, 20.0f));
                        kc.c(m0Var, iD, null, i0Var11, 0);
                        com.swiggy.gandalf.widgets.v2.h.D(nVar, 32.0f, i0Var11, false);
                    } else {
                        z = false;
                        i0Var11.j0(380708487);
                        i0Var11.s(false);
                    }
                    if (z3) {
                        i0Var11.j0(385662876);
                        kc.b(m0Var, f5, f6, null, i0Var11, 3072);
                    } else {
                        i0Var11.j0(380708487);
                    }
                    i0Var11.s(z);
                    i0Var11.s(true);
                } else {
                    i0Var11.c0();
                }
                return Unit.f87273a;
            case 18:
                q qVar = (q) obj;
                ((Integer) obj3).getClass();
                qVar.getClass();
                androidx.compose.runtime.i0 i0Var12 = (androidx.compose.runtime.i0) ((m) obj2);
                i0Var12.j0(-28954434);
                Object objU5 = i0Var12.U();
                if (objU5 == w0Var) {
                    objU5 = new r1(14);
                    i0Var12.t0(objU5);
                }
                q qVarC = in.swiggy.android.widget.compose.kit.e.c(qVar, (Function0) objU5);
                i0Var12.s(false);
                return qVarC;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                q qVar2 = (q) obj;
                ((Integer) obj3).getClass();
                qVar2.getClass();
                androidx.compose.runtime.i0 i0Var13 = (androidx.compose.runtime.i0) ((m) obj2);
                i0Var13.j0(213822477);
                q qVarA = androidx.compose.ui.draw.n.a(qVar2, androidx.compose.foundation.shape.g.b(15.0f));
                Object objU6 = i0Var13.U();
                if (objU6 == w0Var) {
                    objU6 = new le(8);
                    i0Var13.t0(objU6);
                }
                q qVarF = p.f(androidx.compose.ui.draw.h.b(qVarA, (Function1) objU6), 2.0f, i0.c(4294007875L), androidx.compose.foundation.shape.g.b(15.0f));
                i0Var13.s(false);
                return qVarF;
            case 20:
                m mVar12 = (m) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ((androidx.compose.foundation.layout.v) obj).getClass();
                androidx.compose.runtime.i0 i0Var14 = (androidx.compose.runtime.i0) mVar12;
                if (!i0Var14.Z(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                    i0Var14.c0();
                }
                return Unit.f87273a;
            case 21:
                m mVar13 = (m) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((androidx.compose.foundation.layout.v) obj).getClass();
                androidx.compose.runtime.i0 i0Var15 = (androidx.compose.runtime.i0) mVar13;
                if (!i0Var15.Z(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                    i0Var15.c0();
                }
                return Unit.f87273a;
            case 22:
                m mVar14 = (m) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                ((j2) obj).getClass();
                androidx.compose.runtime.i0 i0Var16 = (androidx.compose.runtime.i0) mVar14;
                if (i0Var16.Z(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                    in.swiggy.android.commons.utils.c.p(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var16, in.swiggy.android.composer.d.delivery_instruction_save_close), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, ((r5) i0Var16.k(s5.b)).f5934k, false, i0Var16, 0, 0, 196606);
                } else {
                    i0Var16.c0();
                }
                return Unit.f87273a;
            case 23:
                p3 p3Var = (p3) obj;
                m mVar15 = (m) obj2;
                ((Integer) obj3).getClass();
                p3Var.getClass();
                androidx.compose.material.l.g(null, null, null, 0L, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.runtime.internal.g.d(-1216003550, new s3(p3Var, i3), mVar15), mVar15, 12582912, 127);
                return Unit.f87273a;
            case 24:
                m mVar16 = (m) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                ((androidx.compose.foundation.lazy.d) obj).getClass();
                androidx.compose.runtime.i0 i0Var17 = (androidx.compose.runtime.i0) mVar16;
                if (i0Var17.Z(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                    in.swiggy.android.composer.feature.referral.ui.c.p(null, 0, 0L, i0Var17, 0, 7);
                } else {
                    i0Var17.c0();
                }
                return Unit.f87273a;
            case 25:
                m mVar17 = (m) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                ((j2) obj).getClass();
                androidx.compose.runtime.i0 i0Var18 = (androidx.compose.runtime.i0) mVar17;
                if (i0Var18.Z(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                    in.swiggy.android.dls.icon.compose.b bVar4 = in.swiggy.android.accounts.utils.b.b;
                    if (bVar4 == null) {
                        bVar4 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_close_12dp);
                        in.swiggy.android.accounts.utils.b.b = bVar4;
                    }
                    in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar4, "Close Icon", null, null, false, i0Var18, 48, 28);
                } else {
                    i0Var18.c0();
                }
                return Unit.f87273a;
            case 26:
                m mVar18 = (m) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                ((androidx.compose.foundation.lazy.d) obj).getClass();
                androidx.compose.runtime.i0 i0Var19 = (androidx.compose.runtime.i0) mVar18;
                if (i0Var19.Z(1 & iIntValue16, (iIntValue16 & 17) != 16)) {
                    i0Var19.j0(1043118094);
                    n1.a(i0Var19, com.swiggy.gandalf.widgets.v2.h.k(i0Var19, false, (d0) i0Var19.k(e0.f44707a), nVar, 16.0f));
                } else {
                    i0Var19.c0();
                }
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                int i4 = FilterBottomSheetDiscoveryFragment.y1;
                ((HashMap) obj2).getClass();
                return Unit.f87273a;
            case 28:
                in.swiggy.android.widget.instamart.tooltip.compose.kit.d dVar2 = (in.swiggy.android.widget.instamart.tooltip.compose.kit.d) obj;
                int iIntValue17 = ((Integer) obj3).intValue();
                dVar2.getClass();
                in.swiggy.android.widget.instamart.tooltip.compose.b.b(dVar2, null, (m) obj2, iIntValue17 & 14);
                return Unit.f87273a;
            default:
                m mVar19 = (m) obj2;
                int iIntValue18 = ((Integer) obj3).intValue();
                ((androidx.compose.foundation.lazy.grid.j) obj).getClass();
                androidx.compose.runtime.i0 i0Var20 = (androidx.compose.runtime.i0) mVar19;
                if (i0Var20.Z(iIntValue18 & 1, (iIntValue18 & 17) != 16)) {
                    in.swiggy.android.instamart.discovery.landing.compose.screen.d0.c(n2.e(nVar, 1.0f), i0Var20, 6);
                } else {
                    i0Var20.c0();
                }
                return Unit.f87273a;
        }
    }
}
