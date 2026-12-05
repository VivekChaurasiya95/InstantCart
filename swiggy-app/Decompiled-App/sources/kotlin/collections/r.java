package kotlin.collections;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class r extends k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final q f87345d = new q(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object[] f87346e = new Object[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f87347a;
    public Object[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f87348c;

    public r(int i2) {
        Object[] objArr;
        if (i2 == 0) {
            objArr = f87346e;
        } else {
            if (i2 <= 0) {
                com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(i2, "Illegal Capacity: "));
                throw null;
            }
            objArr = new Object[i2];
        }
        this.b = objArr;
    }

    public final void a(int i2, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.b.length;
        while (i2 < length && it.hasNext()) {
            this.b[i2] = it.next();
            i2++;
        }
        int i3 = this.f87347a;
        for (int i4 = 0; i4 < i3 && it.hasNext(); i4++) {
            this.b[i4] = it.next();
        }
        this.f87348c = collection.size() + size();
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        int length;
        c cVar = f.Companion;
        int size = size();
        cVar.getClass();
        c.c(i2, size);
        if (i2 == size()) {
            addLast(obj);
            return;
        }
        if (i2 == 0) {
            addFirst(obj);
            return;
        }
        k();
        b(size() + 1);
        int iJ = j(this.f87347a + i2);
        if (i2 < ((size() + 1) >> 1)) {
            if (iJ == 0) {
                Object[] objArr = this.b;
                objArr.getClass();
                length = objArr.length - 1;
            } else {
                length = iJ - 1;
            }
            int length2 = this.f87347a;
            if (length2 == 0) {
                Object[] objArr2 = this.b;
                objArr2.getClass();
                length2 = objArr2.length;
            }
            int i3 = length2 - 1;
            int i4 = this.f87347a;
            Object[] objArr3 = this.b;
            if (length >= i4) {
                objArr3[i3] = objArr3[i4];
                u.g(objArr3, i4, objArr3, i4 + 1, length + 1);
            } else {
                u.g(objArr3, i4 - 1, objArr3, i4, objArr3.length);
                Object[] objArr4 = this.b;
                objArr4[objArr4.length - 1] = objArr4[0];
                u.g(objArr4, 0, objArr4, 1, length + 1);
            }
            this.b[length] = obj;
            this.f87347a = i3;
        } else {
            int iJ2 = j(size() + this.f87347a);
            Object[] objArr5 = this.b;
            if (iJ < iJ2) {
                u.g(objArr5, iJ + 1, objArr5, iJ, iJ2);
            } else {
                u.g(objArr5, 1, objArr5, 0, iJ2);
                Object[] objArr6 = this.b;
                objArr6[0] = objArr6[objArr6.length - 1];
                u.g(objArr6, iJ + 1, objArr6, iJ, objArr6.length - 1);
            }
            this.b[iJ] = obj;
        }
        this.f87348c = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i2, Collection collection) {
        collection.getClass();
        c cVar = f.Companion;
        int size = size();
        cVar.getClass();
        c.c(i2, size);
        if (collection.isEmpty()) {
            return false;
        }
        if (i2 == size()) {
            return addAll(collection);
        }
        k();
        b(collection.size() + size());
        int iJ = j(size() + this.f87347a);
        int iJ2 = j(this.f87347a + i2);
        int size2 = collection.size();
        if (i2 >= ((size() + 1) >> 1)) {
            int i3 = iJ2 + size2;
            Object[] objArr = this.b;
            if (iJ2 < iJ) {
                int i4 = size2 + iJ;
                if (i4 <= objArr.length) {
                    u.g(objArr, i3, objArr, iJ2, iJ);
                } else if (i3 >= objArr.length) {
                    u.g(objArr, i3 - objArr.length, objArr, iJ2, iJ);
                } else {
                    int length = iJ - (i4 - objArr.length);
                    u.g(objArr, 0, objArr, length, iJ);
                    Object[] objArr2 = this.b;
                    u.g(objArr2, i3, objArr2, iJ2, length);
                }
            } else {
                u.g(objArr, size2, objArr, 0, iJ);
                Object[] objArr3 = this.b;
                if (i3 >= objArr3.length) {
                    u.g(objArr3, i3 - objArr3.length, objArr3, iJ2, objArr3.length);
                } else {
                    u.g(objArr3, 0, objArr3, objArr3.length - size2, objArr3.length);
                    Object[] objArr4 = this.b;
                    u.g(objArr4, i3, objArr4, iJ2, objArr4.length - size2);
                }
            }
            a(iJ2, collection);
            return true;
        }
        int i5 = this.f87347a;
        int length2 = i5 - size2;
        Object[] objArr5 = this.b;
        if (iJ2 < i5) {
            u.g(objArr5, length2, objArr5, i5, objArr5.length);
            Object[] objArr6 = this.b;
            if (size2 >= iJ2) {
                u.g(objArr6, objArr6.length - size2, objArr6, 0, iJ2);
            } else {
                u.g(objArr6, objArr6.length - size2, objArr6, 0, size2);
                Object[] objArr7 = this.b;
                u.g(objArr7, 0, objArr7, size2, iJ2);
            }
        } else if (length2 >= 0) {
            u.g(objArr5, length2, objArr5, i5, iJ2);
        } else {
            length2 += objArr5.length;
            int i6 = iJ2 - i5;
            int length3 = objArr5.length - length2;
            if (length3 >= i6) {
                u.g(objArr5, length2, objArr5, i5, iJ2);
            } else {
                u.g(objArr5, length2, objArr5, i5, i5 + length3);
                Object[] objArr8 = this.b;
                u.g(objArr8, 0, objArr8, this.f87347a + length3, iJ2);
            }
        }
        this.f87347a = length2;
        a(h(iJ2 - size2), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        k();
        b(size() + 1);
        int length = this.f87347a;
        if (length == 0) {
            Object[] objArr = this.b;
            objArr.getClass();
            length = objArr.length;
        }
        int i2 = length - 1;
        this.f87347a = i2;
        this.b[i2] = obj;
        this.f87348c = size() + 1;
    }

    public final void addLast(Object obj) {
        k();
        b(size() + 1);
        this.b[j(size() + this.f87347a)] = obj;
        this.f87348c = size() + 1;
    }

    public final void b(int i2) {
        if (i2 < 0) {
            defpackage.e.f("Deque is too big.");
            return;
        }
        Object[] objArr = this.b;
        if (i2 <= objArr.length) {
            return;
        }
        if (objArr == f87346e) {
            if (i2 < 10) {
                i2 = 10;
            }
            this.b = new Object[i2];
            return;
        }
        c cVar = f.Companion;
        int length = objArr.length;
        cVar.getClass();
        Object[] objArr2 = new Object[c.e(length, i2)];
        Object[] objArr3 = this.b;
        u.g(objArr3, 0, objArr2, this.f87347a, objArr3.length);
        Object[] objArr4 = this.b;
        int length2 = objArr4.length;
        int i3 = this.f87347a;
        u.g(objArr4, length2 - i3, objArr2, 0, i3);
        this.f87347a = 0;
        this.b = objArr2;
    }

    public final Object c() {
        if (isEmpty()) {
            return null;
        }
        return this.b[this.f87347a];
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            k();
            i(this.f87347a, j(size() + this.f87347a));
        }
        this.f87347a = 0;
        this.f87348c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final int d(int i2) {
        Object[] objArr = this.b;
        objArr.getClass();
        if (i2 == objArr.length - 1) {
            return 0;
        }
        return i2 + 1;
    }

    public final Object f() {
        if (isEmpty()) {
            return null;
        }
        return this.b[j((size() - 1) + this.f87347a)];
    }

    public final Object first() {
        if (!isEmpty()) {
            return this.b[this.f87347a];
        }
        com.google.gson.internal.c.u("ArrayDeque is empty.");
        return null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        c cVar = f.Companion;
        int size = size();
        cVar.getClass();
        c.b(i2, size);
        return this.b[j(this.f87347a + i2)];
    }

    @Override // kotlin.collections.k
    /* JADX INFO: renamed from: getSize */
    public final int getB() {
        return this.f87348c;
    }

    public final int h(int i2) {
        return i2 < 0 ? i2 + this.b.length : i2;
    }

    public final void i(int i2, int i3) {
        Object[] objArr = this.b;
        if (i2 < i3) {
            u.l(i2, i3, null, objArr);
        } else {
            u.l(i2, objArr.length, null, objArr);
            u.l(0, i3, null, this.b);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i2;
        int iJ = j(size() + this.f87347a);
        int length = this.f87347a;
        if (length < iJ) {
            while (length < iJ) {
                if (Intrinsics.e(obj, this.b[length])) {
                    i2 = this.f87347a;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (isEmpty() || (length = this.f87347a) < iJ) {
            return -1;
        }
        int length2 = this.b.length;
        while (length < length2) {
            if (Intrinsics.e(obj, this.b[length])) {
                i2 = this.f87347a;
            } else {
                length++;
            }
        }
        for (int i3 = 0; i3 < iJ; i3++) {
            if (Intrinsics.e(obj, this.b[i3])) {
                length = i3 + this.b.length;
                i2 = this.f87347a;
            }
        }
        return -1;
        return length - i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return size() == 0;
    }

    public final int j(int i2) {
        Object[] objArr = this.b;
        return i2 >= objArr.length ? i2 - objArr.length : i2;
    }

    public final void k() {
        ((AbstractList) this).modCount++;
    }

    public final Object last() {
        if (isEmpty()) {
            com.google.gson.internal.c.u("ArrayDeque is empty.");
            return null;
        }
        return this.b[j((size() - 1) + this.f87347a)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr;
        int length;
        int i2;
        int iJ = j(size() + this.f87347a);
        int i3 = this.f87347a;
        if (i3 < iJ) {
            length = iJ - 1;
            if (i3 <= length) {
                while (!Intrinsics.e(obj, this.b[length])) {
                    if (length != i3) {
                        length--;
                    }
                }
                i2 = this.f87347a;
                return length - i2;
            }
            return -1;
        }
        if (!isEmpty() && this.f87347a >= iJ) {
            do {
                iJ--;
                objArr = this.b;
                if (-1 >= iJ) {
                    objArr.getClass();
                    length = objArr.length - 1;
                    int i4 = this.f87347a;
                    if (i4 <= length) {
                        while (!Intrinsics.e(obj, this.b[length])) {
                            if (length != i4) {
                                length--;
                            }
                        }
                        i2 = this.f87347a;
                    }
                }
                return length - i2;
            } while (!Intrinsics.e(obj, objArr[iJ]));
            length = iJ + this.b.length;
            i2 = this.f87347a;
            return length - i2;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        removeAt(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int iJ;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.b.length != 0) {
            int iJ2 = j(size() + this.f87347a);
            int i2 = this.f87347a;
            if (i2 < iJ2) {
                iJ = i2;
                while (true) {
                    objArr = this.b;
                    if (i2 >= iJ2) {
                        break;
                    }
                    Object obj = objArr[i2];
                    if (collection.contains(obj)) {
                        z = true;
                    } else {
                        this.b[iJ] = obj;
                        iJ++;
                    }
                    i2++;
                }
                u.l(iJ, iJ2, null, objArr);
            } else {
                int length = this.b.length;
                boolean z2 = false;
                int i3 = i2;
                while (i2 < length) {
                    Object[] objArr2 = this.b;
                    Object obj2 = objArr2[i2];
                    objArr2[i2] = null;
                    if (collection.contains(obj2)) {
                        z2 = true;
                    } else {
                        this.b[i3] = obj2;
                        i3++;
                    }
                    i2++;
                }
                iJ = j(i3);
                for (int i4 = 0; i4 < iJ2; i4++) {
                    Object[] objArr3 = this.b;
                    Object obj3 = objArr3[i4];
                    objArr3[i4] = null;
                    if (collection.contains(obj3)) {
                        z2 = true;
                    } else {
                        this.b[iJ] = obj3;
                        iJ = d(iJ);
                    }
                }
                z = z2;
            }
            if (z) {
                k();
                this.f87348c = h(iJ - this.f87347a);
            }
        }
        return z;
    }

    @Override // kotlin.collections.k
    public final Object removeAt(int i2) {
        c cVar = f.Companion;
        int size = size();
        cVar.getClass();
        c.b(i2, size);
        if (i2 == size() - 1) {
            return removeLast();
        }
        if (i2 == 0) {
            return removeFirst();
        }
        k();
        int iJ = j(this.f87347a + i2);
        Object obj = this.b[iJ];
        int size2 = size() >> 1;
        int i3 = this.f87347a;
        if (i2 < size2) {
            Object[] objArr = this.b;
            if (iJ >= i3) {
                u.g(objArr, i3 + 1, objArr, i3, iJ);
            } else {
                u.g(objArr, 1, objArr, 0, iJ);
                Object[] objArr2 = this.b;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i4 = this.f87347a;
                u.g(objArr2, i4 + 1, objArr2, i4, objArr2.length - 1);
            }
            Object[] objArr3 = this.b;
            int i5 = this.f87347a;
            objArr3[i5] = null;
            this.f87347a = d(i5);
        } else {
            int iJ2 = j((size() - 1) + i3);
            Object[] objArr4 = this.b;
            if (iJ <= iJ2) {
                u.g(objArr4, iJ, objArr4, iJ + 1, iJ2 + 1);
            } else {
                u.g(objArr4, iJ, objArr4, iJ + 1, objArr4.length);
                Object[] objArr5 = this.b;
                objArr5[objArr5.length - 1] = objArr5[0];
                u.g(objArr5, 0, objArr5, 1, iJ2 + 1);
            }
            this.b[iJ2] = null;
        }
        this.f87348c = size() - 1;
        return obj;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            com.google.gson.internal.c.u("ArrayDeque is empty.");
            return null;
        }
        k();
        Object[] objArr = this.b;
        int i2 = this.f87347a;
        Object obj = objArr[i2];
        objArr[i2] = null;
        this.f87347a = d(i2);
        this.f87348c = size() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            com.google.gson.internal.c.u("ArrayDeque is empty.");
            return null;
        }
        k();
        int iJ = j((size() - 1) + this.f87347a);
        Object[] objArr = this.b;
        Object obj = objArr[iJ];
        objArr[iJ] = null;
        this.f87348c = size() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i2, int i3) {
        c cVar = f.Companion;
        int size = size();
        cVar.getClass();
        c.d(i2, i3, size);
        int i4 = i3 - i2;
        if (i4 == 0) {
            return;
        }
        if (i4 == size()) {
            clear();
            return;
        }
        if (i4 == 1) {
            removeAt(i2);
            return;
        }
        k();
        int size2 = size() - i3;
        int i5 = this.f87347a;
        if (i2 < size2) {
            int iJ = j((i2 - 1) + i5);
            int iJ2 = j(this.f87347a + (i3 - 1));
            while (i2 > 0) {
                int i6 = iJ + 1;
                int iMin = Math.min(i2, Math.min(i6, iJ2 + 1));
                Object[] objArr = this.b;
                int i7 = iJ2 - iMin;
                int i8 = iJ - iMin;
                u.g(objArr, i7 + 1, objArr, i8 + 1, i6);
                iJ = h(i8);
                iJ2 = h(i7);
                i2 -= iMin;
            }
            int iJ3 = j(this.f87347a + i4);
            i(this.f87347a, iJ3);
            this.f87347a = iJ3;
        } else {
            int iJ4 = j(i5 + i3);
            int iJ5 = j(this.f87347a + i2);
            int size3 = size();
            while (true) {
                size3 -= i3;
                if (size3 <= 0) {
                    break;
                }
                Object[] objArr2 = this.b;
                i3 = Math.min(size3, Math.min(objArr2.length - iJ4, objArr2.length - iJ5));
                Object[] objArr3 = this.b;
                int i9 = iJ4 + i3;
                u.g(objArr3, iJ5, objArr3, iJ4, i9);
                iJ4 = j(i9);
                iJ5 = j(iJ5 + i3);
            }
            int iJ6 = j(size() + this.f87347a);
            i(h(iJ6 - i4), iJ6);
        }
        this.f87348c = size() - i4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int iJ;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.b.length != 0) {
            int iJ2 = j(size() + this.f87347a);
            int i2 = this.f87347a;
            if (i2 < iJ2) {
                iJ = i2;
                while (true) {
                    objArr = this.b;
                    if (i2 >= iJ2) {
                        break;
                    }
                    Object obj = objArr[i2];
                    if (collection.contains(obj)) {
                        this.b[iJ] = obj;
                        iJ++;
                    } else {
                        z = true;
                    }
                    i2++;
                }
                u.l(iJ, iJ2, null, objArr);
            } else {
                int length = this.b.length;
                boolean z2 = false;
                int i3 = i2;
                while (i2 < length) {
                    Object[] objArr2 = this.b;
                    Object obj2 = objArr2[i2];
                    objArr2[i2] = null;
                    if (collection.contains(obj2)) {
                        this.b[i3] = obj2;
                        i3++;
                    } else {
                        z2 = true;
                    }
                    i2++;
                }
                iJ = j(i3);
                for (int i4 = 0; i4 < iJ2; i4++) {
                    Object[] objArr3 = this.b;
                    Object obj3 = objArr3[i4];
                    objArr3[i4] = null;
                    if (collection.contains(obj3)) {
                        this.b[iJ] = obj3;
                        iJ = d(iJ);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                k();
                this.f87348c = h(iJ - this.f87347a);
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        c cVar = f.Companion;
        int size = size();
        cVar.getClass();
        c.b(i2, size);
        int iJ = j(this.f87347a + i2);
        Object[] objArr = this.b;
        Object obj2 = objArr[iJ];
        objArr[iJ] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        if (objArr.length < size()) {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), size());
            objNewInstance.getClass();
            objArr = (Object[]) objNewInstance;
        }
        int iJ = j(size() + this.f87347a);
        int i2 = this.f87347a;
        if (i2 < iJ) {
            u.i(this.b, i2, objArr, iJ, 2);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.b;
            u.g(objArr2, 0, objArr, this.f87347a, objArr2.length);
            Object[] objArr3 = this.b;
            u.g(objArr3, objArr3.length - this.f87347a, objArr, 0, iJ);
        }
        int size = size();
        if (size < objArr.length) {
            objArr[size] = null;
        }
        return objArr;
    }

    public r() {
        this.b = f87346e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[size()]);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        k();
        b(collection.size() + size());
        a(j(size() + this.f87347a), collection);
        return true;
    }
}
