package com.google.android.play.integrity.internal;

import com.google.firebase.analytics.FirebaseAnalytics;
import in.swiggy.android.discovery.services.b0;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements ListIterator, Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22885a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ar f22886c;

    public g(ar arVar, int i2) {
        int size = arVar.size();
        if (i2 < 0 || i2 > size) {
            kotlinx.io.a.i(b0.B(i2, size, FirebaseAnalytics.Param.INDEX));
            throw null;
        }
        this.f22885a = size;
        this.b = i2;
        this.f22886c = arVar;
    }

    public final Object a(int i2) {
        return this.f22886c.get(i2);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.b < this.f22885a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.b > 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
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

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
