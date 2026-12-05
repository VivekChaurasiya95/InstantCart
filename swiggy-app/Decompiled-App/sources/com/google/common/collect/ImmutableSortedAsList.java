package com.google.common.collect;

import java.util.Collections;
import java.util.Comparator;
import java.util.Objects;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
final class ImmutableSortedAsList<E> extends RegularImmutableAsList<E> implements r1 {
    @Override // com.google.common.collect.r1
    public final Comparator comparator() {
        return ((ImmutableSortedSet) this.f22978c).f22962d;
    }

    @Override // com.google.common.collect.ImmutableAsList, com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000c  */
    @Override // com.google.common.collect.ImmutableList, java.util.List
    public final int indexOf(Object obj) {
        int iBinarySearch;
        RegularImmutableSortedSet regularImmutableSortedSet = (RegularImmutableSortedSet) ((ImmutableSortedSet) this.f22978c);
        regularImmutableSortedSet.getClass();
        if (obj == null) {
            iBinarySearch = -1;
        } else {
            try {
                iBinarySearch = Collections.binarySearch(regularImmutableSortedSet.f23006f, obj, regularImmutableSortedSet.f22962d);
                if (iBinarySearch < 0) {
                    iBinarySearch = -1;
                }
            } catch (ClassCastException unused) {
            }
        }
        if (iBinarySearch < 0 || !get(iBinarySearch).equals(obj)) {
            return -1;
        }
        return iBinarySearch;
    }

    @Override // com.google.common.collect.ImmutableList, java.util.List
    public final int lastIndexOf(Object obj) {
        return indexOf(obj);
    }

    @Override // com.google.common.collect.ImmutableList
    public final ImmutableList s(int i2, int i3) {
        return new RegularImmutableSortedSet(super.s(i2, i3), ((ImmutableSortedSet) this.f22978c).f22962d).a();
    }

    @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection, java.util.Collection, java.lang.Iterable
    public final Spliterator spliterator() {
        int size = size();
        ImmutableList immutableList = this.f22979d;
        Objects.requireNonNull(immutableList);
        return in.swiggy.android.dish.dishviewmodels.s.D(size, 1301, new j0(immutableList, 1), ((ImmutableSortedSet) this.f22978c).f22962d);
    }

    @Override // com.google.common.collect.RegularImmutableAsList, com.google.common.collect.ImmutableAsList
    public final ImmutableCollection t() {
        return (ImmutableSortedSet) this.f22978c;
    }
}
