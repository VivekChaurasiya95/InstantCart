package kotlinx.serialization.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public final class c0 extends n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float[] f88512a;
    public int b;

    public c0(float[] fArr) {
        fArr.getClass();
        this.f88512a = fArr;
        this.b = fArr.length;
        b(10);
    }

    @Override // kotlinx.serialization.internal.n1
    public final Object a() {
        return Arrays.copyOf(this.f88512a, this.b);
    }

    @Override // kotlinx.serialization.internal.n1
    public final void b(int i2) {
        float[] fArr = this.f88512a;
        if (fArr.length < i2) {
            int length = fArr.length * 2;
            if (i2 < length) {
                i2 = length;
            }
            this.f88512a = Arrays.copyOf(fArr, i2);
        }
    }

    @Override // kotlinx.serialization.internal.n1
    public final int d() {
        return this.b;
    }

    public final void e(float f2) {
        b(d() + 1);
        float[] fArr = this.f88512a;
        int i2 = this.b;
        this.b = i2 + 1;
        fArr[i2] = f2;
    }
}
