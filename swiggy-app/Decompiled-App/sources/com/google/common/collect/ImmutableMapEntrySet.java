package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Map;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
abstract class ImmutableMapEntrySet<K, V> extends ImmutableSet.CachingAsList<Map.Entry<K, V>> {

    /* JADX INFO: loaded from: classes4.dex */
    public static class EntrySetSerializedForm<K, V> implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ImmutableMap f22952a;

        public EntrySetSerializedForm(ImmutableMap immutableMap) {
            this.f22952a = immutableMap;
        }

        public Object readResolve() {
            return this.f22952a.entrySet();
        }
    }

    public static final class RegularEntrySet<K, V> extends ImmutableMapEntrySet<K, V> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final transient ImmutableMap f22953d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final transient ImmutableList f22954e;

        public RegularEntrySet(ImmutableMap immutableMap, ImmutableList immutableList) {
            this.f22953d = immutableMap;
            this.f22954e = immutableList;
        }

        @Override // com.google.common.collect.ImmutableCollection
        public final int b(int i2, Object[] objArr) {
            return this.f22954e.b(i2, objArr);
        }

        @Override // java.lang.Iterable
        public final void forEach(Consumer consumer) {
            this.f22954e.forEach(consumer);
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* JADX INFO: renamed from: h */
        public final t1 iterator() {
            return this.f22954e.iterator();
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator iterator() {
            return this.f22954e.iterator();
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.Collection, java.lang.Iterable
        public final Spliterator spliterator() {
            return this.f22954e.spliterator();
        }

        @Override // com.google.common.collect.ImmutableSet.CachingAsList
        public final ImmutableList v() {
            return new RegularImmutableAsList(this, this.f22954e);
        }

        @Override // com.google.common.collect.ImmutableMapEntrySet
        public final ImmutableMap w() {
            return this.f22953d;
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use EntrySetSerializedForm");
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object obj2 = w().get(entry.getKey());
        return obj2 != null && obj2.equals(entry.getValue());
    }

    @Override // com.google.common.collect.ImmutableCollection
    public final boolean g() {
        w().getClass();
        return false;
    }

    @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
    public int hashCode() {
        return w().hashCode();
    }

    @Override // com.google.common.collect.ImmutableSet
    public boolean n() {
        ImmutableMap immutableMapW = w();
        immutableMapW.getClass();
        return immutableMapW instanceof RegularImmutableBiMap;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return w().size();
    }

    public abstract ImmutableMap w();

    @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return new EntrySetSerializedForm(w());
    }
}
