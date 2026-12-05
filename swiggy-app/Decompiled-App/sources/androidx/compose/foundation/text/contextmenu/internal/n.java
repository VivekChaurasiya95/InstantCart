package androidx.compose.foundation.text.contextmenu.internal;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import in.swiggy.android.compose.screen.host.ComposeHostRoute;
import in.swiggy.android.compose.screen.host.g2;
import in.swiggy.android.compose.screen.host.h2;
import in.swiggy.android.dls.compose.theme.j0;
import in.swiggy.android.dls.compose.theme.k0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4631a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n(Object obj, int i2) {
        this.f4631a = i2;
        this.b = obj;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        float fJ;
        int i2 = this.f4631a;
        androidx.compose.ui.q qVarF = androidx.compose.ui.n.b;
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        int i3 = 2;
        boolean z = true;
        Object obj4 = this.b;
        boolean z2 = false;
        switch (i2) {
            case 0:
                long j2 = ((a0) obj).f7017a;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj2;
                int iIntValue = ((Number) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((i0) mVar).f(j2) ? 4 : 2;
                }
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                    o.b(((androidx.compose.foundation.text.contextmenu.data.d) obj4).f4587c, j2, i0Var, (iIntValue << 3) & 112);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 1:
                long j3 = ((a0) obj).f7017a;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    x.f4650a.d((Drawable) obj4, i0Var2, 48);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            case 2:
                ComposeHostRoute composeHostRoute = (ComposeHostRoute) obj;
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                composeHostRoute.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= (iIntValue3 & 8) == 0 ? ((i0) mVar3).g(composeHostRoute) : ((i0) mVar3).i(composeHostRoute) ? 4 : 2;
                }
                i0 i0Var3 = (i0) mVar3;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    boolean zG = i0Var3.g(composeHostRoute.getF34558e());
                    in.swiggy.android.dagger.generated.f fVar = (in.swiggy.android.dagger.generated.f) obj4;
                    Object objU = i0Var3.U();
                    if (zG || objU == w0Var) {
                        objU = fVar.a(composeHostRoute);
                        i0Var3.t0(objU);
                    }
                    g2 g2Var = (g2) objU;
                    androidx.compose.runtime.j.a(h2.f34992a.a(g2Var.b), androidx.compose.runtime.internal.g.d(758240913, new in.swiggy.android.compose.search.navigation.d(g2Var, z2 ? 1 : 0), i0Var3), i0Var3, 56);
                } else {
                    i0Var3.c0();
                }
                return Unit.f87273a;
            case 3:
                ComposeHostRoute composeHostRoute2 = (ComposeHostRoute) obj;
                androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj2;
                int iIntValue4 = ((Number) obj3).intValue();
                composeHostRoute2.getClass();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= (iIntValue4 & 8) == 0 ? ((i0) mVar4).g(composeHostRoute2) : ((i0) mVar4).i(composeHostRoute2) ? 4 : 2;
                }
                i0 i0Var4 = (i0) mVar4;
                if (i0Var4.Z(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    boolean zG2 = i0Var4.g(composeHostRoute2.getF34558e());
                    in.swiggy.android.dagger.generated.f fVar2 = (in.swiggy.android.dagger.generated.f) obj4;
                    Object objU2 = i0Var4.U();
                    if (zG2 || objU2 == w0Var) {
                        objU2 = fVar2.a(composeHostRoute2);
                        i0Var4.t0(objU2);
                    }
                    g2 g2Var2 = (g2) objU2;
                    androidx.compose.runtime.j.a(h2.f34992a.a(g2Var2.b), androidx.compose.runtime.internal.g.d(758240913, new in.swiggy.android.compose.search.navigation.d(g2Var2, z ? 1 : 0), i0Var4), i0Var4, 56);
                } else {
                    i0Var4.c0();
                }
                return Unit.f87273a;
            case 4:
                ComposeHostRoute composeHostRoute3 = (ComposeHostRoute) obj;
                androidx.compose.runtime.m mVar5 = (androidx.compose.runtime.m) obj2;
                int iIntValue5 = ((Number) obj3).intValue();
                composeHostRoute3.getClass();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= (iIntValue5 & 8) == 0 ? ((i0) mVar5).g(composeHostRoute3) : ((i0) mVar5).i(composeHostRoute3) ? 4 : 2;
                }
                i0 i0Var5 = (i0) mVar5;
                if (i0Var5.Z(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    boolean zG3 = i0Var5.g(composeHostRoute3.getF34558e());
                    in.swiggy.android.dagger.generated.f fVar3 = (in.swiggy.android.dagger.generated.f) obj4;
                    Object objU3 = i0Var5.U();
                    if (zG3 || objU3 == w0Var) {
                        objU3 = fVar3.a(composeHostRoute3);
                        i0Var5.t0(objU3);
                    }
                    g2 g2Var3 = (g2) objU3;
                    androidx.compose.runtime.j.a(h2.f34992a.a(g2Var3.b), androidx.compose.runtime.internal.g.d(758240913, new in.swiggy.android.compose.search.navigation.d(g2Var3, i3), i0Var5), i0Var5, 56);
                } else {
                    i0Var5.c0();
                }
                return Unit.f87273a;
            case 5:
                androidx.compose.ui.q qVar = (androidx.compose.ui.q) obj;
                ((Number) obj3).intValue();
                qVar.getClass();
                i0 i0Var6 = (i0) ((androidx.compose.runtime.m) obj2);
                i0Var6.j0(447583587);
                View view = (View) i0Var6.k(AndroidCompositionLocals_androidKt.f7936f);
                in.swiggy.android.dls.compose.minorActionButton.a aVar = (in.swiggy.android.dls.compose.minorActionButton.a) obj4;
                in.swiggy.android.dls.compose.minorActionButton.e eVar = aVar.f44441a;
                i0Var6.j0(1849434622);
                Object objU4 = i0Var6.U();
                Object objE = objU4;
                if (objU4 == w0Var) {
                    objE = androidx.camera.camera2.internal.l.e(i0Var6);
                }
                androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objE;
                i0Var6.s(false);
                i0Var6.j0(-1633490746);
                boolean zI = i0Var6.i(view) | i0Var6.g(aVar);
                Object objU5 = i0Var6.U();
                Object obj5 = objU5;
                if (zI || objU5 == w0Var) {
                    in.swiggy.android.dash.tracking.cards.viewmodels.l lVar2 = new in.swiggy.android.dash.tracking.cards.viewmodels.l(20, view, aVar);
                    i0Var6.t0(lVar2);
                    obj5 = lVar2;
                }
                i0Var6.s(false);
                androidx.compose.ui.q qVarThen = qVar.then(androidx.compose.foundation.p.i(qVar, lVar, null, false, null, null, (Function0) obj5, 28));
                i0Var6.s(false);
                return qVarThen;
            default:
                androidx.compose.ui.q qVar2 = (androidx.compose.ui.q) obj;
                ((Number) obj3).intValue();
                qVar2.getClass();
                i0 i0Var7 = (i0) ((androidx.compose.runtime.m) obj2);
                i0Var7.j0(-1877093371);
                j0 j0Var = (j0) i0Var7.k(k0.f44780a);
                in.swiggy.android.dls.compose.superbutton.y yVar = (in.swiggy.android.dls.compose.superbutton.y) obj4;
                Object dVar = yVar.f44529k;
                in.swiggy.android.dls.compose.superbutton.i iVar = yVar.f44528j;
                if (dVar == null) {
                    dVar = new in.swiggy.android.dls.cardcontainer.d(j0Var.f44774d);
                }
                if (dVar.equals(in.swiggy.android.dls.cardcontainer.f.f44052m)) {
                    i0Var7.j0(-457202);
                    fJ = kotlin.jvm.internal.m.j(i0Var7, in.swiggy.android.dls.h.spacing_0);
                    i0Var7.s(false);
                } else if (dVar.equals(in.swiggy.android.dls.cardcontainer.f.p)) {
                    i0Var7.j0(-454795);
                    fJ = kotlin.jvm.internal.m.j(i0Var7, in.swiggy.android.dls.h.corner_radius_x_small);
                    i0Var7.s(false);
                } else if (dVar.equals(in.swiggy.android.dls.cardcontainer.f.n)) {
                    i0Var7.j0(-452205);
                    fJ = kotlin.jvm.internal.m.j(i0Var7, in.swiggy.android.dls.h.corner_radius_small);
                    i0Var7.s(false);
                } else if (dVar.equals(in.swiggy.android.dls.cardcontainer.f.f44051l)) {
                    i0Var7.j0(-449644);
                    fJ = kotlin.jvm.internal.m.j(i0Var7, in.swiggy.android.dls.h.corner_radius_medium);
                    i0Var7.s(false);
                } else if (dVar.equals(in.swiggy.android.dls.cardcontainer.f.f44050k)) {
                    i0Var7.j0(-447085);
                    fJ = kotlin.jvm.internal.m.j(i0Var7, in.swiggy.android.dls.h.corner_radius_large);
                    i0Var7.s(false);
                } else if (dVar.equals(in.swiggy.android.dls.cardcontainer.f.o)) {
                    i0Var7.j0(-444523);
                    fJ = kotlin.jvm.internal.m.j(i0Var7, in.swiggy.android.dls.h.corner_radius_x_large);
                    i0Var7.s(false);
                } else if (dVar instanceof in.swiggy.android.dls.cardcontainer.d) {
                    i0Var7.j0(-441813);
                    fJ = kotlin.jvm.internal.m.j(i0Var7, ((in.swiggy.android.dls.cardcontainer.d) dVar).f44047k);
                    i0Var7.s(false);
                } else {
                    i0Var7.j0(-13644679);
                    fJ = kotlin.jvm.internal.m.j(i0Var7, in.swiggy.android.dls.h.corner_radius_fifty_percent);
                    i0Var7.s(false);
                }
                if (iVar instanceof in.swiggy.android.dls.compose.superbutton.g) {
                    i0Var7.j0(-434853);
                    i0Var7.s(false);
                    qVarF = androidx.compose.foundation.p.f(qVarF, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0L, androidx.compose.foundation.shape.g.b(fJ));
                } else if (Intrinsics.e(iVar, in.swiggy.android.dls.compose.superbutton.h.f44504c)) {
                    i0Var7.j0(-429267);
                    i0Var7.s(false);
                } else if (Intrinsics.e(iVar, in.swiggy.android.dls.compose.superbutton.h.b)) {
                    i0Var7.j0(-427891);
                    i0Var7.s(false);
                } else if (Intrinsics.e(iVar, in.swiggy.android.dls.compose.superbutton.h.f44505d)) {
                    i0Var7.j0(-426177);
                    float fA = iVar.a();
                    i0Var7.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var7.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var7.s(false);
                    qVarF = androidx.compose.foundation.p.f(qVarF, fA, wVar.o1(), androidx.compose.foundation.shape.g.b(fJ));
                    i0Var7.s(false);
                } else if (Intrinsics.e(iVar, in.swiggy.android.dls.compose.superbutton.h.f44506e)) {
                    i0Var7.j0(-419871);
                    float fA2 = iVar.a();
                    i0Var7.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var7.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var7.s(false);
                    qVarF = androidx.compose.foundation.p.f(qVarF, fA2, wVar2.X1(), androidx.compose.foundation.shape.g.b(fJ));
                    i0Var7.s(false);
                } else {
                    if (!Intrinsics.e(iVar, in.swiggy.android.dls.compose.superbutton.h.f44507f)) {
                        throw defpackage.w.y(-436439, i0Var7, false);
                    }
                    i0Var7.j0(-413536);
                    float fA3 = iVar.a();
                    i0Var7.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var7.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var7.s(false);
                    qVarF = androidx.compose.foundation.p.f(qVarF, fA3, wVar3.m1(), androidx.compose.foundation.shape.g.b(fJ));
                    i0Var7.s(false);
                }
                androidx.compose.ui.q qVarThen2 = qVar2.then(qVarF);
                i0Var7.s(false);
                return qVarThen2;
        }
    }
}
