package kotlinx.serialization.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public final class v extends n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double[] f88577a;
    public int b;

    public v(double[] dArr) {
        dArr.getClass();
        this.f88577a = dArr;
        this.b = dArr.length;
        b(10);
    }

    @Override // kotlinx.serialization.internal.n1
    public final Object a() {
        return Arrays.copyOf(this.f88577a, this.b);
    }

    @Override // kotlinx.serialization.internal.n1
    public final void b(int i2) {
        double[] dArr = this.f88577a;
        if (dArr.length < i2) {
            int length = dArr.length * 2;
            if (i2 < length) {
                i2 = length;
            }
            this.f88577a = Arrays.copyOf(dArr, i2);
        }
    }

    @Override // kotlinx.serialization.internal.n1
    public final int d() {
        return this.b;
    }

    public final void e(double d2) {
        b(d() + 1);
        double[] dArr = this.f88577a;
        int i2 = this.b;
        this.b = i2 + 1;
        dArr[i2] = d2;
    }
}
