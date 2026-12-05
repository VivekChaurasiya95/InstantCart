package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
class RegularImmutableBiMap<K, V> extends ImmutableBiMap<K, V> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final RegularImmutableBiMap f22980k = new RegularImmutableBiMap(null, null, ImmutableMap.f22945d, 0, 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient ImmutableMapEntry[] f22981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient ImmutableMapEntry[] f22982f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient Map.Entry[] f22983g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient int f22984h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final transient int f22985i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public transient ImmutableBiMap f22986j;

    public final class Inverse extends ImmutableBiMap<V, K> {

        public final class InverseEntrySet extends ImmutableMapEntrySet<V, K> {
            public InverseEntrySet() {
            }

            @Override // java.lang.Iterable
            public final void forEach(Consumer consumer) {
                a().forEach(consumer);
            }

            @Override // com.google.common.collect.ImmutableCollection
            /* JADX INFO: renamed from: h */
            public final t1 iterator() {
                return a().iterator();
            }

            @Override // com.google.common.collect.ImmutableMapEntrySet, com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
            public final int hashCode() {
                return RegularImmutableBiMap.this.f22985i;
            }

            @Override // com.google.common.collect.ImmutableMapEntrySet, com.google.common.collect.ImmutableSet
            public final boolean n() {
                return true;
            }

            @Override // com.google.common.collect.ImmutableSet.CachingAsList
            public final ImmutableList v() {
                return new ImmutableAsList<Map.Entry<Object, Object>>() { // from class: com.google.common.collect.RegularImmutableBiMap.Inverse.InverseEntrySet.1
                    @Override // java.util.List
                    public final Object get(int i2) {
                        Map.Entry entry = RegularImmutableBiMap.this.f22983g[i2];
                        return new ImmutableEntry(entry.getValue(), entry.getKey());
                    }

                    @Override // com.google.common.collect.ImmutableAsList
                    public final ImmutableCollection t() {
                        return InverseEntrySet.this;
                    }
                };
            }

            @Override // com.google.common.collect.ImmutableMapEntrySet
            public final ImmutableMap w() {
                return Inverse.this;
            }
        }

        public Inverse() {
        }

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Use InverseSerializedForm");
        }

        @Override // com.google.common.collect.ImmutableMap
        public final ImmutableSet d() {
            return new InverseEntrySet();
        }

        @Override // com.google.common.collect.ImmutableMap
        public final ImmutableSet e() {
            return new ImmutableMapKeySet(this);
        }

        @Override // java.util.Map
        public final void forEach(BiConsumer biConsumer) {
            biConsumer.getClass();
            RegularImmutableBiMap.this.forEach(new o0(biConsumer, 4));
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public final Object get(Object obj) {
            RegularImmutableBiMap regularImmutableBiMap = RegularImmutableBiMap.this;
            ImmutableMapEntry[] immutableMapEntryArr = regularImmutableBiMap.f22982f;
            if (obj == null || immutableMapEntryArr == null) {
                return null;
            }
            for (ImmutableMapEntry immutableMapEntryB = immutableMapEntryArr[regularImmutableBiMap.f22984h & in.swiggy.android.feature.logout.a.j0(obj.hashCode())]; immutableMapEntryB != null; immutableMapEntryB = immutableMapEntryB.b()) {
                if (obj.equals(immutableMapEntryB.b)) {
                    return immutableMapEntryB.f22934a;
                }
            }
            return null;
        }

        @Override // com.google.common.collect.ImmutableBiMap
        public final ImmutableBiMap n() {
            return RegularImmutableBiMap.this;
        }

        @Override // java.util.Map
        public final int size() {
            return RegularImmutableBiMap.this.size();
        }

        @Override // com.google.common.collect.ImmutableBiMap, com.google.common.collect.ImmutableMap
        public Object writeReplace() {
            return new InverseSerializedForm(RegularImmutableBiMap.this);
        }
    }

    public static class InverseSerializedForm<K, V> implements Serializable {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ImmutableBiMap f22990a;

        public InverseSerializedForm(ImmutableBiMap immutableBiMap) {
            this.f22990a = immutableBiMap;
        }

        public Object readResolve() {
            return this.f22990a.n();
        }
    }

    public RegularImmutableBiMap(ImmutableMapEntry[] immutableMapEntryArr, ImmutableMapEntry[] immutableMapEntryArr2, Map.Entry[] entryArr, int i2, int i3) {
        this.f22981e = immutableMapEntryArr;
        this.f22982f = immutableMapEntryArr2;
        this.f22983g = entryArr;
        this.f22984h = i2;
        this.f22985i = i3;
    }

    @Override // com.google.common.collect.ImmutableMap
    public final ImmutableSet d() {
        if (isEmpty()) {
            int i2 = ImmutableSet.b;
            return RegularImmutableSet.f23000i;
        }
        Map.Entry[] entryArr = this.f22983g;
        return new ImmutableMapEntrySet.RegularEntrySet(this, ImmutableList.i(entryArr.length, entryArr));
    }

    @Override // com.google.common.collect.ImmutableMap
    public final ImmutableSet e() {
        return new ImmutableMapKeySet(this);
    }

    @Override // java.util.Map
    public final void forEach(BiConsumer biConsumer) {
        biConsumer.getClass();
        for (Map.Entry entry : this.f22983g) {
            biConsumer.accept(entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public final Object get(Object obj) {
        return RegularImmutableMap.q(obj, this.f22981e, this.f22984h);
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public final int hashCode() {
        return this.f22985i;
    }

    @Override // com.google.common.collect.ImmutableBiMap
    public final ImmutableBiMap n() {
        if (isEmpty()) {
            return f22980k;
        }
        ImmutableBiMap immutableBiMap = this.f22986j;
        if (immutableBiMap != null) {
            return immutableBiMap;
        }
        Inverse inverse = new Inverse();
        this.f22986j = inverse;
        return inverse;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f22983g.length;
    }
}
