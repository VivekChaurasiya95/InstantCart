package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.Enum;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Spliterator;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class ImmutableEnumMap<K extends Enum<K>, V> extends ImmutableMap.IteratorBasedImmutableMap<K, V> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient EnumMap f22935e;

    public static class EnumSerializedForm<K extends Enum<K>, V> implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final EnumMap f22936a;

        public EnumSerializedForm(EnumMap enumMap) {
            this.f22936a = enumMap;
        }

        public Object readResolve() {
            return new ImmutableEnumMap(this.f22936a);
        }
    }

    public ImmutableEnumMap(EnumMap enumMap) {
        this.f22935e = enumMap;
        com.google.android.gms.dynamite.f.K(!enumMap.isEmpty());
    }

    public static ImmutableMap n(EnumMap enumMap) {
        int size = enumMap.size();
        if (size == 0) {
            return RegularImmutableMap.f22993h;
        }
        if (size != 1) {
            return new ImmutableEnumMap(enumMap);
        }
        Map.Entry entry = (Map.Entry) s1.e(enumMap.entrySet());
        return new SingletonImmutableBiMap((Enum) entry.getKey(), entry.getValue());
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use EnumSerializedForm");
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f22935e.containsKey(obj);
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ImmutableEnumMap) {
            obj = ((ImmutableEnumMap) obj).f22935e;
        }
        return this.f22935e.equals(obj);
    }

    @Override // java.util.Map
    public final void forEach(BiConsumer biConsumer) {
        this.f22935e.forEach(biConsumer);
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public final Object get(Object obj) {
        return this.f22935e.get(obj);
    }

    @Override // com.google.common.collect.ImmutableMap
    public final t1 i() {
        Iterator<K> it = this.f22935e.keySet().iterator();
        it.getClass();
        return it instanceof t1 ? (t1) it : new x0(it, 0);
    }

    @Override // com.google.common.collect.ImmutableMap
    public final Spliterator j() {
        return this.f22935e.keySet().spliterator();
    }

    @Override // java.util.Map
    public final int size() {
        return this.f22935e.size();
    }

    @Override // com.google.common.collect.ImmutableMap
    public Object writeReplace() {
        return new EnumSerializedForm(this.f22935e);
    }
}
