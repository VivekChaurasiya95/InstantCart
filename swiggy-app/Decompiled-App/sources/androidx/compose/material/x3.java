package androidx.compose.material;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class x3 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6073a;
    public final /* synthetic */ ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f6074c;

    public /* synthetic */ x3(ArrayList arrayList, int i2, int i3) {
        this.f6073a = i3;
        this.b = arrayList;
        this.f6074c = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Integer num;
        int i2 = this.f6073a;
        int i3 = this.f6074c;
        ArrayList<List> arrayList = this.b;
        androidx.compose.ui.layout.s1 s1Var = (androidx.compose.ui.layout.s1) obj;
        switch (i2) {
            case 0:
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    androidx.compose.ui.layout.t1 t1Var = (androidx.compose.ui.layout.t1) arrayList.get(i4);
                    androidx.compose.ui.layout.s1.k(s1Var, t1Var, 0, (i3 - t1Var.b) / 2);
                }
                break;
            default:
                s1Var.getClass();
                int i5 = 0;
                for (List<androidx.compose.ui.layout.t1> list : arrayList) {
                    Iterator it = list.iterator();
                    if (it.hasNext()) {
                        Integer numValueOf = Integer.valueOf(((androidx.compose.ui.layout.t1) it.next()).b);
                        while (it.hasNext()) {
                            Integer numValueOf2 = Integer.valueOf(((androidx.compose.ui.layout.t1) it.next()).b);
                            if (numValueOf.compareTo(numValueOf2) < 0) {
                                numValueOf = numValueOf2;
                            }
                        }
                        num = numValueOf;
                    } else {
                        num = null;
                    }
                    int iIntValue = num != null ? num.intValue() : 0;
                    int i6 = 0;
                    for (androidx.compose.ui.layout.t1 t1Var2 : list) {
                        androidx.compose.ui.layout.s1.k(s1Var, t1Var2, i6, i5);
                        i6 += t1Var2.f7711a + i3;
                    }
                    i5 += iIntValue + i3;
                }
                break;
        }
        return Unit.f87273a;
    }
}
