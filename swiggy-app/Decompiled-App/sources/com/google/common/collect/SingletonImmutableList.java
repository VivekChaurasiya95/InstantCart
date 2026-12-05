package com.google.common.collect;

import java.util.Collections;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
final class SingletonImmutableList<E> extends ImmutableList<E> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Object f23013c;

    public SingletonImmutableList(Object obj) {
        obj.getClass();
        this.f23013c = obj;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public final boolean g() {
        return false;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        com.google.android.gms.dynamite.f.N(i2, 1);
        return this.f23013c;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: h */
    public final t1 iterator() {
        return new z0(this.f23013c);
    }

    @Override // com.google.common.collect.ImmutableList, java.util.List
    /* JADX INFO: renamed from: r */
    public final ImmutableList subList(int i2, int i3) {
        com.google.android.gms.dynamite.f.Q(i2, i3, 1);
        return i2 == i3 ? RegularImmutableList.f22991d : this;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return 1;
    }

    @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection, java.util.Collection, java.lang.Iterable
    public final Spliterator spliterator() {
        return Collections.singleton(this.f23013c).spliterator();
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "[" + this.f23013c.toString() + ']';
    }
}
