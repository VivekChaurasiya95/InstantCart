package kotlin;

import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public final class p implements Iterator, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f87468a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f87469c;

    public p(kotlinx.serialization.internal.a0 a0Var) {
        this.f87468a = 4;
        this.f87469c = a0Var;
        this.b = a0Var.f88544c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i2 = this.f87468a;
        Object obj = this.f87469c;
        switch (i2) {
            case 0:
                return this.b < ((byte[]) obj).length;
            case 1:
                return this.b < ((int[]) obj).length;
            case 2:
                return this.b < ((long[]) obj).length;
            case 3:
                return this.b < ((short[]) obj).length;
            default:
                return this.b > 0;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i2 = this.f87468a;
        Object obj = this.f87469c;
        switch (i2) {
            case 0:
                int i3 = this.b;
                byte[] bArr = (byte[]) obj;
                if (i3 < bArr.length) {
                    this.b = i3 + 1;
                    return new o(bArr[i3]);
                }
                com.google.gson.internal.c.u(String.valueOf(i3));
                return null;
            case 1:
                int i4 = this.b;
                int[] iArr = (int[]) obj;
                if (i4 < iArr.length) {
                    this.b = i4 + 1;
                    return new s(iArr[i4]);
                }
                com.google.gson.internal.c.u(String.valueOf(i4));
                return null;
            case 2:
                int i5 = this.b;
                long[] jArr = (long[]) obj;
                if (i5 < jArr.length) {
                    this.b = i5 + 1;
                    return new v(jArr[i5]);
                }
                com.google.gson.internal.c.u(String.valueOf(i5));
                return null;
            case 3:
                int i6 = this.b;
                short[] sArr = (short[]) obj;
                if (i6 < sArr.length) {
                    this.b = i6 + 1;
                    return new z(sArr[i6]);
                }
                com.google.gson.internal.c.u(String.valueOf(i6));
                return null;
            default:
                kotlinx.serialization.internal.a0 a0Var = (kotlinx.serialization.internal.a0) obj;
                int i7 = a0Var.f88544c;
                int i8 = this.b;
                this.b = i8 - 1;
                return a0Var.f88546e[i7 - i8];
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f87468a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 3:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public /* synthetic */ p(Object obj, int i2) {
        this.f87468a = i2;
        this.f87469c = obj;
    }
}
