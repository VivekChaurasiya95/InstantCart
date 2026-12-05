package com.google.common.collect;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class JdkBackedImmutableSet<E> extends IndexedImmutableSet<E> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f22973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImmutableList f22974e;

    public JdkBackedImmutableSet(HashSet hashSet, ImmutableList immutableList) {
        this.f22973d = hashSet;
        this.f22974e = immutableList;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f22973d.contains(obj);
    }

    @Override // com.google.common.collect.ImmutableCollection
    public final boolean g() {
        return false;
    }

    @Override // com.google.common.collect.IndexedImmutableSet
    public final Object get(int i2) {
        return this.f22974e.get(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f22974e.size();
    }
}
