package kotlinx.serialization.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public final class m0 extends n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f88554a;
    public int b;

    public m0(int[] iArr) {
        iArr.getClass();
        this.f88554a = iArr;
        this.b = iArr.length;
        b(10);
    }

    @Override // kotlinx.serialization.internal.n1
    public final Object a() {
        return Arrays.copyOf(this.f88554a, this.b);
    }

    @Override // kotlinx.serialization.internal.n1
    public final void b(int i2) {
        int[] iArr = this.f88554a;
        if (iArr.length < i2) {
            int length = iArr.length * 2;
            if (i2 < length) {
                i2 = length;
            }
            this.f88554a = Arrays.copyOf(iArr, i2);
        }
    }

    @Override // kotlinx.serialization.internal.n1
    public final int d() {
        return this.b;
    }

    public final void e(int i2) {
        b(d() + 1);
        int[] iArr = this.f88554a;
        int i3 = this.b;
        this.b = i3 + 1;
        iArr[i3] = i2;
    }
}
