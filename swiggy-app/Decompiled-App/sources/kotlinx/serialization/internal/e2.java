package kotlinx.serialization.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public final class e2 extends n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f88520a;
    public int b;

    public e2(int[] iArr) {
        this.f88520a = iArr;
        this.b = iArr.length;
        b(10);
    }

    @Override // kotlinx.serialization.internal.n1
    public final Object a() {
        return new kotlin.t(Arrays.copyOf(this.f88520a, this.b));
    }

    @Override // kotlinx.serialization.internal.n1
    public final void b(int i2) {
        int[] iArr = this.f88520a;
        if (iArr.length < i2) {
            int length = iArr.length * 2;
            if (i2 < length) {
                i2 = length;
            }
            this.f88520a = Arrays.copyOf(iArr, i2);
        }
    }

    @Override // kotlinx.serialization.internal.n1
    public final int d() {
        return this.b;
    }

    public final void e(int i2) {
        b(d() + 1);
        int[] iArr = this.f88520a;
        int i3 = this.b;
        this.b = i3 + 1;
        iArr[i3] = i2;
    }
}
