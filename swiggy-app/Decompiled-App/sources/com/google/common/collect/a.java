package com.google.common.collect;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends t1 implements ListIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23015a;
    public int b;

    public a(int i2, int i3) {
        com.google.android.gms.dynamite.f.P(i3, i2);
        this.f23015a = i2;
        this.b = i3;
    }

    public abstract Object a(int i2);

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.b < this.f23015a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            retrofit2.b.a();
            return null;
        }
        int i2 = this.b;
        this.b = i2 + 1;
        return a(i2);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            retrofit2.b.a();
            return null;
        }
        int i2 = this.b - 1;
        this.b = i2;
        return a(i2);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.b - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
