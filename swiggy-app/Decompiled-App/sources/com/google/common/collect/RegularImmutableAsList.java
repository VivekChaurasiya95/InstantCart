package com.google.common.collect;

import java.util.ListIterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
class RegularImmutableAsList<E> extends ImmutableAsList<E> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImmutableCollection f22978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImmutableList f22979d;

    public RegularImmutableAsList(ImmutableCollection immutableCollection, Object[] objArr) {
        this(immutableCollection, ImmutableList.i(objArr.length, objArr));
    }

    @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
    public final int b(int i2, Object[] objArr) {
        return this.f22979d.b(i2, objArr);
    }

    @Override // com.google.common.collect.ImmutableCollection
    public final Object[] c() {
        return this.f22979d.c();
    }

    @Override // com.google.common.collect.ImmutableCollection
    public final int d() {
        return this.f22979d.d();
    }

    @Override // com.google.common.collect.ImmutableCollection
    public final int f() {
        return this.f22979d.f();
    }

    @Override // com.google.common.collect.ImmutableList, java.lang.Iterable
    public final void forEach(Consumer consumer) {
        this.f22979d.forEach(consumer);
    }

    @Override // java.util.List
    public final Object get(int i2) {
        return this.f22979d.get(i2);
    }

    @Override // com.google.common.collect.ImmutableList
    /* JADX INFO: renamed from: l */
    public final a listIterator(int i2) {
        return this.f22979d.listIterator(i2);
    }

    @Override // com.google.common.collect.ImmutableList, java.util.List
    public final ListIterator listIterator(int i2) {
        return this.f22979d.listIterator(i2);
    }

    @Override // com.google.common.collect.ImmutableAsList
    public ImmutableCollection t() {
        return this.f22978c;
    }

    public RegularImmutableAsList(ImmutableCollection immutableCollection, ImmutableList immutableList) {
        this.f22978c = immutableCollection;
        this.f22979d = immutableList;
    }
}
