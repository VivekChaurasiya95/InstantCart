package androidx.compose.runtime.collection;

import androidx.collection.i0;
import androidx.collection.k0;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.g;

/* JADX INFO: loaded from: classes.dex */
public final class b implements List, kotlin.jvm.internal.markers.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f6309a;

    public b(c cVar) {
        this.f6309a = cVar;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        this.f6309a.b(obj);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        c cVar = this.f6309a;
        return cVar.e(cVar.f6311c, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.f6309a.g();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f6309a.h(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.f6309a.h(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        d.a(i2, this);
        return this.f6309a.f6310a[i2];
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return this.f6309a.i(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f6309a.f6311c == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new i0(0, 1, this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        c cVar = this.f6309a;
        Object[] objArr = cVar.f6310a;
        for (int i2 = cVar.f6311c - 1; i2 >= 0; i2--) {
            if (Intrinsics.e(obj, objArr[i2])) {
                return i2;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new i0(0, 1, this);
    }

    @Override // java.util.List
    public final Object remove(int i2) {
        d.a(i2, this);
        return this.f6309a.k(i2);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        c cVar = this.f6309a;
        int i2 = cVar.f6311c;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            cVar.j(it.next());
        }
        return i2 != cVar.f6311c;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        c cVar = this.f6309a;
        int i2 = cVar.f6311c;
        for (int i3 = i2 - 1; -1 < i3; i3--) {
            if (!collection.contains(cVar.f6310a[i3])) {
                cVar.k(i3);
            }
        }
        return i2 != cVar.f6311c;
    }

    @Override // java.util.List
    public final Object set(int i2, Object obj) {
        d.a(i2, this);
        Object[] objArr = this.f6309a.f6310a;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f6309a.f6311c;
    }

    @Override // java.util.List
    public final List subList(int i2, int i3) {
        d.b(i2, i3, this);
        return new k0(this, i2, i3, 1);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return g.a(this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return g.b(this, objArr);
    }

    @Override // java.util.List
    public final void add(int i2, Object obj) {
        this.f6309a.a(i2, obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i2) {
        return new i0(i2, 1, this);
    }

    @Override // java.util.List
    public final boolean addAll(int i2, Collection collection) {
        return this.f6309a.e(i2, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        return this.f6309a.j(obj);
    }
}
