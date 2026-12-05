package com.google.common.collect;

import java.util.Spliterator;
import java.util.Spliterators;

/* JADX INFO: loaded from: classes.dex */
final class RegularImmutableSet<E> extends ImmutableSet.CachingAsList<E> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object[] f22999h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final RegularImmutableSet f23000i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object[] f23001d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f23002e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient Object[] f23003f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient int f23004g;

    static {
        Object[] objArr = new Object[0];
        f22999h = objArr;
        f23000i = new RegularImmutableSet(0, 0, objArr, objArr);
    }

    public RegularImmutableSet(int i2, int i3, Object[] objArr, Object[] objArr2) {
        this.f23001d = objArr;
        this.f23002e = i2;
        this.f23003f = objArr2;
        this.f23004g = i3;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public final int b(int i2, Object[] objArr) {
        Object[] objArr2 = this.f23001d;
        System.arraycopy(objArr2, 0, objArr, i2, objArr2.length);
        return i2 + objArr2.length;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public final Object[] c() {
        return this.f23001d;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f23003f;
            if (objArr.length != 0) {
                int iJ0 = in.swiggy.android.feature.logout.a.j0(obj.hashCode());
                while (true) {
                    int i2 = iJ0 & this.f23004g;
                    Object obj2 = objArr[i2];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iJ0 = i2 + 1;
                }
            }
        }
        return false;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public final int d() {
        return this.f23001d.length;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public final int f() {
        return 0;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public final boolean g() {
        return false;
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* JADX INFO: renamed from: h */
    public final t1 iterator() {
        Object[] objArr = this.f23001d;
        return kotlin.jvm.internal.m.n(objArr, objArr.length, 0);
    }

    @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f23002e;
    }

    @Override // com.google.common.collect.ImmutableSet
    public final boolean n() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f23001d.length;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.Collection, java.lang.Iterable
    public final Spliterator spliterator() {
        return Spliterators.spliterator(this.f23001d, 1297);
    }

    @Override // com.google.common.collect.ImmutableSet.CachingAsList
    public final ImmutableList v() {
        return this.f23003f.length == 0 ? RegularImmutableList.f22991d : new RegularImmutableAsList(this, this.f23001d);
    }
}
