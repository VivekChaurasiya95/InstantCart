package org.bouncycastle.math.ec.custom.sec;

/* JADX INFO: loaded from: classes8.dex */
public final class y0 extends org.bouncycastle.math.ec.b0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f89711e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f89712f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long[] f89713g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ org.bouncycastle.math.ec.c f89714h;

    public /* synthetic */ y0(org.bouncycastle.math.ec.c cVar, int i2, long[] jArr, int i3) {
        this.f89711e = i3;
        this.f89714h = cVar;
        this.f89712f = i2;
        this.f89713g = jArr;
    }

    @Override // org.bouncycastle.math.ec.b0
    public final int e() {
        switch (this.f89711e) {
            case 0:
                break;
        }
        return this.f89712f;
    }

    @Override // org.bouncycastle.math.ec.b0
    public final org.bouncycastle.math.ec.q i(int i2) {
        int i3 = this.f89711e;
        org.bouncycastle.math.ec.c cVar = this.f89714h;
        long[] jArr = this.f89713g;
        int i4 = this.f89712f;
        switch (i3) {
            case 0:
                long[] jArr2 = new long[9];
                long[] jArr3 = new long[9];
                int i5 = 0;
                for (int i6 = 0; i6 < i4; i6++) {
                    long j2 = ((i6 ^ i2) - 1) >> 31;
                    for (int i7 = 0; i7 < 9; i7++) {
                        jArr2[i7] = jArr2[i7] ^ (jArr[i5 + i7] & j2);
                        jArr3[i7] = jArr3[i7] ^ (jArr[(i5 + 9) + i7] & j2);
                    }
                    i5 += 18;
                }
                return new org.bouncycastle.math.ec.o((z0) cVar, new x0(jArr2), new x0(jArr3), z0.f89716k, 17);
            default:
                long[] jArr4 = new long[9];
                long[] jArr5 = new long[9];
                int i8 = 0;
                for (int i9 = 0; i9 < i4; i9++) {
                    long j3 = ((i9 ^ i2) - 1) >> 31;
                    for (int i10 = 0; i10 < 9; i10++) {
                        jArr4[i10] = jArr4[i10] ^ (jArr[i8 + i10] & j3);
                        jArr5[i10] = jArr5[i10] ^ (jArr[(i8 + 9) + i10] & j3);
                    }
                    i8 += 18;
                }
                return new org.bouncycastle.math.ec.o((a1) cVar, new x0(jArr4), new x0(jArr5), a1.f89589k, 18);
        }
    }

    @Override // org.bouncycastle.math.ec.b0
    public final org.bouncycastle.math.ec.q j(int i2) {
        int i3 = this.f89711e;
        org.bouncycastle.math.ec.c cVar = this.f89714h;
        long[] jArr = this.f89713g;
        int i4 = 0;
        switch (i3) {
            case 0:
                long[] jArr2 = new long[9];
                long[] jArr3 = new long[9];
                int i5 = i2 * 18;
                while (i4 < 9) {
                    jArr2[i4] = jArr[i5 + i4];
                    jArr3[i4] = jArr[i5 + 9 + i4];
                    i4++;
                }
                return new org.bouncycastle.math.ec.o((z0) cVar, new x0(jArr2), new x0(jArr3), z0.f89716k, 17);
            default:
                long[] jArr4 = new long[9];
                long[] jArr5 = new long[9];
                int i6 = i2 * 18;
                while (i4 < 9) {
                    jArr4[i4] = jArr[i6 + i4];
                    jArr5[i4] = jArr[i6 + 9 + i4];
                    i4++;
                }
                return new org.bouncycastle.math.ec.o((a1) cVar, new x0(jArr4), new x0(jArr5), a1.f89589k, 18);
        }
    }
}
