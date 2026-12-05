package kotlin.collections;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes8.dex */
public final class w0 extends f implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f87357a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f87358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f87359d;

    public w0(Object[] objArr, int i2) {
        this.f87357a = objArr;
        if (i2 < 0) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.i(i2, "ring buffer filled size should not be negative but it is "));
            throw null;
        }
        if (i2 <= objArr.length) {
            this.b = objArr.length;
            this.f87359d = i2;
        } else {
            kotlinx.io.a.c(objArr.length, defpackage.w.r(i2, "ring buffer filled size: ", " cannot be larger than the buffer size: "));
            throw null;
        }
    }

    public final void a(int i2) {
        if (i2 < 0) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.i(i2, "n shouldn't be negative but it is "));
            return;
        }
        if (i2 > size()) {
            kotlinx.io.a.c(size(), defpackage.w.r(i2, "n shouldn't be greater than the buffer size: n = ", ", size = "));
            return;
        }
        if (i2 > 0) {
            int i3 = this.f87358c;
            int i4 = this.b;
            int i5 = (i3 + i2) % i4;
            Object[] objArr = this.f87357a;
            if (i3 > i5) {
                Arrays.fill(objArr, i3, i4, (Object) null);
                Arrays.fill(objArr, 0, i5, (Object) null);
            } else {
                Arrays.fill(objArr, i3, i5, (Object) null);
            }
            this.f87358c = i5;
            this.f87359d = size() - i2;
        }
    }

    @Override // java.util.List
    public final Object get(int i2) {
        c cVar = f.Companion;
        int size = size();
        cVar.getClass();
        c.b(i2, size);
        return this.f87357a[(this.f87358c + i2) % this.b];
    }

    @Override // kotlin.collections.a
    public final int getSize() {
        return this.f87359d;
    }

    @Override // kotlin.collections.f, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new v0(this);
    }

    @Override // kotlin.collections.a, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        Object[] objArr2;
        objArr.getClass();
        if (objArr.length < size()) {
            objArr = Arrays.copyOf(objArr, size());
        }
        int size = size();
        int i2 = this.f87358c;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            objArr2 = this.f87357a;
            if (i4 >= size || i2 >= this.b) {
                break;
            }
            objArr[i4] = objArr2[i2];
            i4++;
            i2++;
        }
        while (i4 < size) {
            objArr[i4] = objArr2[i3];
            i4++;
            i3++;
        }
        if (size < objArr.length) {
            objArr[size] = null;
        }
        return objArr;
    }

    @Override // kotlin.collections.a, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
