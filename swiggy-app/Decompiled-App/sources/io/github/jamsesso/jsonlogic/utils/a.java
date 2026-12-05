package io.github.jamsesso.jsonlogic.utils;

import com.google.common.collect.d;
import com.google.gson.JsonArray;
import com.google.gson.internal.c;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements List {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f85781a;

    public a(Object obj) {
        if (obj instanceof List) {
            this.f85781a = (List) ((List) obj).stream().map(new d(4)).collect(Collectors.toList());
            return;
        }
        if (obj != null && obj.getClass().isArray()) {
            this.f85781a = new ArrayList();
            for (int i2 = 0; i2 < Array.getLength(obj); i2++) {
                this.f85781a.add(i2, io.github.jamsesso.jsonlogic.evaluator.b.c(Array.get(obj, i2)));
            }
            return;
        }
        if (obj instanceof JsonArray) {
            this.f85781a = (List) in.swiggy.android.feature.egregiouscart.d.y((JsonArray) obj);
            return;
        }
        if (!(obj instanceof Iterable)) {
            c.t("ArrayLike only works with lists, iterables, arrays, or JsonArray");
            throw null;
        }
        this.f85781a = new ArrayList();
        Iterator it = ((Iterable) obj).iterator();
        while (it.hasNext()) {
            this.f85781a.add(io.github.jamsesso.jsonlogic.evaluator.b.c(it.next()));
        }
    }

    public static boolean a(Object obj) {
        if (obj != null) {
            return (obj instanceof Iterable) || obj.getClass().isArray();
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException("ArrayLike is immutable");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("ArrayLike is immutable");
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("ArrayLike is immutable");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f85781a.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.f85781a.containsAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Iterable) {
            Iterator it = ((Iterable) obj).iterator();
            int i2 = 0;
            while (true) {
                boolean zHasNext = it.hasNext();
                List list = this.f85781a;
                if (!zHasNext) {
                    list.size();
                    break;
                }
                Object next = it.next();
                if (i2 >= list.size() || !Objects.equals(next, list.get(i2))) {
                    return false;
                }
                i2++;
            }
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        return this.f85781a.get(i2);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return this.f85781a.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f85781a.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.f85781a.iterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return this.f85781a.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return this.f85781a.listIterator();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("ArrayLike is immutable");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("ArrayLike is immutable");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("ArrayLike is immutable");
    }

    @Override // java.util.List
    public final Object set(int i2, Object obj) {
        throw new UnsupportedOperationException("ArrayLike is immutable");
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f85781a.size();
    }

    @Override // java.util.List
    public final List subList(int i2, int i3) {
        return this.f85781a.subList(i2, i3);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return this.f85781a.toArray();
    }

    public final String toString() {
        return Arrays.toString(this.f85781a.toArray());
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i2) {
        return this.f85781a.listIterator(i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return this.f85781a.toArray(objArr);
    }

    @Override // java.util.List
    public final void add(int i2, Object obj) {
        throw new UnsupportedOperationException("ArrayLike is immutable");
    }

    @Override // java.util.List
    public final boolean addAll(int i2, Collection collection) {
        throw new UnsupportedOperationException("ArrayLike is immutable");
    }

    @Override // java.util.List
    public final Object remove(int i2) {
        throw new UnsupportedOperationException("ArrayLike is immutable");
    }
}
