package in.swiggy.android.compose.instamart.print.composable;

import androidx.appcompat.widget.a1;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.z2;
import androidx.compose.ui.platform.i1;
import com.facebook.internal.x;
import in.swiggy.android.dls.addbutton.AddItemButtonV2Variant;
import in.swiggy.android.dls.addbutton.w;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.presearchquery.compose.b0;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class u implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33583a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f33584c;

    public /* synthetic */ u(int i2, Object obj, Object obj2) {
        this.f33583a = i2;
        this.b = obj;
        this.f33584c = obj2;
    }

    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i2;
        String strValueOf;
        TextStyleV2 textStyleV2;
        float f2;
        int i3;
        int i4 = this.f33583a;
        Object obj5 = this.b;
        Object obj6 = this.f33584c;
        switch (i4) {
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
                if ((iIntValue2 & 48) == 0) {
                    i2 |= ((i0) mVar).e(iIntValue) ? 32 : 16;
                }
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(i2 & 1, (i2 & 147) != 146)) {
                    v vVar = (v) ((List) obj5).get(iIntValue);
                    i0Var.j0(-612337151);
                    in.swiggy.android.widget.rxcards.viewmodels.rig.h.j(vVar, iIntValue != ((List) obj6).size() + (-1), i0Var, 0);
                    i0Var.s(false);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                int iIntValue3 = ((Number) obj2).intValue();
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj3;
                ((Number) obj4).intValue();
                ((androidx.compose.animation.h) obj).getClass();
                k0 k0Var = n2.f3607c;
                androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
                in.swiggy.android.dls.addbutton.g gVar = (in.swiggy.android.dls.addbutton.g) obj5;
                w wVar = (w) obj6;
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3589e, fVar, mVar2, 54);
                i0 i0Var2 = (i0) mVar2;
                int iHashCode = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(mVar2, k0Var);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function0 = androidx.compose.ui.node.f.b;
                i0 i0Var3 = (i0) mVar2;
                i0Var3.n0();
                if (i0Var3.S) {
                    i0Var3.l(function0);
                } else {
                    i0Var3.w0();
                }
                Function2 function2 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(mVar2, i2VarA, function2);
                Function2 function3 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(mVar2, kVarM, function3);
                Function2 function4 = androidx.compose.ui.node.f.f7800j;
                if (i0Var3.S || !Intrinsics.e(i0Var3.U(), Integer.valueOf(iHashCode))) {
                    defpackage.w.A(iHashCode, i0Var3, iHashCode, function4);
                }
                Function2 function5 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(mVar2, qVarD, function5);
                i0Var3.j0(1043118094);
                z2 z2Var = e0.f44707a;
                d0 d0Var = (d0) i0Var3.k(z2Var);
                i0Var3.s(false);
                d0Var.getClass();
                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.k.k(nVar, 8.0f);
                i2 i2VarA2 = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, mVar2, 48);
                int iHashCode2 = Long.hashCode(i0Var3.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(mVar2, qVarK);
                i0Var3.n0();
                if (i0Var3.S) {
                    i0Var3.l(function0);
                } else {
                    i0Var3.w0();
                }
                androidx.compose.runtime.j.r(mVar2, i2VarA2, function2);
                androidx.compose.runtime.j.r(mVar2, kVarM2, function3);
                if (i0Var3.S || !Intrinsics.e(i0Var3.U(), Integer.valueOf(iHashCode2))) {
                    defpackage.w.A(iHashCode2, i0Var3, iHashCode2, function4);
                }
                androidx.compose.runtime.j.r(mVar2, qVarD2, function5);
                i0Var3.j0(-1613622910);
                if (iIntValue3 == 0) {
                    String str = gVar.f43963l;
                    if (str != null) {
                        strValueOf = str.toUpperCase(Locale.ROOT);
                        strValueOf.getClass();
                    } else {
                        strValueOf = null;
                    }
                    if (strValueOf == null) {
                        strValueOf = in.swiggy.android.widget.instamart.grid.di.a.A(mVar2, in.swiggy.android.dls.p.add_button_default_text).toUpperCase(Locale.ROOT);
                        strValueOf.getClass();
                    }
                } else {
                    strValueOf = String.valueOf(iIntValue3);
                }
                String str2 = strValueOf;
                i0Var3.s(false);
                AddItemButtonV2Variant addItemButtonV2Variant = gVar.f43961j;
                if ((wVar instanceof in.swiggy.android.dls.addbutton.s) || (wVar instanceof in.swiggy.android.dls.addbutton.q)) {
                    textStyleV2 = TextStyleV2.SUBHEADING1_NEUTRAL_BOLD;
                } else {
                    textStyleV2 = ((wVar instanceof in.swiggy.android.dls.addbutton.t) && in.swiggy.android.dls.compose.addbutton.n.o(addItemButtonV2Variant)) ? TextStyleV2.SUBHEADING1_NEUTRAL_BOLD : TextStyleV2.BODY2_NEUTRAL_BOLD;
                }
                x.g(str2, textStyleV2, in.swiggy.android.dls.compose.addbutton.n.l(gVar, mVar2), null, 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, mVar2, 0, 0, 8152);
                Integer num = gVar.f43964m;
                if (num == null || iIntValue3 != 0) {
                    num = null;
                }
                i0Var3.j0(-1613608418);
                if (num != null) {
                    androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(num.intValue(), mVar2, 0);
                    androidx.compose.ui.graphics.q qVar = new androidx.compose.ui.graphics.q(androidx.compose.ui.text.android.k.e(in.swiggy.android.dls.compose.addbutton.n.l(gVar, mVar2), mVar2), 5);
                    Integer num2 = gVar.n;
                    i0Var3.j0(-1613599622);
                    androidx.compose.ui.unit.g gVar2 = num2 == null ? null : new androidx.compose.ui.unit.g(((androidx.compose.ui.unit.d) i0Var3.k(i1.f8066h)).n0(num2.intValue()));
                    i0Var3.s(false);
                    i0Var3.j0(-1613600257);
                    if (gVar2 == null) {
                        i0Var3.j0(1043118094);
                        d0 d0Var2 = (d0) i0Var3.k(z2Var);
                        i0Var3.s(false);
                        d0Var2.getClass();
                        f2 = 4.0f;
                    } else {
                        f2 = gVar2.f8729a;
                    }
                    float f3 = f2;
                    i0Var3.s(false);
                    androidx.compose.foundation.p.a(cVarA0, null, androidx.compose.foundation.layout.k.o(nVar, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar, mVar2, 48, 56);
                }
                a1.x(i0Var3, false, true, true);
                break;
            default:
                androidx.compose.foundation.lazy.staggeredgrid.f fVar2 = (androidx.compose.foundation.lazy.staggeredgrid.f) obj;
                int iIntValue4 = ((Number) obj2).intValue();
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj3;
                int iIntValue5 = ((Number) obj4).intValue();
                Function2 function6 = (Function2) obj6;
                if ((iIntValue5 & 6) == 0) {
                    i3 = iIntValue5 | (((i0) mVar3).g(fVar2) ? 4 : 2);
                } else {
                    i3 = iIntValue5;
                }
                if ((iIntValue5 & 48) == 0) {
                    i3 |= ((i0) mVar3).e(iIntValue4) ? 32 : 16;
                }
                i0 i0Var4 = (i0) mVar3;
                if (i0Var4.Z(i3 & 1, (i3 & 147) != 146)) {
                    in.swiggy.android.widget.presearchquery.compose.n nVar2 = (in.swiggy.android.widget.presearchquery.compose.n) ((List) obj5).get(iIntValue4);
                    i0Var4.j0(1084363507);
                    boolean zG = i0Var4.g(function6) | i0Var4.g(nVar2) | ((((i3 & 112) ^ 48) > 32 && i0Var4.e(iIntValue4)) || (i3 & 48) == 32);
                    Object objU = i0Var4.U();
                    if (zG || objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.composer.feature.deliveryInstructions.ui.c(function6, nVar2, iIntValue4, 2);
                        i0Var4.t0(objU);
                    }
                    b0.i(nVar2, (Function0) objU, null, i0Var4, 0);
                    i0Var4.s(false);
                } else {
                    i0Var4.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
