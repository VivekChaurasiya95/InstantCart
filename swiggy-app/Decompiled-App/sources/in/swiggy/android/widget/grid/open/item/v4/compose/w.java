package in.swiggy.android.widget.grid.open.item.v4.compose;

import androidx.compose.ui.layout.a1;
import androidx.compose.ui.layout.b1;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.layout.y0;
import androidx.compose.ui.layout.z0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class w implements z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f72819a;
    public final /* synthetic */ int b;

    public w(List list, int i2) {
        this.f72819a = list;
        this.b = i2;
    }

    public static final t1 c(int i2, int i3, long j2, List list) {
        int i4;
        if (i3 == Integer.MAX_VALUE) {
            i4 = Integer.MAX_VALUE;
        } else {
            if (i3 < 0) {
                i3 = 0;
            }
            i4 = i3;
        }
        return ((y0) list.get(i2)).R(androidx.compose.ui.unit.b.b(j2, 0, i4, 0, 0, 13));
    }

    @Override // androidx.compose.ui.layout.z0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final a1 mo3measure3p2s80s(b1 b1Var, List list, long j2) {
        int i2;
        boolean z;
        b1Var.getClass();
        list.getClass();
        long jB = androidx.compose.ui.unit.b.b(j2, 0, Integer.MAX_VALUE, 0, 0, 8);
        int i3 = Integer.MAX_VALUE;
        int i4 = androidx.compose.ui.unit.b.e(j2) ? androidx.compose.ui.unit.b.i(j2) : Integer.MAX_VALUE;
        int i5 = 1;
        int size = list.size() - 1;
        int size2 = this.f72819a.size();
        int i6 = 0;
        int i7 = 0;
        int iO = 0;
        while (true) {
            i2 = this.b;
            if (i6 >= size2) {
                z = true;
                break;
            }
            int iO2 = ((y0) list.get(i6)).O(Integer.MAX_VALUE) + (i7 > 0 ? i2 : 0);
            if (i7 > 0 && iO + iO2 > i4) {
                z = false;
                break;
            }
            iO += iO2;
            i7++;
            i6++;
        }
        int iO3 = !z ? ((y0) list.get(size)).O(Integer.MAX_VALUE) : 0;
        if (!z) {
            while (i7 > 1 && iO + i2 + iO3 > i4) {
                iO -= ((y0) list.get(i7 - 1)).O(Integer.MAX_VALUE) + i2;
                i7--;
            }
        }
        Integer num = null;
        t1 t1VarC = !z ? c(size, Integer.MAX_VALUE, jB, list) : null;
        if (t1VarC != null) {
            iO3 = t1VarC.f7711a;
        }
        ArrayList arrayList = new ArrayList(i7);
        int i8 = 0;
        int i9 = 0;
        while (i8 < i7) {
            if (i4 != i3) {
                if (!z && i7 == i5) {
                    int i10 = (i4 - i2) - iO3;
                    if (i10 < 0) {
                        i10 = 0;
                    }
                    i3 = i10;
                } else if (z && i7 == i5) {
                    i3 = i4;
                }
            }
            t1 t1VarC2 = c(i8, i3, jB, list);
            i9 += t1VarC2.f7711a + (!arrayList.isEmpty() ? i2 : 0);
            arrayList.add(t1VarC2);
            i8++;
            i3 = Integer.MAX_VALUE;
            i5 = 1;
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Integer numValueOf = Integer.valueOf(((t1) it.next()).b);
            loop3: while (true) {
                num = numValueOf;
                do {
                    if (!it.hasNext()) {
                        break loop3;
                    }
                    numValueOf = Integer.valueOf(((t1) it.next()).b);
                } while (num.compareTo(numValueOf) >= 0);
            }
        }
        int iIntValue = num != null ? num.intValue() : 0;
        if (t1VarC != null) {
            iIntValue = Math.max(iIntValue, t1VarC.b);
        }
        int i11 = androidx.compose.ui.unit.b.e(j2) ? androidx.compose.ui.unit.b.i(j2) : kotlin.ranges.r.d(i9 + (t1VarC != null ? i2 + t1VarC.f7711a : 0), androidx.compose.ui.unit.b.k(j2), androidx.compose.ui.unit.b.i(j2));
        int iD = kotlin.ranges.r.d(iIntValue, androidx.compose.ui.unit.b.j(j2), androidx.compose.ui.unit.b.h(j2));
        return b1Var.c0(i11, iD, kotlin.collections.p0.c(), new in.swiggy.android.composer.feature.remindNudge.d(iD, i2, 2, arrayList, t1VarC));
    }
}
