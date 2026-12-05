package org.bouncycastle.crypto.params;

import com.google.gson.internal.c;
import defpackage.e;
import in.swiggy.android.mvvm.services.f;
import in.swiggy.android.widget.multisizemxn.item.n;
import in.swiggy.android.widget.rxcards.viewmodels.rdg.h;
import java.io.IOException;
import java.io.InputStream;
import java.security.SecureRandom;
import org.bouncycastle.math.ec.rfc8032.a;

/* JADX INFO: loaded from: classes8.dex */
public final class X25519PrivateKeyParameters extends AsymmetricKeyParameter {
    public static final int KEY_SIZE = 32;
    public static final int SECRET_SIZE = 32;
    private final byte[] data;

    public X25519PrivateKeyParameters(SecureRandom secureRandom) {
        super(true);
        byte[] bArr = new byte[32];
        this.data = bArr;
        secureRandom.nextBytes(bArr);
        bArr[0] = (byte) (bArr[0] & 248);
        byte b = (byte) (bArr[31] & 127);
        bArr[31] = b;
        bArr[31] = (byte) (b | 64);
    }

    public void encode(byte[] bArr, int i2) {
        System.arraycopy(this.data, 0, bArr, i2, 32);
    }

    public X25519PublicKeyParameters generatePublicKey() {
        byte[] bArr = new byte[32];
        int[] iArr = new int[10];
        int[] iArr2 = new int[10];
        byte[] bArr2 = new byte[32];
        a.q(this.data, bArr2);
        f fVar = new f();
        a.s(fVar, bArr2);
        int[] iArr3 = (int[]) fVar.f57922a;
        Object obj = fVar.b;
        Object obj2 = fVar.f57923c;
        int[] iArr4 = new int[10];
        int[] iArr5 = new int[10];
        int[] iArr6 = new int[10];
        int[] iArr7 = new int[10];
        org.bouncycastle.math.ec.rfc7748.a.u(iArr3, iArr5);
        org.bouncycastle.math.ec.rfc7748.a.u((int[]) obj, iArr6);
        org.bouncycastle.math.ec.rfc7748.a.u((int[]) obj2, iArr7);
        org.bouncycastle.math.ec.rfc7748.a.p(iArr5, iArr6, iArr4);
        org.bouncycastle.math.ec.rfc7748.a.v(iArr6, iArr5, iArr6);
        org.bouncycastle.math.ec.rfc7748.a.p(iArr6, iArr7, iArr6);
        org.bouncycastle.math.ec.rfc7748.a.u(iArr7, iArr7);
        org.bouncycastle.math.ec.rfc7748.a.p(iArr4, a.f89761f, iArr4);
        org.bouncycastle.math.ec.rfc7748.a.a(iArr4, iArr7, iArr4);
        org.bouncycastle.math.ec.rfc7748.a.v(iArr4, iArr6, iArr4);
        org.bouncycastle.math.ec.rfc7748.a.q(iArr4);
        if (org.bouncycastle.math.ec.rfc7748.a.n(iArr4) == 0) {
            kotlinx.io.a.z();
            return null;
        }
        org.bouncycastle.math.ec.rfc7748.a.e(0, 0, (int[]) obj, iArr);
        org.bouncycastle.math.ec.rfc7748.a.e(0, 0, (int[]) obj2, iArr2);
        org.bouncycastle.math.ec.rfc7748.a.b(iArr2, iArr, iArr, iArr2);
        org.bouncycastle.math.ec.rfc7748.a.m(iArr2, iArr2);
        org.bouncycastle.math.ec.rfc7748.a.p(iArr, iArr2, iArr);
        org.bouncycastle.math.ec.rfc7748.a.q(iArr);
        org.bouncycastle.math.ec.rfc7748.a.k(bArr, iArr, 0, 0);
        org.bouncycastle.math.ec.rfc7748.a.k(bArr, iArr, 5, 16);
        return new X25519PublicKeyParameters(bArr, 0);
    }

    public void generateSecret(X25519PublicKeyParameters x25519PublicKeyParameters, byte[] bArr, int i2) {
        byte[] bArr2 = new byte[32];
        x25519PublicKeyParameters.encode(bArr2, 0);
        byte[] bArr3 = this.data;
        int[] iArr = new int[8];
        for (int i3 = 0; i3 < 8; i3++) {
            int i4 = i3 * 4;
            iArr[i3] = ((bArr3[i4 + 2] & 255) << 16) | (bArr3[i4] & 255) | ((bArr3[i4 + 1] & 255) << 8) | (bArr3[i4 + 3] << 24);
        }
        iArr[0] = iArr[0] & (-8);
        int i5 = iArr[7] & Integer.MAX_VALUE;
        iArr[7] = i5;
        iArr[7] = i5 | 1073741824;
        int[] iArr2 = new int[10];
        org.bouncycastle.math.ec.rfc7748.a.h(bArr2, iArr2, 0, 0);
        org.bouncycastle.math.ec.rfc7748.a.h(bArr2, iArr2, 16, 5);
        iArr2[9] = iArr2[9] & 16777215;
        int[] iArr3 = new int[10];
        org.bouncycastle.math.ec.rfc7748.a.e(0, 0, iArr2, iArr3);
        int[] iArr4 = new int[10];
        boolean z = true;
        iArr4[0] = 1;
        int[] iArr5 = new int[10];
        iArr5[0] = 1;
        int[] iArr6 = new int[10];
        int[] iArr7 = new int[10];
        int[] iArr8 = new int[10];
        int i6 = 254;
        int i7 = 1;
        while (true) {
            org.bouncycastle.math.ec.rfc7748.a.b(iArr5, iArr6, iArr7, iArr5);
            org.bouncycastle.math.ec.rfc7748.a.b(iArr3, iArr4, iArr6, iArr3);
            org.bouncycastle.math.ec.rfc7748.a.p(iArr7, iArr3, iArr7);
            org.bouncycastle.math.ec.rfc7748.a.p(iArr5, iArr6, iArr5);
            org.bouncycastle.math.ec.rfc7748.a.u(iArr6, iArr6);
            org.bouncycastle.math.ec.rfc7748.a.u(iArr3, iArr3);
            org.bouncycastle.math.ec.rfc7748.a.v(iArr6, iArr3, iArr8);
            org.bouncycastle.math.ec.rfc7748.a.o(iArr8, iArr4);
            org.bouncycastle.math.ec.rfc7748.a.a(iArr4, iArr3, iArr4);
            org.bouncycastle.math.ec.rfc7748.a.p(iArr4, iArr8, iArr4);
            org.bouncycastle.math.ec.rfc7748.a.p(iArr3, iArr6, iArr3);
            org.bouncycastle.math.ec.rfc7748.a.b(iArr7, iArr5, iArr5, iArr6);
            org.bouncycastle.math.ec.rfc7748.a.u(iArr5, iArr5);
            org.bouncycastle.math.ec.rfc7748.a.u(iArr6, iArr6);
            org.bouncycastle.math.ec.rfc7748.a.p(iArr6, iArr2, iArr6);
            boolean z2 = z;
            int i8 = i6 - 1;
            int i9 = (iArr[i8 >>> 5] >>> (i8 & 31)) & 1;
            int i10 = i7 ^ i9;
            org.bouncycastle.math.ec.rfc7748.a.f(i10, iArr3, iArr5);
            org.bouncycastle.math.ec.rfc7748.a.f(i10, iArr4, iArr6);
            if (i8 < 3) {
                break;
            }
            i7 = i9;
            i6 = i8;
            z = z2;
        }
        for (int i11 = 0; i11 < 3; i11++) {
            int[] iArr9 = new int[10];
            int[] iArr10 = new int[10];
            org.bouncycastle.math.ec.rfc7748.a.b(iArr3, iArr4, iArr9, iArr10);
            org.bouncycastle.math.ec.rfc7748.a.u(iArr9, iArr9);
            org.bouncycastle.math.ec.rfc7748.a.u(iArr10, iArr10);
            org.bouncycastle.math.ec.rfc7748.a.p(iArr9, iArr10, iArr3);
            org.bouncycastle.math.ec.rfc7748.a.v(iArr9, iArr10, iArr9);
            org.bouncycastle.math.ec.rfc7748.a.o(iArr9, iArr4);
            org.bouncycastle.math.ec.rfc7748.a.a(iArr4, iArr10, iArr4);
            org.bouncycastle.math.ec.rfc7748.a.p(iArr4, iArr9, iArr4);
        }
        org.bouncycastle.math.ec.rfc7748.a.m(iArr4, iArr4);
        org.bouncycastle.math.ec.rfc7748.a.p(iArr3, iArr4, iArr3);
        org.bouncycastle.math.ec.rfc7748.a.q(iArr3);
        org.bouncycastle.math.ec.rfc7748.a.k(bArr, iArr3, 0, i2);
        org.bouncycastle.math.ec.rfc7748.a.k(bArr, iArr3, 5, i2 + 16);
        int i12 = 0;
        for (int i13 = 0; i13 < 32; i13++) {
            i12 |= bArr[i2 + i13];
        }
        if (i12 != 0) {
            return;
        }
        e.f("X25519 agreement failed");
    }

    public byte[] getEncoded() {
        return n.g(this.data);
    }

    public X25519PrivateKeyParameters(InputStream inputStream) throws IOException {
        super(true);
        byte[] bArr = new byte[32];
        this.data = bArr;
        if (32 == h.E(inputStream, bArr, 0, bArr.length)) {
            return;
        }
        c.v("EOF encountered in middle of X25519 private key");
        throw null;
    }

    public X25519PrivateKeyParameters(byte[] bArr, int i2) {
        super(true);
        byte[] bArr2 = new byte[32];
        this.data = bArr2;
        System.arraycopy(bArr, i2, bArr2, 0, 32);
    }
}
