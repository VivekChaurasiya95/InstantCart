package in.swiggy.android.compose.screen.host;

import android.graphics.Rect;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class y6 implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35931a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f35932c;

    public /* synthetic */ y6(int i2, Object obj, Object obj2) {
        this.f35931a = i2;
        this.b = obj;
        this.f35932c = obj2;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        CtaMetaInfo meta;
        CtaMetaInfo meta2;
        CtaMetaInfo meta3;
        com.airbnb.lottie.j jVar;
        androidx.compose.ui.q qVarA;
        Rect rect;
        int i2 = this.f35931a;
        String ctaBgColor = null;
        f = null;
        f = null;
        f = null;
        Float f2 = null;
        ctaBgColor = null;
        androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
        androidx.compose.ui.q qVar = androidx.compose.ui.n.b;
        Object obj4 = this.f35932c;
        Object obj5 = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.tejas.feature.restaurant.model.a aVar = (in.swiggy.android.tejas.feature.restaurant.model.a) obj5;
                in.swiggy.android.compose.screen.host.usecase.b bVar = (in.swiggy.android.compose.screen.host.usecase.b) obj4;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj2;
                ((Integer) obj3).getClass();
                ((androidx.compose.animation.p) obj).getClass();
                String strD = aVar.d();
                String strC = aVar.c();
                if (strC == null || strC.length() == 0) {
                    strC = null;
                }
                CTA ctaB = aVar.b();
                String ctaTextColor = (ctaB == null || (meta3 = ctaB.getMeta()) == null) ? null : meta3.getCtaTextColor();
                CTA ctaB2 = aVar.b();
                String ctaSubTextColor = (ctaB2 == null || (meta2 = ctaB2.getMeta()) == null) ? null : meta2.getCtaSubTextColor();
                CTA ctaB3 = aVar.b();
                if (ctaB3 != null && (meta = ctaB3.getMeta()) != null) {
                    ctaBgColor = meta.getCtaBgColor();
                }
                String str = ctaBgColor;
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                boolean zI = i0Var.i(bVar);
                Object objU = i0Var.U();
                if (zI || objU == w0Var) {
                    LandingCollectionScreenKt$LandingCollectionActionFloatingCta$4$2$1 landingCollectionScreenKt$LandingCollectionActionFloatingCta$4$2$1 = new LandingCollectionScreenKt$LandingCollectionActionFloatingCta$4$2$1(0, bVar, in.swiggy.android.compose.screen.host.usecase.b.class, "onClick", "onClick()V", 0);
                    i0Var.t0(landingCollectionScreenKt$LandingCollectionActionFloatingCta$4$2$1);
                    objU = landingCollectionScreenKt$LandingCollectionActionFloatingCta$4$2$1;
                }
                in.swiggy.android.discovery.services.b0.c(strD, strC, ctaTextColor, ctaSubTextColor, str, (Function0) ((kotlin.reflect.f) objU), i0Var, 0);
                break;
            case 1:
                String str2 = (String) obj5;
                Function0 function0 = (Function0) obj4;
                androidx.compose.foundation.layout.v vVar = (androidx.compose.foundation.layout.v) obj;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                vVar.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((androidx.compose.runtime.i0) mVar2).g(vVar) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                    i0Var2.g0(-2092087066, str2);
                    com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(str2), null, i0Var2, 0, 62);
                    com.airbnb.lottie.j value = lVarG.getValue();
                    com.airbnb.lottie.compose.f fVarA = com.airbnb.lottie.compose.b.a(value, false, false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, i0Var2, 1022);
                    if (value != null && (rect = value.f14299k) != null) {
                        int iHeight = rect.height();
                        Integer numValueOf = Integer.valueOf(iHeight);
                        if (iHeight <= 0) {
                            numValueOf = null;
                        }
                        Float fValueOf = numValueOf != null ? Float.valueOf(rect.width() / numValueOf.intValue()) : null;
                        if (fValueOf != null && fValueOf.floatValue() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            f2 = fValueOf;
                        }
                    }
                    Boolean boolValueOf = Boolean.valueOf(lVarG.d());
                    Float fValueOf2 = Float.valueOf(((Number) fVarA.getValue()).floatValue());
                    boolean zG = i0Var2.g(lVarG) | i0Var2.i(value) | i0Var2.g(fVarA) | i0Var2.g(function0);
                    Object objU2 = i0Var2.U();
                    if (zG || objU2 == w0Var) {
                        objU2 = new MenuEoUnlockAnimationKt$MenuEoUnlockAnimationOverlay$1$1$1(lVarG, value, function0, fVarA, null);
                        jVar = value;
                        i0Var2.t0(objU2);
                    } else {
                        jVar = value;
                    }
                    androidx.compose.runtime.j.i(boolValueOf, fValueOf2, (Function2) objU2, i0Var2);
                    boolean zG2 = i0Var2.g(function0);
                    Object objU3 = i0Var2.U();
                    Object obj6 = objU3;
                    if (zG2 || objU3 == w0Var) {
                        eg egVar = new eg(function0, 15);
                        i0Var2.t0(egVar);
                        obj6 = egVar;
                    }
                    androidx.compose.runtime.j.e(str2, (Function1) obj6, i0Var2);
                    androidx.compose.ui.q qVarI = androidx.compose.foundation.layout.n2.i(94.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.layout.n2.e(qVar, 1.0f));
                    if (f2 != null && (qVarA = androidx.compose.foundation.layout.c.a(f2.floatValue(), qVar, false)) != null) {
                        qVar = qVarA;
                    }
                    androidx.compose.ui.q qVarA2 = vVar.a(qVarI.then(qVar), androidx.compose.ui.b.f6885h);
                    boolean zG3 = i0Var2.g(fVarA);
                    Object objU4 = i0Var2.U();
                    Object obj7 = objU4;
                    if (zG3 || objU4 == w0Var) {
                        d dVar = new d(fVarA, 4);
                        i0Var2.t0(dVar);
                        obj7 = dVar;
                    }
                    com.airbnb.lottie.compose.c.c(jVar, (Function0) obj7, qVarA2, false, false, false, false, null, false, null, null, androidx.compose.ui.layout.o.f7684g, false, false, null, null, false, i0Var2, 0, 432, 124920);
                    i0Var2.s(false);
                } else {
                    i0Var2.c0();
                }
                break;
            case 2:
                androidx.compose.runtime.y2 y2Var = (androidx.compose.runtime.y2) obj4;
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj2;
                ((Integer) obj3).getClass();
                ((androidx.compose.animation.p) obj).getClass();
                in.swiggy.dls.componentkit.basecrouton.models.i iVar = (in.swiggy.dls.componentkit.basecrouton.models.i) ((androidx.compose.runtime.h1) obj5).getValue();
                if (iVar == null) {
                    androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar3;
                    i0Var3.j0(-1057589250);
                    i0Var3.s(false);
                } else {
                    androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar3;
                    i0Var4.j0(-1057589249);
                    in.swiggy.android.compose.cartcrouton.c.j(iVar, ((j5) y2Var.getValue()).f35102c, null, i0Var4, 0, 4);
                    i0Var4.s(false);
                }
                break;
            case 3:
                List list = (List) obj5;
                Function1 function1 = (Function1) obj4;
                androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                yVar.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((androidx.compose.runtime.i0) mVar4).g(yVar) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var5 = (androidx.compose.runtime.i0) mVar4;
                if (i0Var5.Z(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    s0.k(list, androidx.compose.ui.unit.g.b(yVar.d(), 600.0f) >= 0, function1, androidx.compose.foundation.layout.n2.f3607c, i0Var5, 3072);
                } else {
                    i0Var5.c0();
                }
                break;
            case 4:
                se seVar = (se) obj5;
                Function1 function2 = (Function1) obj4;
                androidx.compose.foundation.layout.y yVar2 = (androidx.compose.foundation.layout.y) obj;
                androidx.compose.runtime.m mVar5 = (androidx.compose.runtime.m) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                yVar2.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ((androidx.compose.runtime.i0) mVar5).g(yVar2) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var6 = (androidx.compose.runtime.i0) mVar5;
                if (i0Var6.Z(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    float fD = (yVar2.d() - 24.0f) / 3.0f;
                    androidx.compose.foundation.layout.i2 i2VarA = androidx.compose.foundation.layout.g2.a(new androidx.compose.foundation.layout.h(12.0f, true, new androidx.appcompat.app.c0(false)), androidx.compose.ui.b.f6887j, i0Var6, 6);
                    int iHashCode = Long.hashCode(i0Var6.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var6.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var6, qVar);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function3 = androidx.compose.ui.node.f.b;
                    i0Var6.n0();
                    if (i0Var6.S) {
                        i0Var6.l(function3);
                    } else {
                        i0Var6.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var6, i2VarA, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var6, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var6, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var6, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var6, qVarD, androidx.compose.ui.node.f.f7794d);
                    i0Var6.j0(-176841856);
                    Iterator it = seVar.b.iterator();
                    while (it.hasNext()) {
                        s0.l((xe) it.next(), fD, fD, function2, i0Var6, 0);
                    }
                    i0Var6.s(false);
                    i0Var6.s(true);
                } else {
                    i0Var6.c0();
                }
                break;
            case 5:
                final re reVar = (re) obj5;
                final Function1 function4 = (Function1) obj4;
                androidx.compose.foundation.layout.y yVar3 = (androidx.compose.foundation.layout.y) obj;
                androidx.compose.runtime.m mVar6 = (androidx.compose.runtime.m) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                yVar3.getClass();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= ((androidx.compose.runtime.i0) mVar6).g(yVar3) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var7 = (androidx.compose.runtime.i0) mVar6;
                if (i0Var7.Z(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    final float fD2 = (yVar3.d() - 24.0f) / 3.0f;
                    final float f3 = (fD2 * 2.0f) + 12.0f;
                    final boolean z = false ? 1 : 0;
                    androidx.compose.runtime.internal.f fVarD = androidx.compose.runtime.internal.g.d(-1304088484, new Function2() { // from class: in.swiggy.android.compose.screen.host.ie
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj8, Object obj9) {
                            int i3 = z;
                            re reVar2 = reVar;
                            androidx.compose.runtime.m mVar7 = (androidx.compose.runtime.m) obj8;
                            int iIntValue5 = ((Integer) obj9).intValue();
                            switch (i3) {
                                case 0:
                                    androidx.compose.runtime.i0 i0Var8 = (androidx.compose.runtime.i0) mVar7;
                                    if (i0Var8.Z(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                                        xe xeVar = reVar2.f35524d;
                                        float f4 = f3;
                                        s0.l(xeVar, f4, f4, function4, i0Var8, 0);
                                    } else {
                                        i0Var8.c0();
                                    }
                                    break;
                                default:
                                    androidx.compose.runtime.i0 i0Var9 = (androidx.compose.runtime.i0) mVar7;
                                    if (i0Var9.Z(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                                        androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(new androidx.compose.foundation.layout.h(12.0f, true, new androidx.appcompat.app.c0(false)), androidx.compose.ui.b.f6890m, i0Var9, 6);
                                        int iHashCode2 = Long.hashCode(i0Var9.T);
                                        androidx.compose.runtime.internal.k kVarM2 = i0Var9.m();
                                        androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var9, androidx.compose.ui.n.b);
                                        androidx.compose.ui.node.g.N0.getClass();
                                        Function0 function5 = androidx.compose.ui.node.f.b;
                                        i0Var9.n0();
                                        if (i0Var9.S) {
                                            i0Var9.l(function5);
                                        } else {
                                            i0Var9.w0();
                                        }
                                        androidx.compose.runtime.j.r(i0Var9, a0VarA, androidx.compose.ui.node.f.f7797g);
                                        androidx.compose.runtime.j.r(i0Var9, kVarM2, androidx.compose.ui.node.f.f7796f);
                                        androidx.compose.runtime.j.r(i0Var9, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                                        androidx.compose.runtime.j.q(i0Var9, androidx.compose.ui.node.f.f7801k);
                                        androidx.compose.runtime.j.r(i0Var9, qVarD2, androidx.compose.ui.node.f.f7794d);
                                        i0Var9.j0(-1563257280);
                                        for (xe xeVar2 : reVar2.f35525e) {
                                            float f5 = f3;
                                            s0.l(xeVar2, f5, f5, function4, i0Var9, 0);
                                        }
                                        i0Var9.s(false);
                                        i0Var9.s(true);
                                    } else {
                                        i0Var9.c0();
                                    }
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    }, i0Var7);
                    final int i3 = 1;
                    androidx.compose.runtime.internal.f fVarD2 = androidx.compose.runtime.internal.g.d(2080885055, new Function2() { // from class: in.swiggy.android.compose.screen.host.ie
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj8, Object obj9) {
                            int i4 = i3;
                            re reVar2 = reVar;
                            androidx.compose.runtime.m mVar7 = (androidx.compose.runtime.m) obj8;
                            int iIntValue5 = ((Integer) obj9).intValue();
                            switch (i4) {
                                case 0:
                                    androidx.compose.runtime.i0 i0Var8 = (androidx.compose.runtime.i0) mVar7;
                                    if (i0Var8.Z(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                                        xe xeVar = reVar2.f35524d;
                                        float f4 = fD2;
                                        s0.l(xeVar, f4, f4, function4, i0Var8, 0);
                                    } else {
                                        i0Var8.c0();
                                    }
                                    break;
                                default:
                                    androidx.compose.runtime.i0 i0Var9 = (androidx.compose.runtime.i0) mVar7;
                                    if (i0Var9.Z(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                                        androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(new androidx.compose.foundation.layout.h(12.0f, true, new androidx.appcompat.app.c0(false)), androidx.compose.ui.b.f6890m, i0Var9, 6);
                                        int iHashCode2 = Long.hashCode(i0Var9.T);
                                        androidx.compose.runtime.internal.k kVarM2 = i0Var9.m();
                                        androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var9, androidx.compose.ui.n.b);
                                        androidx.compose.ui.node.g.N0.getClass();
                                        Function0 function5 = androidx.compose.ui.node.f.b;
                                        i0Var9.n0();
                                        if (i0Var9.S) {
                                            i0Var9.l(function5);
                                        } else {
                                            i0Var9.w0();
                                        }
                                        androidx.compose.runtime.j.r(i0Var9, a0VarA, androidx.compose.ui.node.f.f7797g);
                                        androidx.compose.runtime.j.r(i0Var9, kVarM2, androidx.compose.ui.node.f.f7796f);
                                        androidx.compose.runtime.j.r(i0Var9, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                                        androidx.compose.runtime.j.q(i0Var9, androidx.compose.ui.node.f.f7801k);
                                        androidx.compose.runtime.j.r(i0Var9, qVarD2, androidx.compose.ui.node.f.f7794d);
                                        i0Var9.j0(-1563257280);
                                        for (xe xeVar2 : reVar2.f35525e) {
                                            float f5 = fD2;
                                            s0.l(xeVar2, f5, f5, function4, i0Var9, 0);
                                        }
                                        i0Var9.s(false);
                                        i0Var9.s(true);
                                    } else {
                                        i0Var9.c0();
                                    }
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    }, i0Var7);
                    androidx.compose.foundation.layout.i2 i2VarA2 = androidx.compose.foundation.layout.g2.a(new androidx.compose.foundation.layout.h(12.0f, true, new androidx.appcompat.app.c0(false)), androidx.compose.ui.b.f6887j, i0Var7, 6);
                    int iHashCode2 = Long.hashCode(i0Var7.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var7.m();
                    androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var7, qVar);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function5 = androidx.compose.ui.node.f.b;
                    i0Var7.n0();
                    if (i0Var7.S) {
                        i0Var7.l(function5);
                    } else {
                        i0Var7.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var7, i2VarA2, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var7, kVarM2, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var7, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var7, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var7, qVarD2, androidx.compose.ui.node.f.f7794d);
                    if (reVar.f35523c) {
                        i0Var7.j0(-2111402067);
                        fVarD.invoke(i0Var7, 6);
                        fVarD2.invoke(i0Var7, 6);
                        i0Var7.s(false);
                    } else {
                        i0Var7.j0(-2111324691);
                        fVarD2.invoke(i0Var7, 6);
                        fVarD.invoke(i0Var7, 6);
                        i0Var7.s(false);
                    }
                    i0Var7.s(true);
                } else {
                    i0Var7.c0();
                }
                break;
            case 6:
                final ue ueVar = (ue) obj5;
                final Function1 function6 = (Function1) obj4;
                androidx.compose.foundation.layout.y yVar4 = (androidx.compose.foundation.layout.y) obj;
                androidx.compose.runtime.m mVar7 = (androidx.compose.runtime.m) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                yVar4.getClass();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= ((androidx.compose.runtime.i0) mVar7).g(yVar4) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var8 = (androidx.compose.runtime.i0) mVar7;
                if (i0Var8.Z(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    final float fD3 = (yVar4.d() - 60.0f) / 6.0f;
                    final float f4 = (fD3 * 2.0f) + 12.0f;
                    final boolean z2 = false ? 1 : 0;
                    androidx.compose.runtime.internal.f fVarD3 = androidx.compose.runtime.internal.g.d(-1192119518, new Function2() { // from class: in.swiggy.android.compose.screen.host.ke
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj8, Object obj9) {
                            int i4 = z2;
                            ue ueVar2 = ueVar;
                            androidx.compose.runtime.m mVar8 = (androidx.compose.runtime.m) obj8;
                            int iIntValue6 = ((Integer) obj9).intValue();
                            switch (i4) {
                                case 0:
                                    androidx.compose.runtime.i0 i0Var9 = (androidx.compose.runtime.i0) mVar8;
                                    if (i0Var9.Z(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                                        xe xeVar = ueVar2.f35733d;
                                        float f5 = f4;
                                        s0.l(xeVar, f5, f5, function6, i0Var9, 0);
                                    } else {
                                        i0Var9.c0();
                                    }
                                    break;
                                default:
                                    androidx.compose.runtime.i0 i0Var10 = (androidx.compose.runtime.i0) mVar8;
                                    if (i0Var10.Z(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                                        androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(new androidx.compose.foundation.layout.h(12.0f, true, new androidx.appcompat.app.c0(false)), androidx.compose.ui.b.f6890m, i0Var10, 6);
                                        int iHashCode3 = Long.hashCode(i0Var10.T);
                                        androidx.compose.runtime.internal.k kVarM3 = i0Var10.m();
                                        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                                        androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var10, nVar);
                                        androidx.compose.ui.node.g.N0.getClass();
                                        Function0 function7 = androidx.compose.ui.node.f.b;
                                        i0Var10.n0();
                                        if (i0Var10.S) {
                                            i0Var10.l(function7);
                                        } else {
                                            i0Var10.w0();
                                        }
                                        androidx.compose.runtime.j.r(i0Var10, a0VarA, androidx.compose.ui.node.f.f7797g);
                                        androidx.compose.runtime.j.r(i0Var10, kVarM3, androidx.compose.ui.node.f.f7796f);
                                        androidx.compose.runtime.j.r(i0Var10, Integer.valueOf(iHashCode3), androidx.compose.ui.node.f.f7800j);
                                        androidx.compose.runtime.j.q(i0Var10, androidx.compose.ui.node.f.f7801k);
                                        androidx.compose.runtime.j.r(i0Var10, qVarD3, androidx.compose.ui.node.f.f7794d);
                                        i0Var10.j0(-1335261665);
                                        for (List<xe> list2 : CollectionsKt.M(ueVar2.f35734e, 4)) {
                                            androidx.compose.foundation.layout.i2 i2VarA3 = androidx.compose.foundation.layout.g2.a(new androidx.compose.foundation.layout.h(12.0f, true, new androidx.appcompat.app.c0(false)), androidx.compose.ui.b.f6887j, i0Var10, 6);
                                            int iHashCode4 = Long.hashCode(i0Var10.T);
                                            androidx.compose.runtime.internal.k kVarM4 = i0Var10.m();
                                            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var10, nVar);
                                            androidx.compose.ui.node.g.N0.getClass();
                                            Function0 function8 = androidx.compose.ui.node.f.b;
                                            i0Var10.n0();
                                            if (i0Var10.S) {
                                                i0Var10.l(function8);
                                            } else {
                                                i0Var10.w0();
                                            }
                                            androidx.compose.runtime.j.r(i0Var10, i2VarA3, androidx.compose.ui.node.f.f7797g);
                                            androidx.compose.runtime.j.r(i0Var10, kVarM4, androidx.compose.ui.node.f.f7796f);
                                            androidx.compose.runtime.j.r(i0Var10, Integer.valueOf(iHashCode4), androidx.compose.ui.node.f.f7800j);
                                            androidx.compose.runtime.j.q(i0Var10, androidx.compose.ui.node.f.f7801k);
                                            androidx.compose.runtime.j.r(i0Var10, qVarD4, androidx.compose.ui.node.f.f7794d);
                                            i0Var10.j0(-947648027);
                                            for (xe xeVar2 : list2) {
                                                float f6 = f4;
                                                s0.l(xeVar2, f6, f6, function6, i0Var10, 0);
                                            }
                                            i0Var10.s(false);
                                            i0Var10.s(true);
                                        }
                                        i0Var10.s(false);
                                        i0Var10.s(true);
                                    } else {
                                        i0Var10.c0();
                                    }
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    }, i0Var8);
                    final int i4 = 1;
                    androidx.compose.runtime.internal.f fVarD4 = androidx.compose.runtime.internal.g.d(-2102113275, new Function2() { // from class: in.swiggy.android.compose.screen.host.ke
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj8, Object obj9) {
                            int i5 = i4;
                            ue ueVar2 = ueVar;
                            androidx.compose.runtime.m mVar8 = (androidx.compose.runtime.m) obj8;
                            int iIntValue6 = ((Integer) obj9).intValue();
                            switch (i5) {
                                case 0:
                                    androidx.compose.runtime.i0 i0Var9 = (androidx.compose.runtime.i0) mVar8;
                                    if (i0Var9.Z(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                                        xe xeVar = ueVar2.f35733d;
                                        float f5 = fD3;
                                        s0.l(xeVar, f5, f5, function6, i0Var9, 0);
                                    } else {
                                        i0Var9.c0();
                                    }
                                    break;
                                default:
                                    androidx.compose.runtime.i0 i0Var10 = (androidx.compose.runtime.i0) mVar8;
                                    if (i0Var10.Z(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                                        androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(new androidx.compose.foundation.layout.h(12.0f, true, new androidx.appcompat.app.c0(false)), androidx.compose.ui.b.f6890m, i0Var10, 6);
                                        int iHashCode3 = Long.hashCode(i0Var10.T);
                                        androidx.compose.runtime.internal.k kVarM3 = i0Var10.m();
                                        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                                        androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var10, nVar);
                                        androidx.compose.ui.node.g.N0.getClass();
                                        Function0 function7 = androidx.compose.ui.node.f.b;
                                        i0Var10.n0();
                                        if (i0Var10.S) {
                                            i0Var10.l(function7);
                                        } else {
                                            i0Var10.w0();
                                        }
                                        androidx.compose.runtime.j.r(i0Var10, a0VarA, androidx.compose.ui.node.f.f7797g);
                                        androidx.compose.runtime.j.r(i0Var10, kVarM3, androidx.compose.ui.node.f.f7796f);
                                        androidx.compose.runtime.j.r(i0Var10, Integer.valueOf(iHashCode3), androidx.compose.ui.node.f.f7800j);
                                        androidx.compose.runtime.j.q(i0Var10, androidx.compose.ui.node.f.f7801k);
                                        androidx.compose.runtime.j.r(i0Var10, qVarD3, androidx.compose.ui.node.f.f7794d);
                                        i0Var10.j0(-1335261665);
                                        for (List<xe> list2 : CollectionsKt.M(ueVar2.f35734e, 4)) {
                                            androidx.compose.foundation.layout.i2 i2VarA3 = androidx.compose.foundation.layout.g2.a(new androidx.compose.foundation.layout.h(12.0f, true, new androidx.appcompat.app.c0(false)), androidx.compose.ui.b.f6887j, i0Var10, 6);
                                            int iHashCode4 = Long.hashCode(i0Var10.T);
                                            androidx.compose.runtime.internal.k kVarM4 = i0Var10.m();
                                            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var10, nVar);
                                            androidx.compose.ui.node.g.N0.getClass();
                                            Function0 function8 = androidx.compose.ui.node.f.b;
                                            i0Var10.n0();
                                            if (i0Var10.S) {
                                                i0Var10.l(function8);
                                            } else {
                                                i0Var10.w0();
                                            }
                                            androidx.compose.runtime.j.r(i0Var10, i2VarA3, androidx.compose.ui.node.f.f7797g);
                                            androidx.compose.runtime.j.r(i0Var10, kVarM4, androidx.compose.ui.node.f.f7796f);
                                            androidx.compose.runtime.j.r(i0Var10, Integer.valueOf(iHashCode4), androidx.compose.ui.node.f.f7800j);
                                            androidx.compose.runtime.j.q(i0Var10, androidx.compose.ui.node.f.f7801k);
                                            androidx.compose.runtime.j.r(i0Var10, qVarD4, androidx.compose.ui.node.f.f7794d);
                                            i0Var10.j0(-947648027);
                                            for (xe xeVar2 : list2) {
                                                float f6 = fD3;
                                                s0.l(xeVar2, f6, f6, function6, i0Var10, 0);
                                            }
                                            i0Var10.s(false);
                                            i0Var10.s(true);
                                        }
                                        i0Var10.s(false);
                                        i0Var10.s(true);
                                    } else {
                                        i0Var10.c0();
                                    }
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    }, i0Var8);
                    androidx.compose.foundation.layout.i2 i2VarA3 = androidx.compose.foundation.layout.g2.a(new androidx.compose.foundation.layout.h(12.0f, true, new androidx.appcompat.app.c0(false)), androidx.compose.ui.b.f6887j, i0Var8, 6);
                    int iHashCode3 = Long.hashCode(i0Var8.T);
                    androidx.compose.runtime.internal.k kVarM3 = i0Var8.m();
                    androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var8, qVar);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function7 = androidx.compose.ui.node.f.b;
                    i0Var8.n0();
                    if (i0Var8.S) {
                        i0Var8.l(function7);
                    } else {
                        i0Var8.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var8, i2VarA3, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var8, kVarM3, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var8, Integer.valueOf(iHashCode3), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var8, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var8, qVarD3, androidx.compose.ui.node.f.f7794d);
                    if (ueVar.f35732c) {
                        i0Var8.j0(661440359);
                        fVarD3.invoke(i0Var8, 6);
                        fVarD4.invoke(i0Var8, 6);
                        i0Var8.s(false);
                    } else {
                        i0Var8.j0(661517735);
                        fVarD4.invoke(i0Var8, 6);
                        fVarD3.invoke(i0Var8, 6);
                        i0Var8.s(false);
                    }
                    i0Var8.s(true);
                } else {
                    i0Var8.c0();
                }
                break;
            case 7:
                te teVar = (te) obj5;
                Function1 function8 = (Function1) obj4;
                androidx.compose.foundation.layout.y yVar5 = (androidx.compose.foundation.layout.y) obj;
                androidx.compose.runtime.m mVar8 = (androidx.compose.runtime.m) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                yVar5.getClass();
                if ((iIntValue6 & 6) == 0) {
                    iIntValue6 |= ((androidx.compose.runtime.i0) mVar8).g(yVar5) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var9 = (androidx.compose.runtime.i0) mVar8;
                if (i0Var9.Z(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                    s0.l(teVar.b, yVar5.d(), yVar5.d() / 1.5f, function8, i0Var9, 0);
                } else {
                    i0Var9.c0();
                }
                break;
            case 8:
                ve veVar = (ve) obj5;
                Function1 function9 = (Function1) obj4;
                androidx.compose.foundation.layout.y yVar6 = (androidx.compose.foundation.layout.y) obj;
                androidx.compose.runtime.m mVar9 = (androidx.compose.runtime.m) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                yVar6.getClass();
                if ((iIntValue7 & 6) == 0) {
                    iIntValue7 |= ((androidx.compose.runtime.i0) mVar9).g(yVar6) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var10 = (androidx.compose.runtime.i0) mVar9;
                if (i0Var10.Z(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                    float fD4 = (yVar6.d() - 60.0f) / 6.0f;
                    androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(new androidx.compose.foundation.layout.h(12.0f, true, new androidx.appcompat.app.c0(false)), androidx.compose.ui.b.f6890m, i0Var10, 6);
                    int iHashCode4 = Long.hashCode(i0Var10.T);
                    androidx.compose.runtime.internal.k kVarM4 = i0Var10.m();
                    androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var10, qVar);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function10 = androidx.compose.ui.node.f.b;
                    i0Var10.n0();
                    if (i0Var10.S) {
                        i0Var10.l(function10);
                    } else {
                        i0Var10.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var10, a0VarA, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var10, kVarM4, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var10, Integer.valueOf(iHashCode4), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var10, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var10, qVarD4, androidx.compose.ui.node.f.f7794d);
                    i0Var10.j0(-1728652501);
                    for (List list2 : CollectionsKt.M(veVar.b, 6)) {
                        androidx.compose.foundation.layout.i2 i2VarA4 = androidx.compose.foundation.layout.g2.a(new androidx.compose.foundation.layout.h(12.0f, true, new androidx.appcompat.app.c0(false)), androidx.compose.ui.b.f6887j, i0Var10, 6);
                        int iHashCode5 = Long.hashCode(i0Var10.T);
                        androidx.compose.runtime.internal.k kVarM5 = i0Var10.m();
                        androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var10, qVar);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function11 = androidx.compose.ui.node.f.b;
                        i0Var10.n0();
                        if (i0Var10.S) {
                            i0Var10.l(function11);
                        } else {
                            i0Var10.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var10, i2VarA4, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var10, kVarM5, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.r(i0Var10, Integer.valueOf(iHashCode5), androidx.compose.ui.node.f.f7800j);
                        androidx.compose.runtime.j.q(i0Var10, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var10, qVarD5, androidx.compose.ui.node.f.f7794d);
                        i0Var10.j0(-1957268685);
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            s0.l((xe) it2.next(), fD4, fD4, function9, i0Var10, 0);
                        }
                        i0Var10.s(false);
                        i0Var10.s(true);
                    }
                    i0Var10.s(false);
                    i0Var10.s(true);
                } else {
                    i0Var10.c0();
                }
                break;
            default:
                Function1 function12 = (Function1) obj5;
                androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) obj4;
                ((Integer) obj3).getClass();
                ((androidx.compose.animation.p) obj).getClass();
                androidx.compose.ui.q qVarE = androidx.compose.foundation.layout.n2.e(qVar, 1.0f);
                androidx.compose.runtime.i0 i0Var11 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj2);
                boolean zG4 = i0Var11.g(function12);
                Object objU5 = i0Var11.U();
                if (zG4 || objU5 == w0Var) {
                    objU5 = new p3(1, function12);
                    i0Var11.t0(objU5);
                }
                androidx.compose.ui.q qVarH = androidx.compose.ui.layout.f0.h(qVarE, (Function1) objU5);
                androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
                androidx.compose.foundation.layout.d dVar2 = androidx.compose.foundation.layout.k.f3587c;
                androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar2, eVar, i0Var11, 0);
                int iHashCode6 = Long.hashCode(i0Var11.T);
                androidx.compose.runtime.internal.k kVarM6 = i0Var11.m();
                androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var11, qVarH);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function13 = androidx.compose.ui.node.f.b;
                i0Var11.n0();
                if (i0Var11.S) {
                    i0Var11.l(function13);
                } else {
                    i0Var11.w0();
                }
                Function2 function14 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var11, a0VarA2, function14);
                Function2 function15 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var11, kVarM6, function15);
                Integer numValueOf2 = Integer.valueOf(iHashCode6);
                Function2 function16 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var11, numValueOf2, function16);
                Function1 function17 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var11, function17);
                Function2 function18 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var11, qVarD6, function18);
                androidx.compose.ui.q qVarE2 = androidx.compose.foundation.layout.n2.e(qVar, 1.0f);
                i0Var11.j0(468356887);
                androidx.compose.runtime.z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var11.k(z2Var);
                i0Var11.s(false);
                long jQ1 = wVar.Q1();
                androidx.compose.ui.graphics.u0 u0Var = androidx.compose.ui.graphics.i0.b;
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.d(qVarE2, jQ1, u0Var), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 8.0f, 2);
                androidx.compose.foundation.layout.a0 a0VarA3 = androidx.compose.foundation.layout.z.a(dVar2, eVar, i0Var11, 0);
                int iHashCode7 = Long.hashCode(i0Var11.T);
                androidx.compose.runtime.internal.k kVarM7 = i0Var11.m();
                androidx.compose.ui.q qVarD7 = androidx.compose.ui.j.d(i0Var11, qVarO);
                i0Var11.n0();
                if (i0Var11.S) {
                    i0Var11.l(function13);
                } else {
                    i0Var11.w0();
                }
                androidx.compose.runtime.j.r(i0Var11, a0VarA3, function14);
                androidx.compose.runtime.j.r(i0Var11, kVarM7, function15);
                androidx.activity.a.u(iHashCode7, i0Var11, function16, i0Var11, function17);
                androidx.compose.runtime.j.r(i0Var11, qVarD7, function18);
                androidx.compose.ui.q qVarG = androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.e(qVar, 1.0f), 1.0f);
                i0Var11.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var11.k(z2Var);
                i0Var11.s(false);
                androidx.compose.foundation.layout.n1.a(i0Var11, androidx.compose.foundation.p.d(qVarG, wVar2.m1(), u0Var));
                androidx.compose.foundation.layout.n1.a(i0Var11, androidx.compose.foundation.layout.n2.g(qVar, 8.0f));
                com.facebook.internal.x.g((String) h1Var.getValue(), TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var11, 1597872, 0, 8104);
                i0Var11.s(true);
                kc.h(i0Var11, 0);
                i0Var11.s(true);
                break;
        }
        return Unit.f87273a;
    }
}
