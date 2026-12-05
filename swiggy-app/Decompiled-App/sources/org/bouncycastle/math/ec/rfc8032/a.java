package org.bouncycastle.math.ec.rfc8032;

import in.swiggy.android.feature.egregiouscart.d;
import in.swiggy.android.mvvm.services.f;
import in.swiggy.android.nux.loginlimit.h;
import in.swiggy.android.widget.multisizemxn.item.n;
import in.swiggy.klytics.transformer.c;
import java.util.Arrays;
import org.bouncycastle.crypto.digests.SHA512Digest;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f89757a = {83, 105, 103, 69, 100, 50, 53, 53, 49, 57, 32, 110, 111, 32, 69, 100, 50, 53, 53, 49, 57, 32, 99, 111, 108, 108, 105, 115, 105, 111, 110, 115};
    public static final int[] b = {-19, -1, -1, -1, -1, -1, -1, Integer.MAX_VALUE};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f89758c = {1559614445, 1477600026, -1560830762, 350157278, 0, 0, 0, 268435456};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f89759d = {52811034, 25909283, 8072341, 50637101, 13785486, 30858332, 20483199, 20966410, 43936626, 4379245};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f89760e = {40265304, 26843545, 6710886, 53687091, 13421772, 40265318, 26843545, 6710886, 53687091, 13421772};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f89761f = {56195235, 47411844, 25868126, 40503822, 57364, 58321048, 30416477, 31930572, 57760639, 10749657};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f89762g = {45281625, 27714825, 18181821, 13898781, 114729, 49533232, 60832955, 30306712, 48412415, 4722099};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f89763h = {23454386, 55429651, 2809210, 27797563, 229458, 31957600, 54557047, 27058993, 29715967, 9444199};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Object f89764i = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static c[] f89765j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int[] f89766k = null;

    public static int a(int i2, byte[] bArr) {
        return ((bArr[i2 + 2] & 255) << 16) | (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8);
    }

    public static int b(int i2, byte[] bArr) {
        return (bArr[i2 + 3] << 24) | (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16);
    }

    public static void c(byte[] bArr, int[] iArr) {
        for (int i2 = 0; i2 < 8; i2++) {
            iArr[i2] = b(i2 * 4, bArr);
        }
    }

    public static void d(SHA512Digest sHA512Digest, byte b2, byte[] bArr) {
        if (bArr != null) {
            int length = bArr.length + 34;
            byte[] bArr2 = new byte[length];
            System.arraycopy(f89757a, 0, bArr2, 0, 32);
            bArr2[32] = b2;
            bArr2[33] = (byte) bArr.length;
            System.arraycopy(bArr, 0, bArr2, 34, bArr.length);
            sHA512Digest.update(bArr2, 0, length);
        }
    }

    public static void e(int i2, byte[] bArr, int i3) {
        bArr[i3] = (byte) i2;
        bArr[i3 + 1] = (byte) (i2 >>> 8);
        bArr[i3 + 2] = (byte) (i2 >>> 16);
        bArr[i3 + 3] = (byte) (i2 >>> 24);
    }

    public static void f(long j2, byte[] bArr, int i2) {
        e((int) j2, bArr, i2);
        int i3 = (int) (j2 >>> 32);
        bArr[i2 + 4] = (byte) i3;
        bArr[i2 + 5] = (byte) (i3 >>> 8);
        bArr[i2 + 6] = (byte) (i3 >>> 16);
    }

    public static int g(f fVar, byte[] bArr) {
        int[] iArr = new int[10];
        int[] iArr2 = new int[10];
        org.bouncycastle.math.ec.rfc7748.a.m((int[]) fVar.f57923c, iArr2);
        org.bouncycastle.math.ec.rfc7748.a.p((int[]) fVar.f57922a, iArr2, iArr);
        org.bouncycastle.math.ec.rfc7748.a.p((int[]) fVar.b, iArr2, iArr2);
        org.bouncycastle.math.ec.rfc7748.a.q(iArr);
        org.bouncycastle.math.ec.rfc7748.a.q(iArr2);
        int[] iArr3 = new int[10];
        int[] iArr4 = new int[10];
        int[] iArr5 = new int[10];
        org.bouncycastle.math.ec.rfc7748.a.u(iArr, iArr4);
        org.bouncycastle.math.ec.rfc7748.a.u(iArr2, iArr5);
        org.bouncycastle.math.ec.rfc7748.a.p(iArr4, iArr5, iArr3);
        org.bouncycastle.math.ec.rfc7748.a.v(iArr5, iArr4, iArr5);
        org.bouncycastle.math.ec.rfc7748.a.p(iArr3, f89761f, iArr3);
        iArr3[0] = iArr3[0] + 1;
        org.bouncycastle.math.ec.rfc7748.a.v(iArr3, iArr5, iArr3);
        org.bouncycastle.math.ec.rfc7748.a.q(iArr3);
        int iN = org.bouncycastle.math.ec.rfc7748.a.n(iArr3);
        org.bouncycastle.math.ec.rfc7748.a.k(bArr, iArr2, 0, 0);
        org.bouncycastle.math.ec.rfc7748.a.k(bArr, iArr2, 5, 16);
        bArr[31] = (byte) (((iArr[0] & 1) << 7) | bArr[31]);
        return iN;
    }

    public static byte[] h(int i2, int[] iArr) {
        int[] iArr2 = new int[16];
        int i3 = 0;
        int i4 = 8;
        int i5 = 16;
        int i6 = 0;
        while (true) {
            i4--;
            if (i4 < 0) {
                break;
            }
            int i7 = iArr[i4];
            iArr2[i5 - 1] = (i6 << 16) | (i7 >>> 16);
            i5 -= 2;
            iArr2[i5] = i7;
            i6 = i7;
        }
        byte[] bArr = new byte[253];
        int i8 = 1 << i2;
        int i9 = i8 - 1;
        int i10 = i8 >>> 1;
        int i11 = 0;
        int i12 = 0;
        while (i3 < 16) {
            int i13 = iArr2[i3];
            while (i11 < 16) {
                int i14 = i13 >>> i11;
                if ((i14 & 1) == i12) {
                    i11++;
                } else {
                    int i15 = (i14 & i9) + i12;
                    int i16 = i15 & i10;
                    int i17 = i15 - (i16 << 1);
                    i12 = i16 >>> (i2 - 1);
                    bArr[(i3 << 4) + i11] = (byte) i17;
                    i11 += i2;
                }
            }
            i3++;
            i11 -= 16;
        }
        return bArr;
    }

    public static void i(byte[] bArr, byte[] bArr2, byte[] bArr3, byte b2, byte[] bArr4, int i2, int i3, byte[] bArr5, int i4) {
        if (!(bArr3 == null && b2 == 0) && (bArr3 == null || bArr3.length >= 256)) {
            com.google.gson.internal.c.t("ctx");
            return;
        }
        SHA512Digest sHA512Digest = new SHA512Digest();
        byte[] bArr6 = new byte[sHA512Digest.getDigestSize()];
        sHA512Digest.update(bArr, 0, 32);
        sHA512Digest.doFinal(bArr6, 0);
        byte[] bArr7 = new byte[32];
        q(bArr6, bArr7);
        d(sHA512Digest, b2, bArr3);
        sHA512Digest.update(bArr6, 32, 32);
        sHA512Digest.update(bArr4, i2, i3);
        sHA512Digest.doFinal(bArr6, 0);
        byte[] bArrR = r(bArr6);
        byte[] bArr8 = new byte[32];
        f fVar = new f();
        s(fVar, bArrR);
        if (g(fVar, bArr8) == 0) {
            kotlinx.io.a.z();
            return;
        }
        d(sHA512Digest, b2, bArr3);
        sHA512Digest.update(bArr8, 0, 32);
        sHA512Digest.update(bArr2, 0, 32);
        sHA512Digest.update(bArr4, i2, i3);
        sHA512Digest.doFinal(bArr6, 0);
        byte[] bArrR2 = r(bArr6);
        int[] iArr = new int[16];
        c(bArrR, iArr);
        int[] iArr2 = new int[8];
        c(bArrR2, iArr2);
        int[] iArr3 = new int[8];
        c(bArr7, iArr3);
        h.P(iArr2, iArr3, iArr);
        byte[] bArr9 = new byte[64];
        for (int i5 = 0; i5 < 16; i5++) {
            e(iArr[i5], bArr9, i5 * 4);
        }
        byte[] bArrR3 = r(bArr9);
        System.arraycopy(bArr8, 0, bArr5, i4, 32);
        System.arraycopy(bArrR3, 0, bArr5, i4 + 32, 32);
    }

    public static boolean j(byte[] bArr, byte[] bArr2, byte[] bArr3, byte b2, byte[] bArr4, int i2) {
        if (!(bArr3 == null && b2 == 0) && (bArr3 == null || bArr3.length >= 256)) {
            com.google.gson.internal.c.t("ctx");
            return false;
        }
        byte[] bArrP = n.p(0, bArr, 32);
        byte[] bArrP2 = n.p(32, bArr, 64);
        int[] iArr = new int[8];
        for (int i3 = 0; i3 < 8; i3++) {
            iArr[i3] = b(i3 * 4, bArrP);
        }
        int i4 = 7;
        iArr[7] = iArr[7] & Integer.MAX_VALUE;
        int[] iArr2 = b;
        if (!h.G(iArr, iArr2)) {
            int[] iArr3 = new int[8];
            c(bArrP2, iArr3);
            if (!h.G(iArr3, f89758c)) {
                int[] iArr4 = new int[10];
                int[] iArr5 = new int[10];
                byte[] bArrP3 = n.p(0, bArr2, 32);
                int[] iArr6 = new int[8];
                int i5 = 0;
                while (i5 < 8) {
                    iArr6[i5] = b(i5 * 4, bArrP3);
                    i5++;
                    i4 = i4;
                }
                int i6 = i4;
                iArr6[i6] = iArr6[i6] & Integer.MAX_VALUE;
                if (!h.G(iArr6, iArr2)) {
                    byte b3 = bArrP3[31];
                    int i7 = (b3 & 128) >>> 7;
                    bArrP3[31] = (byte) (b3 & 127);
                    org.bouncycastle.math.ec.rfc7748.a.h(bArrP3, iArr5, 0, 0);
                    org.bouncycastle.math.ec.rfc7748.a.h(bArrP3, iArr5, 16, 5);
                    iArr5[9] = iArr5[9] & 16777215;
                    int[] iArr7 = new int[10];
                    int[] iArr8 = new int[10];
                    org.bouncycastle.math.ec.rfc7748.a.u(iArr5, iArr7);
                    org.bouncycastle.math.ec.rfc7748.a.p(f89761f, iArr7, iArr8);
                    iArr7[0] = iArr7[0] - 1;
                    iArr8[0] = iArr8[0] + 1;
                    int[] iArr9 = new int[10];
                    int[] iArr10 = new int[10];
                    org.bouncycastle.math.ec.rfc7748.a.p(iArr7, iArr8, iArr9);
                    org.bouncycastle.math.ec.rfc7748.a.u(iArr8, iArr10);
                    org.bouncycastle.math.ec.rfc7748.a.p(iArr9, iArr10, iArr9);
                    org.bouncycastle.math.ec.rfc7748.a.u(iArr10, iArr10);
                    org.bouncycastle.math.ec.rfc7748.a.p(iArr10, iArr9, iArr10);
                    int[] iArr11 = new int[10];
                    int[] iArr12 = new int[10];
                    org.bouncycastle.math.ec.rfc7748.a.u(iArr10, iArr11);
                    org.bouncycastle.math.ec.rfc7748.a.p(iArr10, iArr11, iArr11);
                    int[] iArr13 = new int[10];
                    org.bouncycastle.math.ec.rfc7748.a.u(iArr11, iArr13);
                    org.bouncycastle.math.ec.rfc7748.a.p(iArr10, iArr13, iArr13);
                    org.bouncycastle.math.ec.rfc7748.a.t(2, iArr13, iArr13);
                    org.bouncycastle.math.ec.rfc7748.a.p(iArr11, iArr13, iArr13);
                    int[] iArr14 = new int[10];
                    org.bouncycastle.math.ec.rfc7748.a.t(5, iArr13, iArr14);
                    org.bouncycastle.math.ec.rfc7748.a.p(iArr13, iArr14, iArr14);
                    int[] iArr15 = new int[10];
                    org.bouncycastle.math.ec.rfc7748.a.t(5, iArr14, iArr15);
                    org.bouncycastle.math.ec.rfc7748.a.p(iArr13, iArr15, iArr15);
                    org.bouncycastle.math.ec.rfc7748.a.t(10, iArr15, iArr13);
                    org.bouncycastle.math.ec.rfc7748.a.p(iArr14, iArr13, iArr13);
                    org.bouncycastle.math.ec.rfc7748.a.t(25, iArr13, iArr14);
                    org.bouncycastle.math.ec.rfc7748.a.p(iArr13, iArr14, iArr14);
                    org.bouncycastle.math.ec.rfc7748.a.t(25, iArr14, iArr15);
                    org.bouncycastle.math.ec.rfc7748.a.p(iArr13, iArr15, iArr15);
                    org.bouncycastle.math.ec.rfc7748.a.t(50, iArr15, iArr13);
                    org.bouncycastle.math.ec.rfc7748.a.p(iArr14, iArr13, iArr13);
                    org.bouncycastle.math.ec.rfc7748.a.t(125, iArr13, iArr14);
                    org.bouncycastle.math.ec.rfc7748.a.p(iArr13, iArr14, iArr14);
                    org.bouncycastle.math.ec.rfc7748.a.t(2, iArr14, iArr13);
                    org.bouncycastle.math.ec.rfc7748.a.p(iArr13, iArr10, iArr12);
                    org.bouncycastle.math.ec.rfc7748.a.p(iArr12, iArr9, iArr12);
                    int[] iArr16 = new int[10];
                    org.bouncycastle.math.ec.rfc7748.a.u(iArr12, iArr16);
                    org.bouncycastle.math.ec.rfc7748.a.p(iArr16, iArr8, iArr16);
                    org.bouncycastle.math.ec.rfc7748.a.v(iArr16, iArr7, iArr11);
                    org.bouncycastle.math.ec.rfc7748.a.q(iArr11);
                    if (org.bouncycastle.math.ec.rfc7748.a.n(iArr11) != 0) {
                        org.bouncycastle.math.ec.rfc7748.a.e(0, 0, iArr12, iArr4);
                    } else {
                        org.bouncycastle.math.ec.rfc7748.a.a(iArr16, iArr7, iArr11);
                        org.bouncycastle.math.ec.rfc7748.a.q(iArr11);
                        if (org.bouncycastle.math.ec.rfc7748.a.n(iArr11) == 0) {
                            return false;
                        }
                        org.bouncycastle.math.ec.rfc7748.a.p(iArr12, org.bouncycastle.math.ec.rfc7748.a.b, iArr4);
                    }
                    org.bouncycastle.math.ec.rfc7748.a.q(iArr4);
                    if (i7 == 1 && org.bouncycastle.math.ec.rfc7748.a.n(iArr4) != 0) {
                        return false;
                    }
                    if (i7 == (iArr4[0] & 1)) {
                        for (int i8 = 0; i8 < 10; i8++) {
                            iArr4[i8] = -iArr4[i8];
                        }
                    }
                    SHA512Digest sHA512Digest = new SHA512Digest();
                    byte[] bArr5 = new byte[sHA512Digest.getDigestSize()];
                    d(sHA512Digest, b2, bArr3);
                    sHA512Digest.update(bArrP, 0, 32);
                    sHA512Digest.update(bArr2, 0, 32);
                    sHA512Digest.update(bArr4, 0, i2);
                    sHA512Digest.doFinal(bArr5, 0);
                    byte[] bArrR = r(bArr5);
                    int[] iArr17 = new int[8];
                    c(bArrP2, iArr17);
                    int[] iArr18 = new int[8];
                    c(bArrR, iArr18);
                    f fVar = new f();
                    p();
                    byte[] bArrH = h(i6, iArr17);
                    byte[] bArrH2 = h(5, iArr18);
                    c cVar = new c(2);
                    Object obj = cVar.f84681a;
                    org.bouncycastle.math.ec.rfc7748.a.e(0, 0, iArr4, (int[]) obj);
                    org.bouncycastle.math.ec.rfc7748.a.e(0, 0, iArr5, (int[]) cVar.b);
                    org.bouncycastle.math.ec.rfc7748.a.r((int[]) cVar.f84682c);
                    org.bouncycastle.math.ec.rfc7748.a.p((int[]) obj, (int[]) cVar.b, (int[]) cVar.f84683d);
                    c[] cVarArrO = o(cVar, 8);
                    org.bouncycastle.math.ec.rfc7748.a.w((int[]) fVar.f57922a);
                    org.bouncycastle.math.ec.rfc7748.a.r((int[]) fVar.b);
                    org.bouncycastle.math.ec.rfc7748.a.r((int[]) fVar.f57923c);
                    org.bouncycastle.math.ec.rfc7748.a.w((int[]) fVar.f57924d);
                    org.bouncycastle.math.ec.rfc7748.a.r((int[]) fVar.f57925e);
                    int i9 = 252;
                    while (true) {
                        byte b4 = bArrH[i9];
                        if (b4 != 0) {
                            int i10 = b4 >> 31;
                            k(i10 != 0, f89765j[(b4 ^ i10) >>> 1], fVar);
                        }
                        byte b5 = bArrH2[i9];
                        if (b5 != 0) {
                            int i11 = b5 >> 31;
                            k(i11 != 0, cVarArrO[(b5 ^ i11) >>> 1], fVar);
                        }
                        i9--;
                        if (i9 < 0) {
                            break;
                        }
                        n(fVar);
                    }
                    byte[] bArr6 = new byte[32];
                    return g(fVar, bArr6) != 0 && Arrays.equals(bArr6, bArrP);
                }
            }
        }
        return false;
    }

    public static void k(boolean z, c cVar, f fVar) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int[] iArr5 = new int[10];
        int[] iArr6 = new int[10];
        int[] iArr7 = new int[10];
        int[] iArr8 = new int[10];
        int[] iArr9 = (int[]) fVar.f57924d;
        int[] iArr10 = (int[]) fVar.f57923c;
        int[] iArr11 = (int[]) fVar.f57922a;
        int[] iArr12 = (int[]) fVar.b;
        int[] iArr13 = new int[10];
        int[] iArr14 = new int[10];
        int[] iArr15 = (int[]) fVar.f57925e;
        if (z) {
            iArr4 = iArr14;
            iArr3 = iArr7;
            iArr2 = iArr8;
            iArr = iArr13;
        } else {
            iArr = iArr14;
            iArr2 = iArr7;
            iArr3 = iArr8;
            iArr4 = iArr13;
        }
        org.bouncycastle.math.ec.rfc7748.a.b(iArr12, iArr11, iArr6, iArr5);
        org.bouncycastle.math.ec.rfc7748.a.b((int[]) cVar.b, (int[]) cVar.f84681a, iArr3, iArr2);
        org.bouncycastle.math.ec.rfc7748.a.p(iArr5, iArr7, iArr5);
        org.bouncycastle.math.ec.rfc7748.a.p(iArr6, iArr8, iArr6);
        org.bouncycastle.math.ec.rfc7748.a.p(iArr9, iArr15, iArr7);
        org.bouncycastle.math.ec.rfc7748.a.p(iArr7, (int[]) cVar.f84683d, iArr7);
        org.bouncycastle.math.ec.rfc7748.a.p(iArr7, f89762g, iArr7);
        org.bouncycastle.math.ec.rfc7748.a.p(iArr10, (int[]) cVar.f84682c, iArr8);
        org.bouncycastle.math.ec.rfc7748.a.a(iArr8, iArr8, iArr8);
        org.bouncycastle.math.ec.rfc7748.a.b(iArr6, iArr5, iArr15, iArr9);
        org.bouncycastle.math.ec.rfc7748.a.b(iArr8, iArr7, iArr, iArr4);
        org.bouncycastle.math.ec.rfc7748.a.c(iArr);
        org.bouncycastle.math.ec.rfc7748.a.p(iArr9, iArr13, iArr11);
        org.bouncycastle.math.ec.rfc7748.a.p(iArr14, iArr15, iArr12);
        org.bouncycastle.math.ec.rfc7748.a.p(iArr13, iArr14, iArr10);
    }

    public static void l(boolean z, c cVar, c cVar2, c cVar3) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int[] iArr5 = new int[10];
        int[] iArr6 = new int[10];
        int[] iArr7 = new int[10];
        int[] iArr8 = new int[10];
        int[] iArr9 = new int[10];
        int[] iArr10 = new int[10];
        int[] iArr11 = new int[10];
        int[] iArr12 = new int[10];
        if (z) {
            iArr2 = iArr7;
            iArr = iArr8;
            iArr4 = iArr10;
            iArr3 = iArr11;
        } else {
            iArr = iArr7;
            iArr2 = iArr8;
            iArr3 = iArr10;
            iArr4 = iArr11;
        }
        org.bouncycastle.math.ec.rfc7748.a.b((int[]) cVar.b, (int[]) cVar.f84681a, iArr6, iArr5);
        org.bouncycastle.math.ec.rfc7748.a.b((int[]) cVar2.b, (int[]) cVar2.f84681a, iArr2, iArr);
        org.bouncycastle.math.ec.rfc7748.a.p(iArr5, iArr7, iArr5);
        org.bouncycastle.math.ec.rfc7748.a.p(iArr6, iArr8, iArr6);
        org.bouncycastle.math.ec.rfc7748.a.p((int[]) cVar.f84683d, (int[]) cVar2.f84683d, iArr7);
        org.bouncycastle.math.ec.rfc7748.a.p(iArr7, f89762g, iArr7);
        org.bouncycastle.math.ec.rfc7748.a.p((int[]) cVar.f84682c, (int[]) cVar2.f84682c, iArr8);
        org.bouncycastle.math.ec.rfc7748.a.a(iArr8, iArr8, iArr8);
        org.bouncycastle.math.ec.rfc7748.a.b(iArr6, iArr5, iArr12, iArr9);
        org.bouncycastle.math.ec.rfc7748.a.b(iArr8, iArr7, iArr4, iArr3);
        org.bouncycastle.math.ec.rfc7748.a.c(iArr4);
        org.bouncycastle.math.ec.rfc7748.a.p(iArr9, iArr10, (int[]) cVar3.f84681a);
        org.bouncycastle.math.ec.rfc7748.a.p(iArr11, iArr12, (int[]) cVar3.b);
        org.bouncycastle.math.ec.rfc7748.a.p(iArr10, iArr11, (int[]) cVar3.f84682c);
        org.bouncycastle.math.ec.rfc7748.a.p(iArr9, iArr12, (int[]) cVar3.f84683d);
    }

    public static c m(f fVar) {
        c cVar = new c(2);
        org.bouncycastle.math.ec.rfc7748.a.e(0, 0, (int[]) fVar.f57922a, (int[]) cVar.f84681a);
        org.bouncycastle.math.ec.rfc7748.a.e(0, 0, (int[]) fVar.b, (int[]) cVar.b);
        org.bouncycastle.math.ec.rfc7748.a.e(0, 0, (int[]) fVar.f57923c, (int[]) cVar.f84682c);
        org.bouncycastle.math.ec.rfc7748.a.p((int[]) fVar.f57924d, (int[]) fVar.f57925e, (int[]) cVar.f84683d);
        return cVar;
    }

    public static void n(f fVar) {
        int[] iArr = new int[10];
        int[] iArr2 = new int[10];
        int[] iArr3 = new int[10];
        int[] iArr4 = (int[]) fVar.f57924d;
        int[] iArr5 = new int[10];
        int[] iArr6 = new int[10];
        int[] iArr7 = (int[]) fVar.f57925e;
        int[] iArr8 = (int[]) fVar.f57922a;
        org.bouncycastle.math.ec.rfc7748.a.u(iArr8, iArr);
        int[] iArr9 = (int[]) fVar.b;
        org.bouncycastle.math.ec.rfc7748.a.u(iArr9, iArr2);
        int[] iArr10 = (int[]) fVar.f57923c;
        org.bouncycastle.math.ec.rfc7748.a.u(iArr10, iArr3);
        org.bouncycastle.math.ec.rfc7748.a.a(iArr3, iArr3, iArr3);
        org.bouncycastle.math.ec.rfc7748.a.b(iArr, iArr2, iArr7, iArr6);
        org.bouncycastle.math.ec.rfc7748.a.a(iArr8, iArr9, iArr4);
        org.bouncycastle.math.ec.rfc7748.a.u(iArr4, iArr4);
        org.bouncycastle.math.ec.rfc7748.a.v(iArr7, iArr4, iArr4);
        org.bouncycastle.math.ec.rfc7748.a.a(iArr3, iArr6, iArr5);
        org.bouncycastle.math.ec.rfc7748.a.c(iArr5);
        org.bouncycastle.math.ec.rfc7748.a.p(iArr4, iArr5, iArr8);
        org.bouncycastle.math.ec.rfc7748.a.p(iArr6, iArr7, iArr9);
        org.bouncycastle.math.ec.rfc7748.a.p(iArr5, iArr6, iArr10);
    }

    public static c[] o(c cVar, int i2) {
        c cVar2 = new c(2);
        l(false, cVar, cVar, cVar2);
        c[] cVarArr = new c[i2];
        c cVar3 = new c(2);
        org.bouncycastle.math.ec.rfc7748.a.e(0, 0, (int[]) cVar.f84681a, (int[]) cVar3.f84681a);
        org.bouncycastle.math.ec.rfc7748.a.e(0, 0, (int[]) cVar.b, (int[]) cVar3.b);
        org.bouncycastle.math.ec.rfc7748.a.e(0, 0, (int[]) cVar.f84682c, (int[]) cVar3.f84682c);
        org.bouncycastle.math.ec.rfc7748.a.e(0, 0, (int[]) cVar.f84683d, (int[]) cVar3.f84683d);
        cVarArr[0] = cVar3;
        for (int i3 = 1; i3 < i2; i3++) {
            c cVar4 = cVarArr[i3 - 1];
            c cVar5 = new c(2);
            cVarArr[i3] = cVar5;
            l(false, cVar4, cVar2, cVar5);
        }
        return cVarArr;
    }

    public static void p() {
        int i2;
        synchronized (f89764i) {
            try {
                if (f89766k != null) {
                    return;
                }
                c cVar = new c(2);
                int[] iArr = f89759d;
                org.bouncycastle.math.ec.rfc7748.a.e(0, 0, iArr, (int[]) cVar.f84681a);
                int[] iArr2 = f89760e;
                org.bouncycastle.math.ec.rfc7748.a.e(0, 0, iArr2, (int[]) cVar.b);
                org.bouncycastle.math.ec.rfc7748.a.r((int[]) cVar.f84682c);
                org.bouncycastle.math.ec.rfc7748.a.p((int[]) cVar.f84681a, (int[]) cVar.b, (int[]) cVar.f84683d);
                f89765j = o(cVar, 32);
                f fVar = new f();
                org.bouncycastle.math.ec.rfc7748.a.e(0, 0, iArr, (int[]) fVar.f57922a);
                org.bouncycastle.math.ec.rfc7748.a.e(0, 0, iArr2, (int[]) fVar.b);
                org.bouncycastle.math.ec.rfc7748.a.r((int[]) fVar.f57923c);
                org.bouncycastle.math.ec.rfc7748.a.e(0, 0, (int[]) fVar.f57922a, (int[]) fVar.f57924d);
                org.bouncycastle.math.ec.rfc7748.a.e(0, 0, (int[]) fVar.b, (int[]) fVar.f57925e);
                f89766k = new int[1920];
                int i3 = 0;
                for (int i4 = 0; i4 < 8; i4++) {
                    c[] cVarArr = new c[4];
                    c cVar2 = new c(2);
                    org.bouncycastle.math.ec.rfc7748.a.w((int[]) cVar2.f84681a);
                    org.bouncycastle.math.ec.rfc7748.a.r((int[]) cVar2.b);
                    org.bouncycastle.math.ec.rfc7748.a.r((int[]) cVar2.f84682c);
                    org.bouncycastle.math.ec.rfc7748.a.w((int[]) cVar2.f84683d);
                    int i5 = 0;
                    while (true) {
                        i2 = 1;
                        if (i5 >= 4) {
                            break;
                        }
                        l(true, cVar2, m(fVar), cVar2);
                        n(fVar);
                        cVarArr[i5] = m(fVar);
                        if (i4 + i5 != 10) {
                            while (i2 < 8) {
                                n(fVar);
                                i2++;
                            }
                        }
                        i5++;
                    }
                    c[] cVarArr2 = new c[8];
                    cVarArr2[0] = cVar2;
                    int i6 = 0;
                    int i7 = 1;
                    while (i6 < 3) {
                        int i8 = i2 << i6;
                        int i9 = 0;
                        while (i9 < i8) {
                            c cVar3 = cVarArr2[i7 - i8];
                            c cVar4 = cVarArr[i6];
                            c cVar5 = new c(2);
                            cVarArr2[i7] = cVar5;
                            l(false, cVar3, cVar4, cVar5);
                            i9++;
                            i7++;
                        }
                        i6++;
                        i2 = 1;
                    }
                    int[] iArr3 = new int[80];
                    int[] iArr4 = new int[10];
                    org.bouncycastle.math.ec.rfc7748.a.e(0, 0, (int[]) cVarArr2[0].f84682c, iArr4);
                    org.bouncycastle.math.ec.rfc7748.a.e(0, 0, iArr4, iArr3);
                    int i10 = 0;
                    while (true) {
                        int i11 = i10 + 1;
                        if (i11 >= 8) {
                            break;
                        }
                        org.bouncycastle.math.ec.rfc7748.a.p(iArr4, (int[]) cVarArr2[i11].f84682c, iArr4);
                        org.bouncycastle.math.ec.rfc7748.a.e(0, i11 * 10, iArr4, iArr3);
                        i10 = i11;
                    }
                    org.bouncycastle.math.ec.rfc7748.a.a(iArr4, iArr4, iArr4);
                    int[] iArr5 = new int[10];
                    int[] iArr6 = new int[8];
                    org.bouncycastle.math.ec.rfc7748.a.e(0, 0, iArr4, iArr5);
                    org.bouncycastle.math.ec.rfc7748.a.q(iArr5);
                    org.bouncycastle.math.ec.rfc7748.a.j(0, 0, iArr5, iArr6);
                    org.bouncycastle.math.ec.rfc7748.a.j(5, 4, iArr5, iArr6);
                    d.g0(org.bouncycastle.math.ec.rfc7748.a.f89755a, iArr6, iArr6);
                    org.bouncycastle.math.ec.rfc7748.a.g(0, 0, iArr6, iArr4);
                    org.bouncycastle.math.ec.rfc7748.a.g(4, 5, iArr6, iArr4);
                    iArr4[9] = iArr4[9] & 16777215;
                    int[] iArr7 = new int[10];
                    while (i10 > 0) {
                        int i12 = i10 - 1;
                        org.bouncycastle.math.ec.rfc7748.a.e(i12 * 10, 0, iArr3, iArr7);
                        org.bouncycastle.math.ec.rfc7748.a.p(iArr7, iArr4, iArr7);
                        org.bouncycastle.math.ec.rfc7748.a.e(0, i10 * 10, iArr7, iArr3);
                        org.bouncycastle.math.ec.rfc7748.a.p(iArr4, (int[]) cVarArr2[i10].f84682c, iArr4);
                        i10 = i12;
                    }
                    org.bouncycastle.math.ec.rfc7748.a.e(0, 0, iArr4, iArr3);
                    for (int i13 = 0; i13 < 8; i13++) {
                        c cVar6 = cVarArr2[i13];
                        int[] iArr8 = new int[10];
                        int[] iArr9 = new int[10];
                        org.bouncycastle.math.ec.rfc7748.a.e(i13 * 10, 0, iArr3, iArr9);
                        org.bouncycastle.math.ec.rfc7748.a.p((int[]) cVar6.f84681a, iArr9, iArr8);
                        org.bouncycastle.math.ec.rfc7748.a.p((int[]) cVar6.b, iArr9, iArr9);
                        int[] iArr10 = new int[10];
                        int[] iArr11 = new int[10];
                        int[] iArr12 = new int[10];
                        org.bouncycastle.math.ec.rfc7748.a.b(iArr9, iArr8, iArr10, iArr11);
                        org.bouncycastle.math.ec.rfc7748.a.p(iArr8, iArr9, iArr12);
                        org.bouncycastle.math.ec.rfc7748.a.p(iArr12, f89763h, iArr12);
                        org.bouncycastle.math.ec.rfc7748.a.q(iArr10);
                        org.bouncycastle.math.ec.rfc7748.a.q(iArr11);
                        org.bouncycastle.math.ec.rfc7748.a.e(0, i3, iArr10, f89766k);
                        org.bouncycastle.math.ec.rfc7748.a.e(0, i3 + 10, iArr11, f89766k);
                        org.bouncycastle.math.ec.rfc7748.a.e(0, i3 + 20, iArr12, f89766k);
                        i3 += 30;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void q(byte[] bArr, byte[] bArr2) {
        System.arraycopy(bArr, 0, bArr2, 0, 32);
        bArr2[0] = (byte) (bArr2[0] & 248);
        byte b2 = (byte) (bArr2[31] & 127);
        bArr2[31] = b2;
        bArr2[31] = (byte) (b2 | 64);
    }

    public static byte[] r(byte[] bArr) {
        long jB = ((long) b(0, bArr)) & 4294967295L;
        long jA = ((long) (a(4, bArr) << 4)) & 4294967295L;
        long jB2 = ((long) b(7, bArr)) & 4294967295L;
        long jA2 = ((long) (a(11, bArr) << 4)) & 4294967295L;
        long jB3 = ((long) b(14, bArr)) & 4294967295L;
        long jA3 = ((long) (a(18, bArr) << 4)) & 4294967295L;
        long jB4 = ((long) b(21, bArr)) & 4294967295L;
        long jA4 = ((long) (a(25, bArr) << 4)) & 4294967295L;
        long jB5 = ((long) b(28, bArr)) & 4294967295L;
        long jA5 = ((long) (a(32, bArr) << 4)) & 4294967295L;
        long jB6 = ((long) b(35, bArr)) & 4294967295L;
        long jA6 = ((long) (a(39, bArr) << 4)) & 4294967295L;
        long jB7 = ((long) b(42, bArr)) & 4294967295L;
        long jA7 = ((long) (a(46, bArr) << 4)) & 4294967295L;
        long jB8 = b(49, bArr);
        long j2 = jB8 & 4294967295L;
        long jA8 = ((long) (a(53, bArr) << 4)) & 4294967295L;
        long jB9 = b(56, bArr);
        long jA9 = ((long) (a(60, bArr) << 4)) & 4294967295L;
        long j3 = ((long) bArr[63]) & 255;
        long j4 = jA9 + ((jB9 & 4294967295L) >> 28);
        long j5 = jB9 & 268435455;
        long j6 = (jB7 - (j3 * (-6428113))) - (j4 * 5343);
        long j7 = (jB5 - (j4 * (-50998291))) - (j5 * 19280294);
        long j8 = ((jA5 - (j3 * (-50998291))) - (j4 * 19280294)) - (j5 * 127719000);
        long j9 = ((jB6 - (j3 * 19280294)) - (j4 * 127719000)) - (j5 * (-6428113));
        long j10 = ((jA6 - (j3 * 127719000)) - (j4 * (-6428113))) - (j5 * 5343);
        long j11 = jA8 + (j2 >> 28);
        long j12 = jB8 & 268435455;
        long j13 = j9 - (j11 * 5343);
        long j14 = (j8 - (j11 * (-6428113))) - (j12 * 5343);
        long j15 = (jA7 - (j3 * 5343)) + (j6 >> 28);
        long j16 = ((jB4 - (j11 * (-50998291))) - (j12 * 19280294)) - (j15 * 127719000);
        long j17 = (((jA4 - (j5 * (-50998291))) - (j11 * 19280294)) - (j12 * 127719000)) - (j15 * (-6428113));
        long j18 = ((j7 - (j11 * 127719000)) - (j12 * (-6428113))) - (j15 * 5343);
        long j19 = (j6 & 268435455) + (j10 >> 28);
        long j20 = (jB3 - (j15 * (-50998291))) - (j19 * 19280294);
        long j21 = ((jA3 - (j12 * (-50998291))) - (j15 * 19280294)) - (j19 * 127719000);
        long j22 = j17 - (j19 * 5343);
        long j23 = (j10 & 268435455) + (j13 >> 28);
        long j24 = (jA2 - (j19 * (-50998291))) - (j23 * 19280294);
        long j25 = (j16 - (j19 * (-6428113))) - (j23 * 5343);
        long j26 = (j13 & 268435455) + (j14 >> 28);
        long j27 = jA - (j26 * (-50998291));
        long j28 = (jB2 - (j23 * (-50998291))) - (j26 * 19280294);
        long j29 = j24 - (j26 * 127719000);
        long j30 = (j20 - (j23 * 127719000)) - (j26 * (-6428113));
        long j31 = (j21 - (j23 * (-6428113))) - (j26 * 5343);
        long j32 = j18 + (j22 >> 28);
        long j33 = j22 & 268435455;
        long j34 = (j14 & 268435455) + (j32 >> 28);
        long j35 = j32 & 268435455;
        long j36 = j35 >>> 27;
        long j37 = j34 + j36;
        long j38 = jB - (j37 * (-50998291));
        long j39 = j28 - (j37 * 127719000);
        long j40 = j29 - (j37 * (-6428113));
        long j41 = j30 - (j37 * 5343);
        long j42 = (j27 - (j37 * 19280294)) + (j38 >> 28);
        long j43 = j38 & 268435455;
        long j44 = j39 + (j42 >> 28);
        long j45 = j40 + (j44 >> 28);
        long j46 = j41 + (j45 >> 28);
        long j47 = j31 + (j46 >> 28);
        long j48 = j25 + (j47 >> 28);
        long j49 = j33 + (j48 >> 28);
        long j50 = j35 + (j49 >> 28);
        long j51 = (j50 >> 28) - j36;
        long j52 = j43 + (j51 & (-50998291));
        long j53 = (j42 & 268435455) + (j51 & 19280294) + (j52 >> 28);
        long j54 = (j44 & 268435455) + (j51 & 127719000) + (j53 >> 28);
        long j55 = (j45 & 268435455) + (j51 & (-6428113)) + (j54 >> 28);
        long j56 = (j46 & 268435455) + (j51 & 5343) + (j55 >> 28);
        long j57 = (j47 & 268435455) + (j56 >> 28);
        long j58 = (j48 & 268435455) + (j57 >> 28);
        long j59 = (j49 & 268435455) + (j58 >> 28);
        long j60 = (j50 & 268435455) + (j59 >> 28);
        long j61 = j59 & 268435455;
        byte[] bArr2 = new byte[32];
        f((j52 & 268435455) | ((j53 & 268435455) << 28), bArr2, 0);
        f((j54 & 268435455) | ((j55 & 268435455) << 28), bArr2, 7);
        f(((j57 & 268435455) << 28) | (j56 & 268435455), bArr2, 14);
        f((j61 << 28) | (j58 & 268435455), bArr2, 21);
        e((int) j60, bArr2, 28);
        return bArr2;
    }

    public static void s(f fVar, byte[] bArr) {
        char c2;
        int[] iArr = (int[]) fVar.f57925e;
        int[] iArr2 = (int[]) fVar.f57924d;
        int[] iArr3 = (int[]) fVar.f57923c;
        int[] iArr4 = (int[]) fVar.b;
        int[] iArr5 = (int[]) fVar.f57922a;
        p();
        int i2 = 8;
        int[] iArr6 = new int[8];
        c(bArr, iArr6);
        int i3 = 0;
        boolean z = true;
        in.swiggy.android.orderdetails.utils.b.n(8, (~iArr6[0]) & 1, iArr6, f89758c, iArr6);
        int i4 = 8;
        int i5 = 1;
        while (true) {
            i4--;
            if (i4 < 0) {
                break;
            }
            int i6 = iArr6[i4];
            iArr6[i4] = (i5 << 31) | (i6 >>> 1);
            i5 = i6;
        }
        int i7 = 0;
        while (true) {
            c2 = 7;
            if (i7 >= 8) {
                break;
            }
            iArr6[i7] = in.swiggy.android.dovoucher.di.a.e(in.swiggy.android.dovoucher.di.a.e(in.swiggy.android.dovoucher.di.a.e(in.swiggy.android.dovoucher.di.a.e(iArr6[i7], 11141290, 7), 52428, 14), 15728880, 4), 65280, 8);
            i7++;
        }
        char c3 = '\n';
        int[] iArr7 = new int[10];
        int[] iArr8 = new int[10];
        int[] iArr9 = new int[10];
        org.bouncycastle.math.ec.rfc7748.a.w(iArr5);
        org.bouncycastle.math.ec.rfc7748.a.r(iArr4);
        org.bouncycastle.math.ec.rfc7748.a.r(iArr3);
        org.bouncycastle.math.ec.rfc7748.a.w(iArr2);
        org.bouncycastle.math.ec.rfc7748.a.r(iArr);
        int i8 = 28;
        while (true) {
            if (i3 < i2) {
                int i9 = iArr6[i3] >>> i8;
                boolean z2 = z;
                int i10 = (i9 >>> 3) & 1;
                char c4 = c2;
                int i11 = (i9 ^ (-i10)) & 7;
                int i12 = i3 * 240;
                int i13 = 0;
                while (i13 < i2) {
                    int i14 = ((i13 ^ i11) - 1) >> 31;
                    org.bouncycastle.math.ec.rfc7748.a.d(i14, i12, f89766k, iArr7);
                    org.bouncycastle.math.ec.rfc7748.a.d(i14, i12 + 10, f89766k, iArr8);
                    org.bouncycastle.math.ec.rfc7748.a.d(i14, i12 + 20, f89766k, iArr9);
                    i12 += 30;
                    i13++;
                    iArr6 = iArr6;
                    i2 = 8;
                }
                int[] iArr10 = iArr6;
                org.bouncycastle.math.ec.rfc7748.a.f(i10, iArr7, iArr8);
                int i15 = 0 - i10;
                for (int i16 = 0; i16 < 10; i16++) {
                    iArr9[i16] = (iArr9[i16] ^ i15) - i15;
                }
                int[] iArr11 = new int[10];
                int[] iArr12 = new int[10];
                int[] iArr13 = new int[10];
                int[] iArr14 = new int[10];
                int[] iArr15 = new int[10];
                org.bouncycastle.math.ec.rfc7748.a.b(iArr4, iArr5, iArr12, iArr11);
                org.bouncycastle.math.ec.rfc7748.a.p(iArr11, iArr8, iArr11);
                org.bouncycastle.math.ec.rfc7748.a.p(iArr12, iArr7, iArr12);
                org.bouncycastle.math.ec.rfc7748.a.p(iArr2, iArr, iArr13);
                org.bouncycastle.math.ec.rfc7748.a.p(iArr13, iArr9, iArr13);
                org.bouncycastle.math.ec.rfc7748.a.b(iArr12, iArr11, iArr, iArr2);
                org.bouncycastle.math.ec.rfc7748.a.b(iArr3, iArr13, iArr15, iArr14);
                org.bouncycastle.math.ec.rfc7748.a.c(iArr15);
                org.bouncycastle.math.ec.rfc7748.a.p(iArr2, iArr14, iArr5);
                org.bouncycastle.math.ec.rfc7748.a.p(iArr15, iArr, iArr4);
                org.bouncycastle.math.ec.rfc7748.a.p(iArr14, iArr15, iArr3);
                i3++;
                c3 = '\n';
                c2 = c4;
                z = z2;
                iArr6 = iArr10;
                i2 = 8;
            } else {
                int[] iArr16 = iArr6;
                char c5 = c3;
                boolean z3 = z;
                char c6 = c2;
                i8 -= 4;
                if (i8 < 0) {
                    return;
                }
                n(fVar);
                i2 = 8;
                i3 = 0;
                c3 = c5;
                c2 = c6;
                z = z3;
                iArr6 = iArr16;
            }
        }
    }
}
