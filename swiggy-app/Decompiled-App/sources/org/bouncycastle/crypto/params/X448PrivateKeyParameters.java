package org.bouncycastle.crypto.params;

import defpackage.e;
import in.swiggy.android.track.views.c;
import in.swiggy.android.widget.multisizemxn.item.n;
import in.swiggy.android.widget.rxcards.viewmodels.rdg.h;
import java.io.IOException;
import java.io.InputStream;
import java.security.SecureRandom;
import kotlinx.io.a;
import org.bouncycastle.math.ec.rfc8032.b;

/* JADX INFO: loaded from: classes8.dex */
public final class X448PrivateKeyParameters extends AsymmetricKeyParameter {
    public static final int KEY_SIZE = 56;
    public static final int SECRET_SIZE = 56;
    private final byte[] data;

    public X448PrivateKeyParameters(SecureRandom secureRandom) {
        super(true);
        byte[] bArr = new byte[56];
        this.data = bArr;
        secureRandom.nextBytes(bArr);
        bArr[0] = (byte) (bArr[0] & 252);
        bArr[55] = (byte) (bArr[55] | 128);
    }

    public void encode(byte[] bArr, int i2) {
        System.arraycopy(this.data, 0, bArr, i2, 56);
    }

    public X448PublicKeyParameters generatePublicKey() {
        byte[] bArr = new byte[56];
        int[] iArr = new int[16];
        int[] iArr2 = new int[16];
        byte[] bArr2 = new byte[57];
        b.q(this.data, bArr2);
        c cVar = new c(5);
        b.s(cVar, bArr2);
        Object obj = cVar.f67897a;
        Object obj2 = cVar.b;
        int[] iArr3 = (int[]) cVar.f67898c;
        int[] iArr4 = new int[16];
        int[] iArr5 = new int[16];
        int[] iArr6 = new int[16];
        int[] iArr7 = new int[16];
        org.bouncycastle.math.ec.rfc7748.b.s((int[]) obj, iArr5);
        org.bouncycastle.math.ec.rfc7748.b.s((int[]) obj2, iArr6);
        org.bouncycastle.math.ec.rfc7748.b.s(iArr3, iArr7);
        org.bouncycastle.math.ec.rfc7748.b.o(iArr5, iArr6, iArr4);
        org.bouncycastle.math.ec.rfc7748.b.a(iArr5, iArr6, iArr5);
        org.bouncycastle.math.ec.rfc7748.b.o(iArr5, iArr7, iArr5);
        org.bouncycastle.math.ec.rfc7748.b.s(iArr7, iArr7);
        org.bouncycastle.math.ec.rfc7748.b.n(39081, iArr4, iArr4);
        org.bouncycastle.math.ec.rfc7748.b.t(iArr4, iArr7, iArr4);
        org.bouncycastle.math.ec.rfc7748.b.a(iArr4, iArr5, iArr4);
        org.bouncycastle.math.ec.rfc7748.b.q(1, iArr4);
        org.bouncycastle.math.ec.rfc7748.b.q(-1, iArr4);
        if (org.bouncycastle.math.ec.rfc7748.b.m(iArr4) == 0) {
            a.z();
            return null;
        }
        org.bouncycastle.math.ec.rfc7748.b.d(0, 0, (int[]) obj, iArr);
        org.bouncycastle.math.ec.rfc7748.b.d(0, 0, (int[]) obj2, iArr2);
        org.bouncycastle.math.ec.rfc7748.b.l(iArr, iArr);
        org.bouncycastle.math.ec.rfc7748.b.o(iArr, iArr2, iArr);
        org.bouncycastle.math.ec.rfc7748.b.s(iArr, iArr);
        org.bouncycastle.math.ec.rfc7748.b.q(1, iArr);
        org.bouncycastle.math.ec.rfc7748.b.q(-1, iArr);
        org.bouncycastle.math.ec.rfc7748.b.i(iArr, bArr, 0);
        return new X448PublicKeyParameters(bArr, 0);
    }

    public void generateSecret(X448PublicKeyParameters x448PublicKeyParameters, byte[] bArr, int i2) {
        byte[] bArr2 = new byte[56];
        x448PublicKeyParameters.encode(bArr2, 0);
        byte[] bArr3 = this.data;
        int[] iArr = new int[14];
        for (int i3 = 0; i3 < 14; i3++) {
            int i4 = i3 * 4;
            iArr[i3] = ((bArr3[i4 + 2] & 255) << 16) | (bArr3[i4] & 255) | ((bArr3[i4 + 1] & 255) << 8) | (bArr3[i4 + 3] << 24);
        }
        iArr[0] = iArr[0] & (-4);
        iArr[13] = iArr[13] | Integer.MIN_VALUE;
        int[] iArr2 = new int[16];
        org.bouncycastle.math.ec.rfc7748.b.f(bArr2, iArr2);
        int[] iArr3 = new int[16];
        org.bouncycastle.math.ec.rfc7748.b.d(0, 0, iArr2, iArr3);
        int[] iArr4 = new int[16];
        iArr4[0] = 1;
        int[] iArr5 = new int[16];
        iArr5[0] = 1;
        int[] iArr6 = new int[16];
        int[] iArr7 = new int[16];
        int[] iArr8 = new int[16];
        int i5 = 447;
        int i6 = 1;
        while (true) {
            org.bouncycastle.math.ec.rfc7748.b.a(iArr5, iArr6, iArr7);
            org.bouncycastle.math.ec.rfc7748.b.t(iArr5, iArr6, iArr5);
            org.bouncycastle.math.ec.rfc7748.b.a(iArr3, iArr4, iArr6);
            org.bouncycastle.math.ec.rfc7748.b.t(iArr3, iArr4, iArr3);
            org.bouncycastle.math.ec.rfc7748.b.o(iArr7, iArr3, iArr7);
            org.bouncycastle.math.ec.rfc7748.b.o(iArr5, iArr6, iArr5);
            org.bouncycastle.math.ec.rfc7748.b.s(iArr6, iArr6);
            org.bouncycastle.math.ec.rfc7748.b.s(iArr3, iArr3);
            org.bouncycastle.math.ec.rfc7748.b.t(iArr6, iArr3, iArr8);
            org.bouncycastle.math.ec.rfc7748.b.n(39082, iArr8, iArr4);
            org.bouncycastle.math.ec.rfc7748.b.a(iArr4, iArr3, iArr4);
            org.bouncycastle.math.ec.rfc7748.b.o(iArr4, iArr8, iArr4);
            org.bouncycastle.math.ec.rfc7748.b.o(iArr3, iArr6, iArr3);
            org.bouncycastle.math.ec.rfc7748.b.t(iArr7, iArr5, iArr6);
            org.bouncycastle.math.ec.rfc7748.b.a(iArr7, iArr5, iArr5);
            org.bouncycastle.math.ec.rfc7748.b.s(iArr5, iArr5);
            org.bouncycastle.math.ec.rfc7748.b.s(iArr6, iArr6);
            org.bouncycastle.math.ec.rfc7748.b.o(iArr6, iArr2, iArr6);
            i5--;
            int i7 = (iArr[i5 >>> 5] >>> (i5 & 31)) & 1;
            int i8 = i6 ^ i7;
            org.bouncycastle.math.ec.rfc7748.b.e(i8, iArr3, iArr5);
            org.bouncycastle.math.ec.rfc7748.b.e(i8, iArr4, iArr6);
            if (i5 < 2) {
                break;
            } else {
                i6 = i7;
            }
        }
        for (int i9 = 0; i9 < 2; i9++) {
            int[] iArr9 = new int[16];
            int[] iArr10 = new int[16];
            org.bouncycastle.math.ec.rfc7748.b.a(iArr3, iArr4, iArr9);
            org.bouncycastle.math.ec.rfc7748.b.t(iArr3, iArr4, iArr10);
            org.bouncycastle.math.ec.rfc7748.b.s(iArr9, iArr9);
            org.bouncycastle.math.ec.rfc7748.b.s(iArr10, iArr10);
            org.bouncycastle.math.ec.rfc7748.b.o(iArr9, iArr10, iArr3);
            org.bouncycastle.math.ec.rfc7748.b.t(iArr9, iArr10, iArr9);
            org.bouncycastle.math.ec.rfc7748.b.n(39082, iArr9, iArr4);
            org.bouncycastle.math.ec.rfc7748.b.a(iArr4, iArr10, iArr4);
            org.bouncycastle.math.ec.rfc7748.b.o(iArr4, iArr9, iArr4);
        }
        org.bouncycastle.math.ec.rfc7748.b.l(iArr4, iArr4);
        org.bouncycastle.math.ec.rfc7748.b.o(iArr3, iArr4, iArr3);
        org.bouncycastle.math.ec.rfc7748.b.q(1, iArr3);
        org.bouncycastle.math.ec.rfc7748.b.q(-1, iArr3);
        org.bouncycastle.math.ec.rfc7748.b.i(iArr3, bArr, i2);
        int i10 = 0;
        for (int i11 = 0; i11 < 56; i11++) {
            i10 |= bArr[i2 + i11];
        }
        if (i10 != 0) {
            return;
        }
        e.f("X448 agreement failed");
    }

    public byte[] getEncoded() {
        return n.g(this.data);
    }

    public X448PrivateKeyParameters(InputStream inputStream) throws IOException {
        super(true);
        byte[] bArr = new byte[56];
        this.data = bArr;
        if (56 == h.E(inputStream, bArr, 0, bArr.length)) {
            return;
        }
        com.google.gson.internal.c.v("EOF encountered in middle of X448 private key");
        throw null;
    }

    public X448PrivateKeyParameters(byte[] bArr, int i2) {
        super(true);
        byte[] bArr2 = new byte[56];
        this.data = bArr2;
        System.arraycopy(bArr, i2, bArr2, 0, 56);
    }
}
