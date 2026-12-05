package in.swiggy.android.search.navigation.tabs.compose;

import androidx.compose.foundation.f2;
import androidx.compose.foundation.l2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.lazy.b0;
import androidx.compose.foundation.w1;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.snapshots.s;
import androidx.compose.runtime.w0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.layout.f0;
import androidx.compose.ui.q;
import in.swiggy.android.compose.mrocart.r;
import in.swiggy.android.dls.compose.theme.w;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class j implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f63411a;
    public final /* synthetic */ h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l2 f63412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f63413d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f63414e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s f63415f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function0 f63416g;

    public /* synthetic */ j(h1 h1Var, l2 l2Var, g1 g1Var, p pVar, s sVar, Function0 function0, int i2) {
        this.f63411a = i2;
        this.b = h1Var;
        this.f63412c = l2Var;
        this.f63413d = g1Var;
        this.f63414e = pVar;
        this.f63415f = sVar;
        this.f63416g = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f63411a) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    androidx.compose.runtime.j.a(w1.f5319a.a(null), androidx.compose.runtime.internal.g.d(-131055535, new j(this.b, this.f63412c, this.f63413d, this.f63414e, this.f63415f, this.f63416g, 1), i0Var), i0Var, 56);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            default:
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                    q qVarE = n2.e(n2.w(nVar, null, 3), 1.0f);
                    Object objU = i0Var2.U();
                    w0 w0Var = androidx.compose.runtime.l.f6605a;
                    if (objU == w0Var) {
                        objU = new r(this.f63413d, 1);
                        i0Var2.t0(objU);
                    }
                    q qVarH = f0.h(qVarE, (Function1) objU);
                    i0Var2.j0(468356887);
                    w wVar = (w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var2.s(false);
                    q qVarJ = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.p.d(qVarH, wVar.Q1(), androidx.compose.ui.graphics.i0.b), "layout_tabs");
                    Unit unit = Unit.f87273a;
                    h1 h1Var = this.b;
                    boolean zG = i0Var2.g(h1Var);
                    Object objU2 = i0Var2.U();
                    if (zG || objU2 == w0Var) {
                        objU2 = new n(h1Var, 0);
                        i0Var2.t0(objU2);
                    }
                    q qVarO = androidx.compose.foundation.layout.k.o(f2.g(androidx.compose.ui.input.pointer.f0.a(qVarJ, unit, (PointerInputEventHandler) objU2), this.f63412c, false), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                    i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var2, 0);
                    int iHashCode = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                    q qVarD = androidx.compose.ui.j.d(i0Var2, qVarO);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function0);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, i2VarA, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                    i0Var2.j0(-589733447);
                    p pVar = this.f63414e;
                    int i2 = 0;
                    for (Object obj3 : pVar.f63432a) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            a0.p();
                            throw null;
                        }
                        c cVar = (c) obj3;
                        boolean zE = Intrinsics.e(cVar.f63397a, pVar.b);
                        s sVar = this.f63415f;
                        boolean zG2 = i0Var2.g(sVar) | i0Var2.e(i2);
                        Object objU3 = i0Var2.U();
                        if (zG2 || objU3 == w0Var) {
                            objU3 = new b0(sVar, i2, 15);
                            i0Var2.t0(objU3);
                        }
                        q qVarH2 = f0.h(nVar, (Function1) objU3);
                        boolean zG3 = i0Var2.g(h1Var) | i0Var2.g(cVar);
                        Object objU4 = i0Var2.U();
                        if (zG3 || objU4 == w0Var) {
                            objU4 = new in.swiggy.android.payment.utility.placeorder.e(7, cVar, h1Var);
                            i0Var2.t0(objU4);
                        }
                        o.b(cVar, zE, this.f63416g, (Function0) objU4, qVarH2, i0Var2, 0);
                        i2 = i3;
                    }
                    i0Var2.s(false);
                    i0Var2.s(true);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
        }
    }
}
