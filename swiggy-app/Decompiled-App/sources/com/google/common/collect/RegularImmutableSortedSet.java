package com.google.common.collect;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class RegularImmutableSortedSet<E> extends ImmutableSortedSet<E> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final RegularImmutableSortedSet f23005g = new RegularImmutableSortedSet(RegularImmutableList.f22991d, NaturalOrdering.f22977a);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient ImmutableList f23006f;

    public RegularImmutableSortedSet(ImmutableList immutableList, Comparator comparator) {
        super(comparator);
        this.f23006f = immutableList;
    }

    public final int A(Object obj, boolean z) {
        obj.getClass();
        int iBinarySearch = Collections.binarySearch(this.f23006f, obj, this.f22962d);
        if (iBinarySearch >= 0) {
            return z ? iBinarySearch : iBinarySearch + 1;
        }
        return ~iBinarySearch;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public final int b(int i2, Object[] objArr) {
        return this.f23006f.b(i2, objArr);
    }

    @Override // com.google.common.collect.ImmutableCollection
    public final Object[] c() {
        return this.f23006f.c();
    }

    @Override // java.util.NavigableSet
    public final Object ceiling(Object obj) {
        int iA = A(obj, true);
        ImmutableList immutableList = this.f23006f;
        if (iA == immutableList.size()) {
            return null;
        }
        return immutableList.get(iA);
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (obj != null) {
            try {
                if (Collections.binarySearch(this.f23006f, obj, this.f22962d) >= 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        if (collection instanceof i1) {
            collection = ((i1) collection).p0();
        }
        Comparator comparator = this.f22962d;
        if (!s1.f(comparator, collection) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        t1 it = this.f23006f.iterator();
        Iterator<E> it2 = collection.iterator();
        if (!it.hasNext()) {
            return false;
        }
        E next = it2.next();
        Object next2 = it.next();
        while (true) {
            try {
                int iCompare = comparator.compare(next2, next);
                if (iCompare < 0) {
                    if (!it.hasNext()) {
                        return false;
                    }
                    next2 = it.next();
                } else if (iCompare == 0) {
                    if (!it2.hasNext()) {
                        return true;
                    }
                    next = it2.next();
                } else if (iCompare > 0) {
                    return false;
                }
            } catch (ClassCastException | NullPointerException unused) {
                return false;
            }
        }
    }

    @Override // com.google.common.collect.ImmutableCollection
    public final int d() {
        return this.f23006f.d();
    }

    @Override // java.util.NavigableSet
    public final Iterator descendingIterator() {
        return this.f23006f.q().iterator();
    }

    @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        ImmutableList immutableList = this.f23006f;
        if (immutableList.size() != set.size()) {
            return false;
        }
        if (isEmpty()) {
            return true;
        }
        Comparator comparator = this.f22962d;
        if (!s1.f(comparator, set)) {
            return containsAll(set);
        }
        Iterator<E> it = set.iterator();
        try {
            t1 it2 = immutableList.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                E next2 = it.next();
                if (next2 == null || comparator.compare(next, next2) != 0) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NoSuchElementException unused) {
            return false;
        }
    }

    @Override // com.google.common.collect.ImmutableCollection
    public final int f() {
        return this.f23006f.f();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        if (!isEmpty()) {
            return this.f23006f.get(0);
        }
        retrofit2.b.a();
        return null;
    }

    @Override // java.util.NavigableSet
    public final Object floor(Object obj) {
        int iZ = z(obj, true) - 1;
        if (iZ == -1) {
            return null;
        }
        return this.f23006f.get(iZ);
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        this.f23006f.forEach(consumer);
    }

    @Override // com.google.common.collect.ImmutableCollection
    public final boolean g() {
        return this.f23006f.g();
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* JADX INFO: renamed from: h */
    public final t1 iterator() {
        return this.f23006f.iterator();
    }

    @Override // java.util.NavigableSet
    public final Object higher(Object obj) {
        int iA = A(obj, false);
        ImmutableList immutableList = this.f23006f;
        if (iA == immutableList.size()) {
            return null;
        }
        return immutableList.get(iA);
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.f23006f.iterator();
    }

    @Override // java.util.SortedSet
    public final Object last() {
        if (isEmpty()) {
            retrofit2.b.a();
            return null;
        }
        ImmutableList immutableList = this.f23006f;
        return immutableList.get(immutableList.size() - 1);
    }

    @Override // java.util.NavigableSet
    public final Object lower(Object obj) {
        int iZ = z(obj, false) - 1;
        if (iZ == -1) {
            return null;
        }
        return this.f23006f.get(iZ);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f23006f.size();
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.Collection, java.lang.Iterable
    public final Spliterator spliterator() {
        return a().spliterator();
    }

    @Override // com.google.common.collect.ImmutableSet.CachingAsList
    public final ImmutableList v() {
        ImmutableList immutableList = this.f23006f;
        return immutableList.size() <= 1 ? immutableList : new ImmutableSortedAsList(this, immutableList);
    }

    public final RegularImmutableSortedSet y(int i2, int i3) {
        ImmutableList immutableList = this.f23006f;
        if (i2 == 0 && i3 == immutableList.size()) {
            return this;
        }
        Comparator comparator = this.f22962d;
        return i2 < i3 ? new RegularImmutableSortedSet(immutableList.subList(i2, i3), comparator) : ImmutableSortedSet.w(comparator);
    }

    public final int z(Object obj, boolean z) {
        obj.getClass();
        int iBinarySearch = Collections.binarySearch(this.f23006f, obj, this.f22962d);
        if (iBinarySearch >= 0) {
            return z ? iBinarySearch + 1 : iBinarySearch;
        }
        return ~iBinarySearch;
    }
}
