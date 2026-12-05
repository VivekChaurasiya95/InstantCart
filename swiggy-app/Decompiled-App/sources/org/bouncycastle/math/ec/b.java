package org.bouncycastle.math.ec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends b0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f89556e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f89557f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ byte[] f89558g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h f89559h;

    public b(h hVar, int i2, int i3, byte[] bArr) {
        this.f89559h = hVar;
        this.f89556e = i2;
        this.f89557f = i3;
        this.f89558g = bArr;
    }

    @Override // org.bouncycastle.math.ec.b0
    public final int e() {
        return this.f89556e;
    }

    @Override // org.bouncycastle.math.ec.b0
    public final q i(int i2) {
        int i3 = this.f89557f;
        byte[] bArr = new byte[i3];
        byte[] bArr2 = new byte[i3];
        int i4 = 0;
        for (int i5 = 0; i5 < this.f89556e; i5++) {
            int i6 = ((i5 ^ i2) - 1) >> 31;
            for (int i7 = 0; i7 < i3; i7++) {
                byte b = bArr[i7];
                byte[] bArr3 = this.f89558g;
                bArr[i7] = (byte) (b ^ (bArr3[i4 + i7] & i6));
                bArr2[i7] = (byte) (bArr2[i7] ^ (bArr3[(i4 + i3) + i7] & i6));
            }
            i4 += i3 * 2;
        }
        BigInteger bigInteger = new BigInteger(1, bArr);
        h hVar = this.f89559h;
        return hVar.e(hVar.j(bigInteger), hVar.j(new BigInteger(1, bArr2)));
    }

    @Override // org.bouncycastle.math.ec.b0
    public final q j(int i2) {
        int i3 = this.f89557f;
        byte[] bArr = new byte[i3];
        byte[] bArr2 = new byte[i3];
        int i4 = i2 * i3 * 2;
        for (int i5 = 0; i5 < i3; i5++) {
            byte[] bArr3 = this.f89558g;
            bArr[i5] = bArr3[i4 + i5];
            bArr2[i5] = bArr3[i4 + i3 + i5];
        }
        BigInteger bigInteger = new BigInteger(1, bArr);
        h hVar = this.f89559h;
        return hVar.e(hVar.j(bigInteger), hVar.j(new BigInteger(1, bArr2)));
    }
}
