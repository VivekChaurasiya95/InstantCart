package kotlinx.serialization.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public final class i extends n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f88531a;
    public int b;

    public i(byte[] bArr) {
        bArr.getClass();
        this.f88531a = bArr;
        this.b = bArr.length;
        b(10);
    }

    @Override // kotlinx.serialization.internal.n1
    public final Object a() {
        return Arrays.copyOf(this.f88531a, this.b);
    }

    @Override // kotlinx.serialization.internal.n1
    public final void b(int i2) {
        byte[] bArr = this.f88531a;
        if (bArr.length < i2) {
            int length = bArr.length * 2;
            if (i2 < length) {
                i2 = length;
            }
            this.f88531a = Arrays.copyOf(bArr, i2);
        }
    }

    @Override // kotlinx.serialization.internal.n1
    public final int d() {
        return this.b;
    }

    public final void e(byte b) {
        b(d() + 1);
        byte[] bArr = this.f88531a;
        int i2 = this.b;
        this.b = i2 + 1;
        bArr[i2] = b;
    }
}
