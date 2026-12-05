package org.bouncycastle.crypto.digests;

import androidx.activity.a;
import kotlin.jvm.internal.u;
import org.bouncycastle.util.e;

/* JADX INFO: loaded from: classes8.dex */
public class SHA1Digest extends GeneralDigest implements EncodableDigest {
    private static final int DIGEST_LENGTH = 20;
    private static final int Y1 = 1518500249;
    private static final int Y2 = 1859775393;
    private static final int Y3 = -1894007588;
    private static final int Y4 = -899497514;
    private int H1;
    private int H2;
    private int H3;
    private int H4;
    private int H5;
    private int[] X;
    private int xOff;

    public SHA1Digest(byte[] bArr) {
        super(bArr);
        this.X = new int[80];
        this.H1 = u.n(bArr, 16);
        this.H2 = u.n(bArr, 20);
        this.H3 = u.n(bArr, 24);
        this.H4 = u.n(bArr, 28);
        this.H5 = u.n(bArr, 32);
        this.xOff = u.n(bArr, 36);
        for (int i2 = 0; i2 != this.xOff; i2++) {
            this.X[i2] = u.n(bArr, (i2 * 4) + 40);
        }
    }

    private void copyIn(SHA1Digest sHA1Digest) {
        this.H1 = sHA1Digest.H1;
        this.H2 = sHA1Digest.H2;
        this.H3 = sHA1Digest.H3;
        this.H4 = sHA1Digest.H4;
        this.H5 = sHA1Digest.H5;
        int[] iArr = sHA1Digest.X;
        System.arraycopy(iArr, 0, this.X, 0, iArr.length);
        this.xOff = sHA1Digest.xOff;
    }

    private int f(int i2, int i3, int i4) {
        return (i2 & i3) | ((~i2) & i4);
    }

    private int g(int i2, int i3, int i4) {
        return ((i3 | i4) & i2) | (i3 & i4);
    }

    private int h(int i2, int i3, int i4) {
        return (i2 ^ i3) ^ i4;
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest, org.bouncycastle.util.e
    public e copy() {
        return new SHA1Digest(this);
    }

    @Override // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i2) {
        finish();
        u.B(this.H1, bArr, i2);
        u.B(this.H2, bArr, i2 + 4);
        u.B(this.H3, bArr, i2 + 8);
        u.B(this.H4, bArr, i2 + 12);
        u.B(this.H5, bArr, i2 + 16);
        reset();
        return 20;
    }

    @Override // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
        return "SHA-1";
    }

    @Override // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
        return 20;
    }

    @Override // org.bouncycastle.crypto.digests.EncodableDigest
    public byte[] getEncodedState() {
        byte[] bArr = new byte[(this.xOff * 4) + 40];
        super.populateState(bArr);
        u.B(this.H1, bArr, 16);
        u.B(this.H2, bArr, 20);
        u.B(this.H3, bArr, 24);
        u.B(this.H4, bArr, 28);
        u.B(this.H5, bArr, 32);
        u.B(this.xOff, bArr, 36);
        for (int i2 = 0; i2 != this.xOff; i2++) {
            u.B(this.X[i2], bArr, (i2 * 4) + 40);
        }
        return bArr;
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    public void processBlock() {
        for (int i2 = 16; i2 < 80; i2++) {
            int[] iArr = this.X;
            int i3 = ((iArr[i2 - 3] ^ iArr[i2 - 8]) ^ iArr[i2 - 14]) ^ iArr[i2 - 16];
            iArr[i2] = (i3 >>> 31) | (i3 << 1);
        }
        int iA = this.H1;
        int iA2 = this.H2;
        int i4 = this.H3;
        int i5 = this.H4;
        int i6 = this.H5;
        int i7 = 0;
        for (int i8 = 0; i8 < 4; i8++) {
            int iA3 = a.a(((iA << 5) | (iA >>> 27)) + f(iA2, i4, i5), this.X[i7], Y1, i6);
            int i9 = (iA2 >>> 2) | (iA2 << 30);
            int iA4 = a.a(((iA3 << 5) | (iA3 >>> 27)) + f(iA, i9, i4), this.X[i7 + 1], Y1, i5);
            int i10 = (iA >>> 2) | (iA << 30);
            int iA5 = a.a(((iA4 << 5) | (iA4 >>> 27)) + f(iA3, i10, i9), this.X[i7 + 2], Y1, i4);
            i6 = (iA3 >>> 2) | (iA3 << 30);
            int i11 = i7 + 4;
            iA2 = a.a(((iA5 << 5) | (iA5 >>> 27)) + f(iA4, i6, i10), this.X[i7 + 3], Y1, i9);
            i5 = (iA4 >>> 2) | (iA4 << 30);
            i7 += 5;
            iA = a.a(((iA2 << 5) | (iA2 >>> 27)) + f(iA5, i5, i6), this.X[i11], Y1, i10);
            i4 = (iA5 >>> 2) | (iA5 << 30);
        }
        for (int i12 = 0; i12 < 4; i12++) {
            int iA6 = a.a(((iA << 5) | (iA >>> 27)) + h(iA2, i4, i5), this.X[i7], Y2, i6);
            int i13 = (iA2 >>> 2) | (iA2 << 30);
            int iA7 = a.a(((iA6 << 5) | (iA6 >>> 27)) + h(iA, i13, i4), this.X[i7 + 1], Y2, i5);
            int i14 = (iA >>> 2) | (iA << 30);
            int iA8 = a.a(((iA7 << 5) | (iA7 >>> 27)) + h(iA6, i14, i13), this.X[i7 + 2], Y2, i4);
            i6 = (iA6 >>> 2) | (iA6 << 30);
            int i15 = i7 + 4;
            iA2 = a.a(((iA8 << 5) | (iA8 >>> 27)) + h(iA7, i6, i14), this.X[i7 + 3], Y2, i13);
            i5 = (iA7 >>> 2) | (iA7 << 30);
            i7 += 5;
            iA = a.a(((iA2 << 5) | (iA2 >>> 27)) + h(iA8, i5, i6), this.X[i15], Y2, i14);
            i4 = (iA8 >>> 2) | (iA8 << 30);
        }
        for (int i16 = 0; i16 < 4; i16++) {
            int iA9 = a.a(((iA << 5) | (iA >>> 27)) + g(iA2, i4, i5), this.X[i7], Y3, i6);
            int i17 = (iA2 >>> 2) | (iA2 << 30);
            int iA10 = a.a(((iA9 << 5) | (iA9 >>> 27)) + g(iA, i17, i4), this.X[i7 + 1], Y3, i5);
            int i18 = (iA >>> 2) | (iA << 30);
            int iA11 = a.a(((iA10 << 5) | (iA10 >>> 27)) + g(iA9, i18, i17), this.X[i7 + 2], Y3, i4);
            i6 = (iA9 >>> 2) | (iA9 << 30);
            int i19 = i7 + 4;
            iA2 = a.a(((iA11 << 5) | (iA11 >>> 27)) + g(iA10, i6, i18), this.X[i7 + 3], Y3, i17);
            i5 = (iA10 >>> 2) | (iA10 << 30);
            i7 += 5;
            iA = a.a(((iA2 << 5) | (iA2 >>> 27)) + g(iA11, i5, i6), this.X[i19], Y3, i18);
            i4 = (iA11 >>> 2) | (iA11 << 30);
        }
        for (int i20 = 0; i20 <= 3; i20++) {
            int iA12 = a.a(((iA << 5) | (iA >>> 27)) + h(iA2, i4, i5), this.X[i7], Y4, i6);
            int i21 = (iA2 >>> 2) | (iA2 << 30);
            int iA13 = a.a(((iA12 << 5) | (iA12 >>> 27)) + h(iA, i21, i4), this.X[i7 + 1], Y4, i5);
            int i22 = (iA >>> 2) | (iA << 30);
            int iA14 = a.a(((iA13 << 5) | (iA13 >>> 27)) + h(iA12, i22, i21), this.X[i7 + 2], Y4, i4);
            i6 = (iA12 >>> 2) | (iA12 << 30);
            int i23 = i7 + 4;
            iA2 = a.a(((iA14 << 5) | (iA14 >>> 27)) + h(iA13, i6, i22), this.X[i7 + 3], Y4, i21);
            i5 = (iA13 >>> 2) | (iA13 << 30);
            i7 += 5;
            iA = a.a(((iA2 << 5) | (iA2 >>> 27)) + h(iA14, i5, i6), this.X[i23], Y4, i22);
            i4 = (iA14 >>> 2) | (iA14 << 30);
        }
        this.H1 += iA;
        this.H2 += iA2;
        this.H3 += i4;
        this.H4 += i5;
        this.H5 += i6;
        this.xOff = 0;
        for (int i24 = 0; i24 < 16; i24++) {
            this.X[i24] = 0;
        }
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    public void processLength(long j2) {
        if (this.xOff > 14) {
            processBlock();
        }
        int[] iArr = this.X;
        iArr[14] = (int) (j2 >>> 32);
        iArr[15] = (int) j2;
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    public void processWord(byte[] bArr, int i2) {
        int i3 = (bArr[i2 + 3] & 255) | (bArr[i2] << 24) | ((bArr[i2 + 1] & 255) << 16) | ((bArr[i2 + 2] & 255) << 8);
        int[] iArr = this.X;
        int i4 = this.xOff;
        iArr[i4] = i3;
        int i5 = i4 + 1;
        this.xOff = i5;
        if (i5 == 16) {
            processBlock();
        }
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest, org.bouncycastle.crypto.Digest
    public void reset() {
        super.reset();
        this.H1 = 1732584193;
        this.H2 = -271733879;
        this.H3 = -1732584194;
        this.H4 = 271733878;
        this.H5 = -1009589776;
        this.xOff = 0;
        int i2 = 0;
        while (true) {
            int[] iArr = this.X;
            if (i2 == iArr.length) {
                return;
            }
            iArr[i2] = 0;
            i2++;
        }
    }

    public SHA1Digest(SHA1Digest sHA1Digest) {
        super(sHA1Digest);
        this.X = new int[80];
        copyIn(sHA1Digest);
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest, org.bouncycastle.util.e
    public void reset(e eVar) {
        SHA1Digest sHA1Digest = (SHA1Digest) eVar;
        super.copyIn((GeneralDigest) sHA1Digest);
        copyIn(sHA1Digest);
    }

    public SHA1Digest() {
        this.X = new int[80];
        reset();
    }
}
