package com.google.common.collect;

import java.util.Spliterator;
import java.util.Spliterators;

/* JADX INFO: loaded from: classes.dex */
class RegularImmutableList<E> extends ImmutableList<E> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ImmutableList f22991d = new RegularImmutableList(new Object[0]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Object[] f22992c;

    public RegularImmutableList(Object[] objArr) {
        this.f22992c = objArr;
    }

    @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
    public final int b(int i2, Object[] objArr) {
        Object[] objArr2 = this.f22992c;
        System.arraycopy(objArr2, 0, objArr, i2, objArr2.length);
        return i2 + objArr2.length;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public final Object[] c() {
        return this.f22992c;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public final int d() {
        return this.f22992c.length;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public final int f() {
        return 0;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public final boolean g() {
        return false;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        return this.f22992c[i2];
    }

    @Override // com.google.common.collect.ImmutableList, java.util.List
    /* JADX INFO: renamed from: l */
    public final a listIterator(int i2) {
        Object[] objArr = this.f22992c;
        return kotlin.jvm.internal.m.n(objArr, objArr.length, i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f22992c.length;
    }

    @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection, java.util.Collection, java.lang.Iterable
    public final Spliterator spliterator() {
        return Spliterators.spliterator(this.f22992c, 1296);
    }
}
