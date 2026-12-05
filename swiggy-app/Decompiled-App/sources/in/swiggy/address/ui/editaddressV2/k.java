package in.swiggy.address.ui.editaddressV2;

import android.view.View;
import androidx.appcompat.widget.a1;
import androidx.compose.foundation.c0;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.p;
import androidx.compose.material.f0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w2;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.q;
import com.facebook.internal.x;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.widget.presearchquery.compose.z;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class k implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28910a;
    public final /* synthetic */ List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f28911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f28912d;

    public /* synthetic */ k(List list, Object obj, Object obj2, int i2) {
        this.f28910a = i2;
        this.b = list;
        this.f28911c = obj;
        this.f28912d = obj2;
    }

    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i2;
        int i3;
        int i4;
        TextColor textColor;
        long jR0;
        q qVarD;
        boolean z;
        int i5;
        int i6;
        int i7;
        int i8 = this.f28910a;
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        List list = this.b;
        Object obj5 = this.f28911c;
        Object obj6 = this.f28912d;
        int i9 = 2;
        switch (i8) {
            case 0:
                androidx.compose.foundation.lazy.d dVar = (androidx.compose.foundation.lazy.d) obj;
                int iIntValue = ((Number) obj2).intValue();
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                Function0 function0 = (Function0) obj6;
                Function1 function1 = (Function1) obj5;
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
                    in.swiggy.android.composer.feature.addressHalfCard.data.a aVar = (in.swiggy.android.composer.feature.addressHalfCard.data.a) list.get(iIntValue);
                    i0Var.j0(-1343061704);
                    boolean zI = i0Var.i(aVar) | i0Var.g(function1) | i0Var.g(function0);
                    Object objU = i0Var.U();
                    if (zI || objU == w0Var) {
                        objU = new in.swiggy.address.requestAddress.ui.h(1, aVar, function1, function0);
                        i0Var.t0(objU);
                    }
                    b.c(aVar, false, (Function0) objU, i0Var, 0, 2);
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
                in.swiggy.address.v5.actionHandler.a aVar2 = (in.swiggy.address.v5.actionHandler.a) obj6;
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
                    in.swiggy.address.ui.map.data.c cVar = (in.swiggy.address.ui.map.data.c) list.get(iIntValue3);
                    i0Var2.j0(-1571206368);
                    String str = cVar.f28924a;
                    in.swiggy.address.ui.map.data.c cVar2 = ((in.swiggy.address.v5.ui.k) obj5).f29064h;
                    boolean zE = Intrinsics.e(str, cVar2 != null ? cVar2.f28924a : null);
                    String str2 = cVar.b;
                    androidx.compose.ui.semantics.k kVar = new androidx.compose.ui.semantics.k(3);
                    boolean zI2 = i0Var2.i(aVar2) | i0Var2.i(cVar);
                    Object objU2 = i0Var2.U();
                    if (zI2 || objU2 == w0Var) {
                        objU2 = new in.swiggy.address.requestAddress.ui.g(1, aVar2, cVar);
                        i0Var2.t0(objU2);
                    }
                    in.swiggy.address.v5.ui.map.c.f(0, i0Var2, androidx.compose.foundation.selection.c.b(zE, kVar, (Function0) objU2), str2, zE);
                    i0Var2.s(false);
                } else {
                    i0Var2.c0();
                }
                break;
            case 2:
                androidx.compose.foundation.lazy.grid.j jVar = (androidx.compose.foundation.lazy.grid.j) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj3;
                int iIntValue6 = ((Number) obj4).intValue();
                in.swiggy.android.composer.feature.calendar.data.b bVar = (in.swiggy.android.composer.feature.calendar.data.b) obj6;
                Function2 function2 = (Function2) obj5;
                if ((iIntValue6 & 6) == 0) {
                    i4 = iIntValue6 | (((i0) mVar3).g(jVar) ? 4 : 2);
                } else {
                    i4 = iIntValue6;
                }
                if ((iIntValue6 & 48) == 0) {
                    i4 |= ((i0) mVar3).e(iIntValue5) ? 32 : 16;
                }
                i0 i0Var3 = (i0) mVar3;
                if (i0Var3.Z(i4 & 1, (i4 & 147) != 146)) {
                    in.swiggy.android.composer.feature.calendar.data.a aVar3 = (in.swiggy.android.composer.feature.calendar.data.a) ((ArrayList) list).get(iIntValue5);
                    i0Var3.j0(-1211382505);
                    h1 h1Var = aVar3.f37838d;
                    boolean z2 = aVar3.f37839e;
                    boolean z3 = aVar3.f37840f;
                    w2 w2Var = (w2) h1Var;
                    if (((Boolean) w2Var.getValue()).booleanValue()) {
                        textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
                    } else if (z3) {
                        textColor = z2 ? TextColor.TEXT_COLOR_BUTTON_SECONDARY : TextColor.TEXT_COLOR_MED_EMPHASIS;
                    } else {
                        textColor = z2 ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS : TextColor.TEXT_COLOR_LOW_EMPHASIS;
                    }
                    TextColor textColor2 = textColor;
                    androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                    q qVarP = n2.p(nVar, 42.0f, 42.0f);
                    boolean z4 = aVar3.f37839e;
                    boolean zG = i0Var3.g(function2) | i0Var3.i(aVar3) | i0Var3.i(bVar);
                    Object objU3 = i0Var3.U();
                    if (zG || objU3 == w0Var) {
                        objU3 = new in.swiggy.address.requestAddress.ui.h(i9, function2, aVar3, bVar);
                        i0Var3.t0(objU3);
                    }
                    q qVarK = p.k(qVarP, z4, null, null, null, (Function0) objU3, 14);
                    androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
                    z0 z0VarD = r.d(gVar, false);
                    int iHashCode = Long.hashCode(i0Var3.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var3.m();
                    q qVarD2 = androidx.compose.ui.j.d(i0Var3, qVarK);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function3 = androidx.compose.ui.node.f.b;
                    i0Var3.n0();
                    if (i0Var3.S) {
                        i0Var3.l(function3);
                    } else {
                        i0Var3.w0();
                    }
                    Function2 function4 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var3, z0VarD, function4);
                    Function2 function5 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var3, kVarM, function5);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    Function2 function6 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var3, numValueOf, function6);
                    Function1 function7 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var3, function7);
                    Function2 function8 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var3, qVarD2, function8);
                    if (((Boolean) w2Var.getValue()).booleanValue() || z3) {
                        i0Var3.j0(-1779363818);
                        if (((Boolean) w2Var.getValue()).booleanValue()) {
                            i0Var3.j0(-1779313722);
                            i0Var3.j0(468356887);
                            w wVar = (w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                            i0Var3.s(false);
                            jR0 = wVar.g();
                            i0Var3.s(false);
                        } else if (z2) {
                            i0Var3.j0(-1779202556);
                            i0Var3.j0(468356887);
                            w wVar2 = (w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                            i0Var3.s(false);
                            jR0 = wVar2.S0();
                            i0Var3.s(false);
                        } else {
                            i0Var3.j0(-1779105526);
                            i0Var3.j0(468356887);
                            w wVar3 = (w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                            i0Var3.s(false);
                            jR0 = wVar3.r0();
                            i0Var3.s(false);
                        }
                        qVarD = p.d(n2.p(nVar, 26.0f, 26.0f), jR0, androidx.compose.foundation.shape.g.f4514a);
                        z = false;
                        i0Var3.s(false);
                    } else {
                        i0Var3.j0(-1778761891);
                        i0Var3.s(false);
                        qVarD = n2.p(nVar, 26.0f, 26.0f);
                        z = false;
                    }
                    TextStyle textStyle = z3 ? TextStyle.BODY2_BOLD : TextStyle.BODY2_MEDIUM;
                    z0 z0VarD2 = r.d(gVar, z);
                    int iHashCode2 = Long.hashCode(i0Var3.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
                    q qVarD3 = androidx.compose.ui.j.d(i0Var3, qVarD);
                    i0Var3.n0();
                    if (i0Var3.S) {
                        i0Var3.l(function3);
                    } else {
                        i0Var3.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var3, z0VarD2, function4);
                    androidx.compose.runtime.j.r(i0Var3, kVarM2, function5);
                    androidx.activity.a.u(iHashCode2, i0Var3, function6, i0Var3, function7);
                    androidx.compose.runtime.j.r(i0Var3, qVarD3, function8);
                    x.f(String.valueOf(aVar3.f37837c), textStyle, textColor2, null, 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, i0Var3, 0, 984);
                    a1.x(i0Var3, true, true, false);
                } else {
                    i0Var3.c0();
                }
                break;
            case 3:
                androidx.compose.foundation.lazy.d dVar3 = (androidx.compose.foundation.lazy.d) obj;
                int iIntValue7 = ((Number) obj2).intValue();
                androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj3;
                int iIntValue8 = ((Number) obj4).intValue();
                Function2 function9 = (Function2) obj6;
                if ((iIntValue8 & 6) == 0) {
                    i5 = iIntValue8 | (((i0) mVar4).g(dVar3) ? 4 : 2);
                } else {
                    i5 = iIntValue8;
                }
                if ((iIntValue8 & 48) == 0) {
                    i5 |= ((i0) mVar4).e(iIntValue7) ? 32 : 16;
                }
                i0 i0Var4 = (i0) mVar4;
                if (i0Var4.Z(i5 & 1, (i5 & 147) != 146)) {
                    in.swiggy.android.composer.feature.deliveryInstructions.data.e eVar = (in.swiggy.android.composer.feature.deliveryInstructions.data.e) list.get(iIntValue7);
                    i0Var4.j0(-1503940628);
                    String str3 = eVar.b;
                    String str4 = eVar.f37865c;
                    boolean z5 = eVar.f37868f;
                    String str5 = z5 ? eVar.f37866d : eVar.f37867e;
                    boolean z6 = eVar.f37869g;
                    ThemeType themeType = (ThemeType) obj5;
                    boolean zG2 = ((((i5 & 112) ^ 48) > 32 && i0Var4.e(iIntValue7)) || (i5 & 48) == 32) | i0Var4.g(function9) | i0Var4.g(eVar);
                    Object objU4 = i0Var4.U();
                    if (zG2 || objU4 == w0Var) {
                        objU4 = new in.swiggy.android.composer.feature.deliveryInstructions.ui.c(function9, eVar, iIntValue7, 0);
                        i0Var4.t0(objU4);
                    }
                    com.payu.crashlogger.e.d(str3, str4, str5, z5, z6, themeType, (Function0) objU4, i0Var4, 0);
                    i0Var4.s(false);
                } else {
                    i0Var4.c0();
                }
                break;
            case 4:
                androidx.compose.foundation.lazy.d dVar4 = (androidx.compose.foundation.lazy.d) obj;
                int iIntValue9 = ((Number) obj2).intValue();
                androidx.compose.runtime.m mVar5 = (androidx.compose.runtime.m) obj3;
                int iIntValue10 = ((Number) obj4).intValue();
                Function1 function10 = (Function1) obj5;
                List list2 = (List) obj6;
                if ((iIntValue10 & 6) == 0) {
                    i6 = iIntValue10 | (((i0) mVar5).g(dVar4) ? 4 : 2);
                } else {
                    i6 = iIntValue10;
                }
                if ((iIntValue10 & 48) == 0) {
                    i6 |= ((i0) mVar5).e(iIntValue9) ? 32 : 16;
                }
                i0 i0Var5 = (i0) mVar5;
                if (i0Var5.Z(i6 & 1, (i6 & 147) != 146)) {
                    i0Var5.j0(-1264604831);
                    q qVarE = n2.e(androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, 8.0f, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 4), 1.0f);
                    i0Var5.j0(468356887);
                    w wVar4 = (w) i0Var5.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var5.s(false);
                    c0 c0VarA = com.facebook.appevents.j.a(wVar4.j0(), 1.0f);
                    androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(30.0f);
                    boolean zG3 = ((((i6 & 112) ^ 48) > 32 && i0Var5.e(iIntValue9)) || (i6 & 48) == 32) | i0Var5.g(function10) | i0Var5.i(list2);
                    Object objU5 = i0Var5.U();
                    if (zG3 || objU5 == w0Var) {
                        objU5 = new in.swiggy.android.composer.feature.deliveryInstructions.ui.c(function10, list2, iIntValue9, 1);
                        i0Var5.t0(objU5);
                    }
                    f0.d((Function0) objU5, qVarE, fVarB, 0L, c0VarA, androidx.compose.runtime.internal.g.d(739667203, new in.swiggy.android.composer.feature.voiceSearch.ui.c(list2, iIntValue9), i0Var5), i0Var5, 308);
                    i0Var5.s(false);
                } else {
                    i0Var5.c0();
                }
                break;
            default:
                androidx.compose.foundation.lazy.staggeredgrid.f fVar = (androidx.compose.foundation.lazy.staggeredgrid.f) obj;
                int iIntValue11 = ((Number) obj2).intValue();
                androidx.compose.runtime.m mVar6 = (androidx.compose.runtime.m) obj3;
                int iIntValue12 = ((Number) obj4).intValue();
                Function2 function11 = (Function2) obj6;
                View view = (View) obj5;
                if ((iIntValue12 & 6) == 0) {
                    i7 = iIntValue12 | (((i0) mVar6).g(fVar) ? 4 : 2);
                } else {
                    i7 = iIntValue12;
                }
                if ((iIntValue12 & 48) == 0) {
                    i7 |= ((i0) mVar6).e(iIntValue11) ? 32 : 16;
                }
                i0 i0Var6 = (i0) mVar6;
                if (i0Var6.Z(i7 & 1, (i7 & 147) != 146)) {
                    in.swiggy.android.widget.presearchquery.compose.n nVar2 = (in.swiggy.android.widget.presearchquery.compose.n) list.get(iIntValue11);
                    i0Var6.j0(-1278840434);
                    in.swiggy.android.widget.presearchquery.compose.b bVar2 = new in.swiggy.android.widget.presearchquery.compose.b(nVar2.b, new in.swiggy.android.widget.presearchquery.compose.a(a0.j("#0050FF", "#DD20E3", "#FFD04D0E"), a0.j("#336541E4", "#33C048C8", "#336541E4")));
                    boolean zI3 = i0Var6.i(view) | i0Var6.g(function11) | i0Var6.g(nVar2) | ((((i7 & 112) ^ 48) > 32 && i0Var6.e(iIntValue11)) || (i7 & 48) == 32);
                    Object objU6 = i0Var6.U();
                    if (zI3 || objU6 == w0Var) {
                        objU6 = new z(view, function11, nVar2, iIntValue11);
                        i0Var6.t0(objU6);
                    }
                    in.swiggy.android.discovery.viewmodels.l.c(bVar2, (Function0) objU6, null, i0Var6, 0);
                    i0Var6.s(false);
                } else {
                    i0Var6.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
