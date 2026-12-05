package in.swiggy.address.ui.editaddressV2;

import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.z;
import androidx.compose.runtime.i0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.q;
import com.facebook.internal.x;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.widget.compose.kit.h0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final class l implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28913a;
    public final /* synthetic */ List b;

    public /* synthetic */ l(List list, int i2) {
        this.f28913a = i2;
        this.b = list;
    }

    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8 = this.f28913a;
        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
        List list = this.b;
        switch (i8) {
            case 0:
                androidx.compose.foundation.lazy.d dVar = (androidx.compose.foundation.lazy.d) obj;
                int iIntValue = ((Number) obj2).intValue();
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                if ((iIntValue2 & 6) == 0) {
                    i2 = iIntValue2 | (((i0) mVar).g(dVar) ? 4 : 2);
                } else {
                    i2 = iIntValue2;
                }
                if ((48 & iIntValue2) == 0) {
                    i2 |= ((i0) mVar).e(iIntValue) ? 32 : 16;
                }
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(i2 & 1, (i2 & 147) != 146)) {
                    in.swiggy.android.composer.feature.addressHalfCard.data.a aVar = (in.swiggy.android.composer.feature.addressHalfCard.data.a) list.get(iIntValue);
                    i0Var.j0(2070241468);
                    Object objU = i0Var.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = i.f28908a;
                        i0Var.t0(objU);
                    }
                    b.c(aVar, false, (Function0) objU, i0Var, 432, 0);
                    i0Var.s(false);
                } else {
                    i0Var.c0();
                }
                break;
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
                    in.swiggy.android.tejas.feature.restaurant.model.l lVar = (in.swiggy.android.tejas.feature.restaurant.model.l) list.get(iIntValue3);
                    i0Var2.j0(274423123);
                    q qVarE = n2.e(nVar, 1.0f);
                    a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var2, 48);
                    int iHashCode = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                    q qVarD = androidx.compose.ui.j.d(i0Var2, qVarE);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function0);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, a0VarA, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                    in.swiggy.android.composer.feature.landing.plan.benefittracker.e.b(null, lVar, i0Var2, 0);
                    i0Var2.s(true);
                    i0Var2.s(false);
                } else {
                    i0Var2.c0();
                }
                break;
            case 2:
                androidx.compose.foundation.lazy.d dVar3 = (androidx.compose.foundation.lazy.d) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj3;
                int iIntValue6 = ((Number) obj4).intValue();
                if ((iIntValue6 & 6) == 0) {
                    i4 = iIntValue6 | (((i0) mVar3).g(dVar3) ? 4 : 2);
                } else {
                    i4 = iIntValue6;
                }
                if ((48 & iIntValue6) == 0) {
                    i4 |= ((i0) mVar3).e(iIntValue5) ? 32 : 16;
                }
                i0 i0Var3 = (i0) mVar3;
                if (i0Var3.Z(i4 & 1, (i4 & 147) != 146)) {
                    in.swiggy.android.composer.feature.manageAddress.state.b bVar = (in.swiggy.android.composer.feature.manageAddress.state.b) list.get(iIntValue5);
                    i0Var3.j0(1100688319);
                    in.swiggy.android.composer.feature.manageAddress.ui.c.a(bVar, i0Var3, 0);
                    i0Var3.s(false);
                } else {
                    i0Var3.c0();
                }
                break;
            case 3:
                androidx.compose.foundation.lazy.d dVar4 = (androidx.compose.foundation.lazy.d) obj;
                int iIntValue7 = ((Number) obj2).intValue();
                androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj3;
                int iIntValue8 = ((Number) obj4).intValue();
                if ((iIntValue8 & 6) == 0) {
                    i5 = iIntValue8 | (((i0) mVar4).g(dVar4) ? 4 : 2);
                } else {
                    i5 = iIntValue8;
                }
                if ((48 & iIntValue8) == 0) {
                    i5 |= ((i0) mVar4).e(iIntValue7) ? 32 : 16;
                }
                i0 i0Var4 = (i0) mVar4;
                if (i0Var4.Z(i5 & 1, (i5 & 147) != 146)) {
                    in.swiggy.android.floatingcta.a aVar2 = (in.swiggy.android.floatingcta.a) list.get(iIntValue7);
                    i0Var4.j0(537356342);
                    b0.e(aVar2, i0Var4, 0);
                    i0Var4.s(false);
                } else {
                    i0Var4.c0();
                }
                break;
            case 4:
                androidx.compose.foundation.lazy.d dVar5 = (androidx.compose.foundation.lazy.d) obj;
                int iIntValue9 = ((Number) obj2).intValue();
                androidx.compose.runtime.m mVar5 = (androidx.compose.runtime.m) obj3;
                int iIntValue10 = ((Number) obj4).intValue();
                if ((iIntValue10 & 6) == 0) {
                    i6 = iIntValue10 | (((i0) mVar5).g(dVar5) ? 4 : 2);
                } else {
                    i6 = iIntValue10;
                }
                if ((48 & iIntValue10) == 0) {
                    i6 |= ((i0) mVar5).e(iIntValue9) ? 32 : 16;
                }
                i0 i0Var5 = (i0) mVar5;
                if (i0Var5.Z(i6 & 1, (i6 & 147) != 146)) {
                    h0 h0Var = (h0) list.get(iIntValue9);
                    i0Var5.j0(-1718602955);
                    in.swiggy.android.rating.compose.screen.i.b(h0Var, i0Var5, 0);
                    i0Var5.s(false);
                } else {
                    i0Var5.c0();
                }
                break;
            default:
                androidx.compose.foundation.lazy.grid.j jVar = (androidx.compose.foundation.lazy.grid.j) obj;
                int iIntValue11 = ((Number) obj2).intValue();
                androidx.compose.runtime.m mVar6 = (androidx.compose.runtime.m) obj3;
                int iIntValue12 = ((Number) obj4).intValue();
                if ((iIntValue12 & 6) == 0) {
                    i7 = iIntValue12 | (((i0) mVar6).g(jVar) ? 4 : 2);
                } else {
                    i7 = iIntValue12;
                }
                if ((48 & iIntValue12) == 0) {
                    i7 |= ((i0) mVar6).e(iIntValue11) ? 32 : 16;
                }
                i0 i0Var6 = (i0) mVar6;
                if (i0Var6.Z(i7 & 1, (i7 & 147) != 146)) {
                    String str = (String) ((ArrayList) list).get(iIntValue11);
                    i0Var6.j0(-713793282);
                    q qVarP = n2.p(nVar, 42.0f, 40.0f);
                    i0Var6.j0(1043118094);
                    d0 d0Var = (d0) i0Var6.k(e0.f44707a);
                    i0Var6.s(false);
                    d0Var.getClass();
                    q qVarO = androidx.compose.foundation.layout.k.o(qVarP, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 7);
                    z0 z0VarD = r.d(androidx.compose.ui.b.f6882e, false);
                    int iHashCode2 = Long.hashCode(i0Var6.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var6.m();
                    q qVarD2 = androidx.compose.ui.j.d(i0Var6, qVarO);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function1 = androidx.compose.ui.node.f.b;
                    i0Var6.n0();
                    if (i0Var6.S) {
                        i0Var6.l(function1);
                    } else {
                        i0Var6.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var6, z0VarD, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var6, kVarM2, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var6, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var6, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var6, qVarD2, androidx.compose.ui.node.f.f7794d);
                    x.f(str, TextStyle.TAG_TEXT, TextColor.TEXT_COLOR_HIGH_EMPHASIS, null, 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, i0Var6, 432, 984);
                    i0Var6.s(true);
                    i0Var6.s(false);
                } else {
                    i0Var6.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
