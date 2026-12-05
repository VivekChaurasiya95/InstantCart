package androidx.collection;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Collection, Set, kotlin.jvm.internal.markers.b, kotlin.jvm.internal.markers.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f2138a;
    public Object[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2139c;

    public h(int i2) {
        this.f2138a = androidx.collection.internal.a.f2151a;
        this.b = androidx.collection.internal.a.f2152c;
        if (i2 > 0) {
            this.f2138a = new int[i2];
            this.b = new Object[i2];
        }
    }

    public final Object a(int i2) {
        int i3 = this.f2139c;
        Object[] objArr = this.b;
        Object obj = objArr[i2];
        if (i3 <= 1) {
            clear();
            return obj;
        }
        int i4 = i3 - 1;
        int[] iArr = this.f2138a;
        if (iArr.length <= 8 || i3 >= iArr.length / 3) {
            if (i2 < i4) {
                int i5 = i2 + 1;
                kotlin.collections.u.e(i2, iArr, i5, iArr, i3);
                Object[] objArr2 = this.b;
                kotlin.collections.u.g(objArr2, i2, objArr2, i5, i3);
            }
            this.b[i4] = null;
        } else {
            int i6 = i3 > 8 ? i3 + (i3 >> 1) : 8;
            int[] iArr2 = new int[i6];
            this.f2138a = iArr2;
            this.b = new Object[i6];
            if (i2 > 0) {
                kotlin.collections.u.h(0, iArr, i2, iArr2, 6);
                kotlin.collections.u.i(objArr, 0, this.b, i2, 6);
            }
            if (i2 < i4) {
                int i7 = i2 + 1;
                kotlin.collections.u.e(i2, iArr, i7, this.f2138a, i3);
                kotlin.collections.u.g(objArr, i2, this.b, i7, i3);
            }
        }
        if (i3 == this.f2139c) {
            this.f2139c = i4;
            return obj;
        }
        defpackage.e.h();
        return null;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i2;
        int iA;
        int i3 = this.f2139c;
        if (obj == null) {
            iA = y0.a(this, null, 0);
            i2 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i2 = iHashCode;
            iA = y0.a(this, obj, iHashCode);
        }
        if (iA >= 0) {
            return false;
        }
        int i4 = ~iA;
        int[] iArr = this.f2138a;
        if (i3 >= iArr.length) {
            int i5 = 8;
            if (i3 >= 8) {
                i5 = (i3 >> 1) + i3;
            } else if (i3 < 4) {
                i5 = 4;
            }
            Object[] objArr = this.b;
            int[] iArr2 = new int[i5];
            this.f2138a = iArr2;
            this.b = new Object[i5];
            if (i3 != this.f2139c) {
                defpackage.e.h();
                return false;
            }
            if (iArr2.length != 0) {
                kotlin.collections.u.h(0, iArr, iArr.length, iArr2, 6);
                kotlin.collections.u.i(objArr, 0, this.b, objArr.length, 6);
            }
        }
        if (i4 < i3) {
            int[] iArr3 = this.f2138a;
            int i6 = i4 + 1;
            kotlin.collections.u.e(i6, iArr3, i4, iArr3, i3);
            Object[] objArr2 = this.b;
            kotlin.collections.u.g(objArr2, i6, objArr2, i4, i3);
        }
        int i7 = this.f2139c;
        if (i3 == i7) {
            int[] iArr4 = this.f2138a;
            if (i4 < iArr4.length) {
                iArr4[i4] = i2;
                this.b[i4] = obj;
                this.f2139c = i7 + 1;
                return true;
            }
        }
        defpackage.e.h();
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        collection.getClass();
        int size = collection.size() + this.f2139c;
        int i2 = this.f2139c;
        int[] iArr = this.f2138a;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.b;
            int[] iArr2 = new int[size];
            this.f2138a = iArr2;
            this.b = new Object[size];
            if (i2 > 0) {
                kotlin.collections.u.h(0, iArr, i2, iArr2, 6);
                kotlin.collections.u.i(objArr, 0, this.b, this.f2139c, 6);
            }
        }
        if (this.f2139c != i2) {
            defpackage.e.h();
            return false;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        if (this.f2139c != 0) {
            this.f2138a = androidx.collection.internal.a.f2151a;
            this.b = androidx.collection.internal.a.f2152c;
            this.f2139c = 0;
        }
        if (this.f2139c == 0) {
            return;
        }
        defpackage.e.h();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj == null ? y0.a(this, null, 0) : y0.a(this, obj, obj.hashCode())) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        collection.getClass();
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
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || this.f2139c != ((Set) obj).size()) {
            return false;
        }
        try {
            int i2 = this.f2139c;
            for (int i3 = 0; i3 < i2; i3++) {
                if (!((Set) obj).contains(this.b[i3])) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.f2138a;
        int i2 = this.f2139c;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            i3 += iArr[i4];
        }
        return i3;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f2139c <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new f(this);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iA = obj == null ? y0.a(this, null, 0) : y0.a(this, obj, obj.hashCode());
        if (iA < 0) {
            return false;
        }
        a(iA);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        boolean z = false;
        for (int i2 = this.f2139c - 1; -1 < i2; i2--) {
            if (!CollectionsKt.N(collection, this.b[i2])) {
                a(i2);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f2139c;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        Object[] objArrA = v.a(this.f2139c, objArr);
        kotlin.collections.u.g(this.b, 0, objArrA, 0, this.f2139c);
        return objArrA;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f2139c * 14);
        sb.append('{');
        int i2 = this.f2139c;
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            Object obj = this.b[i3];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return kotlin.collections.u.k(this.b, 0, this.f2139c);
    }
}
