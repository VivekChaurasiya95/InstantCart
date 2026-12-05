package androidx.collection;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class o0 implements kotlin.jvm.internal.markers.f, Set, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m0 f2177a;
    public final m0 b;

    public o0(m0 m0Var) {
        m0Var.getClass();
        this.f2177a = m0Var;
        this.b = m0Var;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        return this.b.a(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        collection.getClass();
        Collection collection2 = collection;
        m0 m0Var = this.b;
        m0Var.getClass();
        collection2.getClass();
        int i2 = m0Var.f2170g;
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            m0Var.g(it.next());
        }
        return i2 != m0Var.f2170g;
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.b.b();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f2177a.c(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.f2177a.c(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o0.class != obj.getClass()) {
            return false;
        }
        return Intrinsics.e(this.f2177a, ((o0) obj).f2177a);
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        return this.f2177a.hashCode();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f2177a.f2170g == 0;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new n0(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        return this.b.h(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int iNumberOfTrailingZeros;
        collection.getClass();
        Collection collection2 = collection;
        m0 m0Var = this.b;
        m0Var.getClass();
        collection2.getClass();
        int i2 = m0Var.f2170g;
        Iterator it = collection2.iterator();
        while (true) {
            int i3 = 1;
            int i4 = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int iHashCode = (next != null ? next.hashCode() : 0) * (-862048943);
            int i5 = iHashCode ^ (iHashCode << 16);
            int i6 = i5 & 127;
            int i7 = m0Var.f2169f;
            int i8 = (i5 >>> 7) & i7;
            while (true) {
                long[] jArr = m0Var.f2165a;
                int i9 = i8 >> 3;
                int i10 = (i8 & 7) << 3;
                long j2 = ((jArr[i9 + i3] << (64 - i10)) & ((-i10) >> 63)) | (jArr[i9] >>> i10);
                long j3 = (((long) i6) * 72340172838076673L) ^ j2;
                long j4 = (~j3) & (j3 - 72340172838076673L) & (-9187201950435737472L);
                while (j4 != 0) {
                    iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j4) >> 3) + i8) & i7;
                    int i11 = i3;
                    if (Intrinsics.e(m0Var.b[iNumberOfTrailingZeros], next)) {
                        break;
                    }
                    j4 &= j4 - 1;
                    i3 = i11;
                }
                int i12 = i3;
                if ((j2 & ((~j2) << 6) & (-9187201950435737472L)) != 0) {
                    iNumberOfTrailingZeros = -1;
                    break;
                }
                i4 += 8;
                i8 = (i8 + i4) & i7;
                i3 = i12;
            }
            if (iNumberOfTrailingZeros >= 0) {
                m0Var.i(iNumberOfTrailingZeros);
            }
        }
        return i2 != m0Var.f2170g;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        return this.b.j(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f2177a.f2170g;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        return kotlin.jvm.internal.g.b(this, objArr);
    }

    public final String toString() {
        return this.f2177a.toString();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return kotlin.jvm.internal.g.a(this);
    }
}
