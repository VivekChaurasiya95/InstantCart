package kotlinx.serialization.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public final class h2 extends n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f88530a;
    public int b;

    public h2(long[] jArr) {
        this.f88530a = jArr;
        this.b = jArr.length;
        b(10);
    }

    @Override // kotlinx.serialization.internal.n1
    public final Object a() {
        return new kotlin.w(Arrays.copyOf(this.f88530a, this.b));
    }

    @Override // kotlinx.serialization.internal.n1
    public final void b(int i2) {
        long[] jArr = this.f88530a;
        if (jArr.length < i2) {
            int length = jArr.length * 2;
            if (i2 < length) {
                i2 = length;
            }
            this.f88530a = Arrays.copyOf(jArr, i2);
        }
    }

    @Override // kotlinx.serialization.internal.n1
    public final int d() {
        return this.b;
    }

    public final void e(long j2) {
        b(d() + 1);
        long[] jArr = this.f88530a;
        int i2 = this.b;
        this.b = i2 + 1;
        jArr[i2] = j2;
    }
}
