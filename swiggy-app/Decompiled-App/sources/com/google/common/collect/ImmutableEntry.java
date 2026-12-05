package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
class ImmutableEntry<K, V> extends r implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f22934a;
    public final Object b;

    public ImmutableEntry(Object obj, Object obj2) {
        this.f22934a = obj;
        this.b = obj2;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f22934a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.b;
    }

    @Override // com.google.common.collect.r, java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }
}
