package kotlin.collections.builders;

import java.util.AbstractList;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements ListIterator, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ListBuilder f87323a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f87324c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f87325d;

    public d(ListBuilder listBuilder, int i2) {
        this.f87323a = listBuilder;
        this.b = i2;
        this.f87325d = ((AbstractList) listBuilder).modCount;
    }

    public final void a() {
        if (((AbstractList) this.f87323a).modCount == this.f87325d) {
            return;
        }
        defpackage.e.h();
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        a();
        int i2 = this.b;
        this.b = i2 + 1;
        ListBuilder listBuilder = this.f87323a;
        listBuilder.add(i2, obj);
        this.f87324c = -1;
        this.f87325d = ((AbstractList) listBuilder).modCount;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.b < this.f87323a.b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.b > 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        a();
        int i2 = this.b;
        ListBuilder listBuilder = this.f87323a;
        if (i2 >= listBuilder.b) {
            retrofit2.b.a();
            return null;
        }
        this.b = i2 + 1;
        this.f87324c = i2;
        return listBuilder.f87297a[i2];
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        int i2 = this.b;
        if (i2 <= 0) {
            retrofit2.b.a();
            return null;
        }
        int i3 = i2 - 1;
        this.b = i3;
        this.f87324c = i3;
        return this.f87323a.f87297a[i3];
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.b - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        int i2 = this.f87324c;
        if (i2 == -1) {
            defpackage.e.f("Call next() or previous() before removing element from the iterator.");
            return;
        }
        ListBuilder listBuilder = this.f87323a;
        listBuilder.removeAt(i2);
        this.b = this.f87324c;
        this.f87324c = -1;
        this.f87325d = ((AbstractList) listBuilder).modCount;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        a();
        int i2 = this.f87324c;
        if (i2 != -1) {
            this.f87323a.set(i2, obj);
        } else {
            defpackage.e.f("Call next() or previous() before replacing element from the iterator.");
        }
    }
}
