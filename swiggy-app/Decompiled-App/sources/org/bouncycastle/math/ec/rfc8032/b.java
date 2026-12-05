package org.bouncycastle.math.ec.rfc8032;

import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.feature.egregiouscart.d;
import in.swiggy.android.track.views.c;
import in.swiggy.android.widget.multisizemxn.item.n;
import java.util.Arrays;
import org.bouncycastle.crypto.digests.SHAKEDigest;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f89767a = {83, 105, 103, 69, 100, 52, 52, 56};
    public static final int[] b = {-1, -1, -1, -1, -1, -1, -1, -2, -1, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f89768c = {-1420278541, 595116690, -1916432555, 560775794, -1361693040, -1001465015, 2093622249, -1, -1, -1, -1, -1, -1, 1073741823};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f89769d = {118276190, 40534716, 9670182, 135141552, 85017403, 259173222, 68333082, 171784774, 174973732, 15824510, 73756743, 57518561, 94773951, 248652241, 107736333, 82941708};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f89770e = {36764180, 8885695, 130592152, 20104429, 163904957, 30304195, 121295871, 5901357, 125344798, 171541512, 175338348, 209069246, 3626697, 38307682, 24032956, 110359655};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object f89771f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static c[] f89772g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int[] f89773h = null;

    public static int a(int i2, byte[] bArr) {
        return ((bArr[i2 + 2] & 255) << 16) | (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8);
    }

    public static int b(int i2, byte[] bArr) {
        return (bArr[i2 + 3] << 24) | (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16);
    }

    public static void c(byte[] bArr, int[] iArr) {
        for (int i2 = 0; i2 < 14; i2++) {
            iArr[i2] = b(i2 * 4, bArr);
        }
    }

    public static void d(SHAKEDigest sHAKEDigest, byte b2, byte[] bArr) {
        int length = bArr.length + 10;
        byte[] bArr2 = new byte[length];
        System.arraycopy(f89767a, 0, bArr2, 0, 8);
        bArr2[8] = b2;
        bArr2[9] = (byte) bArr.length;
        System.arraycopy(bArr, 0, bArr2, 10, bArr.length);
        sHAKEDigest.update(bArr2, 0, length);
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

    public static int g(c cVar, byte[] bArr) {
        int[] iArr = new int[16];
        int[] iArr2 = new int[16];
        org.bouncycastle.math.ec.rfc7748.b.l((int[]) cVar.f67898c, iArr2);
        org.bouncycastle.math.ec.rfc7748.b.o((int[]) cVar.f67897a, iArr2, iArr);
        org.bouncycastle.math.ec.rfc7748.b.o((int[]) cVar.b, iArr2, iArr2);
        org.bouncycastle.math.ec.rfc7748.b.q(1, iArr);
        org.bouncycastle.math.ec.rfc7748.b.q(-1, iArr);
        org.bouncycastle.math.ec.rfc7748.b.q(1, iArr2);
        org.bouncycastle.math.ec.rfc7748.b.q(-1, iArr2);
        int[] iArr3 = new int[16];
        int[] iArr4 = new int[16];
        int[] iArr5 = new int[16];
        org.bouncycastle.math.ec.rfc7748.b.s(iArr, iArr4);
        org.bouncycastle.math.ec.rfc7748.b.s(iArr2, iArr5);
        org.bouncycastle.math.ec.rfc7748.b.o(iArr4, iArr5, iArr3);
        org.bouncycastle.math.ec.rfc7748.b.a(iArr4, iArr5, iArr4);
        org.bouncycastle.math.ec.rfc7748.b.n(39081, iArr3, iArr3);
        int[] iArr6 = new int[16];
        iArr6[0] = 1;
        org.bouncycastle.math.ec.rfc7748.b.t(iArr3, iArr6, iArr3);
        org.bouncycastle.math.ec.rfc7748.b.a(iArr3, iArr4, iArr3);
        org.bouncycastle.math.ec.rfc7748.b.q(1, iArr3);
        org.bouncycastle.math.ec.rfc7748.b.q(-1, iArr3);
        int iM = org.bouncycastle.math.ec.rfc7748.b.m(iArr3);
        org.bouncycastle.math.ec.rfc7748.b.i(iArr2, bArr, 0);
        bArr[56] = (byte) ((1 & iArr[0]) << 7);
        return iM;
    }

    public static byte[] h(int i2, int[] iArr) {
        int[] iArr2 = new int[28];
        int i3 = 0;
        int i4 = 14;
        int i5 = 28;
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
        byte[] bArr = new byte[447];
        int i8 = 1 << i2;
        int i9 = i8 - 1;
        int i10 = i8 >>> 1;
        int i11 = 0;
        int i12 = 0;
        while (i3 < 28) {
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
        if (bArr3 == null || bArr3.length >= 256) {
            com.google.gson.internal.c.t("ctx");
            return;
        }
        SHAKEDigest sHAKEDigest = new SHAKEDigest(256);
        byte[] bArr6 = new byte[Ed448PrivateKeyParameters.SIGNATURE_SIZE];
        sHAKEDigest.update(bArr, 0, 57);
        sHAKEDigest.doFinal(bArr6, 0, Ed448PrivateKeyParameters.SIGNATURE_SIZE);
        byte[] bArr7 = new byte[57];
        q(bArr6, bArr7);
        d(sHAKEDigest, b2, bArr3);
        sHAKEDigest.update(bArr6, 57, 57);
        sHAKEDigest.update(bArr4, i2, i3);
        sHAKEDigest.doFinal(bArr6, 0, Ed448PrivateKeyParameters.SIGNATURE_SIZE);
        byte[] bArrR = r(bArr6);
        byte[] bArr8 = new byte[57];
        c cVar = new c(5);
        s(cVar, bArrR);
        if (g(cVar, bArr8) == 0) {
            kotlinx.io.a.z();
            return;
        }
        d(sHAKEDigest, b2, bArr3);
        sHAKEDigest.update(bArr8, 0, 57);
        sHAKEDigest.update(bArr2, 0, 57);
        sHAKEDigest.update(bArr4, i2, i3);
        sHAKEDigest.doFinal(bArr6, 0, Ed448PrivateKeyParameters.SIGNATURE_SIZE);
        byte[] bArrR2 = r(bArr6);
        int[] iArr = new int[28];
        c(bArrR, iArr);
        int[] iArr2 = new int[14];
        c(bArrR2, iArr2);
        int[] iArr3 = new int[14];
        c(bArr7, iArr3);
        long j2 = 0;
        int i5 = 0;
        for (int i6 = 14; i5 < i6; i6 = 14) {
            int i7 = i5 + 14;
            long jM = j2 + (((long) in.swiggy.android.orderdetails.utils.b.M(i6, iArr3, iArr2[i5], iArr, i5)) & 4294967295L) + (((long) iArr[i7]) & 4294967295L);
            iArr[i7] = (int) jM;
            j2 = jM >>> 32;
            i5++;
            iArr2 = iArr2;
        }
        byte[] bArr9 = new byte[Ed448PrivateKeyParameters.SIGNATURE_SIZE];
        for (int i8 = 0; i8 < 28; i8++) {
            e(iArr[i8], bArr9, i8 * 4);
        }
        byte[] bArrR3 = r(bArr9);
        System.arraycopy(bArr8, 0, bArr5, i4, 57);
        System.arraycopy(bArrR3, 0, bArr5, i4 + 57, 57);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x017f  */
    public static boolean j(byte[] bArr, byte[] bArr2, byte[] bArr3, byte b2, byte[] bArr4, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        byte[] bArr5;
        boolean z4 = false;
        if (bArr3 == null || bArr3.length >= 256) {
            com.google.gson.internal.c.t("ctx");
            return false;
        }
        byte[] bArrP = n.p(0, bArr, 57);
        byte[] bArrP2 = n.p(57, bArr, Ed448PrivateKeyParameters.SIGNATURE_SIZE);
        int i3 = bArrP[56] & 127;
        int[] iArr = b;
        if (i3 != 0) {
            z = false;
        } else {
            int[] iArr2 = new int[14];
            for (int i4 = 0; i4 < 14; i4++) {
                iArr2[i4] = b(i4 * 4, bArrP);
            }
            z = !in.swiggy.android.orderdetails.utils.b.A(14, iArr2, iArr);
        }
        if (z) {
            if (bArrP2[56] != 0) {
                z2 = false;
            } else {
                int[] iArr3 = new int[14];
                c(bArrP2, iArr3);
                z2 = !in.swiggy.android.orderdetails.utils.b.A(14, iArr3, f89768c);
            }
            if (z2) {
                c cVar = new c(5);
                byte[] bArrP3 = n.p(0, bArr2, 57);
                if ((bArrP3[56] & 127) != 0) {
                    z3 = false;
                } else {
                    int[] iArr4 = new int[14];
                    for (int i5 = 0; i5 < 14; i5++) {
                        iArr4[i5] = b(i5 * 4, bArrP3);
                    }
                    z3 = !in.swiggy.android.orderdetails.utils.b.A(14, iArr4, iArr);
                }
                if (z3) {
                    byte b3 = bArrP3[r8];
                    int i6 = (b3 & 128) >>> 7;
                    bArrP3[56] = (byte) (b3 & 127);
                    Object obj = cVar.b;
                    int[] iArr5 = (int[]) cVar.f67897a;
                    org.bouncycastle.math.ec.rfc7748.b.f(bArrP3, (int[]) obj);
                    int[] iArr6 = new int[16];
                    int[] iArr7 = new int[16];
                    org.bouncycastle.math.ec.rfc7748.b.s((int[]) obj, iArr6);
                    org.bouncycastle.math.ec.rfc7748.b.n(39081, iArr6, iArr7);
                    org.bouncycastle.math.ec.rfc7748.b.t(new int[16], iArr6, iArr6);
                    iArr6[0] = iArr6[0] + 1;
                    iArr7[0] = iArr7[0] + 1;
                    int[] iArr8 = new int[16];
                    int[] iArr9 = new int[16];
                    org.bouncycastle.math.ec.rfc7748.b.s(iArr6, iArr8);
                    org.bouncycastle.math.ec.rfc7748.b.o(iArr8, iArr7, iArr8);
                    org.bouncycastle.math.ec.rfc7748.b.s(iArr8, iArr9);
                    org.bouncycastle.math.ec.rfc7748.b.o(iArr8, iArr6, iArr8);
                    org.bouncycastle.math.ec.rfc7748.b.o(iArr9, iArr6, iArr9);
                    org.bouncycastle.math.ec.rfc7748.b.o(iArr9, iArr7, iArr9);
                    int[] iArr10 = new int[16];
                    int[] iArr11 = new int[16];
                    org.bouncycastle.math.ec.rfc7748.b.s(iArr9, iArr11);
                    org.bouncycastle.math.ec.rfc7748.b.o(iArr9, iArr11, iArr11);
                    int[] iArr12 = new int[16];
                    org.bouncycastle.math.ec.rfc7748.b.s(iArr11, iArr12);
                    org.bouncycastle.math.ec.rfc7748.b.o(iArr9, iArr12, iArr12);
                    int[] iArr13 = new int[16];
                    org.bouncycastle.math.ec.rfc7748.b.r(3, iArr12, iArr13);
                    org.bouncycastle.math.ec.rfc7748.b.o(iArr12, iArr13, iArr13);
                    bArr5 = bArrP2;
                    int[] iArr14 = new int[16];
                    org.bouncycastle.math.ec.rfc7748.b.r(3, iArr13, iArr14);
                    org.bouncycastle.math.ec.rfc7748.b.o(iArr12, iArr14, iArr14);
                    int[] iArr15 = new int[16];
                    org.bouncycastle.math.ec.rfc7748.b.r(9, iArr14, iArr15);
                    org.bouncycastle.math.ec.rfc7748.b.o(iArr14, iArr15, iArr15);
                    int[] iArr16 = new int[16];
                    org.bouncycastle.math.ec.rfc7748.b.s(iArr15, iArr16);
                    org.bouncycastle.math.ec.rfc7748.b.o(iArr9, iArr16, iArr16);
                    int[] iArr17 = new int[16];
                    org.bouncycastle.math.ec.rfc7748.b.r(18, iArr16, iArr17);
                    org.bouncycastle.math.ec.rfc7748.b.o(iArr15, iArr17, iArr17);
                    int[] iArr18 = new int[16];
                    org.bouncycastle.math.ec.rfc7748.b.r(37, iArr17, iArr18);
                    org.bouncycastle.math.ec.rfc7748.b.o(iArr17, iArr18, iArr18);
                    int[] iArr19 = new int[16];
                    org.bouncycastle.math.ec.rfc7748.b.r(37, iArr18, iArr19);
                    org.bouncycastle.math.ec.rfc7748.b.o(iArr17, iArr19, iArr19);
                    int[] iArr20 = new int[16];
                    org.bouncycastle.math.ec.rfc7748.b.r(111, iArr19, iArr20);
                    org.bouncycastle.math.ec.rfc7748.b.o(iArr19, iArr20, iArr20);
                    int[] iArr21 = new int[16];
                    org.bouncycastle.math.ec.rfc7748.b.s(iArr20, iArr21);
                    org.bouncycastle.math.ec.rfc7748.b.o(iArr9, iArr21, iArr21);
                    int[] iArr22 = new int[16];
                    org.bouncycastle.math.ec.rfc7748.b.r(223, iArr21, iArr22);
                    org.bouncycastle.math.ec.rfc7748.b.o(iArr22, iArr20, iArr10);
                    org.bouncycastle.math.ec.rfc7748.b.o(iArr10, iArr8, iArr10);
                    int[] iArr23 = new int[16];
                    org.bouncycastle.math.ec.rfc7748.b.s(iArr10, iArr23);
                    org.bouncycastle.math.ec.rfc7748.b.o(iArr23, iArr7, iArr23);
                    org.bouncycastle.math.ec.rfc7748.b.t(iArr6, iArr23, iArr23);
                    org.bouncycastle.math.ec.rfc7748.b.q(1, iArr23);
                    org.bouncycastle.math.ec.rfc7748.b.q(-1, iArr23);
                    if (org.bouncycastle.math.ec.rfc7748.b.m(iArr23) != 0) {
                        org.bouncycastle.math.ec.rfc7748.b.d(0, 0, iArr10, iArr5);
                        org.bouncycastle.math.ec.rfc7748.b.q(1, iArr5);
                        org.bouncycastle.math.ec.rfc7748.b.q(-1, iArr5);
                        if (i6 == 1) {
                            if (org.bouncycastle.math.ec.rfc7748.b.m(iArr5) != 0) {
                                z4 = false;
                            }
                        }
                        if (!(i6 != (iArr5[0] & 1))) {
                            org.bouncycastle.math.ec.rfc7748.b.t(new int[16], iArr5, iArr5);
                        }
                        org.bouncycastle.math.ec.rfc7748.b.p((int[]) cVar.f67898c);
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                } else {
                    bArr5 = bArrP2;
                }
                if (z4) {
                    SHAKEDigest sHAKEDigest = new SHAKEDigest(256);
                    byte[] bArr6 = new byte[Ed448PrivateKeyParameters.SIGNATURE_SIZE];
                    d(sHAKEDigest, b2, bArr3);
                    sHAKEDigest.update(bArrP, 0, 57);
                    sHAKEDigest.update(bArr2, 0, 57);
                    sHAKEDigest.update(bArr4, 0, i2);
                    sHAKEDigest.doFinal(bArr6, 0, Ed448PrivateKeyParameters.SIGNATURE_SIZE);
                    byte[] bArrR = r(bArr6);
                    int[] iArr24 = new int[14];
                    c(bArr5, iArr24);
                    int[] iArr25 = new int[14];
                    c(bArrR, iArr25);
                    c cVar2 = new c(5);
                    p();
                    byte[] bArrH = h(7, iArr24);
                    byte[] bArrH2 = h(5, iArr25);
                    c[] cVarArrN = n(cVar, 8);
                    o(cVar2);
                    int i7 = 446;
                    while (true) {
                        byte b4 = bArrH[i7];
                        if (b4 != 0) {
                            int i8 = b4 >> 31;
                            k(i8 != 0, f89772g[(b4 ^ i8) >>> 1], cVar2);
                        }
                        byte b5 = bArrH2[i7];
                        if (b5 != 0) {
                            int i9 = b5 >> 31;
                            k(i9 != 0, cVarArrN[(b5 ^ i9) >>> 1], cVar2);
                        }
                        i7--;
                        if (i7 < 0) {
                            break;
                        }
                        m(cVar2);
                    }
                    byte[] bArr7 = new byte[57];
                    if (g(cVar2, bArr7) != 0 && Arrays.equals(bArr7, bArrP)) {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public static void k(boolean z, c cVar, c cVar2) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int[] iArr5 = (int[]) cVar2.f67898c;
        int[] iArr6 = new int[16];
        int[] iArr7 = new int[16];
        int[] iArr8 = new int[16];
        int[] iArr9 = new int[16];
        int[] iArr10 = new int[16];
        int[] iArr11 = new int[16];
        int[] iArr12 = new int[16];
        int[] iArr13 = new int[16];
        int[] iArr14 = (int[]) cVar.b;
        int[] iArr15 = (int[]) cVar.f67897a;
        if (z) {
            org.bouncycastle.math.ec.rfc7748.b.t(iArr14, iArr15, iArr13);
            iArr2 = iArr7;
            iArr = iArr10;
            iArr4 = iArr11;
            iArr3 = iArr12;
        } else {
            org.bouncycastle.math.ec.rfc7748.b.a(iArr14, iArr15, iArr13);
            iArr = iArr7;
            iArr2 = iArr10;
            iArr3 = iArr11;
            iArr4 = iArr12;
        }
        int[] iArr16 = (int[]) cVar.f67898c;
        int[] iArr17 = (int[]) cVar2.b;
        int[] iArr18 = (int[]) cVar2.f67897a;
        org.bouncycastle.math.ec.rfc7748.b.o(iArr16, iArr5, iArr6);
        org.bouncycastle.math.ec.rfc7748.b.s(iArr6, iArr7);
        org.bouncycastle.math.ec.rfc7748.b.o((int[]) cVar.f67897a, iArr18, iArr8);
        org.bouncycastle.math.ec.rfc7748.b.o((int[]) cVar.b, iArr17, iArr9);
        org.bouncycastle.math.ec.rfc7748.b.o(iArr8, iArr9, iArr10);
        org.bouncycastle.math.ec.rfc7748.b.n(39081, iArr10, iArr10);
        org.bouncycastle.math.ec.rfc7748.b.a(iArr7, iArr10, iArr3);
        org.bouncycastle.math.ec.rfc7748.b.t(iArr7, iArr10, iArr4);
        org.bouncycastle.math.ec.rfc7748.b.a(iArr18, iArr17, iArr10);
        org.bouncycastle.math.ec.rfc7748.b.o(iArr13, iArr10, iArr13);
        org.bouncycastle.math.ec.rfc7748.b.a(iArr9, iArr8, iArr);
        org.bouncycastle.math.ec.rfc7748.b.t(iArr9, iArr8, iArr2);
        org.bouncycastle.math.ec.rfc7748.b.b(iArr);
        org.bouncycastle.math.ec.rfc7748.b.t(iArr13, iArr7, iArr13);
        org.bouncycastle.math.ec.rfc7748.b.o(iArr13, iArr6, iArr13);
        org.bouncycastle.math.ec.rfc7748.b.o(iArr10, iArr6, iArr10);
        org.bouncycastle.math.ec.rfc7748.b.o(iArr11, iArr13, iArr18);
        org.bouncycastle.math.ec.rfc7748.b.o(iArr10, iArr12, iArr17);
        org.bouncycastle.math.ec.rfc7748.b.o(iArr11, iArr12, iArr5);
    }

    public static c l(c cVar) {
        c cVar2 = new c(5);
        org.bouncycastle.math.ec.rfc7748.b.d(0, 0, (int[]) cVar.f67897a, (int[]) cVar2.f67897a);
        org.bouncycastle.math.ec.rfc7748.b.d(0, 0, (int[]) cVar.b, (int[]) cVar2.b);
        org.bouncycastle.math.ec.rfc7748.b.d(0, 0, (int[]) cVar.f67898c, (int[]) cVar2.f67898c);
        return cVar2;
    }

    public static void m(c cVar) {
        int[] iArr = new int[16];
        int[] iArr2 = new int[16];
        int[] iArr3 = new int[16];
        int[] iArr4 = new int[16];
        int[] iArr5 = new int[16];
        int[] iArr6 = new int[16];
        int[] iArr7 = (int[]) cVar.f67897a;
        int[] iArr8 = (int[]) cVar.b;
        org.bouncycastle.math.ec.rfc7748.b.a(iArr7, iArr8, iArr);
        org.bouncycastle.math.ec.rfc7748.b.s(iArr, iArr);
        org.bouncycastle.math.ec.rfc7748.b.s(iArr7, iArr2);
        org.bouncycastle.math.ec.rfc7748.b.s(iArr8, iArr3);
        org.bouncycastle.math.ec.rfc7748.b.a(iArr2, iArr3, iArr4);
        org.bouncycastle.math.ec.rfc7748.b.b(iArr4);
        int[] iArr9 = (int[]) cVar.f67898c;
        org.bouncycastle.math.ec.rfc7748.b.s(iArr9, iArr5);
        org.bouncycastle.math.ec.rfc7748.b.a(iArr5, iArr5, iArr5);
        org.bouncycastle.math.ec.rfc7748.b.b(iArr5);
        org.bouncycastle.math.ec.rfc7748.b.t(iArr4, iArr5, iArr6);
        org.bouncycastle.math.ec.rfc7748.b.t(iArr, iArr4, iArr);
        org.bouncycastle.math.ec.rfc7748.b.t(iArr2, iArr3, iArr2);
        org.bouncycastle.math.ec.rfc7748.b.o(iArr, iArr6, iArr7);
        org.bouncycastle.math.ec.rfc7748.b.o(iArr4, iArr2, iArr8);
        org.bouncycastle.math.ec.rfc7748.b.o(iArr4, iArr6, iArr9);
    }

    public static c[] n(c cVar, int i2) {
        c cVarL = l(cVar);
        m(cVarL);
        c[] cVarArr = new c[i2];
        cVarArr[0] = l(cVar);
        for (int i3 = 1; i3 < i2; i3++) {
            c cVarL2 = l(cVarArr[i3 - 1]);
            cVarArr[i3] = cVarL2;
            k(false, cVarL, cVarL2);
        }
        return cVarArr;
    }

    public static void o(c cVar) {
        int[] iArr = (int[]) cVar.f67897a;
        for (int i2 = 0; i2 < 16; i2++) {
            iArr[i2] = 0;
        }
        org.bouncycastle.math.ec.rfc7748.b.p((int[]) cVar.b);
        org.bouncycastle.math.ec.rfc7748.b.p((int[]) cVar.f67898c);
    }

    public static void p() {
        synchronized (f89771f) {
            try {
                if (f89773h != null) {
                    return;
                }
                c cVar = new c(5);
                org.bouncycastle.math.ec.rfc7748.b.d(0, 0, f89769d, (int[]) cVar.f67897a);
                org.bouncycastle.math.ec.rfc7748.b.d(0, 0, f89770e, (int[]) cVar.b);
                org.bouncycastle.math.ec.rfc7748.b.p((int[]) cVar.f67898c);
                f89772g = n(cVar, 32);
                f89773h = new int[2560];
                int i2 = 0;
                int i3 = 0;
                for (int i4 = 5; i2 < i4; i4 = 5) {
                    c[] cVarArr = new c[i4];
                    c cVar2 = new c(i4);
                    o(cVar2);
                    int i5 = 0;
                    while (true) {
                        if (i5 >= i4) {
                            break;
                        }
                        k(true, cVar, cVar2);
                        m(cVar);
                        cVarArr[i5] = l(cVar);
                        if (i2 + i5 != 8) {
                            for (int i6 = 1; i6 < 18; i6++) {
                                m(cVar);
                            }
                        }
                        i5++;
                    }
                    c[] cVarArr2 = new c[16];
                    cVarArr2[0] = cVar2;
                    int i7 = 1;
                    for (int i8 = 0; i8 < 4; i8++) {
                        int i9 = 1 << i8;
                        int i10 = 0;
                        while (i10 < i9) {
                            c cVarL = l(cVarArr2[i7 - i9]);
                            cVarArr2[i7] = cVarL;
                            k(false, cVarArr[i8], cVarL);
                            i10++;
                            i7++;
                        }
                    }
                    int[] iArr = new int[256];
                    int[] iArr2 = new int[16];
                    org.bouncycastle.math.ec.rfc7748.b.d(0, 0, (int[]) cVarArr2[0].f67898c, iArr2);
                    org.bouncycastle.math.ec.rfc7748.b.d(0, 0, iArr2, iArr);
                    int i11 = 0;
                    while (true) {
                        int i12 = i11 + 1;
                        if (i12 >= 16) {
                            break;
                        }
                        org.bouncycastle.math.ec.rfc7748.b.o(iArr2, (int[]) cVarArr2[i12].f67898c, iArr2);
                        org.bouncycastle.math.ec.rfc7748.b.d(0, i12 * 16, iArr2, iArr);
                        i11 = i12;
                    }
                    int[] iArr3 = new int[16];
                    int[] iArr4 = new int[14];
                    org.bouncycastle.math.ec.rfc7748.b.d(0, 0, iArr2, iArr3);
                    org.bouncycastle.math.ec.rfc7748.b.q(1, iArr3);
                    org.bouncycastle.math.ec.rfc7748.b.q(-1, iArr3);
                    org.bouncycastle.math.ec.rfc7748.b.j(0, 0, iArr3, iArr4);
                    org.bouncycastle.math.ec.rfc7748.b.j(8, 7, iArr3, iArr4);
                    d.g0(org.bouncycastle.math.ec.rfc7748.b.f89756a, iArr4, iArr4);
                    org.bouncycastle.math.ec.rfc7748.b.g(0, 0, iArr4, iArr2);
                    org.bouncycastle.math.ec.rfc7748.b.g(7, 8, iArr4, iArr2);
                    int[] iArr5 = new int[16];
                    while (i11 > 0) {
                        int i13 = i11 - 1;
                        org.bouncycastle.math.ec.rfc7748.b.d(i13 * 16, 0, iArr, iArr5);
                        org.bouncycastle.math.ec.rfc7748.b.o(iArr5, iArr2, iArr5);
                        org.bouncycastle.math.ec.rfc7748.b.d(0, i11 * 16, iArr5, iArr);
                        org.bouncycastle.math.ec.rfc7748.b.o(iArr2, (int[]) cVarArr2[i11].f67898c, iArr2);
                        i11 = i13;
                    }
                    org.bouncycastle.math.ec.rfc7748.b.d(0, 0, iArr2, iArr);
                    for (int i14 = 0; i14 < 16; i14++) {
                        c cVar3 = cVarArr2[i14];
                        org.bouncycastle.math.ec.rfc7748.b.d(i14 * 16, 0, iArr, (int[]) cVar3.f67898c);
                        int[] iArr6 = (int[]) cVar3.f67897a;
                        org.bouncycastle.math.ec.rfc7748.b.o(iArr6, (int[]) cVar3.f67898c, iArr6);
                        int[] iArr7 = (int[]) cVar3.b;
                        org.bouncycastle.math.ec.rfc7748.b.o(iArr7, (int[]) cVar3.f67898c, iArr7);
                        org.bouncycastle.math.ec.rfc7748.b.d(0, i3, (int[]) cVar3.f67897a, f89773h);
                        org.bouncycastle.math.ec.rfc7748.b.d(0, i3 + 16, (int[]) cVar3.b, f89773h);
                        i3 += 32;
                    }
                    i2++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void q(byte[] bArr, byte[] bArr2) {
        System.arraycopy(bArr, 0, bArr2, 0, 56);
        bArr2[0] = (byte) (bArr2[0] & 252);
        bArr2[55] = (byte) (bArr2[55] | 128);
        bArr2[56] = 0;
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
        long jB8 = ((long) b(49, bArr)) & 4294967295L;
        long jA8 = ((long) (a(53, bArr) << 4)) & 4294967295L;
        long jB9 = ((long) b(56, bArr)) & 4294967295L;
        long jA9 = ((long) (a(60, bArr) << 4)) & 4294967295L;
        long jB10 = ((long) b(63, bArr)) & 4294967295L;
        long jA10 = ((long) (a(67, bArr) << 4)) & 4294967295L;
        long jB11 = ((long) b(70, bArr)) & 4294967295L;
        long jA11 = ((long) (a(74, bArr) << 4)) & 4294967295L;
        long jB12 = ((long) b(77, bArr)) & 4294967295L;
        long jA12 = ((long) (a(81, bArr) << 4)) & 4294967295L;
        long jB13 = b(84, bArr);
        long j2 = jB13 & 4294967295L;
        long jA13 = ((long) (a(88, bArr) << 4)) & 4294967295L;
        long jB14 = b(91, bArr);
        long j3 = jB14 & 4294967295L;
        long jA14 = ((long) (a(95, bArr) << 4)) & 4294967295L;
        long jB15 = b(98, bArr);
        long j4 = jB15 & 4294967295L;
        long jA15 = ((long) (a(102, bArr) << 4)) & 4294967295L;
        long jB16 = b(PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE, bArr);
        long jA16 = ((long) (a(109, bArr) << 4)) & 4294967295L;
        long j5 = ((long) ((bArr[112] & 255) | ((bArr[113] & 255) << 8))) & 4294967295L;
        long j6 = jA16 + ((jB16 & 4294967295L) >>> 28);
        long j7 = jB16 & 268435455;
        long j8 = (j7 * 163752818) + (j6 * 30366549) + (j5 * 43969588) + jB9;
        long j9 = (j7 * 258169998) + (j6 * 163752818) + (j5 * 30366549) + jA9;
        long j10 = (j7 * 96434764) + (j6 * 258169998) + (j5 * 163752818) + jB10;
        long j11 = (j7 * 227822194) + (j6 * 96434764) + (j5 * 258169998) + jA10;
        long j12 = (j7 * 149865618) + (j6 * 227822194) + (j5 * 96434764) + jB11;
        long j13 = jA15 + (j4 >>> 28);
        long j14 = jB15 & 268435455;
        long j15 = (j13 * 43969588) + jA7;
        long j16 = (j13 * 30366549) + (j7 * 43969588) + jB8;
        long j17 = (j13 * 163752818) + (j7 * 30366549) + (j6 * 43969588) + jA8;
        long j18 = (j13 * 258169998) + j8;
        long j19 = (j13 * 96434764) + j9;
        long j20 = (j13 * 227822194) + j10;
        long j21 = (j13 * 149865618) + j11;
        long j22 = (j13 * 550336261) + j12;
        long j23 = (j14 * 43969588) + jB7;
        long j24 = (j14 * 30366549) + j15;
        long j25 = (j14 * 163752818) + j16;
        long j26 = (j14 * 258169998) + j17;
        long j27 = (j14 * 96434764) + j18;
        long j28 = (j14 * 227822194) + j19;
        long j29 = (j14 * 149865618) + j20;
        long j30 = (j14 * 550336261) + j21;
        long j31 = jA14 + (j3 >>> 28);
        long j32 = jB14 & 268435455;
        long j33 = (j31 * 163752818) + j24;
        long j34 = (j31 * 258169998) + j25;
        long j35 = (j31 * 149865618) + j28;
        long j36 = (j32 * 43969588) + jB6;
        long j37 = (j32 * 30366549) + (j31 * 43969588) + jA6;
        long j38 = (j32 * 163752818) + (j31 * 30366549) + j23;
        long j39 = (j32 * 258169998) + j33;
        long j40 = (j32 * 96434764) + j34;
        long j41 = (j32 * 227822194) + (j31 * 96434764) + j26;
        long j42 = (j32 * 149865618) + (j31 * 227822194) + j27;
        long j43 = (j32 * 550336261) + j35;
        long j44 = jA13 + (j2 >>> 28);
        long j45 = (j44 * 30366549) + j36;
        long j46 = (j44 * 163752818) + j37;
        long j47 = (j44 * 258169998) + j38;
        long j48 = (j44 * 149865618) + j41;
        long j49 = (j7 * 550336261) + (j6 * 149865618) + (j5 * 227822194) + jA11 + (j22 >>> 28);
        long j50 = j22 & 268435455;
        long j51 = (j6 * 550336261) + (j5 * 149865618) + jB12 + (j49 >>> 28);
        long j52 = (j5 * 550336261) + jA12 + (j51 >>> 28);
        long j53 = j51 & 268435455;
        long j54 = (jB13 & 268435455) + (j52 >>> 28);
        long j55 = j52 & 268435455;
        long j56 = (j54 * 43969588) + jB5;
        long j57 = (j54 * 30366549) + (j44 * 43969588) + jA5;
        long j58 = (j54 * 163752818) + j45;
        long j59 = (j54 * 258169998) + j46;
        long j60 = (j54 * 96434764) + j47;
        long j61 = (j54 * 227822194) + (j44 * 96434764) + j39;
        long j62 = (j54 * 149865618) + (j44 * 227822194) + j40;
        long j63 = (j54 * 550336261) + j48;
        long j64 = (j55 * 43969588) + jA4;
        long j65 = (j55 * 30366549) + j56;
        long j66 = (j55 * 163752818) + j57;
        long j67 = (j55 * 258169998) + j58;
        long j68 = (j55 * 96434764) + j59;
        long j69 = (j55 * 227822194) + j60;
        long j70 = (j55 * 149865618) + j61;
        long j71 = (j55 * 550336261) + j62;
        long j72 = (j53 * 43969588) + jB4;
        long j73 = (j53 * 30366549) + j64;
        long j74 = (j53 * 163752818) + j65;
        long j75 = (j53 * 258169998) + j66;
        long j76 = (j53 * 96434764) + j67;
        long j77 = (j53 * 227822194) + j68;
        long j78 = (j53 * 149865618) + j69;
        long j79 = (j53 * 550336261) + j70;
        long j80 = (j31 * 550336261) + j29 + (j43 >>> 28);
        long j81 = j43 & 268435455;
        long j82 = j30 + (j80 >>> 28);
        long j83 = j80 & 268435455;
        long j84 = j50 + (j82 >>> 28);
        long j85 = j82 & 268435455;
        long j86 = (j49 & 268435455) + (j84 >>> 28);
        long j87 = j84 & 268435455;
        long j88 = (j86 * 43969588) + jA3;
        long j89 = (j86 * 30366549) + j72;
        long j90 = (j86 * 163752818) + j73;
        long j91 = (j86 * 258169998) + j74;
        long j92 = (j86 * 96434764) + j75;
        long j93 = (j86 * 227822194) + j76;
        long j94 = (j86 * 149865618) + j77;
        long j95 = (j86 * 550336261) + j78;
        long j96 = (j87 * 163752818) + j89;
        long j97 = (j87 * 258169998) + j90;
        long j98 = (j87 * 96434764) + j91;
        long j99 = (j87 * 227822194) + j92;
        long j100 = (j87 * 149865618) + j93;
        long j101 = (j85 * 43969588) + jA2;
        long j102 = (j85 * 30366549) + (j87 * 43969588) + jB3;
        long j103 = (j85 * 163752818) + (j87 * 30366549) + j88;
        long j104 = (j85 * 258169998) + j96;
        long j105 = (j85 * 96434764) + j97;
        long j106 = (j85 * 227822194) + j98;
        long j107 = (j85 * 149865618) + j99;
        long j108 = (j85 * 550336261) + j100;
        long j109 = j63 + (j71 >>> 28);
        long j110 = (j44 * 550336261) + j42 + (j109 >>> 28);
        long j111 = j81 + (j110 >>> 28);
        long j112 = j110 & 268435455;
        long j113 = j83 + (j111 >>> 28);
        long j114 = j111 & 268435455;
        long j115 = (j113 * 43969588) + jB2;
        long j116 = (j113 * 30366549) + j101;
        long j117 = (j113 * 163752818) + j102;
        long j118 = (j113 * 258169998) + j103;
        long j119 = (j113 * 96434764) + j104;
        long j120 = (43969588 * j114) + jA;
        long j121 = (163752818 * j114) + j116;
        long j122 = j109 & 67108863;
        long j123 = (j112 * 4) + ((j109 & 268435455) >>> 26) + 1;
        long j124 = (j123 * 78101261) + jB;
        long j125 = (j123 * 141809365) + j120;
        long j126 = (j123 * 175155932) + (30366549 * j114) + j115;
        long j127 = (j123 * 64542499) + j121;
        long j128 = (j123 * 158326419) + (258169998 * j114) + j117;
        long j129 = (j123 * 191173276) + (96434764 * j114) + j118;
        long j130 = (j123 * 104575268) + (227822194 * j114) + j119;
        long j131 = j125 + (j124 >>> 28);
        long j132 = j126 + (j131 >>> 28);
        long j133 = j127 + (j132 >>> 28);
        long j134 = j128 + (j133 >>> 28);
        long j135 = j129 + (j134 >>> 28);
        long j136 = j130 + (j135 >>> 28);
        long j137 = (j123 * 137584065) + (149865618 * j114) + (j113 * 227822194) + j105 + (j136 >>> 28);
        long j138 = (j114 * 550336261) + (j113 * 149865618) + j106 + (j137 >>> 28);
        long j139 = (j113 * 550336261) + j107 + (j138 >>> 28);
        long j140 = j108 + (j139 >>> 28);
        long j141 = (j87 * 550336261) + j94 + (j140 >>> 28);
        long j142 = j95 + (j141 >>> 28);
        long j143 = j79 + (j142 >>> 28);
        long j144 = (j71 & 268435455) + (j143 >>> 28);
        long j145 = j122 + (j144 >>> 28);
        long j146 = (j145 >>> 26) - 1;
        long j147 = (j124 & 268435455) - (j146 & 78101261);
        long j148 = ((j131 & 268435455) - (j146 & 141809365)) + (j147 >> 28);
        long j149 = ((j132 & 268435455) - (j146 & 175155932)) + (j148 >> 28);
        long j150 = j148 & 268435455;
        long j151 = ((j133 & 268435455) - (j146 & 64542499)) + (j149 >> 28);
        long j152 = ((j134 & 268435455) - (j146 & 158326419)) + (j151 >> 28);
        long j153 = ((j135 & 268435455) - (j146 & 191173276)) + (j152 >> 28);
        long j154 = ((j136 & 268435455) - (j146 & 104575268)) + (j153 >> 28);
        long j155 = ((j137 & 268435455) - (j146 & 137584065)) + (j154 >> 28);
        long j156 = (j138 & 268435455) + (j155 >> 28);
        long j157 = (j139 & 268435455) + (j156 >> 28);
        long j158 = (j140 & 268435455) + (j157 >> 28);
        long j159 = (j141 & 268435455) + (j158 >> 28);
        long j160 = (j142 & 268435455) + (j159 >> 28);
        long j161 = (j143 & 268435455) + (j160 >> 28);
        long j162 = (j144 & 268435455) + (j161 >> 28);
        long j163 = j161 & 268435455;
        byte[] bArr2 = new byte[57];
        f((j147 & 268435455) | (j150 << 28), bArr2, 0);
        f(((j151 & 268435455) << 28) | (j149 & 268435455), bArr2, 7);
        f(((j153 & 268435455) << 28) | (j152 & 268435455), bArr2, 14);
        f((j154 & 268435455) | ((j155 & 268435455) << 28), bArr2, 21);
        f((j156 & 268435455) | ((j157 & 268435455) << 28), bArr2, 28);
        f((j158 & 268435455) | ((j159 & 268435455) << 28), bArr2, 35);
        f((j160 & 268435455) | (j163 << 28), bArr2, 42);
        f((j162 & 268435455) | (((j145 & 67108863) + (j162 >> 28)) << 28), bArr2, 49);
        return bArr2;
    }

    public static void s(c cVar, byte[] bArr) {
        c cVar2 = cVar;
        p();
        char c2 = 15;
        int[] iArr = new int[15];
        c(bArr, iArr);
        int i2 = 0;
        int i3 = 1;
        iArr[14] = in.swiggy.android.orderdetails.utils.b.n(14, (~iArr[0]) & 1, iArr, f89768c, iArr) + 4;
        int i4 = 15;
        int i5 = 0;
        while (true) {
            i4--;
            if (i4 < 0) {
                break;
            }
            int i6 = iArr[i4];
            iArr[i4] = (i5 << 31) | (i6 >>> 1);
            i5 = i6;
        }
        int i7 = 16;
        int[] iArr2 = new int[16];
        int[] iArr3 = new int[16];
        o(cVar2);
        int[] iArr4 = (int[]) cVar2.f67898c;
        int i8 = 17;
        while (true) {
            int i9 = i2;
            int i10 = i8;
            while (i9 < 5) {
                int i11 = i2;
                int i12 = i11;
                while (i11 < 5) {
                    i12 = ((iArr[i10 >>> 5] >>> (i10 & 31)) << i11) ^ ((~(i3 << i11)) & i12);
                    i10 += 18;
                    i11++;
                    c2 = c2;
                }
                char c3 = c2;
                int i13 = -((i12 >>> 4) & i3);
                int i14 = (i12 ^ i13) & 15;
                int i15 = i9 * 512;
                int i16 = i2;
                while (i16 < i7) {
                    int i17 = ((i16 ^ i14) - i3) >> 31;
                    org.bouncycastle.math.ec.rfc7748.b.c(i17, i15, f89773h, iArr2);
                    org.bouncycastle.math.ec.rfc7748.b.c(i17, i15 + 16, f89773h, iArr3);
                    i15 += 32;
                    i16++;
                    i3 = 1;
                }
                int[] iArr5 = new int[i7];
                org.bouncycastle.math.ec.rfc7748.b.t(iArr5, iArr2, iArr5);
                org.bouncycastle.math.ec.rfc7748.b.c(i13, 0, iArr5, iArr2);
                int[] iArr6 = new int[i7];
                int[] iArr7 = new int[i7];
                int[] iArr8 = new int[i7];
                int[] iArr9 = new int[i7];
                int[] iArr10 = new int[i7];
                int[] iArr11 = new int[i7];
                int[] iArr12 = new int[i7];
                org.bouncycastle.math.ec.rfc7748.b.s(iArr4, iArr6);
                int[] iArr13 = (int[]) cVar2.f67897a;
                org.bouncycastle.math.ec.rfc7748.b.o(iArr2, iArr13, iArr7);
                int[] iArr14 = iArr;
                int[] iArr15 = (int[]) cVar2.b;
                org.bouncycastle.math.ec.rfc7748.b.o(iArr3, iArr15, iArr8);
                org.bouncycastle.math.ec.rfc7748.b.o(iArr7, iArr8, iArr9);
                org.bouncycastle.math.ec.rfc7748.b.n(39081, iArr9, iArr9);
                org.bouncycastle.math.ec.rfc7748.b.a(iArr6, iArr9, iArr10);
                org.bouncycastle.math.ec.rfc7748.b.t(iArr6, iArr9, iArr11);
                org.bouncycastle.math.ec.rfc7748.b.a(iArr2, iArr3, iArr6);
                org.bouncycastle.math.ec.rfc7748.b.a(iArr13, iArr15, iArr9);
                org.bouncycastle.math.ec.rfc7748.b.o(iArr6, iArr9, iArr12);
                org.bouncycastle.math.ec.rfc7748.b.a(iArr8, iArr7, iArr6);
                org.bouncycastle.math.ec.rfc7748.b.t(iArr8, iArr7, iArr9);
                org.bouncycastle.math.ec.rfc7748.b.b(iArr6);
                org.bouncycastle.math.ec.rfc7748.b.t(iArr12, iArr6, iArr12);
                org.bouncycastle.math.ec.rfc7748.b.o(iArr12, iArr4, iArr12);
                org.bouncycastle.math.ec.rfc7748.b.o(iArr9, iArr4, iArr9);
                org.bouncycastle.math.ec.rfc7748.b.o(iArr10, iArr12, iArr13);
                org.bouncycastle.math.ec.rfc7748.b.o(iArr9, iArr11, iArr15);
                org.bouncycastle.math.ec.rfc7748.b.o(iArr10, iArr11, iArr4);
                i9++;
                c2 = c3;
                iArr = iArr14;
                i2 = 0;
                i7 = 16;
                i3 = 1;
                cVar2 = cVar;
            }
            char c4 = c2;
            int[] iArr16 = iArr;
            i8--;
            if (i8 < 0) {
                return;
            }
            m(cVar);
            c2 = c4;
            iArr = iArr16;
            i2 = 0;
            i7 = 16;
            i3 = 1;
            cVar2 = cVar;
        }
    }
}
