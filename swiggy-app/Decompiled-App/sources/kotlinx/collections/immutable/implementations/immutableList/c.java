package kotlinx.collections.immutable.implementations.immutableList;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f87609a;
    public final Object[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f87610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f87611d;

    public c(int i2, int i3, Object[] objArr, Object[] objArr2) {
        objArr.getClass();
        objArr2.getClass();
        this.f87609a = objArr;
        this.b = objArr2;
        this.f87610c = i2;
        this.f87611d = i3;
        if (size() > 32) {
            size();
            size();
            int length = objArr2.length;
        } else {
            throw new IllegalArgumentException(("Trie-based persistent vector should have at least 33 elements, got " + size()).toString());
        }
    }

    @Override // java.util.List
    public final Object get(int i2) {
        Object[] objArr;
        androidx.camera.core.c.h(i2, size());
        if (((size() - 1) & (-32)) <= i2) {
            objArr = this.b;
        } else {
            Object[] objArr2 = this.f87609a;
            for (int i3 = this.f87611d; i3 > 0; i3 -= 5) {
                Object[] objArr3 = objArr2[org.jetbrains.compose.resources.a.b(i2, i3)];
                objArr3.getClass();
                objArr2 = objArr3;
            }
            objArr = objArr2;
        }
        return objArr[i2 & 31];
    }

    @Override // kotlin.collections.a
    public final int getSize() {
        return this.f87610c;
    }

    @Override // kotlin.collections.f, java.util.List
    public final ListIterator listIterator(int i2) {
        androidx.camera.core.c.i(i2, size());
        return new e(this.f87609a, i2, this.b, size(), (this.f87611d / 5) + 1);
    }
}
