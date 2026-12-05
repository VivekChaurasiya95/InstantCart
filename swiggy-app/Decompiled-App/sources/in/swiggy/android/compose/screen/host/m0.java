package in.swiggy.android.compose.screen.host;

import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class m0 implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35222a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m0(Object obj, int i2) {
        this.f35222a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i2 = this.f35222a;
        androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
        int i3 = 4;
        Object obj4 = this.b;
        switch (i2) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj2;
                ((Integer) obj3).getClass();
                ((androidx.compose.animation.p) obj).getClass();
                com.facebook.appevents.internal.e.e(ThemeColorMode.Dark, androidx.compose.runtime.internal.g.d(2105447472, new n0((p0) obj4, false ? 1 : 0), mVar), mVar, 54);
                return Unit.f87273a;
            case 1:
                androidx.navigation3.runtime.f fVar = (androidx.navigation3.runtime.f) obj4;
                androidx.navigation3.runtime.g gVar = (androidx.navigation3.runtime.g) obj;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                gVar.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((androidx.compose.runtime.i0) mVar2).g(gVar) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar2;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                    Object objFirstOrNull = CollectionsKt.firstOrNull(fVar);
                    ComposeHostRoute composeHostRoute = objFirstOrNull instanceof ComposeHostRoute ? (ComposeHostRoute) objFirstOrNull : null;
                    androidx.compose.runtime.j.a(s7.f35564a.a(Boolean.valueOf(Intrinsics.e(gVar.b, composeHostRoute != null ? composeHostRoute.getF34558e() : null))), androidx.compose.runtime.internal.g.d(-199838632, new r0(gVar, 1), i0Var), i0Var, 56);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 2:
                in.swiggy.android.dagger.generated.d dVar = (in.swiggy.android.dagger.generated.d) obj4;
                LandingCollectionRoute landingCollectionRoute = (LandingCollectionRoute) obj;
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                landingCollectionRoute.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= (iIntValue2 & 8) == 0 ? ((androidx.compose.runtime.i0) mVar3).g(landingCollectionRoute) : ((androidx.compose.runtime.i0) mVar3).i(landingCollectionRoute) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar3;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    boolean zG = i0Var2.g(landingCollectionRoute.N);
                    Object objU = i0Var2.U();
                    if (zG || objU == w0Var) {
                        objU = dVar.a(landingCollectionRoute);
                        i0Var2.t0(objU);
                    }
                    g2 g2Var = (g2) objU;
                    androidx.compose.runtime.j.a(h2.f34992a.a(g2Var.b), androidx.compose.runtime.internal.g.d(7171392, new n0(g2Var, i3), i0Var2), i0Var2, 56);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            case 3:
                Function0 function0 = (Function0) obj4;
                androidx.compose.ui.q qVar = (androidx.compose.ui.q) obj;
                ((Integer) obj3).getClass();
                qVar.getClass();
                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj2);
                i0Var3.j0(-531452698);
                Object objU2 = i0Var3.U();
                if (objU2 == w0Var) {
                    objU2 = androidx.camera.camera2.internal.l.e(i0Var3);
                }
                androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU2;
                boolean zG2 = i0Var3.g(function0);
                Object objU3 = i0Var3.U();
                if (zG2 || objU3 == w0Var) {
                    objU3 = new z6(0, function0);
                    i0Var3.t0(objU3);
                }
                androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(qVar, lVar, null, false, null, null, (Function0) objU3, 28);
                i0Var3.s(false);
                return qVarI;
            case 4:
                coil.compose.j jVar = (coil.compose.j) obj4;
                androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((String) obj).getClass();
                androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar4;
                if (i0Var4.Z(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    androidx.compose.foundation.p.a(jVar, null, androidx.compose.foundation.layout.n2.f3607c, null, androidx.compose.ui.layout.o.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var4, 25008, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                } else {
                    i0Var4.c0();
                }
                return Unit.f87273a;
            case 5:
                ((Integer) obj3).getClass();
                ((androidx.compose.animation.p) obj).getClass();
                ((androidx.compose.runtime.internal.f) obj4).invoke((androidx.compose.runtime.m) obj2, 0);
                return Unit.f87273a;
            case 6:
                in.swiggy.android.dagger.generated.d dVar2 = (in.swiggy.android.dagger.generated.d) obj4;
                MenuRoute menuRoute = (MenuRoute) obj;
                androidx.compose.runtime.m mVar5 = (androidx.compose.runtime.m) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                menuRoute.getClass();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= (iIntValue4 & 8) == 0 ? ((androidx.compose.runtime.i0) mVar5).g(menuRoute) : ((androidx.compose.runtime.i0) mVar5).i(menuRoute) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var5 = (androidx.compose.runtime.i0) mVar5;
                if (i0Var5.Z(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    boolean zG3 = i0Var5.g(menuRoute.C0);
                    Object objU4 = i0Var5.U();
                    if (zG3 || objU4 == w0Var) {
                        objU4 = dVar2.a(menuRoute);
                        i0Var5.t0(objU4);
                    }
                    g2 g2Var2 = (g2) objU4;
                    androidx.compose.runtime.j.a(h2.f34992a.a(g2Var2.b), androidx.compose.runtime.internal.g.d(-80041756, new h7(8, g2Var2, menuRoute), i0Var5), i0Var5, 56);
                } else {
                    i0Var5.c0();
                }
                return Unit.f87273a;
            default:
                vf vfVar = (vf) obj4;
                Function2 function2 = (Function2) obj;
                androidx.compose.runtime.m mVar6 = (androidx.compose.runtime.m) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                function2.getClass();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= ((androidx.compose.runtime.i0) mVar6).i(function2) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var6 = (androidx.compose.runtime.i0) mVar6;
                if (i0Var6.Z(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    androidx.compose.ui.q qVarE = androidx.compose.foundation.layout.n2.e(androidx.compose.ui.n.b, 1.0f);
                    androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6881d, false);
                    int iHashCode = Long.hashCode(i0Var6.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var6.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var6, qVarE);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function1 = androidx.compose.ui.node.f.b;
                    i0Var6.n0();
                    if (i0Var6.S) {
                        i0Var6.l(function1);
                    } else {
                        i0Var6.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var6, z0VarD, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var6, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var6, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var6, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var6, qVarD, androidx.compose.ui.node.f.f7794d);
                    if (vfVar.b.length() == 0) {
                        i0Var6.j0(1727022522);
                        com.facebook.internal.x.g(vfVar.f35811c, TextStyleV2.BODY1_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var6, 1597872, 0, 8104);
                    } else {
                        i0Var6.j0(1712030333);
                    }
                    i0Var6.s(false);
                    function2.invoke(i0Var6, Integer.valueOf(iIntValue5 & 14));
                    i0Var6.s(true);
                } else {
                    i0Var6.c0();
                }
                return Unit.f87273a;
        }
    }
}
