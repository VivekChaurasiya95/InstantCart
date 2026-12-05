package androidx.compose.foundation.text;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class q2 implements androidx.compose.ui.layout.z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f5020a;
    public final Function0 b;

    public q2(Function0 function0, Function0 function1) {
        this.f5020a = function0;
        this.b = function1;
    }

    @Override // androidx.compose.ui.layout.z0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final androidx.compose.ui.layout.a1 mo3measure3p2s80s(androidx.compose.ui.layout.b1 b1Var, List list, long j2) {
        ArrayList arrayList;
        Pair pair;
        ArrayList arrayList2 = new ArrayList(list.size());
        List list2 = list;
        int size = list2.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            if (!(((androidx.compose.ui.layout.y0) obj).m() instanceof r2)) {
                arrayList2.add(obj);
            }
        }
        List list3 = (List) this.b.invoke();
        if (list3 != null) {
            ArrayList arrayList3 = new ArrayList(list3.size());
            int size2 = list3.size();
            int i3 = 0;
            while (i3 < size2) {
                androidx.compose.ui.geometry.c cVar = (androidx.compose.ui.geometry.c) list3.get(i3);
                if (cVar != null) {
                    float f2 = cVar.b;
                    float f3 = cVar.f6993a;
                    androidx.compose.ui.layout.t1 t1VarR = ((androidx.compose.ui.layout.y0) arrayList2.get(i3)).R(androidx.compose.ui.unit.c.b(0, (int) Math.floor(cVar.f6994c - f3), 0, (int) Math.floor(cVar.f6995d - f2), 5));
                    int iRound = Math.round(f3);
                    pair = new Pair(t1VarR, new androidx.compose.ui.unit.k((((long) Math.round(f2)) & 4294967295L) | (((long) iRound) << 32)));
                } else {
                    pair = null;
                }
                ArrayList arrayList4 = arrayList3;
                if (pair != null) {
                    arrayList4.add(pair);
                }
                i3++;
                arrayList3 = arrayList4;
            }
            arrayList = arrayList3;
        } else {
            arrayList = null;
        }
        ArrayList arrayList5 = new ArrayList(list.size());
        int size3 = list2.size();
        for (int i4 = 0; i4 < size3; i4++) {
            Object obj2 = list.get(i4);
            if (((androidx.compose.ui.layout.y0) obj2).m() instanceof r2) {
                arrayList5.add(obj2);
            }
        }
        return b1Var.c0(androidx.compose.ui.unit.b.i(j2), androidx.compose.ui.unit.b.h(j2), kotlin.collections.p0.c(), new androidx.activity.compose.i(21, arrayList, t0.l(arrayList5, this.f5020a)));
    }
}
