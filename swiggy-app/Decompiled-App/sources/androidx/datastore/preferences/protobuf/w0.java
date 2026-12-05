package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
public final class w0 extends b implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final w0 f10481d = new w0(new Object[0], 0, false);
    public Object[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10482c;

    public w0(Object[] objArr, int i2, boolean z) {
        this.f10398a = z;
        this.b = objArr;
        this.f10482c = i2;
    }

    public static w0 d() {
        return f10481d;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        int i3;
        a();
        if (i2 < 0 || i2 > (i3 = this.f10482c)) {
            com.google.gson.internal.c.i(this.f10482c, defpackage.w.r(i2, "Index:", ", Size:"));
            return;
        }
        Object[] objArr = this.b;
        if (i3 < objArr.length) {
            System.arraycopy(objArr, i2, objArr, i2 + 1, i3 - i2);
        } else {
            Object[] objArr2 = new Object[androidx.appcompat.widget.a1.d(i3, 3, 2, 1)];
            System.arraycopy(objArr, 0, objArr2, 0, i2);
            System.arraycopy(this.b, i2, objArr2, i2 + 1, this.f10482c - i2);
            this.b = objArr2;
        }
        this.b[i2] = obj;
        this.f10482c++;
        ((AbstractList) this).modCount++;
    }

    public final void f(int i2) {
        if (i2 < 0 || i2 >= this.f10482c) {
            com.google.gson.internal.c.i(this.f10482c, defpackage.w.r(i2, "Index:", ", Size:"));
        }
    }

    public final w0 g(int i2) {
        if (i2 >= this.f10482c) {
            return new w0(Arrays.copyOf(this.b, i2), this.f10482c, true);
        }
        kotlinx.io.a.w();
        return null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        f(i2);
        return this.b[i2];
    }

    @Override // androidx.datastore.preferences.protobuf.b, java.util.AbstractList, java.util.List
    public final Object remove(int i2) {
        a();
        f(i2);
        Object[] objArr = this.b;
        Object obj = objArr[i2];
        int i3 = this.f10482c;
        if (i2 < i3 - 1) {
            System.arraycopy(objArr, i2 + 1, objArr, i2, (i3 - i2) - 1);
        }
        this.f10482c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        a();
        f(i2);
        Object[] objArr = this.b;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f10482c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        a();
        int i2 = this.f10482c;
        Object[] objArr = this.b;
        if (i2 == objArr.length) {
            this.b = Arrays.copyOf(objArr, ((i2 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.b;
        int i3 = this.f10482c;
        this.f10482c = i3 + 1;
        objArr2[i3] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
