package com.google.common.collect;

import java.util.Iterator;
import java.util.Map;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class ImmutableMapKeySet<K, V> extends IndexedImmutableSet<K> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f22955e = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImmutableMap f22956d;

    public ImmutableMapKeySet(ImmutableMap immutableMap) {
        this.f22956d = immutableMap;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f22956d.containsKey(obj);
    }

    @Override // com.google.common.collect.IndexedImmutableSet, java.lang.Iterable
    public final void forEach(Consumer consumer) {
        consumer.getClass();
        this.f22956d.forEach(new o0(consumer, 0));
    }

    @Override // com.google.common.collect.ImmutableCollection
    public final boolean g() {
        return true;
    }

    @Override // com.google.common.collect.IndexedImmutableSet
    public final Object get(int i2) {
        return ((Map.Entry) this.f22956d.entrySet().a().get(i2)).getKey();
    }

    @Override // com.google.common.collect.IndexedImmutableSet, com.google.common.collect.ImmutableCollection
    /* JADX INFO: renamed from: h */
    public final t1 iterator() {
        return this.f22956d.i();
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.f22956d.i();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f22956d.size();
    }

    @Override // com.google.common.collect.IndexedImmutableSet, com.google.common.collect.ImmutableCollection, java.util.Collection, java.lang.Iterable
    public final Spliterator spliterator() {
        return this.f22956d.j();
    }
}
