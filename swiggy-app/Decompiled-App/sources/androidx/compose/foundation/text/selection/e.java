package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5145a = 1;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f5146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5147d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f5148e;

    public /* synthetic */ e(long j2, String str, boolean z, Function1 function1, int i2) {
        this.b = j2;
        this.f5147d = str;
        this.f5146c = z;
        this.f5148e = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f5145a;
        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
        boolean z = this.f5146c;
        final int i3 = 0;
        Object obj3 = this.f5148e;
        Object obj4 = this.f5147d;
        final int i4 = 1;
        switch (i2) {
            case 0:
                androidx.compose.ui.q qVar = (androidx.compose.ui.q) obj4;
                final l lVar = (l) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    long j2 = this.b;
                    androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                    if (j2 != 9205357640488583168L) {
                        i0Var.j0(3458246);
                        androidx.compose.foundation.layout.g gVar = z ? androidx.compose.foundation.layout.c.b : androidx.compose.foundation.layout.c.f3545a;
                        androidx.compose.ui.q qVarM = n2.m(qVar, androidx.compose.ui.unit.i.b(j2), androidx.compose.ui.unit.i.a(j2), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12);
                        i2 i2VarA = g2.a(gVar, androidx.compose.ui.b.f6887j, i0Var, 0);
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
                        boolean zI = i0Var.i(lVar);
                        Object objU = i0Var.U();
                        if (zI || objU == w0Var) {
                            objU = new Function0() { // from class: androidx.compose.foundation.text.selection.f
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    int i5 = i3;
                                    l lVar2 = lVar;
                                    switch (i5) {
                                        case 0:
                                            return Boolean.valueOf((9223372034707292159L & lVar2.a()) != 9205357640488583168L);
                                        default:
                                            return Boolean.valueOf((9223372034707292159L & lVar2.a()) != 9205357640488583168L);
                                    }
                                }
                            };
                            i0Var.t0(objU);
                        }
                        k.a.o(6, i0Var, nVar, (Function0) objU, z);
                        i0Var.s(true);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(4389176);
                        boolean zI2 = i0Var.i(lVar);
                        Object objU2 = i0Var.U();
                        if (zI2 || objU2 == w0Var) {
                            objU2 = new Function0() { // from class: androidx.compose.foundation.text.selection.f
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    int i5 = i4;
                                    l lVar2 = lVar;
                                    switch (i5) {
                                        case 0:
                                            return Boolean.valueOf((9223372034707292159L & lVar2.a()) != 9205357640488583168L);
                                        default:
                                            return Boolean.valueOf((9223372034707292159L & lVar2.a()) != 9205357640488583168L);
                                    }
                                }
                            };
                            i0Var.t0(objU2);
                        }
                        k.a.o(0, i0Var, qVar, (Function0) objU2, z);
                        i0Var.s(false);
                    }
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.open.item.v4.compose.y.z(this.b, (String) obj4, this.f5146c, androidx.compose.ui.n.b, (Function1) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 2:
                RatingAssetBracket ratingAssetBracket = (RatingAssetBracket) obj4;
                in.swiggy.android.widget.searchsuggestion.itemnew.compose.i iVar = (in.swiggy.android.widget.searchsuggestion.itemnew.compose.i) obj3;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    i0Var2.j0(1043118094);
                    in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var2.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                    i0Var2.s(false);
                    d0Var.getClass();
                    androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(nVar, 8.0f, 3.0f);
                    i2 i2VarA2 = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var2, 48);
                    int iHashCode2 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                    androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarL);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function1 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function1);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, i2VarA2, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var2, kVarM2, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var2, qVarD2, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.widget.grid.rxcards.view.di.b.r0(ratingAssetBracket, z), i0Var2, 0), null, androidx.compose.foundation.layout.k.o(n2.p(nVar, 12.0f, 11.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 7), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 440, 120);
                    n1.a(i0Var2, n2.s(nVar, 1.0f));
                    if (z) {
                        i0Var2.j0(709354277);
                        com.facebook.internal.x.d(null, androidx.compose.ui.text.i.a(iVar.f78213d, new androidx.compose.ui.text.s0(this.b, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534), null), TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, 1, null, 0, false, null, null, false, i0Var2, 28032, 2017);
                        i0Var2.s(false);
                    } else {
                        i0Var2.j0(709818781);
                        com.facebook.internal.x.g(iVar.f78213d, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, null, 1, null, 0, false, null, false, null, null, null, i0Var2, 25008, 0, 8168);
                        i0Var2.s(false);
                    }
                    i0Var2.s(true);
                } else {
                    i0Var2.c0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.dls.im.componentkit.items.compose.c.d((String) obj4, (String) obj3, this.b, this.f5146c, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ e(long j2, boolean z, androidx.compose.ui.q qVar, l lVar) {
        this.b = j2;
        this.f5146c = z;
        this.f5147d = qVar;
        this.f5148e = lVar;
    }

    public /* synthetic */ e(RatingAssetBracket ratingAssetBracket, boolean z, in.swiggy.android.widget.searchsuggestion.itemnew.compose.i iVar, long j2) {
        this.f5147d = ratingAssetBracket;
        this.f5146c = z;
        this.f5148e = iVar;
        this.b = j2;
    }

    public /* synthetic */ e(String str, String str2, long j2, boolean z, int i2) {
        this.f5147d = str;
        this.f5148e = str2;
        this.b = j2;
        this.f5146c = z;
    }
}
