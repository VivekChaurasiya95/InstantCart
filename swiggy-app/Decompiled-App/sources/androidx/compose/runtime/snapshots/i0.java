package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.s1;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes3.dex */
public final class i0 implements List, kotlin.jvm.internal.markers.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SnapshotStateList f6733a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6735d;

    public i0(SnapshotStateList snapshotStateList, int i2, int i3) {
        this.f6733a = snapshotStateList;
        this.b = i2;
        this.f6734c = q.f(snapshotStateList);
        this.f6735d = i3 - i2;
    }

    public final void a() {
        if (q.f(this.f6733a) == this.f6734c) {
            return;
        }
        defpackage.e.h();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        a();
        int i2 = this.b + this.f6735d;
        SnapshotStateList snapshotStateList = this.f6733a;
        snapshotStateList.add(i2, obj);
        this.f6735d++;
        this.f6734c = q.f(snapshotStateList);
        return true;
    }

    @Override // java.util.List
    public final boolean addAll(int i2, Collection collection) {
        a();
        int i3 = i2 + this.b;
        SnapshotStateList snapshotStateList = this.f6733a;
        boolean zAddAll = snapshotStateList.addAll(i3, collection);
        if (zAddAll) {
            this.f6735d = collection.size() + this.f6735d;
            this.f6734c = q.f(snapshotStateList);
        }
        return zAddAll;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        if (this.f6735d > 0) {
            a();
            int i2 = this.f6735d;
            int i3 = this.b;
            SnapshotStateList snapshotStateList = this.f6733a;
            snapshotStateList.a(i3, i2 + i3);
            this.f6735d = 0;
            this.f6734c = q.f(snapshotStateList);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        a();
        q.a(i2, this.f6735d);
        return this.f6733a.get(this.b + i2);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        a();
        int i2 = this.f6735d;
        int i3 = this.b;
        Iterator it = kotlin.ranges.r.k(i3, i2 + i3).iterator();
        while (((kotlin.ranges.j) it).f87490c) {
            int iNextInt = ((kotlin.collections.k0) it).nextInt();
            if (Intrinsics.e(obj, this.f6733a.get(iNextInt))) {
                return iNextInt - i3;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f6735d == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        a();
        int i2 = this.f6735d;
        int i3 = this.b;
        for (int i4 = (i2 + i3) - 1; i4 >= i3; i4--) {
            if (Intrinsics.e(obj, this.f6733a.get(i4))) {
                return i4 - i3;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i2) {
        a();
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.f87427a = i2 - 1;
        return new h0(ref$IntRef, this);
    }

    @Override // java.util.List
    public final Object remove(int i2) {
        a();
        int i3 = this.b + i2;
        SnapshotStateList snapshotStateList = this.f6733a;
        Object objRemove = snapshotStateList.remove(i3);
        this.f6735d--;
        this.f6734c = q.f(snapshotStateList);
        return objRemove;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        while (true) {
            boolean z = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z) {
                    z = true;
                }
            }
            return z;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i2;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVar;
        f fVarJ;
        boolean zB;
        a();
        SnapshotStateList snapshotStateList = this.f6733a;
        int i3 = this.b;
        int i4 = this.f6735d + i3;
        int size = snapshotStateList.size();
        do {
            synchronized (q.f6759a) {
                z zVar = snapshotStateList.f6691a;
                zVar.getClass();
                z zVar2 = (z) m.h(zVar);
                i2 = zVar2.f6795d;
                cVar = zVar2.f6794c;
            }
            cVar.getClass();
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.g gVarD = cVar.d();
            gVarD.subList(i3, i4).retainAll(collection);
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVarA = gVarD.a();
            if (Intrinsics.e(cVarA, cVar)) {
                break;
            }
            z zVar3 = snapshotStateList.f6691a;
            zVar3.getClass();
            synchronized (m.f6749c) {
                fVarJ = m.j();
                zB = q.b((z) m.w(zVar3, snapshotStateList, fVarJ), i2, cVarA, true);
            }
            m.n(fVarJ, snapshotStateList);
        } while (!zB);
        int size2 = size - snapshotStateList.size();
        if (size2 > 0) {
            this.f6734c = q.f(this.f6733a);
            this.f6735d -= size2;
        }
        return size2 > 0;
    }

    @Override // java.util.List
    public final Object set(int i2, Object obj) {
        q.a(i2, this.f6735d);
        a();
        int i3 = i2 + this.b;
        SnapshotStateList snapshotStateList = this.f6733a;
        Object obj2 = snapshotStateList.set(i3, obj);
        this.f6734c = q.f(snapshotStateList);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f6735d;
    }

    @Override // java.util.List
    public final List subList(int i2, int i3) {
        if (i2 < 0 || i2 > i3 || i3 > this.f6735d) {
            s1.a("fromIndex or toIndex are out of bounds");
        }
        a();
        int i4 = this.b;
        return new i0(this.f6733a, i2 + i4, i3 + i4);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return kotlin.jvm.internal.g.a(this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return kotlin.jvm.internal.g.b(this, objArr);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.List
    public final void add(int i2, Object obj) {
        a();
        int i3 = this.b + i2;
        SnapshotStateList snapshotStateList = this.f6733a;
        snapshotStateList.add(i3, obj);
        this.f6735d++;
        this.f6734c = q.f(snapshotStateList);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        return addAll(this.f6735d, collection);
    }
}
