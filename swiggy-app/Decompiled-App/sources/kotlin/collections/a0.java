package kotlin.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes3.dex */
public class a0 extends z {
    public static ArrayList e(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new p(objArr, true));
    }

    public static int f(ArrayList arrayList, Comparable comparable) {
        int size = arrayList.size();
        arrayList.getClass();
        n(arrayList.size(), size);
        int i2 = size - 1;
        int i3 = 0;
        while (i3 <= i2) {
            int i4 = (i3 + i2) >>> 1;
            int iB = kotlin.comparisons.a.b((Comparable) arrayList.get(i4), comparable);
            if (iB < 0) {
                i3 = i4 + 1;
            } else {
                if (iB <= 0) {
                    return i4;
                }
                i2 = i4 - 1;
            }
        }
        return -(i3 + 1);
    }

    public static EmptyList g() {
        return EmptyList.f87280a;
    }

    public static IntRange h(Collection collection) {
        collection.getClass();
        return new IntRange(0, collection.size() - 1, 1);
    }

    public static int i(List list) {
        list.getClass();
        return list.size() - 1;
    }

    public static List j(Object... objArr) {
        if (objArr.length <= 0) {
            return EmptyList.f87280a;
        }
        List listAsList = Arrays.asList(objArr);
        listAsList.getClass();
        return listAsList;
    }

    public static List k(Object obj) {
        return obj != null ? z.c(obj) : EmptyList.f87280a;
    }

    public static ArrayList l(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new p(objArr, true));
    }

    public static final List m(List list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : z.c(list.get(0));
        }
        return EmptyList.f87280a;
    }

    public static final void n(int i2, int i3) {
        if (i3 < 0) {
            com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.j(i3, "fromIndex (0) is greater than toIndex (", ")."));
        } else {
            if (i3 <= i2) {
                return;
            }
            kotlinx.io.a.i(defpackage.w.l("toIndex (", ") is greater than size (", i3, i2, ")."));
        }
    }

    public static void o() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    public static void p() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
