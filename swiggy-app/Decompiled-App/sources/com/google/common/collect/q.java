package com.google.common.collect;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
public class q extends AbstractCollection implements List {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f23073a;
    public Collection b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f23074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Collection f23075d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractMapBasedMultimap f23076e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AbstractMapBasedMultimap f23077f;

    public q(AbstractMapBasedMultimap abstractMapBasedMultimap, Object obj, List list, q qVar) {
        this.f23077f = abstractMapBasedMultimap;
        this.f23076e = abstractMapBasedMultimap;
        this.f23073a = obj;
        this.b = list;
        this.f23074c = qVar;
        this.f23075d = qVar == null ? null : qVar.b;
    }

    public final void a() {
        q qVar = this.f23074c;
        if (qVar != null) {
            qVar.a();
        } else {
            this.f23076e.f22927d.put(this.f23073a, this.b);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        b();
        boolean zIsEmpty = this.b.isEmpty();
        boolean zAdd = this.b.add(obj);
        if (zAdd) {
            this.f23076e.f22928e++;
            if (zIsEmpty) {
                a();
            }
        }
        return zAdd;
    }

    @Override // java.util.List
    public final boolean addAll(int i2, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = ((List) this.b).addAll(i2, collection);
        if (zAddAll) {
            this.f23077f.f22928e += this.b.size() - size;
            if (size == 0) {
                a();
            }
        }
        return zAddAll;
    }

    public final void b() {
        Collection collection;
        q qVar = this.f23074c;
        if (qVar != null) {
            qVar.b();
            if (qVar.b == this.f23075d) {
                return;
            }
            defpackage.e.h();
            return;
        }
        if (!this.b.isEmpty() || (collection = (Collection) this.f23076e.f22927d.get(this.f23073a)) == null) {
            return;
        }
        this.b = collection;
    }

    public final void c() {
        q qVar = this.f23074c;
        if (qVar != null) {
            qVar.c();
        } else if (this.b.isEmpty()) {
            this.f23076e.f22927d.remove(this.f23073a);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.b.clear();
        this.f23076e.f22928e -= size;
        c();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        b();
        return this.b.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean containsAll(Collection collection) {
        b();
        return this.b.containsAll(collection);
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        b();
        return this.b.equals(obj);
    }

    @Override // java.util.List
    public final Object get(int i2) {
        b();
        return ((List) this.b).get(i2);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        b();
        return this.b.hashCode();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        b();
        return ((List) this.b).indexOf(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        b();
        return new h(this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        b();
        return ((List) this.b).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        b();
        return new p(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        b();
        boolean zRemove = this.b.remove(obj);
        if (zRemove) {
            this.f23076e.f22928e--;
            c();
        }
        return zRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zRemoveAll = this.b.removeAll(collection);
        if (zRemoveAll) {
            this.f23076e.f22928e += this.b.size() - size;
            c();
        }
        return zRemoveAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean zRetainAll = this.b.retainAll(collection);
        if (zRetainAll) {
            this.f23076e.f22928e += this.b.size() - size;
            c();
        }
        return zRetainAll;
    }

    @Override // java.util.List
    public final Object set(int i2, Object obj) {
        b();
        return ((List) this.b).set(i2, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        b();
        return this.b.size();
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List
    public final Spliterator spliterator() {
        b();
        return this.b.spliterator();
    }

    @Override // java.util.List
    public final List subList(int i2, int i3) {
        b();
        List listSubList = ((List) this.b).subList(i2, i3);
        q qVar = this.f23074c;
        if (qVar == null) {
            qVar = this;
        }
        boolean z = listSubList instanceof RandomAccess;
        AbstractMapBasedMultimap abstractMapBasedMultimap = this.f23077f;
        Object obj = this.f23073a;
        return z ? new m(abstractMapBasedMultimap, obj, listSubList, qVar) : new q(abstractMapBasedMultimap, obj, listSubList, qVar);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        b();
        return this.b.toString();
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i2) {
        b();
        return new p(this, i2);
    }

    @Override // java.util.List
    public final Object remove(int i2) {
        b();
        Object objRemove = ((List) this.b).remove(i2);
        this.f23077f.f22928e--;
        c();
        return objRemove;
    }

    @Override // java.util.List
    public final void add(int i2, Object obj) {
        b();
        boolean zIsEmpty = this.b.isEmpty();
        ((List) this.b).add(i2, obj);
        this.f23077f.f22928e++;
        if (zIsEmpty) {
            a();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = this.b.addAll(collection);
        if (zAddAll) {
            this.f23076e.f22928e += this.b.size() - size;
            if (size == 0) {
                a();
            }
        }
        return zAddAll;
    }
}
