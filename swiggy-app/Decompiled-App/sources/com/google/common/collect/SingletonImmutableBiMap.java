package com.google.common.collect;

import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class SingletonImmutableBiMap<K, V> extends ImmutableBiMap<K, V> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient Object f23009e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient Object f23010f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient ImmutableBiMap f23011g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient ImmutableBiMap f23012h;

    public SingletonImmutableBiMap(Object obj, Object obj2) {
        com.google.android.play.core.appupdate.b.L(obj, obj2);
        this.f23009e = obj;
        this.f23010f = obj2;
        this.f23011g = null;
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f23009e.equals(obj);
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public final boolean containsValue(Object obj) {
        return this.f23010f.equals(obj);
    }

    @Override // com.google.common.collect.ImmutableMap
    public final ImmutableSet d() {
        ImmutableEntry immutableEntry = new ImmutableEntry(this.f23009e, this.f23010f);
        int i2 = ImmutableSet.b;
        return new SingletonImmutableSet(immutableEntry);
    }

    @Override // com.google.common.collect.ImmutableMap
    public final ImmutableSet e() {
        int i2 = ImmutableSet.b;
        return new SingletonImmutableSet(this.f23009e);
    }

    @Override // java.util.Map
    public final void forEach(BiConsumer biConsumer) {
        biConsumer.getClass();
        biConsumer.accept(this.f23009e, this.f23010f);
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public final Object get(Object obj) {
        if (this.f23009e.equals(obj)) {
            return this.f23010f;
        }
        return null;
    }

    @Override // com.google.common.collect.ImmutableBiMap
    public final ImmutableBiMap n() {
        ImmutableBiMap immutableBiMap = this.f23011g;
        if (immutableBiMap != null) {
            return immutableBiMap;
        }
        ImmutableBiMap immutableBiMap2 = this.f23012h;
        if (immutableBiMap2 != null) {
            return immutableBiMap2;
        }
        SingletonImmutableBiMap singletonImmutableBiMap = new SingletonImmutableBiMap(this.f23010f, this.f23009e, this);
        this.f23012h = singletonImmutableBiMap;
        return singletonImmutableBiMap;
    }

    @Override // java.util.Map
    public final int size() {
        return 1;
    }

    public SingletonImmutableBiMap(Object obj, Object obj2, ImmutableBiMap immutableBiMap) {
        this.f23009e = obj;
        this.f23010f = obj2;
        this.f23011g = immutableBiMap;
    }
}
