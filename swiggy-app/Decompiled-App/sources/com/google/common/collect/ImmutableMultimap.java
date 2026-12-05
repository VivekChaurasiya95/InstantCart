package com.google.common.collect;

import java.io.Serializable;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ImmutableMultimap<K, V> extends u implements Serializable {
    private static final long serialVersionUID = 0;
    final transient ImmutableMap<K, ? extends ImmutableCollection<V>> map;
    final transient int size;

    public ImmutableMultimap(ImmutableMap immutableMap, int i2) {
        this.map = immutableMap;
        this.size = i2;
    }

    @Override // com.google.common.collect.t
    public final boolean c(Object obj) {
        return obj != null && super.c(obj);
    }

    @Override // com.google.common.collect.e1
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public ImmutableMap b() {
        return this.map;
    }

    public final ImmutableSet e() {
        ImmutableMap<K, ? extends ImmutableCollection<V>> immutableMap = this.map;
        ImmutableSet immutableSet = immutableMap.b;
        if (immutableSet != null) {
            return immutableSet;
        }
        ImmutableSet immutableSetE = immutableMap.e();
        immutableMap.b = immutableSetE;
        return immutableSetE;
    }

    public final Set f() {
        ImmutableMap<K, ? extends ImmutableCollection<V>> immutableMap = this.map;
        ImmutableSet immutableSet = immutableMap.b;
        if (immutableSet != null) {
            return immutableSet;
        }
        ImmutableSet immutableSetE = immutableMap.e();
        immutableMap.b = immutableSetE;
        return immutableSetE;
    }
}
