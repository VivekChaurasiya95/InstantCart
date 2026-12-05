package in.swiggy.android.widget.grid.open.item.v4.compose;

import androidx.compose.material.x3;
import androidx.compose.ui.layout.a1;
import androidx.compose.ui.layout.b1;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.layout.y0;
import androidx.compose.ui.layout.z0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class g0 implements z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f72584a;

    public g0(int i2) {
        this.f72584a = i2;
    }

    @Override // androidx.compose.ui.layout.z0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final a1 mo3measure3p2s80s(b1 b1Var, List list, long j2) {
        int i2;
        Integer num;
        b1Var.getClass();
        list.getClass();
        long jB = androidx.compose.ui.unit.b.b(j2, 0, 0, 0, Integer.MAX_VALUE, 2);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        int i3 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            i2 = this.f72584a;
            if (!zHasNext) {
                break;
            }
            y0 y0Var = (y0) it.next();
            if (arrayList.size() < 2) {
                t1 t1VarR = y0Var.R(jB);
                int i4 = t1VarR.f7711a + (arrayList2.isEmpty() ? 0 : i2);
                if (!arrayList2.isEmpty() && i4 + i3 > androidx.compose.ui.unit.b.i(j2)) {
                    arrayList.add(arrayList2);
                    if (arrayList.size() != 2) {
                        arrayList2 = new ArrayList();
                        i3 = 0;
                    }
                }
                if (arrayList.size() < 2) {
                    arrayList2.add(t1VarR);
                    int i5 = t1VarR.f7711a;
                    if (arrayList2.size() == 1) {
                        i2 = 0;
                    }
                    i3 = i5 + i2 + i3;
                }
            }
        }
        if (!arrayList2.isEmpty() && arrayList.size() < 2) {
            arrayList.add(arrayList2);
        }
        Iterator it2 = arrayList.iterator();
        int iIntValue = 0;
        while (it2.hasNext()) {
            Iterator it3 = ((List) it2.next()).iterator();
            if (it3.hasNext()) {
                Integer numValueOf = Integer.valueOf(((t1) it3.next()).b);
                while (it3.hasNext()) {
                    Integer numValueOf2 = Integer.valueOf(((t1) it3.next()).b);
                    if (numValueOf.compareTo(numValueOf2) < 0) {
                        numValueOf = numValueOf2;
                    }
                }
                num = numValueOf;
            } else {
                num = null;
            }
            iIntValue += num != null ? num.intValue() : 0;
        }
        int size = arrayList.size() - 1;
        return b1Var.c0(androidx.compose.ui.unit.b.i(j2), kotlin.ranges.r.d(((size >= 0 ? size : 0) * i2) + iIntValue, androidx.compose.ui.unit.b.j(j2), androidx.compose.ui.unit.b.h(j2)), kotlin.collections.p0.c(), new x3(arrayList, i2, 1));
    }
}
