package androidx.collection;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes3.dex */
public final class j0 implements List, kotlin.jvm.internal.markers.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l0 f2155a;

    public j0(l0 l0Var) {
        this.f2155a = l0Var;
    }

    @Override // java.util.List
    public final void add(int i2, Object obj) {
        int i3;
        l0 l0Var = this.f2155a;
        if (i2 < 0 || i2 > (i3 = l0Var.b)) {
            StringBuilder sbR = defpackage.w.r(i2, "Index ", " must be in 0..");
            sbR.append(l0Var.b);
            in.swiggy.android.swiggylynx.utils.f.S(sbR.toString());
            throw null;
        }
        int i4 = i3 + 1;
        Object[] objArr = l0Var.f2162a;
        if (objArr.length < i4) {
            l0Var.m(i4, objArr);
        }
        Object[] objArr2 = l0Var.f2162a;
        int i5 = l0Var.b;
        if (i2 != i5) {
            kotlin.collections.u.g(objArr2, i2 + 1, objArr2, i2, i5);
        }
        objArr2[i2] = obj;
        l0Var.b++;
    }

    @Override // java.util.List
    public final boolean addAll(int i2, Collection collection) {
        collection.getClass();
        l0 l0Var = this.f2155a;
        if (i2 < 0 || i2 > l0Var.b) {
            StringBuilder sbR = defpackage.w.r(i2, "Index ", " must be in 0..");
            sbR.append(l0Var.b);
            in.swiggy.android.swiggylynx.utils.f.S(sbR.toString());
            throw null;
        }
        int i3 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        int size = collection.size() + l0Var.b;
        Object[] objArr = l0Var.f2162a;
        if (objArr.length < size) {
            l0Var.m(size, objArr);
        }
        Object[] objArr2 = l0Var.f2162a;
        if (i2 != l0Var.b) {
            kotlin.collections.u.g(objArr2, collection.size() + i2, objArr2, i2, l0Var.b);
        }
        for (Object obj : collection) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            objArr2[i3 + i2] = obj;
            i3 = i4;
        }
        l0Var.b = collection.size() + l0Var.b;
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.f2155a.d();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f2155a.g(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (this.f2155a.g(it.next()) < 0) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        u0.a(i2, this);
        return this.f2155a.f(i2);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return this.f2155a.g(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f2155a.h();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new i0(0, 0, this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        l0 l0Var = this.f2155a;
        Object[] objArr = l0Var.f2162a;
        int i2 = l0Var.b;
        if (obj == null) {
            for (int i3 = i2 - 1; -1 < i3; i3--) {
                if (objArr[i3] == null) {
                    return i3;
                }
            }
        } else {
            for (int i4 = i2 - 1; -1 < i4; i4--) {
                if (obj.equals(objArr[i4])) {
                    return i4;
                }
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new i0(0, 0, this);
    }

    @Override // java.util.List
    public final Object remove(int i2) {
        u0.a(i2, this);
        return this.f2155a.k(i2);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        l0 l0Var = this.f2155a;
        int i2 = l0Var.b;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            l0Var.j(it.next());
        }
        return i2 != l0Var.b;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        l0 l0Var = this.f2155a;
        int i2 = l0Var.b;
        Object[] objArr = l0Var.f2162a;
        for (int i3 = i2 - 1; -1 < i3; i3--) {
            if (!collection.contains(objArr[i3])) {
                l0Var.k(i3);
            }
        }
        return i2 != l0Var.b;
    }

    @Override // java.util.List
    public final Object set(int i2, Object obj) {
        u0.a(i2, this);
        return this.f2155a.n(i2, obj);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f2155a.b;
    }

    @Override // java.util.List
    public final List subList(int i2, int i3) {
        u0.b(i2, i3, this);
        return new k0(this, i2, i3, 0);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        return kotlin.jvm.internal.g.b(this, objArr);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return kotlin.jvm.internal.g.a(this);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i2) {
        return new i0(i2, 0, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        return this.f2155a.j(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        this.f2155a.a(obj);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        collection.getClass();
        l0 l0Var = this.f2155a;
        int i2 = l0Var.b;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            l0Var.a(it.next());
        }
        return i2 != l0Var.b;
    }
}
