package androidx.compose.animation.graphics.res;

import android.content.Context;
import androidx.appcompat.widget.a1;
import androidx.compose.animation.h;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.v;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.vector.h0;
import androidx.compose.ui.graphics.vector.m0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.g;
import androidx.compose.ui.q;
import androidx.compose.ui.text.font.t;
import com.airbnb.lottie.d0;
import com.airbnb.lottie.z;
import com.facebook.appevents.j;
import com.facebook.internal.x;
import defpackage.w;
import in.swiggy.address.v5.ui.i;
import in.swiggy.address.v5.ui.l;
import in.swiggy.address.v5.ui.p;
import in.swiggy.android.composer.common.s;
import in.swiggy.android.dls.compose.tooltip.ArrowDirection;
import in.swiggy.android.dls.compose.tooltip.ArrowPosition;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.searchutils.SRPSourceScreen;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2728a;

    public /* synthetic */ e(int i2) {
        this.f2728a = i2;
    }

    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        String str;
        final int i2 = 1;
        final int i3 = 0;
        switch (this.f2728a) {
            case 0:
                m0.a((h0) obj, (Map) obj2, (m) obj3, ((Integer) obj4).intValue() & 126);
                return Unit.f87273a;
            case 1:
                l lVar = (l) obj2;
                m mVar = (m) obj3;
                ((Integer) obj4).getClass();
                ((h) obj).getClass();
                lVar.getClass();
                boolean z = lVar instanceof in.swiggy.address.v5.ui.h;
                n nVar = n.b;
                if (z) {
                    i0 i0Var = (i0) mVar;
                    i0Var.j0(848449032);
                    com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                    q qVarE = n2.e(com.swiggy.gandalf.widgets.v2.h.j(i0Var, k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2), 1.0f);
                    ArrowPosition arrowPosition = ArrowPosition.START;
                    ArrowDirection arrowDirection = ArrowDirection.NORTH;
                    long jY = com.google.android.gms.dynamite.f.b0(i0Var).Y();
                    long jB = j.b(8.0f, 12.0f);
                    com.google.android.gms.dynamite.f.c0(i0Var).getClass();
                    q qVarS = in.swiggy.android.nux.fragments.b.s(qVarE, arrowPosition, arrowDirection, jB, jY, 8.0f);
                    z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    q qVarD = androidx.compose.ui.j.d(i0Var, qVarS);
                    g.N0.getClass();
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
                    x.g(in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.android.address.f.distance_nudge, new Object[]{((in.swiggy.address.v5.ui.h) lVar).f29055a}, i0Var), TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.COLOR_HIGHLIGHT, k.k(nVar, 8.0f), 0, null, 0, false, null, false, null, null, null, i0Var, 3504, 0, 8176);
                    i0Var.s(true);
                    i0Var.s(false);
                } else if (lVar.equals(p.f29201a)) {
                    i0 i0Var2 = (i0) mVar;
                    i0Var2.j0(849592312);
                    com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
                    q qVarE2 = n2.e(com.swiggy.gandalf.widgets.v2.h.j(i0Var2, k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2), 1.0f);
                    com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
                    q qVarO = k.o(qVarE2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 7);
                    ArrowPosition arrowPosition2 = ArrowPosition.START;
                    ArrowDirection arrowDirection2 = ArrowDirection.NORTH;
                    long jF1 = com.google.android.gms.dynamite.f.b0(i0Var2).F1();
                    long jB2 = j.b(8.0f, 12.0f);
                    com.google.android.gms.dynamite.f.c0(i0Var2).getClass();
                    q qVarR = in.swiggy.android.nux.fragments.b.r(qVarO, arrowPosition2, arrowDirection2, true, jB2, jF1, 12.0f, 12.0f);
                    i2 i2VarA = g2.a(k.f3586a, androidx.compose.ui.b.f6888k, i0Var2, 48);
                    int iHashCode2 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                    q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarR);
                    g.N0.getClass();
                    Function0 function1 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function1);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, i2VarA, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var2, kVarM2, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var2, qVarD2, androidx.compose.ui.node.f.f7794d);
                    x.g(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.address.f.zoom_nudge), TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.COLOR_NEGATIVE, a1.h(1.0f, k.o(nVar, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), true), 0, null, 0, false, null, false, null, null, null, i0Var2, 432, 0, 8176);
                    ThemeType themeType = (ThemeType) i0Var2.k(s.f37745a);
                    themeType.getClass();
                    int i4 = in.swiggy.address.v5.utils.c.f29211a[themeType.ordinal()];
                    if (i4 != 1) {
                        str = i4 != 2 ? "android/static-assets/hcms/address/zoom_in_nudge.lottie" : "Toing/Lotties/pin_point_map.json";
                    } else {
                        str = "Zoom.json";
                    }
                    com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(str), null, i0Var2, 0, 62);
                    com.airbnb.lottie.compose.f fVarA = com.airbnb.lottie.compose.b.a(lVarG.getValue(), true, false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Integer.MAX_VALUE, i0Var2, 956);
                    q qVarO2 = n2.o(k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 12.0f, 8.0f, 1), 50.0f);
                    com.airbnb.lottie.j value = lVarG.getValue();
                    boolean zG = i0Var2.g(fVarA);
                    Object objU = i0Var2.U();
                    if (zG || objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.address.ui.editaddressV2.a(fVarA, 1);
                        i0Var2.t0(objU);
                    }
                    com.airbnb.lottie.compose.c.c(value, (Function0) objU, qVarO2, false, false, false, false, null, false, null, null, null, false, false, null, null, false, i0Var2, 0, 0, 131064);
                    i0Var2.s(true);
                    i0Var2.s(false);
                } else {
                    if (!lVar.equals(i.f29056a)) {
                        throw w.y(-1635197883, (i0) mVar, false);
                    }
                    i0 i0Var3 = (i0) mVar;
                    i0Var3.j0(851757569);
                    i0Var3.s(false);
                }
                return Unit.f87273a;
            case 2:
                ((HashMap) obj).getClass();
                ((in.swiggy.android.tejas.feature.home.model.primaryfilter.a) obj2).getClass();
                ((in.swiggy.android.tejas.feature.home.model.primaryfilter.e) obj3).getClass();
                return Unit.f87273a;
            case 3:
                String str2 = (String) obj2;
                int iIntValue = ((Integer) obj4).intValue();
                ((h) obj).getClass();
                str2.getClass();
                x.g(str2, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, null, 1, null, 0, false, null, false, null, null, null, (m) obj3, ((iIntValue >> 3) & 14) | 25008, 0, 8168);
                return Unit.f87273a;
            case 4:
                ((Boolean) obj2).booleanValue();
                m mVar2 = (m) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                ((v) obj).getClass();
                i0 i0Var4 = (i0) mVar2;
                if (i0Var4.Z(iIntValue2 & 1, (iIntValue2 & 129) != 128)) {
                    org.slf4j.helpers.g.g(null, i0Var4, 0, 1);
                } else {
                    i0Var4.c0();
                }
                return Unit.f87273a;
            case 5:
                q qVar = (q) obj2;
                m mVar3 = (m) obj3;
                int iIntValue3 = ((Integer) obj4).intValue();
                ((v) obj).getClass();
                qVar.getClass();
                if ((iIntValue3 & 48) == 0) {
                    iIntValue3 |= ((i0) mVar3).g(qVar) ? 32 : 16;
                }
                i0 i0Var5 = (i0) mVar3;
                if (i0Var5.Z(iIntValue3 & 1, (iIntValue3 & 145) != 144)) {
                    r.a(n2.o(qVar, 1.0f), i0Var5, 0);
                } else {
                    i0Var5.c0();
                }
                return Unit.f87273a;
            case 6:
                ((HashMap) obj).getClass();
                ((in.swiggy.android.tejas.feature.home.model.primaryfilter.a) obj2).getClass();
                ((in.swiggy.android.tejas.feature.home.model.primaryfilter.e) obj3).getClass();
                return Unit.f87273a;
            case 7:
                int iIntValue4 = ((Integer) obj2).intValue();
                m mVar4 = (m) obj3;
                ((Integer) obj4).getClass();
                ((h) obj).getClass();
                in.swiggy.android.commons.utils.c.p(String.valueOf(iIntValue4), k.m(4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n.b), a0.f7009e, com.google.android.gms.dynamite.f.o0(11), t.f8458l, 0L, null, 0L, 0, false, 0, 0, null, com.google.android.gms.dynamite.f.r0(mVar4).w, false, mVar4, 200112, 0, 196560);
                return Unit.f87273a;
            case 8:
                ((String) obj).getClass();
                return Unit.f87273a;
            case 9:
                ((in.swiggy.android.tejas.feature.search.suggestions.model.b) obj).getClass();
                ((String) obj2).getClass();
                ((SRPSourceScreen) obj4).getClass();
                return Unit.f87273a;
            case 10:
                ((String) obj).getClass();
                return Unit.f87273a;
            case 11:
                ((String) obj).getClass();
                return Unit.f87273a;
            case 12:
                in.swiggy.android.search.query.compose.p pVar = (in.swiggy.android.search.query.compose.p) obj2;
                ((Integer) obj4).intValue();
                ((h) obj).getClass();
                pVar.getClass();
                in.swiggy.android.search.query.compose.a.d(pVar.f63470a, (m) obj3, 0);
                return Unit.f87273a;
            case 13:
                Context context = (Context) obj;
                String str3 = (String) obj2;
                final Function1 function2 = (Function1) obj3;
                final Function1 function3 = (Function1) obj4;
                context.getClass();
                str3.getClass();
                function2.getClass();
                function3.getClass();
                d0 d0VarK = com.airbnb.lottie.n.k(context, str3);
                d0VarK.b(new z() { // from class: in.swiggy.android.widget.instamart.item.component.t0
                    @Override // com.airbnb.lottie.z
                    public final void onResult(Object obj5) {
                        int i5 = i3;
                        Function1 function4 = function2;
                        switch (i5) {
                            case 0:
                                function4.invoke((com.airbnb.lottie.j) obj5);
                                break;
                            default:
                                function4.invoke((Throwable) obj5);
                                break;
                        }
                    }
                });
                d0VarK.a(new z() { // from class: in.swiggy.android.widget.instamart.item.component.t0
                    @Override // com.airbnb.lottie.z
                    public final void onResult(Object obj5) {
                        int i5 = i2;
                        Function1 function4 = function3;
                        switch (i5) {
                            case 0:
                                function4.invoke((com.airbnb.lottie.j) obj5);
                                break;
                            default:
                                function4.invoke((Throwable) obj5);
                                break;
                        }
                    }
                });
                return Unit.f87273a;
            case 14:
                ((Integer) obj4).intValue();
                ((IMProductWithAnalytics) obj).getClass();
                ((List) obj3).getClass();
                return Unit.f87273a;
            case 15:
                ((Integer) obj4).intValue();
                ((IMProductWithAnalytics) obj).getClass();
                ((List) obj3).getClass();
                return Unit.f87273a;
            case 16:
                ((Integer) obj4).intValue();
                ((IMProductWithAnalytics) obj).getClass();
                ((List) obj3).getClass();
                return Unit.f87273a;
            default:
                ((Integer) obj4).intValue();
                ((IMProductWithAnalytics) obj).getClass();
                ((List) obj3).getClass();
                return Unit.f87273a;
        }
    }
}
