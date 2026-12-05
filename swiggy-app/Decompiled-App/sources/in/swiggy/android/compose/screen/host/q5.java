package in.swiggy.android.compose.screen.host;

import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class q5 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35451a;
    public final /* synthetic */ in.swiggy.android.contextualtriggerkit.models.a b;

    public /* synthetic */ q5(in.swiggy.android.contextualtriggerkit.models.a aVar, int i2) {
        this.f35451a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f35451a;
        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
        in.swiggy.android.contextualtriggerkit.models.a aVar = this.b;
        switch (i2) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(r5.f35514m, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar);
                    androidx.compose.foundation.layout.i2 i2VarA = androidx.compose.foundation.layout.g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarM);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                    r5.d(aVar, androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.s(nVar, r5.f35506e), r5.n), i0Var, 48);
                    androidx.compose.foundation.layout.n1.a(i0Var, androidx.compose.foundation.layout.n2.s(nVar, r5.o));
                    com.facebook.internal.x.g(aVar.f39062a, TextStyleV2.BODY2_NEUTRAL_BOLD, aVar.f39066f, androidx.compose.foundation.layout.n2.u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 60.0f, 1, nVar), 2, null, 2, false, null, false, null, null, null, i0Var, 1600560, 0, 8096);
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    androidx.compose.foundation.layout.k0 k0Var = androidx.compose.foundation.layout.n2.f3607c;
                    androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode2 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                    androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, k0Var);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function1 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function1);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var2, kVarM2, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var2, qVarD2, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.ui.g gVar = androidx.compose.ui.b.f6881d;
                    androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
                    r5.d(aVar, androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.s(androidx.compose.foundation.layout.k.o(wVar.a(nVar, gVar), r5.f35508g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), r5.f35506e), r5.f35507f), i0Var2, 0);
                    String str = aVar.b;
                    TextStyleV2 textStyleV2 = TextStyleV2.BODY1_NEUTRAL_REGULAR;
                    TextColor textColor = aVar.f39065e;
                    androidx.compose.ui.q qVarE = androidx.compose.foundation.layout.n2.e(nVar, 1.0f);
                    float f2 = r5.f35509h;
                    float f3 = r5.f35510i;
                    float f4 = r5.f35512k;
                    com.facebook.internal.x.g(str, textStyleV2, textColor, androidx.compose.foundation.layout.k.o(qVarE, f2, f3, f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), 1, null, 1, false, null, false, null, null, null, i0Var2, 1600560, 0, 8096);
                    com.facebook.internal.x.g(aVar.f39063c, TextStyleV2.BODY2_NEUTRAL_BOLD, aVar.f39064d, androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.n2.e(wVar.a(nVar, androidx.compose.ui.b.f6884g), 1.0f), f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4, r5.f35511j, 2), 1, null, 1, false, null, false, null, null, null, i0Var2, 1597488, 0, 8096);
                    i0Var2.s(true);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
