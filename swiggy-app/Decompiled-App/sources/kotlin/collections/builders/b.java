package kotlin.collections.builders;

import java.util.AbstractList;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements ListIterator, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ListBuilder.BuilderSubList f87320a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f87321c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f87322d;

    public b(ListBuilder.BuilderSubList builderSubList, int i2) {
        this.f87320a = builderSubList;
        this.b = i2;
        this.f87322d = ((AbstractList) builderSubList).modCount;
    }

    public final void a() {
        if (((AbstractList) this.f87320a.f87302e).modCount == this.f87322d) {
            return;
        }
        defpackage.e.h();
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        a();
        int i2 = this.b;
        this.b = i2 + 1;
        ListBuilder.BuilderSubList builderSubList = this.f87320a;
        builderSubList.add(i2, obj);
        this.f87321c = -1;
        this.f87322d = ((AbstractList) builderSubList).modCount;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.b < this.f87320a.f87300c;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.b > 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        a();
        int i2 = this.b;
        ListBuilder.BuilderSubList builderSubList = this.f87320a;
        if (i2 >= builderSubList.f87300c) {
            retrofit2.b.a();
            return null;
        }
        this.b = i2 + 1;
        this.f87321c = i2;
        return builderSubList.f87299a[builderSubList.b + i2];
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
        this.f87321c = i3;
        ListBuilder.BuilderSubList builderSubList = this.f87320a;
        return builderSubList.f87299a[builderSubList.b + i3];
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.b - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        int i2 = this.f87321c;
        if (i2 == -1) {
            defpackage.e.f("Call next() or previous() before removing element from the iterator.");
            return;
        }
        ListBuilder.BuilderSubList builderSubList = this.f87320a;
        builderSubList.removeAt(i2);
        this.b = this.f87321c;
        this.f87321c = -1;
        this.f87322d = ((AbstractList) builderSubList).modCount;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        a();
        int i2 = this.f87321c;
        if (i2 != -1) {
            this.f87320a.set(i2, obj);
        } else {
            defpackage.e.f("Call next() or previous() before replacing element from the iterator.");
        }
    }
}
