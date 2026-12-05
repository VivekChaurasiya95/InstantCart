package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
final class SingletonImmutableSet<E> extends ImmutableSet<E> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Object f23014c;

    public SingletonImmutableSet(Object obj) {
        obj.getClass();
        this.f23014c = obj;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public final ImmutableList a() {
        return new SingletonImmutableList(this.f23014c);
    }

    @Override // com.google.common.collect.ImmutableCollection
    public final int b(int i2, Object[] objArr) {
        objArr[i2] = this.f23014c;
        return i2 + 1;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f23014c.equals(obj);
    }

    @Override // com.google.common.collect.ImmutableCollection
    public final boolean g() {
        return false;
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* JADX INFO: renamed from: h */
    public final t1 iterator() {
        return new z0(this.f23014c);
    }

    @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f23014c.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "[" + this.f23014c.toString() + ']';
    }
}
