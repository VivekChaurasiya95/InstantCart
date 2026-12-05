package in.swiggy.android.widget.presearchquery.compose;

import androidx.compose.ui.layout.a1;
import androidx.compose.ui.layout.b1;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.layout.y0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes8.dex */
public final class q implements z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f76230a;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LayoutDirection f76231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f76232d;

    public q(float f2, float f3, LayoutDirection layoutDirection, int i2) {
        this.f76230a = f2;
        this.b = f3;
        this.f76231c = layoutDirection;
        this.f76232d = i2;
    }

    @Override // androidx.compose.ui.layout.z0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final a1 mo3measure3p2s80s(b1 b1Var, List list, long j2) {
        b1Var.getClass();
        list.getClass();
        long jB = androidx.compose.ui.unit.b.b(j2, 0, 0, 0, 0, 10);
        List list2 = list;
        ArrayList<t1> arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((y0) it.next()).R(jB));
        }
        int i2 = androidx.compose.ui.unit.b.i(j2);
        int iS = b1Var.S(this.f76230a);
        int iS2 = b1Var.S(this.b);
        int iS3 = b1Var.S(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(arrayList, 10));
        for (t1 t1Var : arrayList) {
            arrayList2.add(new c(t1Var.f7711a, t1Var.b));
        }
        LayoutDirection layoutDirection = LayoutDirection.Rtl;
        LayoutDirection layoutDirection2 = this.f76231c;
        d dVarJ = in.swiggy.android.dish.dishviewmodels.s.j(arrayList2, i2, iS, iS2, layoutDirection2 == layoutDirection ? iS3 : 0, layoutDirection2 == layoutDirection ? 0 : iS3);
        ArrayList arrayList3 = dVarJ.b;
        d dVarJ2 = in.swiggy.android.dish.dishviewmodels.s.j(arrayList2, i2, iS, iS2, 0, iS3);
        int i3 = this.f76232d;
        return b1Var.c0(kotlin.ranges.r.d(androidx.compose.ui.unit.b.e(j2) ? androidx.compose.ui.unit.b.i(j2) : dVarJ.f76155d, androidx.compose.ui.unit.b.k(j2), androidx.compose.ui.unit.b.i(j2)), kotlin.ranges.r.d((i3 <= 0 || arrayList3.size() <= i3) ? dVarJ.f76154c : ((Number) arrayList3.get(i3)).intValue(), androidx.compose.ui.unit.b.j(j2), androidx.compose.ui.unit.b.h(j2)), p0.c(), new in.swiggy.android.widget.animated.carousel.compose.factory.a(22, dVarJ2, arrayList));
    }
}
