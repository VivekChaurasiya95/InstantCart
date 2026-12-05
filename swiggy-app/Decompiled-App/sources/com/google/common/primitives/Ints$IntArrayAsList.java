package com.google.common.primitives;

import com.google.android.gms.dynamite.f;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import java.util.Spliterator;
import java.util.Spliterators;

/* JADX INFO: loaded from: classes4.dex */
class Ints$IntArrayAsList extends AbstractList<Integer> implements RandomAccess, Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f23112a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f23113c;

    public Ints$IntArrayAsList(int i2, int i3, int[] iArr) {
        this.f23112a = iArr;
        this.b = i2;
        this.f23113c = i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return (obj instanceof Integer) && a.c(((Integer) obj).intValue(), this.b, this.f23113c, this.f23112a) != -1;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Ints$IntArrayAsList)) {
            return super.equals(obj);
        }
        Ints$IntArrayAsList ints$IntArrayAsList = (Ints$IntArrayAsList) obj;
        int size = size();
        if (ints$IntArrayAsList.size() != size) {
            return false;
        }
        for (int i2 = 0; i2 < size; i2++) {
            if (this.f23112a[this.b + i2] != ints$IntArrayAsList.f23112a[ints$IntArrayAsList.b + i2]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        f.N(i2, size());
        return Integer.valueOf(this.f23112a[this.b + i2]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i2 = 1;
        for (int i3 = this.b; i3 < this.f23113c; i3++) {
            i2 = (i2 * 31) + this.f23112a[i3];
        }
        return i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i2 = this.f23113c;
        int i3 = this.b;
        int iC = a.c(iIntValue, i3, i2, this.f23112a);
        if (iC >= 0) {
            return iC - i3;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int i2;
        if (obj instanceof Integer) {
            int iIntValue = ((Integer) obj).intValue();
            int i3 = this.f23113c;
            do {
                i3--;
                i2 = this.b;
                if (i3 < i2) {
                    i3 = -1;
                    break;
                }
            } while (this.f23112a[i3] != iIntValue);
            if (i3 >= 0) {
                return i3 - i2;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        Integer num = (Integer) obj;
        f.N(i2, size());
        int i3 = this.b + i2;
        int[] iArr = this.f23112a;
        int i4 = iArr[i3];
        num.getClass();
        iArr[i3] = num.intValue();
        return Integer.valueOf(i4);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f23113c - this.b;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List
    public final Spliterator spliterator() {
        return Spliterators.spliterator(this.f23112a, this.b, this.f23113c, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i2, int i3) {
        f.Q(i2, i3, size());
        if (i2 == i3) {
            return Collections.EMPTY_LIST;
        }
        int i4 = this.b;
        return new Ints$IntArrayAsList(i2 + i4, i4 + i3, this.f23112a);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        StringBuilder sb = new StringBuilder(size() * 5);
        sb.append('[');
        int[] iArr = this.f23112a;
        int i2 = this.b;
        sb.append(iArr[i2]);
        while (true) {
            i2++;
            if (i2 >= this.f23113c) {
                sb.append(']');
                return sb.toString();
            }
            sb.append(", ");
            sb.append(iArr[i2]);
        }
    }
}
