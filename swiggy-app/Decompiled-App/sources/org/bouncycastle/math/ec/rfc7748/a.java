package org.bouncycastle.math.ec.rfc7748;

import in.swiggy.android.dagger.j4;
import in.swiggy.android.feature.egregiouscart.d;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f89755a = {-19, -1, -1, -1, -1, -1, -1, Integer.MAX_VALUE};
    public static final int[] b = {34513072, 59165138, 4688974, 3500415, 6194736, 33281959, 54535759, 32551604, 163342, 5703241};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        for (int i2 = 0; i2 < 10; i2++) {
            iArr3[i2] = iArr[i2] + iArr2[i2];
        }
    }

    public static void b(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        for (int i2 = 0; i2 < 10; i2++) {
            int i3 = iArr[i2];
            int i4 = iArr2[i2];
            iArr3[i2] = i3 + i4;
            iArr4[i2] = i3 - i4;
        }
    }

    public static void c(int[] iArr) {
        int i2 = iArr[0];
        int i3 = iArr[1];
        int i4 = iArr[2];
        int i5 = iArr[3];
        int i6 = iArr[4];
        int i7 = iArr[5];
        int i8 = iArr[6];
        int i9 = iArr[7];
        int i10 = iArr[8];
        int i11 = i4 + (i3 >> 26);
        int i12 = i6 + (i5 >> 26);
        int i13 = i9 + (i8 >> 26);
        int i14 = iArr[9] + (i10 >> 26);
        int i15 = (i5 & 67108863) + (i11 >> 25);
        int i16 = i7 + (i12 >> 25);
        int i17 = (i10 & 67108863) + (i13 >> 25);
        int i18 = ((i14 >> 25) * 38) + i2;
        int i19 = (i3 & 67108863) + (i18 >> 26);
        int i20 = (i8 & 67108863) + (i16 >> 26);
        iArr[0] = i18 & 67108863;
        iArr[1] = i19 & 67108863;
        iArr[2] = (i11 & 33554431) + (i19 >> 26);
        iArr[3] = i15 & 67108863;
        iArr[4] = (i12 & 33554431) + (i15 >> 26);
        iArr[5] = i16 & 67108863;
        iArr[6] = i20 & 67108863;
        iArr[7] = (i13 & 33554431) + (i20 >> 26);
        iArr[8] = i17 & 67108863;
        iArr[9] = (i14 & 33554431) + (i17 >> 26);
    }

    public static void d(int i2, int i3, int[] iArr, int[] iArr2) {
        for (int i4 = 0; i4 < 10; i4++) {
            int i5 = iArr2[i4];
            iArr2[i4] = i5 ^ ((iArr[i3 + i4] ^ i5) & i2);
        }
    }

    public static void e(int i2, int i3, int[] iArr, int[] iArr2) {
        for (int i4 = 0; i4 < 10; i4++) {
            iArr2[i3 + i4] = iArr[i2 + i4];
        }
    }

    public static void f(int i2, int[] iArr, int[] iArr2) {
        int i3 = 0 - i2;
        for (int i4 = 0; i4 < 10; i4++) {
            int i5 = iArr[i4];
            int i6 = iArr2[i4];
            int i7 = (i5 ^ i6) & i3;
            iArr[i4] = i5 ^ i7;
            iArr2[i4] = i6 ^ i7;
        }
    }

    public static void g(int i2, int i3, int[] iArr, int[] iArr2) {
        int i4 = iArr[i2];
        int i5 = iArr[i2 + 1];
        int i6 = iArr[i2 + 2];
        int i7 = iArr[i2 + 3];
        iArr2[i3] = i4 & 67108863;
        iArr2[i3 + 1] = ((i4 >>> 26) | (i5 << 6)) & 67108863;
        iArr2[i3 + 2] = ((i5 >>> 20) | (i6 << 12)) & 33554431;
        iArr2[i3 + 3] = 67108863 & ((i7 << 19) | (i6 >>> 13));
        iArr2[i3 + 4] = i7 >>> 7;
    }

    public static void h(byte[] bArr, int[] iArr, int i2, int i3) {
        int i4 = i(i2, bArr);
        int i5 = i(i2 + 4, bArr);
        int i6 = i(i2 + 8, bArr);
        int i7 = i(i2 + 12, bArr);
        iArr[i3] = i4 & 67108863;
        iArr[i3 + 1] = ((i4 >>> 26) | (i5 << 6)) & 67108863;
        iArr[i3 + 2] = ((i5 >>> 20) | (i6 << 12)) & 33554431;
        iArr[i3 + 3] = 67108863 & ((i7 << 19) | (i6 >>> 13));
        iArr[i3 + 4] = i7 >>> 7;
    }

    public static int i(int i2, byte[] bArr) {
        return (bArr[i2 + 3] << 24) | (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16);
    }

    public static void j(int i2, int i3, int[] iArr, int[] iArr2) {
        int i4 = iArr[i2];
        int i5 = iArr[i2 + 1];
        int i6 = iArr[i2 + 2];
        int i7 = iArr[i2 + 3];
        int i8 = iArr[i2 + 4];
        iArr2[i3] = (i5 << 26) | i4;
        iArr2[i3 + 1] = (i5 >>> 6) | (i6 << 20);
        iArr2[i3 + 2] = (i6 >>> 12) | (i7 << 13);
        iArr2[i3 + 3] = (i8 << 7) | (i7 >>> 19);
    }

    public static void k(byte[] bArr, int[] iArr, int i2, int i3) {
        int i4 = iArr[i2];
        int i5 = iArr[i2 + 1];
        int i6 = iArr[i2 + 2];
        int i7 = iArr[i2 + 3];
        int i8 = iArr[i2 + 4];
        l((i5 << 26) | i4, bArr, i3);
        l((i5 >>> 6) | (i6 << 20), bArr, i3 + 4);
        l((i6 >>> 12) | (i7 << 13), bArr, i3 + 8);
        l((i8 << 7) | (i7 >>> 19), bArr, i3 + 12);
    }

    public static void l(int i2, byte[] bArr, int i3) {
        bArr[i3] = (byte) i2;
        bArr[i3 + 1] = (byte) (i2 >>> 8);
        bArr[i3 + 2] = (byte) (i2 >>> 16);
        bArr[i3 + 3] = (byte) (i2 >>> 24);
    }

    public static void m(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[10];
        int[] iArr4 = new int[8];
        e(0, 0, iArr, iArr3);
        q(iArr3);
        j(0, 0, iArr3, iArr4);
        j(5, 4, iArr3, iArr4);
        d.f0(f89755a, iArr4, iArr4);
        g(0, 0, iArr4, iArr2);
        g(4, 5, iArr4, iArr2);
        iArr2[9] = iArr2[9] & 16777215;
    }

    public static int n(int[] iArr) {
        int i2 = 0;
        for (int i3 = 0; i3 < 10; i3++) {
            i2 |= iArr[i3];
        }
        return (((i2 >>> 1) | (i2 & 1)) - 1) >> 31;
    }

    public static void o(int[] iArr, int[] iArr2) {
        int i2 = iArr[0];
        int i3 = iArr[1];
        int i4 = iArr[2];
        int i5 = iArr[3];
        int i6 = iArr[4];
        int i7 = iArr[5];
        int i8 = iArr[6];
        int i9 = iArr[7];
        int i10 = iArr[8];
        long j2 = ((long) i4) * 121666;
        int i11 = ((int) j2) & 33554431;
        long j3 = j2 >> 25;
        long j4 = ((long) i6) * 121666;
        int i12 = ((int) j4) & 33554431;
        long j5 = ((long) i9) * 121666;
        long j6 = ((long) iArr[9]) * 121666;
        int i13 = ((int) j6) & 33554431;
        long j7 = (((long) i2) * 121666) + ((j6 >> 25) * 38);
        iArr2[0] = ((int) j7) & 67108863;
        long j8 = (((long) i7) * 121666) + (j4 >> 25);
        iArr2[5] = ((int) j8) & 67108863;
        long j9 = (((long) i3) * 121666) + (j7 >> 26);
        iArr2[1] = ((int) j9) & 67108863;
        long j10 = (((long) i5) * 121666) + j3;
        iArr2[3] = ((int) j10) & 67108863;
        long j11 = (((long) i8) * 121666) + (j8 >> 26);
        iArr2[6] = ((int) j11) & 67108863;
        long j12 = (((long) i10) * 121666) + (j5 >> 25);
        iArr2[8] = ((int) j12) & 67108863;
        iArr2[2] = ((int) (j9 >> 26)) + i11;
        iArr2[4] = i12 + ((int) (j10 >> 26));
        iArr2[7] = (((int) j5) & 33554431) + ((int) (j11 >> 26));
        iArr2[9] = i13 + ((int) (j12 >> 26));
    }

    public static void p(int[] iArr, int[] iArr2, int[] iArr3) {
        int i2 = iArr[0];
        int i3 = iArr2[0];
        int i4 = iArr[1];
        int i5 = iArr2[1];
        int i6 = iArr[2];
        int i7 = iArr2[2];
        int i8 = iArr[3];
        int i9 = iArr2[3];
        int i10 = iArr[4];
        int i11 = iArr2[4];
        int i12 = iArr[5];
        int i13 = iArr2[5];
        int i14 = iArr[6];
        int i15 = iArr2[6];
        int i16 = iArr[7];
        int i17 = iArr2[7];
        int i18 = iArr[8];
        int i19 = iArr2[8];
        int i20 = iArr[9];
        int i21 = iArr2[9];
        long j2 = i2;
        long j3 = i3;
        long j4 = j2 * j3;
        long j5 = i5;
        long j6 = j2 * j5;
        long j7 = i4;
        long j8 = (j7 * j3) + j6;
        long j9 = i7;
        long j10 = (j7 * j5) + (j2 * j9);
        long j11 = i6;
        long j12 = (j11 * j3) + j10;
        long j13 = ((j11 * j5) + (j7 * j9)) << 1;
        long j14 = i9;
        long j15 = j2 * j14;
        long j16 = i8;
        long jB = j4.b(j16, j3, j15, j13);
        long j17 = (j11 * j9) << 1;
        long j18 = i11;
        long j19 = i10;
        long jB2 = j4.b(j19, j3, (j16 * j5) + (j7 * j14) + (j2 * j18), j17);
        long j20 = ((j19 * j5) + ((j16 * j9) + ((j11 * j14) + (j7 * j18)))) << 1;
        long j21 = (j16 * j14) + (((j19 * j9) + (j11 * j18)) << 1);
        long j22 = (j19 * j14) + (j16 * j18);
        long j23 = (j19 * j18) << 1;
        long j24 = i12;
        long j25 = i13;
        long j26 = j24 * j25;
        long j27 = i15;
        long j28 = j24 * j27;
        long j29 = i14;
        long j30 = (j29 * j25) + j28;
        long j31 = i17;
        long j32 = (j29 * j27) + (j24 * j31);
        long j33 = i16;
        long j34 = i19;
        long j35 = j24 * j34;
        long j36 = i18;
        long jB3 = j4.b(j36, j25, j35, ((j33 * j27) + (j29 * j31)) << 1);
        long j37 = i21;
        long j38 = (j36 * j27) + (j29 * j34) + (j24 * j37);
        long j39 = i20;
        long jB4 = j4.b(j39, j25, j38, (j33 * j31) << 1);
        long j40 = j4 - (((j27 * j39) + ((j36 * j31) + ((j33 * j34) + (j29 * j37)))) * 76);
        long j41 = j8 - (((j36 * j34) + (((j31 * j39) + (j33 * j37)) << 1)) * 38);
        long j42 = j12 - (((j39 * j34) + (j36 * j37)) * 38);
        long j43 = jB - ((j37 * j39) * 76);
        long j44 = j20 - j26;
        long j45 = j21 - j30;
        long j46 = j22 - ((j33 * j25) + j32);
        long j47 = j23 - jB3;
        long j48 = i2 + i12;
        long j49 = i3 + i13;
        long j50 = j48 * j49;
        long j51 = i5 + i15;
        long j52 = j48 * j51;
        long j53 = i4 + i14;
        long j54 = (j53 * j49) + j52;
        long j55 = i7 + i17;
        long j56 = i6 + i16;
        long j57 = (j56 * j49) + (j53 * j51) + (j48 * j55);
        long j58 = ((j56 * j51) + (j53 * j55)) << 1;
        long j59 = i9 + i19;
        long j60 = i8 + i18;
        long jB5 = j4.b(j60, j49, j48 * j59, j58);
        long j61 = i11 + i21;
        long j62 = i10 + i20;
        long jB6 = j4.b(j62, j49, (j60 * j51) + (j53 * j59) + (j48 * j61), (j56 * j55) << 1);
        long j63 = ((j51 * j62) + ((j60 * j55) + ((j56 * j59) + (j53 * j61)))) << 1;
        long j64 = (j60 * j59) + (((j55 * j62) + (j56 * j61)) << 1);
        long j65 = (j62 * j59) + (j60 * j61);
        long j66 = (j61 * j62) << 1;
        long j67 = (jB5 - j43) + j47;
        int i22 = ((int) j67) & 67108863;
        long j68 = ((jB6 - jB2) - jB4) + (j67 >> 26);
        int i23 = ((int) j68) & 33554431;
        long j69 = ((((j68 >> 25) + j63) - j44) * 38) + j40;
        iArr3[0] = ((int) j69) & 67108863;
        long j70 = ((j64 - j45) * 38) + j41 + (j69 >> 26);
        iArr3[1] = ((int) j70) & 67108863;
        long j71 = ((j65 - j46) * 38) + j42 + (j70 >> 26);
        iArr3[2] = ((int) j71) & 33554431;
        long j72 = ((j66 - j47) * 38) + j43 + (j71 >> 25);
        iArr3[3] = ((int) j72) & 67108863;
        long jB7 = j4.b(jB4, 38L, jB2, j72 >> 26);
        iArr3[4] = ((int) jB7) & 33554431;
        long j73 = (j50 - j40) + j44 + (jB7 >> 25);
        iArr3[5] = ((int) j73) & 67108863;
        long j74 = (j54 - j41) + j45 + (j73 >> 26);
        iArr3[6] = ((int) j74) & 67108863;
        long j75 = (j57 - j42) + j46 + (j74 >> 26);
        iArr3[7] = ((int) j75) & 33554431;
        long j76 = (j75 >> 25) + ((long) i22);
        iArr3[8] = ((int) j76) & 67108863;
        iArr3[9] = i23 + ((int) (j76 >> 26));
    }

    public static void q(int[] iArr) {
        int i2 = (iArr[9] >>> 23) & 1;
        s(i2, iArr);
        s(-i2, iArr);
    }

    public static void r(int[] iArr) {
        iArr[0] = 1;
        for (int i2 = 1; i2 < 10; i2++) {
            iArr[i2] = 0;
        }
    }

    public static void s(int i2, int[] iArr) {
        int i3 = iArr[9];
        long j2 = ((long) (((i3 >> 24) + i2) * 19)) + ((long) iArr[0]);
        iArr[0] = ((int) j2) & 67108863;
        long j3 = (j2 >> 26) + ((long) iArr[1]);
        iArr[1] = ((int) j3) & 67108863;
        long j4 = (j3 >> 26) + ((long) iArr[2]);
        iArr[2] = ((int) j4) & 33554431;
        long j5 = (j4 >> 25) + ((long) iArr[3]);
        iArr[3] = ((int) j5) & 67108863;
        long j6 = (j5 >> 26) + ((long) iArr[4]);
        iArr[4] = ((int) j6) & 33554431;
        long j7 = (j6 >> 25) + ((long) iArr[5]);
        iArr[5] = ((int) j7) & 67108863;
        long j8 = (j7 >> 26) + ((long) iArr[6]);
        iArr[6] = ((int) j8) & 67108863;
        long j9 = (j8 >> 26) + ((long) iArr[7]);
        iArr[7] = 33554431 & ((int) j9);
        long j10 = (j9 >> 25) + ((long) iArr[8]);
        iArr[8] = 67108863 & ((int) j10);
        iArr[9] = (16777215 & i3) + ((int) (j10 >> 26));
    }

    public static void t(int i2, int[] iArr, int[] iArr2) {
        u(iArr, iArr2);
        while (true) {
            i2--;
            if (i2 <= 0) {
                return;
            } else {
                u(iArr2, iArr2);
            }
        }
    }

    public static void u(int[] iArr, int[] iArr2) {
        int i2 = iArr[0];
        int i3 = iArr[1];
        int i4 = iArr[2];
        int i5 = iArr[3];
        int i6 = iArr[4];
        int i7 = iArr[5];
        int i8 = iArr[6];
        int i9 = iArr[7];
        int i10 = iArr[8];
        int i11 = iArr[9];
        long j2 = i2;
        long j3 = j2 * j2;
        long j4 = i3 * 2;
        long j5 = j2 * j4;
        long j6 = i4 * 2;
        long j7 = j2 * j6;
        long j8 = i3;
        long j9 = (j8 * j8) + j7;
        long j10 = i5 * 2;
        long j11 = (j2 * j10) + (j4 * j6);
        long j12 = i6 * 2;
        long j13 = (j8 * j10) + (j2 * j12) + (((long) i4) * j6);
        long j14 = (j6 * j10) + (j4 * j12);
        long j15 = j6 * j12;
        long j16 = i5;
        long j17 = (j16 * j16) + j15;
        long j18 = j16 * j12;
        long j19 = i7;
        long j20 = j19 * j19;
        long j21 = i8 * 2;
        long j22 = j19 * j21;
        long j23 = i9 * 2;
        long j24 = j19 * j23;
        long j25 = i8;
        long j26 = (j25 * j25) + j24;
        long j27 = j21 * j23;
        long j28 = i10 * 2;
        long j29 = i11 * 2;
        long j30 = (j25 * j28) + (j19 * j29) + (((long) i9) * j23);
        long j31 = (j23 * j28) + (j21 * j29);
        long j32 = j23 * j29;
        long j33 = i10;
        long j34 = j3 - (j31 * 38);
        long j35 = j5 - (((j33 * j33) + j32) * 38);
        long j36 = j9 - ((j33 * j29) * 38);
        long j37 = j11 - ((((long) i11) * j29) * 38);
        long j38 = j14 - j20;
        long j39 = j17 - j22;
        long j40 = j18 - j26;
        long j41 = (((long) i6) * j12) - ((j19 * j28) + j27);
        int i12 = i3 + i8;
        int i13 = i4 + i9;
        int i14 = i5 + i10;
        int i15 = i6 + i11;
        long j42 = i2 + i7;
        long j43 = i12 * 2;
        long j44 = j42 * j43;
        long j45 = i13 * 2;
        long j46 = i12;
        long j47 = (j46 * j46) + (j42 * j45);
        long j48 = i14 * 2;
        long j49 = i15 * 2;
        long j50 = i14;
        long j51 = ((long) i15) * j49;
        long j52 = (((j42 * j48) + (j43 * j45)) - j37) + j41;
        int i16 = ((int) j52) & 67108863;
        long j53 = ((((j46 * j48) + ((j42 * j49) + (((long) i13) * j45))) - j13) - j30) + (j52 >> 26);
        int i17 = ((int) j53) & 33554431;
        long j54 = ((((j53 >> 25) + ((j48 * j45) + (j43 * j49))) - j38) * 38) + j34;
        iArr2[0] = ((int) j54) & 67108863;
        long j55 = ((((j50 * j50) + (j45 * j49)) - j39) * 38) + j35 + (j54 >> 26);
        iArr2[1] = ((int) j55) & 67108863;
        long j56 = (((j50 * j49) - j40) * 38) + j36 + (j55 >> 26);
        iArr2[2] = ((int) j56) & 33554431;
        long j57 = ((j51 - j41) * 38) + j37 + (j56 >> 25);
        iArr2[3] = ((int) j57) & 67108863;
        long jB = j4.b(j30, 38L, j13, j57 >> 26);
        iArr2[4] = ((int) jB) & 33554431;
        long j58 = ((j42 * j42) - j34) + j38 + (jB >> 25);
        iArr2[5] = ((int) j58) & 67108863;
        long j59 = (j44 - j35) + j39 + (j58 >> 26);
        iArr2[6] = ((int) j59) & 67108863;
        long j60 = (j47 - j36) + j40 + (j59 >> 26);
        iArr2[7] = ((int) j60) & 33554431;
        long j61 = (j60 >> 25) + ((long) i16);
        iArr2[8] = ((int) j61) & 67108863;
        iArr2[9] = i17 + ((int) (j61 >> 26));
    }

    public static void v(int[] iArr, int[] iArr2, int[] iArr3) {
        for (int i2 = 0; i2 < 10; i2++) {
            iArr3[i2] = iArr[i2] - iArr2[i2];
        }
    }

    public static void w(int[] iArr) {
        for (int i2 = 0; i2 < 10; i2++) {
            iArr[i2] = 0;
        }
    }
}
