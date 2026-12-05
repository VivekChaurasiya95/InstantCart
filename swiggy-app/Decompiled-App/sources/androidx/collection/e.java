package androidx.collection;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Collection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f2117a;

    public e(g gVar) {
        this.f2117a = gVar;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.f2117a.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.f2117a.a(obj) >= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f2117a.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new f(this.f2117a);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        g gVar = this.f2117a;
        int iA = gVar.a(obj);
        if (iA < 0) {
            return false;
        }
        gVar.i(iA);
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        g gVar = this.f2117a;
        int i2 = gVar.f2218c;
        int i3 = 0;
        boolean z = false;
        while (i3 < i2) {
            if (collection.contains(gVar.k(i3))) {
                gVar.i(i3);
                i3--;
                i2--;
                z = true;
            }
            i3++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        g gVar = this.f2117a;
        int i2 = gVar.f2218c;
        int i3 = 0;
        boolean z = false;
        while (i3 < i2) {
            if (!collection.contains(gVar.k(i3))) {
                gVar.i(i3);
                i3--;
                i2--;
                z = true;
            }
            i3++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f2117a.f2218c;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        g gVar = this.f2117a;
        int i2 = gVar.f2218c;
        if (objArr.length < i2) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i2);
        }
        for (int i3 = 0; i3 < i2; i3++) {
            objArr[i3] = gVar.k(i3);
        }
        if (objArr.length > i2) {
            objArr[i2] = null;
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        g gVar = this.f2117a;
        int i2 = gVar.f2218c;
        Object[] objArr = new Object[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            objArr[i3] = gVar.k(i3);
        }
        return objArr;
    }
}
