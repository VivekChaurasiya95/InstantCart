package com.google.common.collect;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes4.dex */
public class o1 extends AbstractCollection implements Set {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f23070a;
    public final com.google.common.base.m b;

    public o1(Set set, com.google.common.base.m mVar) {
        this.f23070a = set;
        this.b = mVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        com.google.android.gms.dynamite.f.K(this.b.apply(obj));
        return this.f23070a.add(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            com.google.android.gms.dynamite.f.K(this.b.apply(it.next()));
        }
        return this.f23070a.addAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        Set set = this.f23070a;
        boolean z = set instanceof Collection;
        com.google.common.base.m mVar = this.b;
        if (z) {
            set.removeIf(mVar);
            return;
        }
        Iterator it = set.iterator();
        mVar.getClass();
        while (it.hasNext()) {
            if (mVar.apply(it.next())) {
                it.remove();
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        boolean zContains;
        Set set = this.f23070a;
        set.getClass();
        try {
            zContains = set.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            zContains = false;
        }
        if (zContains) {
            return this.b.apply(obj);
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        return in.swiggy.android.instamart_widgets.di.b.x(this, obj);
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        consumer.getClass();
        this.f23070a.forEach(new a0(1, this, consumer));
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return in.swiggy.android.instamart_widgets.di.b.L(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        Iterator it = this.f23070a.iterator();
        com.google.common.base.m mVar = this.b;
        com.google.android.gms.dynamite.f.O(mVar, "predicate");
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            if (mVar.apply(it.next())) {
                break;
            }
            i2++;
        }
        return true ^ (i2 != -1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        Iterator it = this.f23070a.iterator();
        it.getClass();
        com.google.common.base.m mVar = this.b;
        mVar.getClass();
        return new y0(it, mVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        return contains(obj) && this.f23070a.remove(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        Objects.requireNonNull(collection);
        return removeIf(new d0(0, collection));
    }

    @Override // java.util.Collection
    public final boolean removeIf(Predicate predicate) {
        predicate.getClass();
        return this.f23070a.removeIf(new e0(0, this, predicate));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        return removeIf(new d0(1, collection));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        Iterator it = this.f23070a.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (this.b.apply(it.next())) {
                i2++;
            }
        }
        return i2;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Spliterator spliterator() {
        Spliterator spliterator = this.f23070a.spliterator();
        spliterator.getClass();
        com.google.common.base.m mVar = this.b;
        mVar.getClass();
        return new x(spliterator, mVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final Object[] toArray() {
        Iterator it = iterator();
        ArrayList arrayList = new ArrayList();
        while (true) {
            c cVar = (c) it;
            if (!cVar.hasNext()) {
                return arrayList.toArray();
            }
            arrayList.add(cVar.next());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        Iterator it = iterator();
        ArrayList arrayList = new ArrayList();
        while (true) {
            c cVar = (c) it;
            if (cVar.hasNext()) {
                arrayList.add(cVar.next());
            } else {
                return arrayList.toArray(objArr);
            }
        }
    }
}
