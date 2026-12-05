package kotlin.collections;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"kotlin/collections/z", "kotlin/collections/a0", "kotlin/collections/b0", "kotlin/collections/c0", "kotlin/collections/d0", "kotlin/collections/e0", "kotlin/collections/f0", "kotlin/collections/g0", "kotlin/collections/h0", "kotlin/collections/CollectionsKt___CollectionsKt"}, d2 = {}, k = 4, mv = {2, 4, 0}, xi = 49)
public final class CollectionsKt extends CollectionsKt___CollectionsKt {
    public static void A0(Iterable iterable, AbstractCollection abstractCollection) {
        iterable.getClass();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    public static float[] B0(Collection collection) {
        collection.getClass();
        float[] fArr = new float[collection.size()];
        Iterator it = collection.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            fArr[i2] = ((Number) it.next()).floatValue();
            i2++;
        }
        return fArr;
    }

    public static HashSet C0(Iterable iterable) {
        iterable.getClass();
        HashSet hashSet = new HashSet(o0.a(b0.q(iterable, 12)));
        A0(iterable, hashSet);
        return hashSet;
    }

    public static int[] D0(Collection collection) {
        collection.getClass();
        int[] iArr = new int[collection.size()];
        Iterator it = collection.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            iArr[i2] = ((Number) it.next()).intValue();
            i2++;
        }
        return iArr;
    }

    public static List E0(Iterable iterable) {
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            return a0.m(CollectionsKt___CollectionsKt.J(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return EmptyList.f87280a;
        }
        if (size != 1) {
            return new ArrayList(collection);
        }
        return z.c(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    public static long[] F0(Collection collection) {
        collection.getClass();
        long[] jArr = new long[collection.size()];
        Iterator it = collection.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            jArr[i2] = ((Number) it.next()).longValue();
            i2++;
        }
        return jArr;
    }

    public static ArrayList G0(Collection collection) {
        collection.getClass();
        return new ArrayList(collection);
    }

    public static LinkedHashSet H0(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            return new LinkedHashSet((Collection) iterable);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        A0(iterable, linkedHashSet);
        return linkedHashSet;
    }

    public static Set I0(Iterable iterable) {
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            A0(iterable, linkedHashSet);
            int size = linkedHashSet.size();
            if (size != 0) {
                return size != 1 ? linkedHashSet : x0.b(linkedHashSet.iterator().next());
            }
            return EmptySet.f87282a;
        }
        Collection collection = (Collection) iterable;
        int size2 = collection.size();
        if (size2 == 0) {
            return EmptySet.f87282a;
        }
        if (size2 == 1) {
            return x0.b(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet(o0.a(collection.size()));
        A0(iterable, linkedHashSet2);
        return linkedHashSet2;
    }

    public static ArrayList J0(ArrayList arrayList, Function1 function1) {
        a1.a(2, 1);
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList((size % 1 == 0 ? 0 : 1) + size);
        e eVar = new e(arrayList);
        for (int i2 = 0; i2 >= 0 && i2 < size; i2++) {
            int i3 = size - i2;
            if (2 <= i3) {
                i3 = 2;
            }
            if (i3 < 2) {
                break;
            }
            eVar.a(i2, i3 + i2);
            arrayList2.add(function1.invoke(eVar));
        }
        return arrayList2;
    }

    public static w L(Iterable iterable) {
        iterable.getClass();
        return new w(iterable, 1);
    }

    public static j0 L0(Iterable iterable) {
        iterable.getClass();
        return new j0(new in.swiggy.android.widget_item_textbanner.c(iterable, 24));
    }

    public static ArrayList M(Iterable iterable, int i2) {
        iterable.getClass();
        return CollectionsKt___CollectionsKt.K(iterable, i2, i2, true);
    }

    public static ArrayList M0(Iterable iterable, Iterable iterable2) {
        iterable.getClass();
        iterable2.getClass();
        Iterator it = iterable.iterator();
        Iterator it2 = iterable2.iterator();
        ArrayList arrayList = new ArrayList(Math.min(b0.q(iterable, 10), b0.q(iterable2, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(new Pair(it.next(), it2.next()));
        }
        return arrayList;
    }

    public static boolean N(Iterable iterable, Object obj) {
        int iIndexOf;
        iterable.getClass();
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(obj);
        }
        if (iterable instanceof List) {
            iIndexOf = ((List) iterable).indexOf(obj);
        } else {
            int i2 = 0;
            for (Object obj2 : iterable) {
                if (i2 < 0) {
                    a0.p();
                    throw null;
                }
                if (Intrinsics.e(obj, obj2)) {
                    iIndexOf = i2;
                } else {
                    i2++;
                }
            }
            iIndexOf = -1;
        }
        return iIndexOf >= 0;
    }

    public static List O(Iterable iterable) {
        iterable.getClass();
        return E0(H0(iterable));
    }

    public static List P(Iterable iterable, int i2) {
        ArrayList arrayList;
        Object objC0;
        iterable.getClass();
        if (i2 < 0) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.j(i2, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i2 == 0) {
            return E0(iterable);
        }
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size() - i2;
            if (size <= 0) {
                return EmptyList.f87280a;
            }
            if (size == 1) {
                if (iterable instanceof List) {
                    objC0 = c0((List) iterable);
                } else {
                    Iterator it = iterable.iterator();
                    if (!it.hasNext()) {
                        com.google.gson.internal.c.u("Collection is empty.");
                        return null;
                    }
                    Object next = it.next();
                    while (it.hasNext()) {
                        next = it.next();
                    }
                    objC0 = next;
                }
                return z.c(objC0);
            }
            arrayList = new ArrayList(size);
            if (iterable instanceof List) {
                if (iterable instanceof RandomAccess) {
                    List list = (List) iterable;
                    int size2 = list.size();
                    while (i2 < size2) {
                        arrayList.add(list.get(i2));
                        i2++;
                    }
                } else {
                    ListIterator listIterator = ((List) iterable).listIterator(i2);
                    while (listIterator.hasNext()) {
                        arrayList.add(listIterator.next());
                    }
                }
                return arrayList;
            }
        } else {
            arrayList = new ArrayList();
        }
        int i3 = 0;
        for (Object obj : iterable) {
            if (i3 >= i2) {
                arrayList.add(obj);
            } else {
                i3++;
            }
        }
        return a0.m(arrayList);
    }

    public static List Q(List list) {
        list.getClass();
        List list2 = list;
        int size = list.size() - 1;
        if (size < 0) {
            size = 0;
        }
        return w0(list2, size);
    }

    public static Object R(Iterable iterable, int i2) {
        iterable.getClass();
        if (iterable instanceof List) {
            return W(i2, (List) iterable);
        }
        if (i2 < 0) {
            return null;
        }
        int i3 = 0;
        for (Object obj : iterable) {
            int i4 = i3 + 1;
            if (i2 == i3) {
                return obj;
            }
            i3 = i4;
        }
        return null;
    }

    public static ArrayList S(Iterable iterable) {
        iterable.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static Object T(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof List) {
            return U((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        com.google.gson.internal.c.u("Collection is empty.");
        return null;
    }

    public static Object U(List list) {
        list.getClass();
        if (!list.isEmpty()) {
            return list.get(0);
        }
        com.google.gson.internal.c.u("List is empty.");
        return null;
    }

    public static Object V(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(0);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static Object W(int i2, List list) {
        list.getClass();
        if (i2 < 0 || i2 >= list.size()) {
            return null;
        }
        return list.get(i2);
    }

    public static int X(List list, Object obj) {
        list.getClass();
        return list.indexOf(obj);
    }

    public static LinkedHashSet Y(Iterable iterable, Iterable iterable2) {
        iterable.getClass();
        iterable2.getClass();
        Collection collectionW = f0.w(iterable2);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : iterable) {
            if (collectionW.contains(obj)) {
                linkedHashSet.add(obj);
            }
        }
        return linkedHashSet;
    }

    public static /* synthetic */ void Z(List list, StringBuilder sb, String str, Function1 function1, int i2) {
        CharSequence charSequence = (i2 & 4) != 0 ? "" : "Errors: ";
        if ((i2 & 64) != 0) {
            function1 = null;
        }
        CollectionsKt___CollectionsKt.I(list, sb, str, charSequence, "", -1, "...", function1);
    }

    public static String a0(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i2, String str, Function1 function1) {
        iterable.getClass();
        charSequence.getClass();
        charSequence2.getClass();
        charSequence3.getClass();
        StringBuilder sb = new StringBuilder();
        CollectionsKt___CollectionsKt.I(iterable, sb, charSequence, charSequence2, charSequence3, i2, str, function1);
        return sb.toString();
    }

    public static /* synthetic */ String b0(Iterable iterable, CharSequence charSequence, String str, String str2, Function1 function1, int i2) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence2 = charSequence;
        String str3 = (i2 & 2) != 0 ? "" : str;
        String str4 = (i2 & 4) != 0 ? "" : str2;
        int i3 = (i2 & 8) != 0 ? -1 : 2;
        if ((i2 & 32) != 0) {
            function1 = null;
        }
        return a0(iterable, charSequence2, str3, str4, i3, "...", function1);
    }

    public static Object c0(List list) {
        list.getClass();
        if (!list.isEmpty()) {
            return androidx.camera.camera2.internal.l.h(1, list);
        }
        com.google.gson.internal.c.u("List is empty.");
        return null;
    }

    public static Object d0(List list) {
        list.getClass();
        if (list.isEmpty()) {
            return null;
        }
        return androidx.camera.camera2.internal.l.h(1, list);
    }

    public static Comparable e0(Iterable iterable) {
        iterable.getClass();
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) < 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    public static Float f0(Iterable iterable) {
        iterable.getClass();
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = ((Number) it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, ((Number) it.next()).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    public static Comparable g0(Iterable iterable) {
        iterable.getClass();
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) > 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    public static ArrayList h0(Iterable iterable, Object obj) {
        iterable.getClass();
        ArrayList arrayList = new ArrayList(b0.q(iterable, 10));
        boolean z = false;
        for (Object obj2 : iterable) {
            boolean z2 = true;
            if (!z && Intrinsics.e(obj2, obj)) {
                z = true;
                z2 = false;
            }
            if (z2) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    public static List i0(Iterable iterable, Iterable iterable2) {
        iterable.getClass();
        iterable2.getClass();
        Collection collectionW = f0.w(iterable2);
        if (collectionW.isEmpty()) {
            return E0(iterable);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (!collectionW.contains(obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static ArrayList j0(Iterable iterable, Collection collection) {
        collection.getClass();
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            f0.u(iterable, arrayList);
            return arrayList;
        }
        Collection collection2 = (Collection) iterable;
        ArrayList arrayList2 = new ArrayList(collection2.size() + collection.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    public static ArrayList k0(Object obj, Collection collection) {
        collection.getClass();
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ArrayList l0(kotlin.ranges.e eVar, kotlin.ranges.e eVar2) {
        if (eVar instanceof Collection) {
            return j0(eVar2, (Collection) eVar);
        }
        ArrayList arrayList = new ArrayList();
        f0.u(eVar, arrayList);
        f0.u(eVar2, arrayList);
        return arrayList;
    }

    public static Object m0(Collection collection, Random.Default r6) {
        collection.getClass();
        r6.getClass();
        if (collection.isEmpty()) {
            com.google.gson.internal.c.u("Collection is empty.");
            return null;
        }
        Collection collection2 = collection;
        int iC = Random.b.c(collection.size());
        boolean z = collection2 instanceof List;
        if (z) {
            return ((List) collection2).get(iC);
        }
        in.swiggy.android.cappingsdk.data.dao.b bVar = new in.swiggy.android.cappingsdk.data.dao.b(iC, 24);
        if (z) {
            List list = (List) collection2;
            if (iC >= 0 && iC < list.size()) {
                return list.get(iC);
            }
            bVar.invoke(Integer.valueOf(iC));
            throw null;
        }
        if (iC < 0) {
            bVar.invoke(Integer.valueOf(iC));
            throw null;
        }
        int i2 = 0;
        for (Object obj : collection2) {
            int i3 = i2 + 1;
            if (iC == i2) {
                return obj;
            }
            i2 = i3;
        }
        bVar.invoke(Integer.valueOf(iC));
        throw null;
    }

    public static List n0(Iterable iterable) {
        iterable.getClass();
        if ((iterable instanceof Collection) && ((Collection) iterable).size() <= 1) {
            return E0(iterable);
        }
        List listJ = CollectionsKt___CollectionsKt.J(iterable);
        Collections.reverse(listJ);
        return listJ;
    }

    public static Object o0(List list) {
        list.getClass();
        int size = list.size();
        if (size == 0) {
            com.google.gson.internal.c.u("List is empty.");
            return null;
        }
        if (size == 1) {
            return list.get(0);
        }
        com.google.gson.internal.c.t("List has more than one element.");
        return null;
    }

    public static Object p0(List list) {
        list.getClass();
        if (list.size() == 1) {
            return list.get(0);
        }
        return null;
    }

    public static List q0(List list, IntRange intRange) {
        list.getClass();
        intRange.getClass();
        return intRange.isEmpty() ? EmptyList.f87280a : E0(list.subList(intRange.f87487a, intRange.b + 1));
    }

    public static List r0(Iterable iterable) {
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            List listJ = CollectionsKt___CollectionsKt.J(iterable);
            e0.s(listJ);
            return listJ;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return E0(iterable);
        }
        Object[] array = collection.toArray(new Comparable[0]);
        Comparable[] comparableArr = (Comparable[]) array;
        comparableArr.getClass();
        if (comparableArr.length > 1) {
            Arrays.sort(comparableArr);
        }
        return u.c(array);
    }

    public static List s0(Comparator comparator, Iterable iterable) {
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            List listJ = CollectionsKt___CollectionsKt.J(iterable);
            e0.t(listJ, comparator);
            return listJ;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return E0(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        array.getClass();
        if (array.length > 1) {
            Arrays.sort(array, comparator);
        }
        List listAsList = Arrays.asList(array);
        listAsList.getClass();
        return listAsList;
    }

    public static LinkedHashSet t0(Iterable iterable, Iterable iterable2) {
        iterable.getClass();
        iterable2.getClass();
        Collection collectionW = f0.w(iterable2);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : iterable) {
            if (!collectionW.contains(obj)) {
                linkedHashSet.add(obj);
            }
        }
        return linkedHashSet;
    }

    public static double u0(Iterable iterable) {
        iterable.getClass();
        Iterator it = iterable.iterator();
        double dDoubleValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        while (it.hasNext()) {
            dDoubleValue += ((Number) it.next()).doubleValue();
        }
        return dDoubleValue;
    }

    public static int v0(Iterable iterable) {
        iterable.getClass();
        Iterator it = iterable.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += ((Number) it.next()).intValue();
        }
        return iIntValue;
    }

    public static List w0(Iterable iterable, int i2) {
        iterable.getClass();
        if (i2 < 0) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.j(i2, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i2 == 0) {
            return EmptyList.f87280a;
        }
        if (iterable instanceof Collection) {
            if (i2 >= ((Collection) iterable).size()) {
                return E0(iterable);
            }
            if (i2 == 1) {
                return z.c(T(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i2);
        Iterator it = iterable.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i3++;
            if (i3 == i2) {
                break;
            }
        }
        return a0.m(arrayList);
    }

    public static List x0(int i2, List list) {
        list.getClass();
        if (i2 < 0) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.j(i2, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i2 == 0) {
            return EmptyList.f87280a;
        }
        int size = list.size();
        if (i2 >= size) {
            return E0(list);
        }
        if (i2 == 1) {
            return z.c(c0(list));
        }
        ArrayList arrayList = new ArrayList(i2);
        if (list instanceof RandomAccess) {
            for (int i3 = size - i2; i3 < size; i3++) {
                arrayList.add(list.get(i3));
            }
        } else {
            ListIterator listIterator = list.listIterator(size - i2);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    public static boolean[] y0(Collection collection) {
        collection.getClass();
        boolean[] zArr = new boolean[collection.size()];
        Iterator it = collection.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            zArr[i2] = ((Boolean) it.next()).booleanValue();
            i2++;
        }
        return zArr;
    }

    public static byte[] z0(ArrayList arrayList) {
        byte[] bArr = new byte[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            bArr[i2] = ((Number) it.next()).byteValue();
            i2++;
        }
        return bArr;
    }
}
