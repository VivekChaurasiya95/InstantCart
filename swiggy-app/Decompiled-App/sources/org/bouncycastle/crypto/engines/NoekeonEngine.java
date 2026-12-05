package org.bouncycastle.crypto.engines;

import com.google.gson.internal.c;
import in.swiggy.android.widget.deal.and.offer.compose.kit.b;
import kotlin.jvm.internal.u;
import kotlinx.io.a;
import org.apache.commons.io.file.d;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.signers.PSSSigner;

/* JADX INFO: loaded from: classes8.dex */
public class NoekeonEngine implements BlockCipher {
    private static final int SIZE = 16;
    private static final byte[] roundConstants = {-128, 27, 54, 108, -40, -85, 77, -102, 47, 94, PSSSigner.TRAILER_IMPLICIT, 99, -58, -105, 53, 106, -44};
    private boolean _forEncryption;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int[] f89499k = new int[4];
    private boolean _initialised = false;

    private int decryptBlock(byte[] bArr, int i2, byte[] bArr2, int i3) {
        int iN = u.n(bArr, i2);
        int iN2 = u.n(bArr, i2 + 4);
        int iN3 = u.n(bArr, i2 + 8);
        int iN4 = u.n(bArr, i2 + 12);
        int[] iArr = this.f89499k;
        int i4 = iArr[0];
        int i5 = iArr[1];
        int i6 = iArr[2];
        int i7 = iArr[3];
        int i8 = 16;
        while (true) {
            int i9 = iN ^ iN3;
            int iRotateLeft = i9 ^ (Integer.rotateLeft(i9, 8) ^ Integer.rotateLeft(i9, 24));
            int i10 = (iN2 ^ iRotateLeft) ^ i5;
            int i11 = (iN4 ^ iRotateLeft) ^ i7;
            int i12 = i10 ^ i11;
            int iRotateLeft2 = (Integer.rotateLeft(i12, 24) ^ Integer.rotateLeft(i12, 8)) ^ i12;
            int i13 = (iN3 ^ i6) ^ iRotateLeft2;
            int i14 = ((iN ^ i4) ^ iRotateLeft2) ^ (roundConstants[i8] & 255);
            i8--;
            if (i8 < 0) {
                u.B(i14, bArr2, i3);
                u.B(i10, bArr2, i3 + 4);
                u.B(i13, bArr2, i3 + 8);
                u.B(i11, bArr2, i3 + 12);
                return 16;
            }
            int iRotateLeft3 = Integer.rotateLeft(i10, 1);
            int iRotateLeft4 = Integer.rotateLeft(i13, 5);
            int iRotateLeft5 = Integer.rotateLeft(i11, 2);
            int i15 = iRotateLeft3 ^ ((~iRotateLeft5) & (~iRotateLeft4));
            int i16 = i14 ^ (iRotateLeft4 & i15);
            int i17 = iRotateLeft4 ^ ((iRotateLeft5 ^ i15) ^ i16);
            int i18 = i15 ^ ((~i16) & (~i17));
            int i19 = iRotateLeft5 ^ (i17 & i18);
            iN2 = Integer.rotateLeft(i18, 31);
            iN3 = Integer.rotateLeft(i17, 27);
            int iRotateLeft6 = Integer.rotateLeft(i16, 30);
            iN = i19;
            iN4 = iRotateLeft6;
        }
    }

    private int encryptBlock(byte[] bArr, int i2, byte[] bArr2, int i3) {
        int iN = u.n(bArr, i2);
        int iN2 = u.n(bArr, i2 + 4);
        int iN3 = u.n(bArr, i2 + 8);
        int iN4 = u.n(bArr, i2 + 12);
        int[] iArr = this.f89499k;
        int i4 = 0;
        int i5 = iArr[0];
        int i6 = iArr[1];
        int i7 = iArr[2];
        int i8 = iArr[3];
        while (true) {
            int i9 = iN ^ (roundConstants[i4] & 255);
            int i10 = i9 ^ iN3;
            int iRotateLeft = i10 ^ (Integer.rotateLeft(i10, 8) ^ Integer.rotateLeft(i10, 24));
            int i11 = (iN2 ^ iRotateLeft) ^ i6;
            int i12 = (iN4 ^ iRotateLeft) ^ i8;
            int i13 = i11 ^ i12;
            int iRotateLeft2 = (Integer.rotateLeft(i13, 24) ^ Integer.rotateLeft(i13, 8)) ^ i13;
            int i14 = (i9 ^ i5) ^ iRotateLeft2;
            int i15 = (iN3 ^ i7) ^ iRotateLeft2;
            i4++;
            if (i4 > 16) {
                u.B(i14, bArr2, i3);
                u.B(i11, bArr2, i3 + 4);
                u.B(i15, bArr2, i3 + 8);
                u.B(i12, bArr2, i3 + 12);
                return 16;
            }
            int iRotateLeft3 = Integer.rotateLeft(i11, 1);
            int iRotateLeft4 = Integer.rotateLeft(i15, 5);
            int iRotateLeft5 = Integer.rotateLeft(i12, 2);
            int i16 = iRotateLeft3 ^ ((~iRotateLeft5) & (~iRotateLeft4));
            int i17 = i14 ^ (iRotateLeft4 & i16);
            int i18 = iRotateLeft4 ^ ((iRotateLeft5 ^ i16) ^ i17);
            int i19 = i16 ^ ((~i17) & (~i18));
            int i20 = iRotateLeft5 ^ (i18 & i19);
            iN2 = Integer.rotateLeft(i19, 31);
            iN3 = Integer.rotateLeft(i18, 27);
            int iRotateLeft6 = Integer.rotateLeft(i17, 30);
            iN = i20;
            iN4 = iRotateLeft6;
        }
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "Noekeon";
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
        return 16;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void init(boolean z, CipherParameters cipherParameters) {
        if (!(cipherParameters instanceof KeyParameter)) {
            c.t(b.c(cipherParameters, "invalid parameter passed to Noekeon init - "));
            return;
        }
        this._forEncryption = z;
        this._initialised = true;
        byte[] key = ((KeyParameter) cipherParameters).getKey();
        int[] iArr = this.f89499k;
        int i2 = 0;
        for (int i3 = 0; i3 < 4; i3++) {
            iArr[i3] = u.n(key, i2);
            i2 += 4;
        }
        if (z) {
            return;
        }
        int[] iArr2 = this.f89499k;
        int i4 = iArr2[0];
        int i5 = iArr2[1];
        int i6 = iArr2[2];
        int i7 = iArr2[3];
        int i8 = i4 ^ i6;
        int iRotateLeft = i8 ^ (Integer.rotateLeft(i8, 8) ^ Integer.rotateLeft(i8, 24));
        int i9 = i5 ^ iRotateLeft;
        int i10 = i7 ^ iRotateLeft;
        int i11 = i9 ^ i10;
        int iRotateLeft2 = i11 ^ (Integer.rotateLeft(i11, 8) ^ Integer.rotateLeft(i11, 24));
        int[] iArr3 = this.f89499k;
        iArr3[0] = i4 ^ iRotateLeft2;
        iArr3[1] = i9;
        iArr3[2] = i6 ^ iRotateLeft2;
        iArr3[3] = i10;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i2, byte[] bArr2, int i3) {
        if (!this._initialised) {
            a.e(getAlgorithmName(), " not initialised");
            return 0;
        }
        if (i2 > bArr.length - 16) {
            d.y("input buffer too short");
            return 0;
        }
        if (i3 <= bArr2.length - 16) {
            return this._forEncryption ? encryptBlock(bArr, i2, bArr2, i3) : decryptBlock(bArr, i2, bArr2, i3);
        }
        d.x("output buffer too short");
        return 0;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void reset() {
    }
}
