package com.google.common.collect;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes4.dex */
public final class n1 extends AbstractSet {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23066a;
    public final /* synthetic */ Set b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Set f23067c;

    public /* synthetic */ n1(Set set, Set set2, int i2) {
        this.f23066a = i2;
        this.b = set;
        this.f23067c = set2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        int i2 = this.f23066a;
        Set set = this.f23067c;
        Set set2 = this.b;
        switch (i2) {
            case 0:
                return set2.contains(obj) || set.contains(obj);
            default:
                return set2.contains(obj) && set.contains(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.f23066a) {
            case 1:
                return this.b.containsAll(collection) && this.f23067c.containsAll(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        int i2 = this.f23066a;
        Set set = this.b;
        Set set2 = this.f23067c;
        switch (i2) {
            case 0:
                return set.isEmpty() && set2.isEmpty();
            default:
                return Collections.disjoint(set2, set);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f23066a) {
            case 0:
                return new m1(this);
            default:
                return new y0(this);
        }
    }

    @Override // java.util.Collection
    public final Stream parallelStream() {
        switch (this.f23066a) {
            case 0:
                return (Stream) stream().parallel();
            default:
                Stream streamParallelStream = this.b.parallelStream();
                Set set = this.f23067c;
                Objects.requireNonNull(set);
                return streamParallelStream.filter(new l1(set, 1));
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean removeIf(Predicate predicate) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        int i2 = this.f23066a;
        Set set = this.f23067c;
        Set set2 = this.b;
        switch (i2) {
            case 0:
                int size = set2.size();
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    if (!set2.contains(it.next())) {
                        size++;
                    }
                }
                return size;
            default:
                Iterator it2 = set2.iterator();
                int i3 = 0;
                while (it2.hasNext()) {
                    if (set.contains(it2.next())) {
                        i3++;
                    }
                }
                return i3;
        }
    }

    @Override // java.util.Collection
    public final Stream stream() {
        int i2 = this.f23066a;
        Set set = this.f23067c;
        Set set2 = this.b;
        switch (i2) {
            case 0:
                return Stream.concat(set2.stream(), set.stream().filter(new l1(set2, 0)));
            default:
                Stream stream = set2.stream();
                Objects.requireNonNull(set);
                return stream.filter(new l1(set, 1));
        }
    }
}
