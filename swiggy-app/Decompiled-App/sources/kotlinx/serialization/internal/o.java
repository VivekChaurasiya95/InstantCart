package kotlinx.serialization.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public final class o extends n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public char[] f88560a;
    public int b;

    public o(char[] cArr) {
        cArr.getClass();
        this.f88560a = cArr;
        this.b = cArr.length;
        b(10);
    }

    @Override // kotlinx.serialization.internal.n1
    public final Object a() {
        return Arrays.copyOf(this.f88560a, this.b);
    }

    @Override // kotlinx.serialization.internal.n1
    public final void b(int i2) {
        char[] cArr = this.f88560a;
        if (cArr.length < i2) {
            int length = cArr.length * 2;
            if (i2 < length) {
                i2 = length;
            }
            this.f88560a = Arrays.copyOf(cArr, i2);
        }
    }

    @Override // kotlinx.serialization.internal.n1
    public final int d() {
        return this.b;
    }

    public final void e(char c2) {
        b(d() + 1);
        char[] cArr = this.f88560a;
        int i2 = this.b;
        this.b = i2 + 1;
        cArr[i2] = c2;
    }
}
