package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ImmutableBiMap<K, V> extends ImmutableBiMapFauxverideShim<K, V> implements Map {

    public static class SerializedForm<K, V> extends ImmutableMap.SerializedForm<K, V> {
        private static final long serialVersionUID = 0;

        @Override // com.google.common.collect.ImmutableMap.SerializedForm
        public final n0 a(int i2) {
            return new i0(i2);
        }
    }

    public static ImmutableBiMap o(Object obj, Object obj2) {
        return new SingletonImmutableBiMap(obj, obj2);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // com.google.common.collect.ImmutableMap
    public final ImmutableCollection f() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.ImmutableMap
    /* JADX INFO: renamed from: m */
    public final ImmutableCollection values() {
        ImmutableBiMap immutableBiMapN = n();
        ImmutableSet immutableSet = immutableBiMapN.b;
        if (immutableSet != null) {
            return immutableSet;
        }
        ImmutableSet immutableSetE = immutableBiMapN.e();
        immutableBiMapN.b = immutableSetE;
        return immutableSetE;
    }

    public abstract ImmutableBiMap n();

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public final Collection values() {
        ImmutableBiMap immutableBiMapN = n();
        ImmutableSet immutableSet = immutableBiMapN.b;
        if (immutableSet != null) {
            return immutableSet;
        }
        ImmutableSet immutableSetE = immutableBiMapN.e();
        immutableBiMapN.b = immutableSetE;
        return immutableSetE;
    }

    @Override // com.google.common.collect.ImmutableMap
    public Object writeReplace() {
        return new SerializedForm(this);
    }
}
