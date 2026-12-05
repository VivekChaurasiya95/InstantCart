package in.swiggy.android.widget.presearchquery.compose;

import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.ui.graphics.u0;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class u implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f76235a;
    public final /* synthetic */ d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function2 f76236c;

    public /* synthetic */ u(d0 d0Var, Function2 function2) {
        this.f76235a = 2;
        this.b = d0Var;
        this.f76236c = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        androidx.compose.ui.q qVarD;
        float f2;
        float f3;
        int i2 = this.f76235a;
        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        final int i3 = 0;
        final Function2 function2 = this.f76236c;
        d0 d0Var = this.b;
        final int i4 = 1;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                b0.h(d0Var, nVar, function2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 1:
                ((Integer) obj2).getClass();
                b0.k(d0Var, function2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 2:
                kotlinx.collections.immutable.b bVar = d0Var.f76161h;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    long jC = androidx.compose.ui.graphics.a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, com.google.android.gms.dynamite.f.b0(i0Var).Q1(), 14);
                    com.google.android.gms.dynamite.f.c0(i0Var).getClass();
                    com.google.android.gms.dynamite.f.c0(i0Var).getClass();
                    androidx.compose.foundation.shape.f fVarD = androidx.compose.foundation.shape.g.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, 24.0f, 3);
                    PreSearchQueryPresentation preSearchQueryPresentation = d0Var.f76157d;
                    n nVar2 = (n) CollectionsKt.firstOrNull(bVar);
                    if ((nVar2 != null ? nVar2.f76225d : null) == PreSearchQueryWidgetKind.IDEAS_FOR_YOU) {
                        i0Var.j0(1400645752);
                        b0.a(d0Var, function2, i0Var, 0);
                        i0Var.s(false);
                        return Unit.f87273a;
                    }
                    i0Var.j0(1396774317);
                    i0Var.s(false);
                    n nVar3 = (n) CollectionsKt.firstOrNull(bVar);
                    if ((nVar3 != null ? nVar3.f76225d : null) == PreSearchQueryWidgetKind.RECENT && preSearchQueryPresentation == PreSearchQueryPresentation.V2 && d0Var.f76164k) {
                        i0Var.j0(1400958325);
                        b0.k(d0Var, function2, i0Var, 0);
                        i0Var.s(false);
                        return Unit.f87273a;
                    }
                    i0Var.j0(1396774317);
                    i0Var.s(false);
                    int i5 = a0.f76141a[d0Var.q.ordinal()];
                    u0 u0Var = androidx.compose.ui.graphics.i0.b;
                    if (i5 == 1) {
                        i0Var.j0(1153578610);
                        qVarD = androidx.compose.foundation.p.d(nVar, com.google.android.gms.dynamite.f.b0(i0Var).Q1(), fVarD);
                        i0Var.s(false);
                    } else {
                        if (i5 != 2) {
                            throw defpackage.w.y(1153576286, i0Var, false);
                        }
                        i0Var.j0(1153584894);
                        if (preSearchQueryPresentation == PreSearchQueryPresentation.V2) {
                            i0Var.j0(1401471530);
                            jC = com.google.android.gms.dynamite.f.b0(i0Var).Q1();
                            i0Var.s(false);
                        } else {
                            i0Var.j0(1401636016);
                            i0Var.s(false);
                        }
                        qVarD = androidx.compose.foundation.p.d(nVar, jC, u0Var);
                        i0Var.s(false);
                    }
                    androidx.compose.ui.q qVarThen = in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar, 1.0f), "layout_pre_search_widget").then(qVarD);
                    androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarThen);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
                    int[] iArr = a0.b;
                    int i6 = iArr[preSearchQueryPresentation.ordinal()];
                    if (i6 == 1) {
                        i0Var.j0(-1855531686);
                        b0.e(d0Var, i0Var, 0);
                        i0Var.s(false);
                    } else {
                        if (i6 != 2) {
                            throw defpackage.w.y(-1855533951, i0Var, false);
                        }
                        i0Var.j0(-1855529222);
                        b0.g(d0Var, i0Var, 0);
                        i0Var.s(false);
                    }
                    int i7 = iArr[preSearchQueryPresentation.ordinal()];
                    if (i7 == 1) {
                        i0Var.j0(-1855524371);
                        i0Var.s(false);
                        f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    } else {
                        if (i7 != 2) {
                            throw defpackage.w.y(-1855526637, i0Var, false);
                        }
                        i0Var.j0(-1855521691);
                        com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                        i0Var.s(false);
                        f2 = 16.0f;
                    }
                    int i8 = iArr[preSearchQueryPresentation.ordinal()];
                    if (i8 == 1) {
                        i0Var.j0(-1855515949);
                        i0Var.s(false);
                        f3 = 6.0f;
                    } else {
                        if (i8 != 2) {
                            throw defpackage.w.y(-1855518331, i0Var, false);
                        }
                        i0Var.j0(-1855512955);
                        com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                        i0Var.s(false);
                        f3 = 8.0f;
                    }
                    com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                    int i9 = d0Var.f76162i;
                    androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar, 1.0f), "flow_recycle_view");
                    com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var, i0Var);
                    in.swiggy.android.dish.dishviewmodels.s.d(f3, 12.0f, i9, androidx.compose.foundation.layout.k.n(qVarJ, 16.0f, f2, 16.0f, b0.m(d0Var.p, i0Var)), androidx.compose.runtime.internal.g.d(123900614, new u(d0Var, function2, 3), i0Var), i0Var, 196992);
                    if (d0Var.f76166m) {
                        i0Var.j0(-1685235369);
                        androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
                        com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                        androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(in.swiggy.android.widget.compose.kit.e.j(n2.g(qVarE, 8.0f), "divider_trending_searches"), com.google.android.gms.dynamite.f.b0(i0Var).r0(), u0Var), i0Var, 0);
                    } else {
                        i0Var.j0(-1692133117);
                    }
                    i0Var.s(false);
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 3:
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    final int i10 = 0;
                    for (Object obj3 : d0Var.f76161h) {
                        int i11 = i10 + 1;
                        if (i10 < 0) {
                            kotlin.collections.a0.p();
                            throw null;
                        }
                        final n nVar4 = (n) obj3;
                        PreSearchQueryPresentation preSearchQueryPresentation2 = d0Var.f76157d;
                        boolean zG = i0Var2.g(function2) | i0Var2.g(nVar4) | i0Var2.e(i10);
                        Object objU = i0Var2.U();
                        if (zG || objU == w0Var) {
                            objU = new Function0() { // from class: in.swiggy.android.widget.presearchquery.compose.x
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    int i12 = i4;
                                    int i13 = i10;
                                    n nVar5 = nVar4;
                                    Function2 function3 = function2;
                                    switch (i12) {
                                        case 0:
                                            function3.invoke(nVar5, Integer.valueOf(i13));
                                            break;
                                        default:
                                            function3.invoke(nVar5, Integer.valueOf(i13));
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var2.t0(objU);
                        }
                        b0.c(nVar4, preSearchQueryPresentation2, (Function0) objU, i0Var2, 0);
                        i10 = i11;
                    }
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            case 4:
                ((Integer) obj2).getClass();
                b0.a(d0Var, function2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            default:
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                i0 i0Var3 = (i0) mVar3;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    final int i12 = 0;
                    for (Object obj4 : d0Var.f76161h) {
                        int i13 = i12 + 1;
                        if (i12 < 0) {
                            kotlin.collections.a0.p();
                            throw null;
                        }
                        final n nVar5 = (n) obj4;
                        boolean zG2 = i0Var3.g(function2) | i0Var3.g(nVar5) | i0Var3.e(i12);
                        Object objU2 = i0Var3.U();
                        if (zG2 || objU2 == w0Var) {
                            objU2 = new Function0() { // from class: in.swiggy.android.widget.presearchquery.compose.x
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    int i14 = i3;
                                    int i15 = i12;
                                    n nVar6 = nVar5;
                                    Function2 function3 = function2;
                                    switch (i14) {
                                        case 0:
                                            function3.invoke(nVar6, Integer.valueOf(i15));
                                            break;
                                        default:
                                            function3.invoke(nVar6, Integer.valueOf(i15));
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var3.t0(objU2);
                        }
                        b0.i(nVar5, (Function0) objU2, null, i0Var3, 0);
                        i12 = i13;
                    }
                } else {
                    i0Var3.c0();
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ u(d0 d0Var, Function2 function2, int i2) {
        this.f76235a = i2;
        this.b = d0Var;
        this.f76236c = function2;
    }

    public /* synthetic */ u(d0 d0Var, Function2 function2, int i2, int i3) {
        this.f76235a = i3;
        this.b = d0Var;
        this.f76236c = function2;
    }
}
