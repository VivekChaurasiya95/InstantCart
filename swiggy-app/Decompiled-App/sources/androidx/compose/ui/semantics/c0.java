package androidx.compose.ui.semantics;

import androidx.compose.ui.node.f0;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.e0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Comparator[] f8218a;
    public static final Function2 b;

    static {
        Comparator[] comparatorArr = new Comparator[2];
        int i2 = 0;
        while (i2 < 2) {
            i iVar = i2 == 0 ? i.f8222c : i.b;
            androidx.compose.ui.node.b0 b0Var = f0.S;
            comparatorArr[i2] = new androidx.camera.core.streamsharing.a(new androidx.camera.core.streamsharing.a(iVar), 3);
            i2++;
        }
        f8218a = comparatorArr;
        b = SemanticsSortKt$UnmergedConfigComparator$1.b;
    }

    public static final void a(t tVar, ArrayList arrayList, Function1 function1, Function1 function2, androidx.collection.b0 b0Var) {
        n nVar = tVar.f8248d;
        Object objG = nVar.f8241a.g(w.n);
        if (objG == null) {
            objG = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) objG).booleanValue();
        if ((zBooleanValue || ((Boolean) function2.invoke(tVar)).booleanValue()) && ((Boolean) function1.invoke(tVar)).booleanValue()) {
            arrayList.add(tVar);
        }
        if (zBooleanValue) {
            b0Var.i(tVar.f8250f, b(tVar, function1, function2, t.j(7, tVar)));
            return;
        }
        List listJ = t.j(7, tVar);
        int size = listJ.size();
        for (int i2 = 0; i2 < size; i2++) {
            a((t) listJ.get(i2), arrayList, function1, function2, b0Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00d8  */
    public static final ArrayList b(t tVar, Function1 function1, Function1 function2, List list) {
        int i2;
        androidx.collection.b0 b0Var = androidx.collection.q.f2187a;
        androidx.collection.b0 b0Var2 = new androidx.collection.b0();
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            a((t) list.get(i3), arrayList, function1, function2, b0Var2);
        }
        int i4 = 1;
        char c2 = tVar.f8247c.A == LayoutDirection.Rtl ? (char) 1 : (char) 0;
        ArrayList arrayList2 = new ArrayList(arrayList.size() / 2);
        int size2 = arrayList.size() - 1;
        if (size2 >= 0) {
            int i5 = 0;
            while (true) {
                t tVar2 = (t) arrayList.get(i5);
                if (i5 == 0) {
                    i2 = i4;
                    arrayList2.add(new Pair(tVar2.h(), kotlin.collections.a0.l(tVar2)));
                    break;
                }
                float f2 = tVar2.h().b;
                float f3 = tVar2.h().f6995d;
                int i6 = f2 >= f3 ? i4 : 0;
                int size3 = arrayList2.size() - i4;
                if (size3 >= 0) {
                    int i7 = 0;
                    while (true) {
                        androidx.compose.ui.geometry.c cVar = (androidx.compose.ui.geometry.c) ((Pair) arrayList2.get(i7)).f87263a;
                        float f4 = cVar.b;
                        i2 = i4;
                        float f5 = cVar.f6995d;
                        int i8 = f4 >= f5 ? i2 : 0;
                        if (i6 == 0 && i8 == 0 && Math.max(f2, f4) < Math.min(f3, f5)) {
                            arrayList2.set(i7, new Pair(new androidx.compose.ui.geometry.c(Math.max(cVar.f6993a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), Math.max(cVar.b, f2), Math.min(cVar.f6994c, Float.POSITIVE_INFINITY), Math.min(f5, f3)), ((Pair) arrayList2.get(i7)).b));
                            ((List) ((Pair) arrayList2.get(i7)).b).add(tVar2);
                            break;
                        }
                        if (i7 != size3) {
                            i7++;
                            i4 = i2;
                        }
                    }
                } else {
                    i2 = i4;
                }
                arrayList2.add(new Pair(tVar2.h(), kotlin.collections.a0.l(tVar2)));
                break;
                if (i5 == size2) {
                    break;
                }
                i5++;
                i4 = i2;
            }
        } else {
            i2 = 1;
        }
        e0.t(arrayList2, i.f8223d);
        ArrayList arrayList3 = new ArrayList();
        Comparator comparator = f8218a[c2 ^ 1];
        int size4 = arrayList2.size();
        for (int i9 = 0; i9 < size4; i9++) {
            Pair pair = (Pair) arrayList2.get(i9);
            e0.t((List) pair.b, comparator);
            arrayList3.addAll((Collection) pair.b);
        }
        int i10 = i2;
        e0.t(arrayList3, new androidx.camera.core.internal.compat.workaround.a(b, i10));
        int size5 = 0;
        while (size5 <= arrayList3.size() - i10) {
            List list2 = (List) b0Var2.b(((t) arrayList3.get(size5)).f8250f);
            if (list2 != null) {
                if (((Boolean) function2.invoke(arrayList3.get(size5))).booleanValue()) {
                    size5++;
                } else {
                    arrayList3.remove(size5);
                }
                arrayList3.addAll(size5, list2);
                size5 += list2.size();
            } else {
                size5++;
            }
        }
        return arrayList3;
    }
}
