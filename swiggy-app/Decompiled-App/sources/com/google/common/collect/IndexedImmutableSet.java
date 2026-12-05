package com.google.common.collect;

import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
abstract class IndexedImmutableSet<E> extends ImmutableSet.CachingAsList<E> {
    @Override // com.google.common.collect.ImmutableCollection
    public final int b(int i2, Object[] objArr) {
        return a().b(i2, objArr);
    }

    @Override // java.lang.Iterable
    public void forEach(Consumer consumer) {
        consumer.getClass();
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            consumer.accept(get(i2));
        }
    }

    public abstract Object get(int i2);

    @Override // com.google.common.collect.ImmutableCollection
    /* JADX INFO: renamed from: h */
    public t1 iterator() {
        return a().iterator();
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.Collection, java.lang.Iterable
    public Spliterator spliterator() {
        return in.swiggy.android.dish.dishviewmodels.s.D(size(), 1297, new j0(this, 2), null);
    }

    @Override // com.google.common.collect.ImmutableSet.CachingAsList
    public final ImmutableList v() {
        return new ImmutableAsList<Object>() { // from class: com.google.common.collect.IndexedImmutableSet.1
            @Override // com.google.common.collect.ImmutableAsList, com.google.common.collect.ImmutableCollection
            public final boolean g() {
                return IndexedImmutableSet.this.g();
            }

            @Override // java.util.List
            public final Object get(int i2) {
                return IndexedImmutableSet.this.get(i2);
            }

            @Override // com.google.common.collect.ImmutableAsList, java.util.AbstractCollection, java.util.Collection, java.util.List
            public final int size() {
                return IndexedImmutableSet.this.size();
            }

            @Override // com.google.common.collect.ImmutableAsList
            public final ImmutableCollection t() {
                return IndexedImmutableSet.this;
            }
        };
    }
}
