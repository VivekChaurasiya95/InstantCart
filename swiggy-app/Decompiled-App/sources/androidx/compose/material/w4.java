package androidx.compose.material;

import androidx.compose.foundation.layout.IntrinsicSize;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class w4 implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6052a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f6054d;

    public /* synthetic */ w4(Object obj, boolean z, Object obj2, int i2) {
        this.f6052a = i2;
        this.f6053c = obj;
        this.b = z;
        this.f6054d = obj2;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        in.swiggy.android.dls.compose.textview.a aVar;
        String upperCase;
        int i2 = this.f6052a;
        androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        int i3 = 32822;
        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
        boolean z = this.b;
        boolean z2 = true;
        Object obj4 = this.f6054d;
        Object obj5 = this.f6053c;
        switch (i2) {
            case 0:
                ((Integer) obj3).getClass();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj2);
                i0Var.j0(1398930845);
                androidx.compose.foundation.c0 c0Var = (androidx.compose.foundation.c0) f0.p(this.b, false, (androidx.compose.foundation.interaction.l) obj5, (r0) obj4, 2.0f, 1.0f, i0Var, 0).getValue();
                androidx.compose.ui.q qVarC = androidx.compose.ui.draw.h.c(nVar, new androidx.compose.animation.core.o1(c0Var.f2969a, c0Var, 3));
                i0Var.s(false);
                return qVarC;
            case 1:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj2;
                ((Integer) obj3).getClass();
                ((androidx.compose.animation.p) obj).getClass();
                kotlin.jvm.internal.u.b(androidx.compose.foundation.p.d(androidx.compose.foundation.layout.n2.e(nVar, 1.0f), androidx.compose.ui.graphics.a0.f7009e, androidx.compose.ui.graphics.i0.b), null, 0L, 0L, null, 4.0f, androidx.compose.runtime.internal.g.d(-994413461, new androidx.compose.foundation.l((String) obj5, z, (in.swiggy.address.requestAddress.actionHandler.a) obj4, z2 ? 1 : 0), mVar), mVar, 1769478, 30);
                return Unit.f87273a;
            case 2:
                String str = (String) obj5;
                androidx.compose.ui.graphics.b0 b0Var = (androidx.compose.ui.graphics.b0) obj4;
                androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                yVar.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((androidx.compose.runtime.i0) mVar2).g(yVar) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                    androidx.compose.ui.q qVarP = androidx.compose.foundation.layout.n2.p(nVar, z ? yVar.d() : yVar.c(), z ? yVar.c() : yVar.d());
                    boolean zH = i0Var2.h(z);
                    Object objU = i0Var2.U();
                    if (zH || objU == w0Var) {
                        objU = new androidx.compose.foundation.k(z, z2 ? 1 : 0);
                        i0Var2.t0(objU);
                    }
                    coil.compose.l.a(str, null, androidx.compose.ui.graphics.i0.h(qVarP, (Function1) objU), null, null, androidx.compose.ui.layout.o.b, b0Var, i0Var2, 1572912, 696);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            case 3:
                String str2 = (String) obj5;
                List<IntRange> list = (List) obj4;
                in.swiggy.android.dls.compose.textview.a aVar2 = (in.swiggy.android.dls.compose.textview.a) obj;
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                aVar2.getClass();
                androidx.compose.ui.text.d dVar = aVar2.f44532a;
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= (iIntValue2 & 8) == 0 ? ((androidx.compose.runtime.i0) mVar3).g(aVar2) : ((androidx.compose.runtime.i0) mVar3).i(aVar2) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar3;
                if (i0Var3.Z(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    if (z) {
                        androidx.compose.foundation.text.d1.a(dVar, "menu-progress-inline-image", " ");
                        dVar.f8393a.append(SafeJsonPrimitive.NULL_CHAR);
                    }
                    int iB = aVar2.b();
                    dVar.c(str2);
                    for (IntRange intRange : list) {
                        int i4 = i3;
                        int iD = kotlin.ranges.r.d(intRange.f87487a, 0, str2.length());
                        int iD2 = kotlin.ranges.r.d(intRange.b + 1, iD, str2.length());
                        if (iD < iD2) {
                            i0Var3.j0(1284685376);
                            aVar = aVar2;
                            aVar.a(TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, iB + iD, iB + iD2, i0Var3, i4 | ((iIntValue2 << 12) & 57344));
                        } else {
                            aVar = aVar2;
                            i0Var3.j0(1212693797);
                        }
                        i0Var3.s(false);
                        aVar2 = aVar;
                        i3 = i4;
                    }
                    if (!z) {
                        dVar.f8393a.append(SafeJsonPrimitive.NULL_CHAR);
                        androidx.compose.foundation.text.d1.a(dVar, "menu-progress-inline-image", " ");
                    }
                } else {
                    i0Var3.c0();
                }
                return Unit.f87273a;
            case 4:
                in.swiggy.android.composer.feature.onboarding.data.c cVar = (in.swiggy.android.composer.feature.onboarding.data.c) obj5;
                Function0 function0 = (Function0) obj4;
                in.swiggy.android.composer.feature.onboarding.compose.giftreveal.h hVar = (in.swiggy.android.composer.feature.onboarding.compose.giftreveal.h) obj;
                androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                hVar.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ((androidx.compose.runtime.i0) mVar4).g(hVar) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar4;
                if (!i0Var4.Z(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    i0Var4.c0();
                } else if (hVar.f38042d) {
                    i0Var4.j0(1841499253);
                    i0Var4.s(false);
                    function0.invoke();
                } else {
                    i0Var4.j0(1840518444);
                    String str3 = cVar.f38114g.f38123c;
                    if (str3 != null) {
                        upperCase = str3.toUpperCase(Locale.ROOT);
                        upperCase.getClass();
                    } else {
                        upperCase = "";
                    }
                    com.facebook.internal.x.f(upperCase, TextStyle.ALL_CAPS1, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13.0f, 7), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, i0Var4, 3504, 976);
                    androidx.compose.ui.q qVarI = androidx.compose.foundation.layout.n1.i(new androidx.compose.foundation.layout.b1(androidx.compose.ui.b.n), IntrinsicSize.Max);
                    if (!z) {
                        f2 = 69.0f;
                    }
                    in.swiggy.android.composer.feature.onboarding.compose.giftreveal.g.g(androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.k.o(qVarI, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, 7), 66.0f), hVar, i0Var4, (iIntValue3 << 3) & 112);
                    i0Var4.s(false);
                }
                return Unit.f87273a;
            case 5:
                Function1 function1 = (Function1) obj5;
                androidx.compose.runtime.snapshots.s sVar = (androidx.compose.runtime.snapshots.s) obj4;
                androidx.compose.runtime.m mVar5 = (androidx.compose.runtime.m) obj2;
                ((Integer) obj3).getClass();
                ((androidx.compose.animation.p) obj).getClass();
                androidx.compose.ui.q qVarE = androidx.compose.foundation.layout.n2.e(nVar, 1.0f);
                com.google.android.gms.dynamite.f.p0(mVar5).getClass();
                com.google.android.gms.dynamite.f.p0(mVar5).getClass();
                com.google.android.gms.dynamite.f.p0(mVar5).getClass();
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(qVarE, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 24.0f, 2);
                long jI = com.google.android.gms.dynamite.f.b0(mVar5).I();
                com.google.android.gms.dynamite.f.c0(mVar5).getClass();
                androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarO, jI, androidx.compose.foundation.shape.g.b(12.0f));
                androidx.compose.runtime.i0 i0Var5 = (androidx.compose.runtime.i0) mVar5;
                Object objU2 = i0Var5.U();
                if (objU2 == w0Var) {
                    objU2 = androidx.camera.camera2.internal.l.e(i0Var5);
                }
                androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU2;
                boolean z3 = !z;
                boolean zG = i0Var5.g(function1) | i0Var5.g(sVar);
                Object objU3 = i0Var5.U();
                if (zG || objU3 == w0Var) {
                    objU3 = new in.swiggy.android.payment.utility.placeorder.e(17, function1, sVar);
                    i0Var5.t0(objU3);
                }
                androidx.compose.ui.q qVarI2 = androidx.compose.foundation.p.i(qVarD, lVar, null, z3, null, null, (Function0) objU3, 24);
                androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
                int iHashCode = Long.hashCode(i0Var5.T);
                androidx.compose.runtime.internal.k kVarM = i0Var5.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var5, qVarI2);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function2 = androidx.compose.ui.node.f.b;
                i0Var5.n0();
                if (i0Var5.S) {
                    i0Var5.l(function2);
                } else {
                    i0Var5.w0();
                }
                Function2 function3 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var5, z0VarD, function3);
                Function2 function4 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var5, kVarM, function4);
                Integer numValueOf = Integer.valueOf(iHashCode);
                Function2 function5 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var5, numValueOf, function5);
                Function1 function6 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var5, function6);
                Function2 function7 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var5, qVarD2, function7);
                if (z) {
                    i0Var5.j0(-1933492285);
                    com.google.android.gms.dynamite.f.p0(i0Var5).getClass();
                    androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 1, nVar);
                    androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode2 = Long.hashCode(i0Var5.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var5.m();
                    androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var5, qVarM);
                    i0Var5.n0();
                    if (i0Var5.S) {
                        i0Var5.l(function2);
                    } else {
                        i0Var5.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var5, z0VarD2, function3);
                    androidx.compose.runtime.j.r(i0Var5, kVarM2, function4);
                    androidx.activity.a.u(iHashCode2, i0Var5, function5, i0Var5, function6);
                    androidx.compose.runtime.j.r(i0Var5, qVarD3, function7);
                    in.swiggy.android.composer.common.g.a(null, 24.0f, 4.0f, com.google.android.gms.dynamite.f.b0(i0Var5).g0(), in.swiggy.android.track.v4.ui.orderinfo.widgets.h.f67328a, 1, i0Var5, 25008, 1);
                    i0Var5.s(true);
                    i0Var5.s(false);
                } else {
                    i0Var5.j0(-1932911438);
                    String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var5, in.swiggy.android.track.n.track_actions_save_instructions);
                    com.google.android.gms.dynamite.f.p0(i0Var5).getClass();
                    com.facebook.internal.x.g(strA, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 1, nVar), 0, null, 0, false, null, false, null, null, null, i0Var5, 432, 0, 8176);
                    i0Var5.s(false);
                }
                i0Var5.s(true);
                return Unit.f87273a;
            default:
                String str4 = (String) obj5;
                androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) obj4;
                in.swiggy.android.dls.compose.textview.a aVar3 = (in.swiggy.android.dls.compose.textview.a) obj;
                androidx.compose.runtime.m mVar6 = (androidx.compose.runtime.m) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                aVar3.getClass();
                androidx.compose.ui.text.d dVar2 = aVar3.f44532a;
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= (iIntValue4 & 8) == 0 ? ((androidx.compose.runtime.i0) mVar6).g(aVar3) : ((androidx.compose.runtime.i0) mVar6).i(aVar3) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var6 = (androidx.compose.runtime.i0) mVar6;
                if (!i0Var6.Z(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    i0Var6.c0();
                } else if (((Boolean) h1Var.getValue()).booleanValue() || !z) {
                    i0Var6.j0(799193183);
                    i0Var6.s(false);
                    str4.getClass();
                    dVar2.c(str4);
                } else {
                    i0Var6.j0(798772389);
                    dVar2.c(StringsKt.Z(str4, "more"));
                    int iB2 = aVar3.b();
                    dVar2.c("more");
                    aVar3.a(TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_MED_EMPHASIS, iB2, aVar3.b(), i0Var6, 32822 | ((iIntValue4 << 12) & 57344));
                    i0Var6.s(false);
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ w4(boolean z, Object obj, Object obj2, int i2) {
        this.f6052a = i2;
        this.b = z;
        this.f6053c = obj;
        this.f6054d = obj2;
    }
}
