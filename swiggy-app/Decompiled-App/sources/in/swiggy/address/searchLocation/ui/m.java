package in.swiggy.address.searchLocation.ui;

import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y2;
import androidx.compose.ui.layout.z0;
import defpackage.w;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.widget.compose.kit.d0;
import in.swiggy.android.widget.primary.filters.compose.kit.PrimaryFilterLoadingBehavior;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final class m implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28852a;
    public final /* synthetic */ List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f28853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f28854d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f28855e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f28856f;

    public m(List list, Function1 function1, Function1 function2, float f2, in.swiggy.android.widget.primary.filters.compose.kit.l lVar) {
        this.f28852a = 2;
        this.b = list;
        this.f28854d = function1;
        this.f28855e = function2;
        this.f28853c = f2;
        this.f28856f = lVar;
    }

    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i2;
        int i3;
        int i4;
        int i5 = this.f28852a;
        float f2 = this.f28853c;
        Object obj5 = this.f28856f;
        androidx.compose.ui.q qVarE = androidx.compose.ui.n.b;
        List list = this.b;
        Object obj6 = this.f28854d;
        Object obj7 = this.f28855e;
        switch (i5) {
            case 0:
                androidx.compose.foundation.lazy.d dVar = (androidx.compose.foundation.lazy.d) obj;
                int iIntValue = ((Number) obj2).intValue();
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                y2 y2Var = (y2) obj5;
                if ((iIntValue2 & 6) == 0) {
                    i2 = iIntValue2 | (((i0) mVar).g(dVar) ? 4 : 2);
                } else {
                    i2 = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i2 |= ((i0) mVar).e(iIntValue) ? 32 : 16;
                }
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(i2 & 1, (i2 & 147) != 146)) {
                    p pVar = (p) list.get(iIntValue);
                    i0Var.j0(1713522687);
                    if (pVar instanceof o) {
                        i0Var.j0(1713552446);
                        n.d(androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.k.m(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(qVarE, 1.0f)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 7), (o) pVar, (in.swiggy.koordinates.core.e) obj6, (in.swiggy.address.searchLocation.actionHandler.a) obj7, ((Boolean) y2Var.getValue()).booleanValue(), i0Var, 0);
                        i0Var.s(false);
                    } else {
                        if (!(pVar instanceof q)) {
                            throw w.y(-1330198396, i0Var, false);
                        }
                        i0Var.j0(1714173686);
                        in.swiggy.address.searchLocation.sources.data.e eVar = ((q) pVar).f28859a;
                        in.swiggy.address.searchLocation.sources.data.j jVar = eVar.b;
                        if (!(jVar instanceof in.swiggy.address.searchLocation.sources.data.i)) {
                            qVarE = n2.e(androidx.compose.foundation.layout.k.m(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, qVarE), 1.0f);
                        }
                        n.a(qVarE, jVar, eVar.f28563a, (in.swiggy.koordinates.core.e) obj6, (in.swiggy.address.searchLocation.actionHandler.a) obj7, ((Boolean) y2Var.getValue()).booleanValue(), jVar instanceof in.swiggy.address.searchLocation.sources.data.k, i0Var, 0, 0);
                        i0Var.s(false);
                    }
                    i0Var.s(false);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 1:
                androidx.compose.foundation.lazy.d dVar2 = (androidx.compose.foundation.lazy.d) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                if ((iIntValue4 & 6) == 0) {
                    i3 = iIntValue4 | (((i0) mVar2).g(dVar2) ? 4 : 2);
                } else {
                    i3 = iIntValue4;
                }
                if ((iIntValue4 & 48) == 0) {
                    i3 |= ((i0) mVar2).e(iIntValue3) ? 32 : 16;
                }
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(i3 & 1, (i3 & 147) != 146)) {
                    in.swiggy.address.searchLocation.sources.data.e eVar2 = (in.swiggy.address.searchLocation.sources.data.e) list.get(iIntValue3);
                    i0Var2.j0(469613509);
                    if (!(eVar2.b instanceof in.swiggy.address.searchLocation.sources.data.i)) {
                        qVarE = n2.e(androidx.compose.foundation.layout.k.m(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, qVarE), 1.0f);
                    }
                    n.a(qVarE, eVar2.b, eVar2.f28563a, (in.swiggy.koordinates.core.e) obj6, (in.swiggy.address.searchLocation.actionHandler.a) obj7, ((Boolean) ((y2) obj5).getValue()).booleanValue(), false, i0Var2, 0, 64);
                    i0Var2.s(false);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            default:
                androidx.compose.foundation.lazy.d dVar3 = (androidx.compose.foundation.lazy.d) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj3;
                int iIntValue6 = ((Number) obj4).intValue();
                Function1 function1 = (Function1) obj7;
                Function1 function2 = (Function1) obj6;
                if ((iIntValue6 & 6) == 0) {
                    i4 = iIntValue6 | (((i0) mVar3).g(dVar3) ? 4 : 2);
                } else {
                    i4 = iIntValue6;
                }
                if ((iIntValue6 & 48) == 0) {
                    i4 |= ((i0) mVar3).e(iIntValue5) ? 32 : 16;
                }
                i0 i0Var3 = (i0) mVar3;
                if (i0Var3.Z(i4 & 1, (i4 & 147) != 146)) {
                    in.swiggy.android.widget.primary.filters.compose.kit.b bVar = (in.swiggy.android.widget.primary.filters.compose.kit.b) list.get(iIntValue5);
                    i0Var3.j0(-1671979316);
                    String str = bVar.f76356a;
                    boolean zG = i0Var3.g(function2) | i0Var3.g(bVar);
                    Object objU = i0Var3.U();
                    w0 w0Var = androidx.compose.runtime.l.f6605a;
                    if (zG || objU == w0Var) {
                        objU = new in.swiggy.android.widget.primary.filters.compose.j(function2, bVar, 0);
                        i0Var3.t0(objU);
                    }
                    androidx.compose.ui.q qVarC = d0.c(qVarE, str, null, (Function0) objU, 6);
                    z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode = Long.hashCode(i0Var3.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var3.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, qVarC);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var3.n0();
                    if (i0Var3.S) {
                        i0Var3.l(function0);
                    } else {
                        i0Var3.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var3, z0VarD, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var3, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var3, qVarD, androidx.compose.ui.node.f.f7794d);
                    boolean zG2 = i0Var3.g(function1) | i0Var3.g(bVar);
                    Object objU2 = i0Var3.U();
                    if (zG2 || objU2 == w0Var) {
                        objU2 = new in.swiggy.android.widget.primary.filters.compose.j(function1, bVar, 1);
                        i0Var3.t0(objU2);
                    }
                    Function0 function3 = (Function0) objU2;
                    in.swiggy.android.widget.primary.filters.compose.kit.l lVar = (in.swiggy.android.widget.primary.filters.compose.kit.l) obj5;
                    boolean z = lVar.f76393g == ThemeColorMode.GourmetDark;
                    PrimaryFilterLoadingBehavior primaryFilterLoadingBehavior = lVar.f76398l;
                    in.swiggy.android.widget.primary.filters.compose.l.c(bVar, function3, this.f28853c, z, primaryFilterLoadingBehavior == PrimaryFilterLoadingBehavior.HideShimmerWithFacetAnimation || primaryFilterLoadingBehavior == PrimaryFilterLoadingBehavior.HideShimmerWithFacetAnimationScrollToTop, i0Var3, 0);
                    i0Var3.s(true);
                    i0Var3.s(false);
                } else {
                    i0Var3.c0();
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ m(List list, float f2, in.swiggy.koordinates.core.e eVar, in.swiggy.address.searchLocation.actionHandler.a aVar, y2 y2Var, int i2) {
        this.f28852a = i2;
        this.b = list;
        this.f28853c = f2;
        this.f28854d = eVar;
        this.f28855e = aVar;
        this.f28856f = y2Var;
    }
}
