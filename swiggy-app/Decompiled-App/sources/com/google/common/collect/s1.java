package com.google.common.collect;

import java.io.ObjectOutputStream;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes4.dex */
public abstract class s1 {
    public static h1 b(Class cls, String str) {
        try {
            return new h1(cls.getDeclaredField(str));
        } catch (NoSuchFieldException e2) {
            kotlinx.io.a.d(e2);
            return null;
        }
    }

    public static Object c(String str, AbstractCollection abstractCollection) {
        Iterator it = abstractCollection.iterator();
        return it.hasNext() ? it.next() : str;
    }

    public static Object d(Iterable iterable) {
        Object next;
        if (!(iterable instanceof List)) {
            Iterator it = iterable.iterator();
            do {
                next = it.next();
            } while (it.hasNext());
            return next;
        }
        List list = (List) iterable;
        if (!list.isEmpty()) {
            return androidx.camera.camera2.internal.l.h(1, list);
        }
        retrofit2.b.a();
        return null;
    }

    public static Object e(Set set) {
        Iterator it = set.iterator();
        Object next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        StringBuilder sb = new StringBuilder("expected one element but was: <");
        sb.append(next);
        for (int i2 = 0; i2 < 4 && it.hasNext(); i2++) {
            sb.append(", ");
            sb.append(it.next());
        }
        if (it.hasNext()) {
            sb.append(", ...");
        }
        sb.append('>');
        throw new IllegalArgumentException(sb.toString());
    }

    public static boolean f(Comparator comparator, Collection collection) {
        Comparator comparator2;
        comparator.getClass();
        collection.getClass();
        if (collection instanceof SortedSet) {
            comparator2 = ((SortedSet) collection).comparator();
            if (comparator2 == null) {
                comparator2 = NaturalOrdering.f22977a;
            }
        } else {
            if (!(collection instanceof r1)) {
                return false;
            }
            comparator2 = ((r1) collection).comparator();
        }
        return comparator.equals(comparator2);
    }

    public static Object[] g(Set set, Object[] objArr) {
        Set set2;
        if (set instanceof Collection) {
            set2 = set;
        } else {
            Iterator it = set.iterator();
            ArrayList arrayList = new ArrayList();
            it.getClass();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            set2 = arrayList;
        }
        return set2.toArray(objArr);
    }

    public static void h(ImmutableMultimap immutableMultimap, ObjectOutputStream objectOutputStream) {
        objectOutputStream.writeInt(immutableMultimap.b().size());
        for (Map.Entry entry : immutableMultimap.b().entrySet()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeInt(((Collection) entry.getValue()).size());
            Iterator it = ((Collection) entry.getValue()).iterator();
            while (it.hasNext()) {
                objectOutputStream.writeObject(it.next());
            }
        }
    }

    public abstract Map a();
}
