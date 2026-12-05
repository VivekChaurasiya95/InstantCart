package in.swiggy.android.compose.search.result.overlays;

import androidx.compose.ui.layout.a1;
import androidx.compose.ui.layout.b1;
import androidx.compose.ui.layout.s1;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.layout.y0;
import androidx.compose.ui.layout.z0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final class n0 implements z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37093a;

    public /* synthetic */ n0(int i2) {
        this.f37093a = i2;
    }

    @Override // androidx.compose.ui.layout.z0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final a1 mo3measure3p2s80s(b1 b1Var, List list, long j2) {
        int i2 = this.f37093a;
        b1Var.getClass();
        list.getClass();
        switch (i2) {
            case 0:
                List list2 = list;
                ArrayList<t1> arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((y0) it.next()).R(androidx.compose.ui.unit.b.b(j2, 0, 0, 0, 0, 10)));
                }
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                ArrayList arrayListL = kotlin.collections.a0.l(0);
                int iS = 0;
                int iIntValue = 0;
                int iS2 = 0;
                for (t1 t1Var : arrayList) {
                    if (t1Var.f7711a + iS > androidx.compose.ui.unit.b.i(j2)) {
                        iS2 = b1Var.S(12.0f) + iIntValue;
                        iS = 0;
                    }
                    iIntValue = t1Var.b + iS2;
                    if (iIntValue > ((Number) CollectionsKt.c0(arrayListL)).intValue()) {
                        arrayListL.add(Integer.valueOf(iIntValue));
                    }
                    arrayList2.add(new Pair(Integer.valueOf(iS), Integer.valueOf(iS2)));
                    iS += b1Var.S(8.0f) + t1Var.f7711a;
                }
                if (arrayListL.size() > 3) {
                    iIntValue = ((Number) arrayListL.get(3)).intValue();
                }
                return b1Var.c0(androidx.compose.ui.unit.b.i(j2), kotlin.ranges.r.d(iIntValue, androidx.compose.ui.unit.b.j(j2), androidx.compose.ui.unit.b.h(j2)), kotlin.collections.p0.c(), new in.swiggy.android.compose.search.result.l0(5, arrayList, arrayList2));
            case 1:
                t1 t1VarR = ((y0) list.get(0)).R(androidx.compose.ui.unit.b.b(j2, 0, 0, 0, 0, 14));
                int iS3 = b1Var.S(4.0f);
                y0 y0Var = (y0) list.get(1);
                int i3 = t1VarR.f7711a;
                if (!((iS3 >= 0) & (i3 >= 0))) {
                    androidx.compose.ui.unit.j.a("width and height must be >= 0");
                }
                t1 t1VarR2 = y0Var.R(androidx.compose.ui.unit.c.h(i3, i3, iS3, iS3));
                return b1Var.c0(t1VarR.f7711a, t1VarR.b + t1VarR2.b, kotlin.collections.p0.c(), new in.swiggy.android.orderdetails.viewmodel.account.c(9, t1VarR, t1VarR2));
            case 2:
                long jB = androidx.compose.ui.unit.b.b(j2, 0, 0, 0, 0, 10);
                final t1 t1VarR3 = ((y0) list.get(0)).R(jB);
                int iS4 = b1Var.S(34.0f);
                int i4 = androidx.compose.ui.unit.b.i(j2);
                final int i5 = iS4 > i4 ? i4 : iS4;
                y0 y0Var2 = (y0) list.get(1);
                int i6 = androidx.compose.ui.unit.b.i(j2) - i5;
                final t1 t1VarR4 = y0Var2.R(androidx.compose.ui.unit.b.b(jB, 0, i6 < 0 ? 0 : i6, 0, 0, 13));
                final t1 t1VarR5 = ((y0) list.get(2)).R(androidx.compose.ui.unit.b.b(jB, 0, 0, 0, 0, 13));
                int iH = androidx.compose.ui.unit.b.h(j2);
                int i7 = (iH - t1VarR3.b) / 2;
                final int i8 = i7 < 0 ? 0 : i7;
                int i9 = (iH - t1VarR4.b) / 2;
                final int i10 = i9 < 0 ? 0 : i9;
                int iS5 = b1Var.S(43.0f);
                int i11 = iH - t1VarR5.b;
                int i12 = i11 >= 0 ? i11 : 0;
                final int i13 = iS5 > i12 ? i12 : iS5;
                return b1Var.c0(androidx.compose.ui.unit.b.i(j2), iH, kotlin.collections.p0.c(), new Function1() { // from class: in.swiggy.android.widget.searchlanding.loading.compose.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        s1 s1Var = (s1) obj;
                        s1Var.getClass();
                        s1.k(s1Var, t1VarR3, 0, i8);
                        t1 t1Var2 = t1VarR4;
                        int i14 = i5;
                        s1.k(s1Var, t1Var2, i14, i10);
                        s1.k(s1Var, t1VarR5, i14, i13);
                        return Unit.f87273a;
                    }
                });
            default:
                long jB2 = androidx.compose.ui.unit.b.b(j2, 0, 0, 0, 0, 10);
                t1 t1VarR6 = ((y0) list.get(0)).R(jB2);
                t1 t1VarR7 = ((y0) list.get(1)).R(jB2);
                int iS6 = b1Var.S(2.0f);
                int iH2 = ((androidx.compose.ui.unit.b.h(j2) - iS6) - t1VarR6.b) - t1VarR7.b;
                float f2 = (iH2 >= 0 ? iH2 : 0) / 3.0f;
                float f3 = iS6 + f2;
                return b1Var.c0(androidx.compose.ui.unit.b.i(j2), androidx.compose.ui.unit.b.h(j2), kotlin.collections.p0.c(), new androidx.compose.material.e(t1VarR6, kotlin.math.c.b(f3), t1VarR7, kotlin.math.c.b(f3 + t1VarR6.b + f2), 1));
        }
    }
}
