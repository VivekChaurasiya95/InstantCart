package androidx.compose.ui.node;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class r implements List, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.collection.l0 f7871a = new androidx.collection.l0(16);
    public final androidx.collection.d0 b = new androidx.collection.d0(16);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7872c = -1;

    public final long a() {
        long jB = org.slf4j.helpers.g.b(Float.POSITIVE_INFINITY, false, false);
        int i2 = this.f7872c + 1;
        int i3 = this.f7871a.b - 1;
        if (i2 > i3) {
            return jB;
        }
        while (true) {
            androidx.collection.d0 d0Var = this.b;
            if (i2 < 0) {
                d0Var.getClass();
                break;
            }
            if (i2 >= d0Var.b) {
                break;
            }
            long j2 = d0Var.f2114a[i2];
            if (in.swiggy.android.widgetlist.menufooter.di.a.j(j2, jB) < 0) {
                jB = j2;
            }
            if ((in.swiggy.android.widgetlist.menufooter.di.a.p(jB) < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && in.swiggy.android.widgetlist.menufooter.di.a.B(jB)) || i2 == i3) {
                return jB;
            }
            i2++;
        }
        in.swiggy.android.swiggylynx.utils.f.S("Index must be between 0 and size");
        throw null;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int i2, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int i2, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ void addFirst(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ void addLast(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void b(int i2, int i3) {
        if (i2 >= i3) {
            return;
        }
        this.f7871a.l(i2, i3);
        androidx.collection.d0 d0Var = this.b;
        if (i2 >= 0) {
            int i4 = d0Var.b;
            if (i2 <= i4 && i3 >= 0 && i3 <= i4) {
                if (i3 < i2) {
                    in.swiggy.android.swiggylynx.utils.f.Q("The end index must be < start index");
                    throw null;
                }
                if (i3 != i2) {
                    if (i3 < i4) {
                        long[] jArr = d0Var.f2114a;
                        kotlin.collections.u.d(i2, i3, i4, jArr, jArr);
                    }
                    d0Var.b -= i3 - i2;
                    return;
                }
                return;
            }
        } else {
            d0Var.getClass();
        }
        in.swiggy.android.swiggylynx.utils.f.S("Index must be between 0 and size");
        throw null;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.f7872c = -1;
        this.f7871a.d();
        this.b.b = 0;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return (obj instanceof androidx.compose.ui.p) && indexOf((androidx.compose.ui.p) obj) != -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains((androidx.compose.ui.p) it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        Object objF = this.f7871a.f(i2);
        objF.getClass();
        return (androidx.compose.ui.p) objF;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof androidx.compose.ui.p)) {
            return -1;
        }
        androidx.compose.ui.p pVar = (androidx.compose.ui.p) obj;
        int size = size() - 1;
        if (size >= 0) {
            int i2 = 0;
            while (!Intrinsics.e(this.f7871a.f(i2), pVar)) {
                if (i2 != size) {
                    i2++;
                }
            }
            return i2;
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f7871a.h();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new androidx.compose.runtime.snapshots.y(this, 0, 7);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof androidx.compose.ui.p)) {
            return -1;
        }
        androidx.compose.ui.p pVar = (androidx.compose.ui.p) obj;
        for (int size = size() - 1; -1 < size; size--) {
            if (Intrinsics.e(this.f7871a.f(size), pVar)) {
                return size;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new androidx.compose.runtime.snapshots.y(this, 0, 7);
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ Object removeFirst() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ Object removeLast() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final void replaceAll(UnaryOperator unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i2, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f7871a.b;
    }

    @Override // java.util.List
    public final void sort(Comparator comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final List subList(int i2, int i3) {
        return new q(this, i2, i3);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return kotlin.jvm.internal.g.a(this);
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return kotlin.jvm.internal.g.b(this, objArr);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i2) {
        return new androidx.compose.runtime.snapshots.y(this, i2, 6);
    }
}
