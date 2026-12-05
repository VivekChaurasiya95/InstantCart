package kotlin.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public class f0 extends e0 {
    public static boolean A(List list, Function1 function1) {
        list.getClass();
        function1.getClass();
        return y(list, function1, true);
    }

    public static Object B(ArrayList arrayList) {
        arrayList.getClass();
        if (!arrayList.isEmpty()) {
            return arrayList.remove(0);
        }
        com.google.gson.internal.c.u("List is empty.");
        return null;
    }

    public static Object C(List list) {
        list.getClass();
        if (!list.isEmpty()) {
            return list.remove(list.size() - 1);
        }
        com.google.gson.internal.c.u("List is empty.");
        return null;
    }

    public static Object D(List list) {
        list.getClass();
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(list.size() - 1);
    }

    public static void u(Iterable iterable, Collection collection) {
        collection.getClass();
        iterable.getClass();
        if (iterable instanceof Collection) {
            collection.addAll((Collection) iterable);
            return;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            collection.add(it.next());
        }
    }

    public static void v(Collection collection, Object[] objArr) {
        collection.getClass();
        objArr.getClass();
        List listAsList = Arrays.asList(objArr);
        listAsList.getClass();
        collection.addAll(listAsList);
    }

    public static final Collection w(Iterable iterable) {
        iterable.getClass();
        return iterable instanceof Collection ? (Collection) iterable : CollectionsKt.E0(iterable);
    }

    public static final boolean x(Iterable iterable, Function1 function1, boolean z) {
        Iterator it = iterable.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            if (((Boolean) function1.invoke(it.next())).booleanValue() == z) {
                it.remove();
                z2 = true;
            }
        }
        return z2;
    }

    public static final boolean y(List list, Function1 function1, boolean z) {
        int i2;
        if (!(list instanceof RandomAccess)) {
            list.getClass();
            if ((list instanceof kotlin.jvm.internal.markers.a) && !(list instanceof kotlin.jvm.internal.markers.b)) {
                kotlin.jvm.internal.u.h0(list, "kotlin.collections.MutableIterable");
                throw null;
            }
            try {
                return x(list, function1, z);
            } catch (ClassCastException e2) {
                Intrinsics.h(e2, kotlin.jvm.internal.u.class.getName());
                throw e2;
            }
        }
        int i3 = a0.i(list);
        if (i3 >= 0) {
            int i4 = 0;
            i2 = 0;
            while (true) {
                Object obj = list.get(i4);
                if (((Boolean) function1.invoke(obj)).booleanValue() != z) {
                    if (i2 != i4) {
                        list.set(i2, obj);
                    }
                    i2++;
                }
                if (i4 == i3) {
                    break;
                }
                i4++;
            }
        } else {
            i2 = 0;
        }
        if (i2 >= list.size()) {
            return false;
        }
        int size = list.size() - 1;
        if (i2 <= size) {
            while (true) {
                list.remove(size);
                if (size == i2) {
                    break;
                }
                size--;
            }
        }
        return true;
    }

    public static void z(Iterable iterable, Function1 function1) {
        iterable.getClass();
        x(iterable, function1, true);
    }
}
