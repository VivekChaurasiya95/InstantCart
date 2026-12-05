package kotlinx.serialization.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean[] f88521a;
    public int b;

    public f(boolean[] zArr) {
        zArr.getClass();
        this.f88521a = zArr;
        this.b = zArr.length;
        b(10);
    }

    @Override // kotlinx.serialization.internal.n1
    public final Object a() {
        return Arrays.copyOf(this.f88521a, this.b);
    }

    @Override // kotlinx.serialization.internal.n1
    public final void b(int i2) {
        boolean[] zArr = this.f88521a;
        if (zArr.length < i2) {
            int length = zArr.length * 2;
            if (i2 < length) {
                i2 = length;
            }
            this.f88521a = Arrays.copyOf(zArr, i2);
        }
    }

    @Override // kotlinx.serialization.internal.n1
    public final int d() {
        return this.b;
    }

    public final void e(boolean z) {
        b(d() + 1);
        boolean[] zArr = this.f88521a;
        int i2 = this.b;
        this.b = i2 + 1;
        zArr[i2] = z;
    }
}
