package com.google.common.collect;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class JdkBackedImmutableBiMap<K, V> extends ImmutableBiMap<K, V> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient ImmutableList f22966e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f22967f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f22968g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient JdkBackedImmutableBiMap f22969h;

    public final class InverseEntries extends ImmutableList<Map.Entry<V, K>> {
        public InverseEntries() {
        }

        @Override // com.google.common.collect.ImmutableCollection
        public final boolean g() {
            return false;
        }

        @Override // java.util.List
        public final Object get(int i2) {
            Map.Entry entry = (Map.Entry) JdkBackedImmutableBiMap.this.f22966e.get(i2);
            return new ImmutableEntry(entry.getValue(), entry.getKey());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            return JdkBackedImmutableBiMap.this.f22966e.size();
        }
    }

    public JdkBackedImmutableBiMap(ImmutableList immutableList, HashMap map, HashMap map2) {
        this.f22966e = immutableList;
        this.f22967f = map;
        this.f22968g = map2;
    }

    @Override // com.google.common.collect.ImmutableMap
    public final ImmutableSet d() {
        return new ImmutableMapEntrySet.RegularEntrySet(this, this.f22966e);
    }

    @Override // com.google.common.collect.ImmutableMap
    public final ImmutableSet e() {
        return new ImmutableMapKeySet(this);
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public final Object get(Object obj) {
        return this.f22967f.get(obj);
    }

    @Override // com.google.common.collect.ImmutableBiMap
    public final ImmutableBiMap n() {
        JdkBackedImmutableBiMap jdkBackedImmutableBiMap = this.f22969h;
        if (jdkBackedImmutableBiMap != null) {
            return jdkBackedImmutableBiMap;
        }
        JdkBackedImmutableBiMap jdkBackedImmutableBiMap2 = new JdkBackedImmutableBiMap(new InverseEntries(), this.f22968g, this.f22967f);
        this.f22969h = jdkBackedImmutableBiMap2;
        jdkBackedImmutableBiMap2.f22969h = this;
        return jdkBackedImmutableBiMap2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f22966e.size();
    }
}
