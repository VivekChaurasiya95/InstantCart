package kotlin.collections;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes8.dex */
public final class s0 extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f87349a;

    public s0(List list) {
        list.getClass();
        this.f87349a = list;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        this.f87349a.add(g0.F(i2, this), obj);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f87349a.clear();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        return this.f87349a.get(g0.E(i2, this));
    }

    @Override // kotlin.collections.k
    public final int getSize() {
        return this.f87349a.size();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new androidx.compose.runtime.snapshots.h0(this, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return new androidx.compose.runtime.snapshots.h0(this, 0);
    }

    @Override // kotlin.collections.k
    public final Object removeAt(int i2) {
        return this.f87349a.remove(g0.E(i2, this));
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        return this.f87349a.set(g0.E(i2, this), obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i2) {
        return new androidx.compose.runtime.snapshots.h0(this, i2);
    }
}
