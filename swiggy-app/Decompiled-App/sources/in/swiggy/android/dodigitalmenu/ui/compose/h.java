package in.swiggy.android.dodigitalmenu.ui.compose;

import androidx.compose.foundation.layout.r;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.h2;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import defpackage.w;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class h implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46168a = 0;
    public final /* synthetic */ q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f46169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DMArrowDirection f46170d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.internal.f f46171e;

    public /* synthetic */ h(q qVar, float f2, DMArrowDirection dMArrowDirection, androidx.compose.runtime.internal.f fVar) {
        this.b = qVar;
        this.f46169c = f2;
        this.f46170d = dMArrowDirection;
        this.f46171e = fVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f46168a) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    Object objU = i0Var.U();
                    w0 w0Var = androidx.compose.runtime.l.f6605a;
                    if (objU == w0Var) {
                        objU = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        i0Var.t0(objU);
                    }
                    androidx.compose.animation.core.b bVar = (androidx.compose.animation.core.b) objU;
                    Object objU2 = i0Var.U();
                    if (objU2 == w0Var) {
                        objU2 = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        i0Var.t0(objU2);
                    }
                    androidx.compose.animation.core.b bVar2 = (androidx.compose.animation.core.b) objU2;
                    float fL0 = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).l0();
                    Unit unit = Unit.f87273a;
                    boolean zI = i0Var.i(bVar) | i0Var.i(bVar2) | i0Var.d(fL0);
                    Object objU3 = i0Var.U();
                    if (zI || objU3 == w0Var) {
                        objU3 = new DMTooltipBoxKt$DMTooltipBox$1$1$tooltipPlaceable$1$1$1(bVar, bVar2, fL0, null);
                        i0Var.t0(objU3);
                    }
                    androidx.compose.runtime.j.g(i0Var, unit, (Function2) objU3);
                    q qVarG = h2.g(n.b, in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.dls.dodigitalmenu.f.dm_tooltip_container));
                    boolean zI2 = i0Var.i(bVar) | i0Var.i(bVar2);
                    Object objU4 = i0Var.U();
                    if (zI2 || objU4 == w0Var) {
                        objU4 = new in.swiggy.android.compose.search.result.overlays.i0(bVar, bVar2, 1);
                        i0Var.t0(objU4);
                    }
                    q qVarH = androidx.compose.ui.graphics.i0.h(qVarG, (Function1) objU4);
                    z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
                    int iJ = t.j(i0Var);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    q qVarD = androidx.compose.ui.j.d(i0Var, qVarH);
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
                    Function2 function2 = androidx.compose.ui.node.f.f7800j;
                    if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ))) {
                        w.A(iJ, i0Var, iJ, function2);
                    }
                    androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                    l.a(this.b, this.f46169c, this.f46170d, this.f46171e, i0Var, 0);
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                l.a(this.b, this.f46169c, this.f46170d, this.f46171e, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ h(q qVar, float f2, DMArrowDirection dMArrowDirection, androidx.compose.runtime.internal.f fVar, int i2) {
        this.b = qVar;
        this.f46169c = f2;
        this.f46170d = dMArrowDirection;
        this.f46171e = fVar;
    }
}
