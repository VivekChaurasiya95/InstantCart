package kotlinx.serialization.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public final class w1 extends n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public short[] f88582a;
    public int b;

    public w1(short[] sArr) {
        sArr.getClass();
        this.f88582a = sArr;
        this.b = sArr.length;
        b(10);
    }

    @Override // kotlinx.serialization.internal.n1
    public final Object a() {
        return Arrays.copyOf(this.f88582a, this.b);
    }

    @Override // kotlinx.serialization.internal.n1
    public final void b(int i2) {
        short[] sArr = this.f88582a;
        if (sArr.length < i2) {
            int length = sArr.length * 2;
            if (i2 < length) {
                i2 = length;
            }
            this.f88582a = Arrays.copyOf(sArr, i2);
        }
    }

    @Override // kotlinx.serialization.internal.n1
    public final int d() {
        return this.b;
    }

    public final void e(short s) {
        b(d() + 1);
        short[] sArr = this.f88582a;
        int i2 = this.b;
        this.b = i2 + 1;
        sArr[i2] = s;
    }
}
