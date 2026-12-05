package org.bouncycastle.math.ec.custom.sec;

import in.swiggy.android.dagger.j4;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f89593a = {-1, -1, -1, -3};
    public static final int[] b = {1, 0, 0, 4, -2, -1, 3, -4};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f89594c = {-1, -1, -1, -5, 1, 0, -4, 3};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f89595d = {-21389, -2, -1, -1, -1};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f89596e = {457489321, 42778, 1, 0, 0, -42778, -3, -1, -1, -1};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f89597f = {-457489321, -42779, -2, -1, -1, 42777, 2};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f89598g = {-1, -1, -2, -1, -1, -1};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f89599h = {1, 0, 2, 0, 1, 0, -2, -1, -3, -1, -1, -1};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f89600i = {-1, -1, -3, -1, -2, -1, 1, 0, 2};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int[] f89601j = {1, 0, 0, -1, -1, -1, -1};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f89602k = {1, 0, 0, -2, -1, -1, 0, 2, 0, 0, -2, -1, -1, -1};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f89603l = {-1, -1, -1, 1, 0, 0, -1, -3, -1, -1, 1};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f89604m = {-1, -1, -1, 0, 0, 0, 1, -1};
    public static final int[] n = {1, 0, 0, -2, -1, -1, -2, 1, -2, 1, -2, 1, 1, -2, 2, -2};
    public static final int[] o = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 511};
    public static final long[] p = {2791191049453778211L, 2791191049453778402L, 6};

    public static void A(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[8];
        n(jArr, jArr2, jArr4);
        L(jArr4, jArr3);
    }

    public static void B(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArr4 = new int[10];
        in.swiggy.android.feature.fingerprint.e.d0(iArr, iArr2, iArr4);
        M(iArr4, iArr3);
    }

    public static void C(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[8];
        o(jArr, jArr2, jArr4);
        N(jArr4, jArr3);
    }

    public static void D(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArr4 = new int[12];
        in.swiggy.android.nux.fragments.b.Y(iArr, iArr2, iArr4);
        O(iArr4, iArr3);
    }

    public static void E(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[8];
        p(jArr, jArr2, jArr4);
        P(jArr4, jArr3);
    }

    public static void F(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArr4 = new int[14];
        in.swiggy.android.feature.home.bookinghud.f.H(iArr, iArr2, iArr4);
        Q(iArr4, iArr3);
    }

    public static void G(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[14];
        q(jArr, jArr2, jArr4);
        R(jArr4, jArr3);
    }

    public static void H(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArr4 = new int[16];
        in.swiggy.android.nux.loginlimit.h.O(iArr, iArr2, iArr4);
        S(iArr4, iArr3);
    }

    public static void I(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArr4 = new int[33];
        in.swiggy.android.nux.loginlimit.h.O(iArr, iArr2, iArr4);
        long j2 = ((long) iArr2[8]) & 4294967295L;
        long j3 = ((long) iArr2[9]) & 4294967295L;
        long j4 = ((long) iArr2[10]) & 4294967295L;
        long j5 = ((long) iArr2[11]) & 4294967295L;
        long j6 = ((long) iArr2[12]) & 4294967295L;
        long j7 = ((long) iArr2[13]) & 4294967295L;
        long j8 = ((long) iArr2[14]) & 4294967295L;
        long j9 = ((long) iArr2[15]) & 4294967295L;
        long j10 = ((long) iArr[8]) & 4294967295L;
        long j11 = j10 * j2;
        iArr4[16] = (int) j11;
        int i2 = 32;
        long j12 = (j10 * j3) + (j11 >>> 32);
        iArr4[17] = (int) j12;
        long j13 = (j10 * j4) + (j12 >>> 32);
        iArr4[18] = (int) j13;
        long j14 = (j10 * j5) + (j13 >>> 32);
        iArr4[19] = (int) j14;
        long j15 = (j10 * j6) + (j14 >>> 32);
        iArr4[20] = (int) j15;
        long j16 = (j10 * j7) + (j15 >>> 32);
        iArr4[21] = (int) j16;
        long j17 = (j10 * j8) + (j16 >>> 32);
        iArr4[22] = (int) j17;
        long j18 = (j10 * j9) + (j17 >>> 32);
        iArr4[23] = (int) j18;
        iArr4[24] = (int) (j18 >>> 32);
        int i3 = 16;
        int i4 = 1;
        while (i4 < 8) {
            int i5 = i3 + 1;
            int i6 = i4;
            long j19 = j6;
            int i7 = i2;
            long j20 = ((long) iArr[8 + i4]) & 4294967295L;
            long j21 = j7;
            long j22 = (j20 * j2) + (((long) iArr4[i5]) & 4294967295L);
            iArr4[i5] = (int) j22;
            int i8 = i3 + 2;
            long j23 = (j20 * j3) + (((long) iArr4[i8]) & 4294967295L) + (j22 >>> i7);
            iArr4[i8] = (int) j23;
            int i9 = i3 + 3;
            long j24 = (j20 * j4) + (((long) iArr4[i9]) & 4294967295L) + (j23 >>> i7);
            iArr4[i9] = (int) j24;
            int i10 = i3 + 4;
            long j25 = (j20 * j5) + (((long) iArr4[i10]) & 4294967295L) + (j24 >>> i7);
            iArr4[i10] = (int) j25;
            int i11 = i3 + 5;
            long j26 = (j20 * j19) + (((long) iArr4[i11]) & 4294967295L) + (j25 >>> i7);
            iArr4[i11] = (int) j26;
            int i12 = i3 + 6;
            long j27 = (j20 * j21) + (((long) iArr4[i12]) & 4294967295L) + (j26 >>> i7);
            iArr4[i12] = (int) j27;
            int i13 = i3 + 7;
            long j28 = (j20 * j8) + (((long) iArr4[i13]) & 4294967295L) + (j27 >>> i7);
            iArr4[i13] = (int) j28;
            int i14 = i3 + 8;
            long j29 = (j20 * j9) + (((long) iArr4[i14]) & 4294967295L) + (j28 >>> i7);
            iArr4[i14] = (int) j29;
            iArr4[i3 + 9] = (int) (j29 >>> i7);
            i4 = i6 + 1;
            i3 = i5;
            i2 = i7;
            j6 = j19;
            j4 = j4;
            j7 = j21;
        }
        int i15 = i2;
        int iL = in.swiggy.android.nux.loginlimit.h.l(iArr4, iArr4);
        int i16 = 0;
        int iK = in.swiggy.android.nux.loginlimit.h.k(24, iArr4, 16, iArr4, in.swiggy.android.nux.loginlimit.h.k(0, iArr4, 8, iArr4, 0) + iL) + iL;
        int[] iArr5 = new int[8];
        int[] iArr6 = new int[8];
        boolean z = in.swiggy.android.nux.loginlimit.h.t(iArr, iArr, iArr5) != in.swiggy.android.nux.loginlimit.h.t(iArr2, iArr2, iArr6);
        int[] iArr7 = new int[16];
        in.swiggy.android.nux.loginlimit.h.O(iArr5, iArr6, iArr7);
        in.swiggy.android.orderdetails.utils.b.k(i15, iK + (z ? in.swiggy.android.orderdetails.utils.b.i(16, 8, iArr7, iArr4) : in.swiggy.android.orderdetails.utils.b.f0(16, 8, iArr7, iArr4)), 24, iArr4);
        int i17 = iArr[16];
        int i18 = iArr2[16];
        long j30 = ((long) i17) & 4294967295L;
        long j31 = ((long) i18) & 4294967295L;
        long j32 = 0;
        while (true) {
            long j33 = j30;
            int i19 = 16 + i16;
            long j34 = ((((long) iArr[i16]) & 4294967295L) * j31) + (j33 * (((long) iArr2[i16]) & 4294967295L)) + (((long) iArr4[i19]) & 4294967295L) + j32;
            iArr4[i19] = (int) j34;
            long j35 = j34 >>> 32;
            i16++;
            if (i16 >= 16) {
                iArr4[32] = (i17 * i18) + ((int) j35);
                T(iArr4, iArr3);
                return;
            } else {
                j32 = j35;
                j30 = j33;
            }
        }
    }

    public static void J(int[] iArr, int[] iArr2, int[] iArr3) {
        if ((in.swiggy.android.feature.fingerprint.e.e0(iArr, iArr2, iArr3) != 0 || (iArr3[9] == -1 && in.swiggy.android.orderdetails.utils.b.A(10, iArr3, f89596e))) && in.swiggy.android.orderdetails.utils.b.j(7, f89597f, iArr3) != 0) {
            in.swiggy.android.orderdetails.utils.b.D(10, 7, iArr3);
        }
    }

    public static void K(int[] iArr, int[] iArr2) {
        long j2 = ((long) iArr[0]) & 4294967295L;
        long j3 = ((long) iArr[1]) & 4294967295L;
        long j4 = ((long) iArr[2]) & 4294967295L;
        long j5 = ((long) iArr[3]) & 4294967295L;
        long j6 = ((long) iArr[4]) & 4294967295L;
        long j7 = ((long) iArr[5]) & 4294967295L;
        long j8 = ((long) iArr[6]) & 4294967295L;
        long j9 = ((long) iArr[7]) & 4294967295L;
        long j10 = j5 + j9;
        long j11 = j8 + (j9 << 1);
        long j12 = j7 + (j11 << 1);
        long j13 = j3 + j12;
        long j14 = j6 + (j12 << 1);
        long j15 = j2 + j14;
        iArr2[0] = (int) j15;
        long j16 = j13 + (j15 >>> 32);
        iArr2[1] = (int) j16;
        long j17 = j4 + j11 + (j16 >>> 32);
        iArr2[2] = (int) j17;
        long j18 = j10 + (j14 << 1) + (j17 >>> 32);
        iArr2[3] = (int) j18;
        V((int) (j18 >>> 32), iArr2);
    }

    public static void L(long[] jArr, long[] jArr2) {
        long j2 = jArr[0];
        long j3 = jArr[1];
        long j4 = jArr[2];
        long j5 = jArr[3];
        long j6 = jArr[4];
        long j7 = j5 ^ (j6 >>> 59);
        long j8 = j2 ^ ((j7 << 61) ^ (j7 << 63));
        long j9 = (j3 ^ ((j6 << 61) ^ (j6 << 63))) ^ ((((j7 >>> 3) ^ (j7 >>> 1)) ^ j7) ^ (j7 << 5));
        long j10 = (j4 ^ ((((j6 >>> 3) ^ (j6 >>> 1)) ^ j6) ^ (j6 << 5))) ^ (j7 >>> 59);
        long j11 = j10 >>> 3;
        jArr2[0] = (((j8 ^ j11) ^ (j11 << 2)) ^ (j11 << 3)) ^ (j11 << 8);
        jArr2[1] = (j10 >>> 59) ^ j9;
        jArr2[2] = 7 & j10;
    }

    public static void M(int[] iArr, int[] iArr2) {
        long j2 = ((long) iArr[5]) & 4294967295L;
        long j3 = (21389 * j2) + (((long) iArr[0]) & 4294967295L);
        int i2 = (int) j3;
        iArr2[0] = i2;
        long j4 = ((long) iArr[6]) & 4294967295L;
        long j5 = (21389 * j4) + j2 + (((long) iArr[1]) & 4294967295L) + (j3 >>> 32);
        int i3 = (int) j5;
        iArr2[1] = i3;
        long j6 = ((long) iArr[7]) & 4294967295L;
        long j7 = (21389 * j6) + j4 + (((long) iArr[2]) & 4294967295L) + (j5 >>> 32);
        int i4 = (int) j7;
        iArr2[2] = i4;
        long j8 = ((long) iArr[8]) & 4294967295L;
        long j9 = (21389 * j8) + j6 + (((long) iArr[3]) & 4294967295L) + (j7 >>> 32);
        int i5 = (int) j9;
        iArr2[3] = i5;
        long j10 = ((long) iArr[9]) & 4294967295L;
        long j11 = (21389 * j10) + j8 + (((long) iArr[4]) & 4294967295L) + (j9 >>> 32);
        iArr2[4] = (int) j11;
        long j12 = (j11 >>> 32) + j10;
        long j13 = j12 & 4294967295L;
        long j14 = (21389 * j13) + (((long) i2) & 4294967295L);
        iArr2[0] = (int) j14;
        long j15 = j12 >>> 32;
        long j16 = (21389 * j15) + j13 + (((long) i3) & 4294967295L) + (j14 >>> 32);
        iArr2[1] = (int) j16;
        long j17 = j15 + (((long) i4) & 4294967295L) + (j16 >>> 32);
        iArr2[2] = (int) j17;
        long j18 = (j17 >>> 32) + (((long) i5) & 4294967295L);
        iArr2[3] = (int) j18;
        if (((j18 >>> 32) == 0 ? 0 : in.swiggy.android.orderdetails.utils.b.E(5, 4, iArr2)) != 0 || (iArr2[4] == -1 && in.swiggy.android.feature.fingerprint.e.S(iArr2, f89595d))) {
            in.swiggy.android.orderdetails.utils.b.g(5, 21389, iArr2);
        }
    }

    public static void N(long[] jArr, long[] jArr2) {
        long j2 = jArr[0];
        long j3 = jArr[1];
        long j4 = jArr[2];
        long j5 = jArr[3];
        long j6 = jArr[4];
        long j7 = jArr[5];
        long j8 = jArr[6];
        long j9 = j6 ^ (j8 >>> 50);
        long j10 = (j5 ^ ((j8 >>> 1) ^ (j8 << 14))) ^ (j7 >>> 50);
        long j11 = j2 ^ (j9 << 63);
        long j12 = (j3 ^ (j7 << 63)) ^ ((j9 >>> 1) ^ (j9 << 14));
        long j13 = ((j4 ^ (j8 << 63)) ^ ((j7 >>> 1) ^ (j7 << 14))) ^ (j9 >>> 50);
        long j14 = j10 >>> 1;
        jArr2[0] = (j11 ^ j14) ^ (j14 << 15);
        jArr2[1] = (j10 >>> 50) ^ j12;
        jArr2[2] = j13;
        jArr2[3] = 1 & j10;
    }

    public static void O(int[] iArr, int[] iArr2) {
        long j2 = ((long) iArr[6]) & 4294967295L;
        long j3 = ((long) iArr[7]) & 4294967295L;
        long j4 = ((long) iArr[8]) & 4294967295L;
        long j5 = ((long) iArr[9]) & 4294967295L;
        long j6 = (((long) iArr[10]) & 4294967295L) + j2;
        long j7 = (((long) iArr[11]) & 4294967295L) + j3;
        long j8 = (((long) iArr[0]) & 4294967295L) + j6;
        int i2 = (int) j8;
        long j9 = (((long) iArr[1]) & 4294967295L) + j7 + (j8 >> 32);
        int i3 = (int) j9;
        iArr2[1] = i3;
        long j10 = j6 + j4;
        long j11 = j7 + j5;
        long j12 = (((long) iArr[2]) & 4294967295L) + j10 + (j9 >> 32);
        long j13 = j12 & 4294967295L;
        long j14 = (((long) iArr[3]) & 4294967295L) + j11 + (j12 >> 32);
        iArr2[3] = (int) j14;
        long j15 = (((long) iArr[4]) & 4294967295L) + (j10 - j2) + (j14 >> 32);
        iArr2[4] = (int) j15;
        long j16 = (((long) iArr[5]) & 4294967295L) + (j11 - j3) + (j15 >> 32);
        iArr2[5] = (int) j16;
        long j17 = j16 >> 32;
        long j18 = j13 + j17;
        long j19 = j17 + (((long) i2) & 4294967295L);
        iArr2[0] = (int) j19;
        long j20 = j19 >> 32;
        if (j20 != 0) {
            long j21 = j20 + (((long) i3) & 4294967295L);
            iArr2[1] = (int) j21;
            j18 += j21 >> 32;
        }
        iArr2[2] = (int) j18;
        if (((j18 >> 32) == 0 || in.swiggy.android.orderdetails.utils.b.D(6, 3, iArr2) == 0) && !(iArr2[5] == -1 && in.swiggy.android.nux.fragments.b.Q(iArr2, f89598g))) {
            return;
        }
        h(iArr2);
    }

    public static void P(long[] jArr, long[] jArr2) {
        long j2 = jArr[0];
        long j3 = jArr[1];
        long j4 = jArr[2];
        long j5 = jArr[3];
        long j6 = jArr[4];
        long j7 = jArr[5];
        long j8 = jArr[6];
        long j9 = jArr[7];
        long j10 = j8 ^ (j9 >>> 17);
        long j11 = (j7 ^ (j9 << 47)) ^ (j10 >>> 17);
        long j12 = ((j6 ^ (j9 >>> 47)) ^ (j10 << 47)) ^ (j11 >>> 17);
        long j13 = j2 ^ (j12 << 17);
        long j14 = (j3 ^ (j11 << 17)) ^ (j12 >>> 47);
        long j15 = ((j4 ^ (j10 << 17)) ^ (j11 >>> 47)) ^ (j12 << 47);
        long j16 = (((j5 ^ (j9 << 17)) ^ (j10 >>> 47)) ^ (j11 << 47)) ^ (j12 >>> 17);
        long j17 = j16 >>> 47;
        jArr2[0] = j13 ^ j17;
        jArr2[1] = j14;
        jArr2[2] = (j17 << 30) ^ j15;
        jArr2[3] = 140737488355327L & j16;
    }

    public static void Q(int[] iArr, int[] iArr2) {
        long j2 = ((long) iArr[10]) & 4294967295L;
        long j3 = ((long) iArr[11]) & 4294967295L;
        long j4 = ((long) iArr[12]) & 4294967295L;
        long j5 = ((long) iArr[13]) & 4294967295L;
        long j6 = ((((long) iArr[7]) & 4294967295L) + j3) - 1;
        long j7 = (((long) iArr[8]) & 4294967295L) + j4;
        long j8 = (((long) iArr[9]) & 4294967295L) + j5;
        long j9 = (((long) iArr[0]) & 4294967295L) - j6;
        long j10 = j9 & 4294967295L;
        long j11 = ((((long) iArr[1]) & 4294967295L) - j7) + (j9 >> 32);
        int i2 = (int) j11;
        iArr2[1] = i2;
        long j12 = ((((long) iArr[2]) & 4294967295L) - j8) + (j11 >> 32);
        int i3 = (int) j12;
        iArr2[2] = i3;
        long j13 = (((((long) iArr[3]) & 4294967295L) + j6) - j2) + (j12 >> 32);
        long j14 = j13 & 4294967295L;
        long j15 = (((((long) iArr[4]) & 4294967295L) + j7) - j3) + (j13 >> 32);
        iArr2[4] = (int) j15;
        long j16 = (((((long) iArr[5]) & 4294967295L) + j8) - j4) + (j15 >> 32);
        iArr2[5] = (int) j16;
        long j17 = (((((long) iArr[6]) & 4294967295L) + j2) - j5) + (j16 >> 32);
        iArr2[6] = (int) j17;
        long j18 = (j17 >> 32) + 1;
        long j19 = j14 + j18;
        long j20 = j10 - j18;
        iArr2[0] = (int) j20;
        long j21 = j20 >> 32;
        if (j21 != 0) {
            long j22 = j21 + (((long) i2) & 4294967295L);
            iArr2[1] = (int) j22;
            long j23 = (j22 >> 32) + (((long) i3) & 4294967295L);
            iArr2[2] = (int) j23;
            j19 += j23 >> 32;
        }
        iArr2[3] = (int) j19;
        if (((j19 >> 32) == 0 || in.swiggy.android.orderdetails.utils.b.D(7, 4, iArr2) == 0) && !(iArr2[6] == -1 && in.swiggy.android.feature.home.bookinghud.f.A(iArr2, f89601j))) {
            return;
        }
        i(iArr2);
    }

    public static void R(long[] jArr, long[] jArr2) {
        long j2 = jArr[0];
        long j3 = jArr[1];
        long j4 = jArr[2];
        long j5 = jArr[3];
        long j6 = jArr[4];
        long j7 = jArr[5];
        long j8 = jArr[6];
        long j9 = jArr[7];
        long j10 = jArr[12];
        long j11 = j7 ^ (j10 << 39);
        long j12 = j8 ^ ((j10 >>> 25) ^ (j10 << 62));
        long j13 = j9 ^ (j10 >>> 2);
        long j14 = jArr[11];
        long j15 = j6 ^ (j14 << 39);
        long j16 = j11 ^ ((j14 >>> 25) ^ (j14 << 62));
        long j17 = j12 ^ (j14 >>> 2);
        long j18 = jArr[10];
        long j19 = j5 ^ (j18 << 39);
        long j20 = j15 ^ ((j18 >>> 25) ^ (j18 << 62));
        long j21 = j16 ^ (j18 >>> 2);
        long j22 = jArr[9];
        long j23 = j4 ^ (j22 << 39);
        long j24 = j19 ^ ((j22 >>> 25) ^ (j22 << 62));
        long j25 = j20 ^ (j22 >>> 2);
        long j26 = jArr[8];
        long j27 = j2 ^ (j13 << 39);
        long j28 = (j3 ^ (j26 << 39)) ^ ((j13 >>> 25) ^ (j13 << 62));
        long j29 = (j23 ^ ((j26 >>> 25) ^ (j26 << 62))) ^ (j13 >>> 2);
        long j30 = j17 >>> 25;
        jArr2[0] = j27 ^ j30;
        jArr2[1] = (j30 << 23) ^ j28;
        jArr2[2] = j29;
        jArr2[3] = j24 ^ (j26 >>> 2);
        jArr2[4] = j25;
        jArr2[5] = j21;
        jArr2[6] = j17 & 33554431;
    }

    public static void S(int[] iArr, int[] iArr2) {
        long j2 = ((long) iArr[8]) & 4294967295L;
        long j3 = ((long) iArr[9]) & 4294967295L;
        long j4 = ((long) iArr[10]) & 4294967295L;
        long j5 = ((long) iArr[11]) & 4294967295L;
        long j6 = ((long) iArr[12]) & 4294967295L;
        long j7 = ((long) iArr[13]) & 4294967295L;
        long j8 = ((long) iArr[14]) & 4294967295L;
        long j9 = ((long) iArr[15]) & 4294967295L;
        long j10 = j2 - 6;
        long j11 = j10 + j3;
        long j12 = j3 + j4;
        long j13 = (j4 + j5) - j9;
        long j14 = j5 + j6;
        long j15 = j6 + j7;
        long j16 = j7 + j8;
        long j17 = j8 + j9;
        long j18 = j16 - j11;
        long j19 = ((((long) iArr[0]) & 4294967295L) - j14) - j18;
        iArr2[0] = (int) j19;
        long j20 = ((((((long) iArr[1]) & 4294967295L) + j12) - j15) - j17) + (j19 >> 32);
        iArr2[1] = (int) j20;
        long j21 = (((((long) iArr[2]) & 4294967295L) + j13) - j16) + (j20 >> 32);
        iArr2[2] = (int) j21;
        long j22 = ((((((long) iArr[3]) & 4294967295L) + (j14 << 1)) + j18) - j17) + (j21 >> 32);
        iArr2[3] = (int) j22;
        long j23 = ((((((long) iArr[4]) & 4294967295L) + (j15 << 1)) + j8) - j12) + (j22 >> 32);
        iArr2[4] = (int) j23;
        long j24 = (((((long) iArr[5]) & 4294967295L) + (j16 << 1)) - j13) + (j23 >> 32);
        iArr2[5] = (int) j24;
        long j25 = (((long) iArr[6]) & 4294967295L) + (j17 << 1) + j18 + (j24 >> 32);
        iArr2[6] = (int) j25;
        long j26 = (((((((long) iArr[7]) & 4294967295L) + (j9 << 1)) + j10) - j13) - j15) + (j25 >> 32);
        iArr2[7] = (int) j26;
        Z((int) ((j26 >> 32) + 6), iArr2);
    }

    public static void T(int[] iArr, int[] iArr2) {
        int i2 = iArr[32];
        int i3 = i2;
        int i4 = 16;
        while (true) {
            int i5 = i4 - 1;
            if (i5 < 0) {
                break;
            }
            int i6 = iArr[i4 + 15];
            iArr2[i5] = (i3 << (-9)) | (i6 >>> 9);
            i3 = i6;
            i4 = i5;
        }
        int iJ = in.swiggy.android.orderdetails.utils.b.j(16, iArr, iArr2) + ((i3 << (-9)) >>> 23) + (i2 >>> 9);
        if (iJ > 511 || (iJ == 511 && in.swiggy.android.orderdetails.utils.b.q(16, iArr2, o))) {
            iJ = (in.swiggy.android.orderdetails.utils.b.C(iArr2) + iJ) & 511;
        }
        iArr2[16] = iJ;
    }

    public static void U(int[] iArr) {
        int i2 = iArr[16];
        int iL = in.swiggy.android.orderdetails.utils.b.l(16, i2 >>> 9, iArr) + (i2 & 511);
        if (iL > 511 || (iL == 511 && in.swiggy.android.orderdetails.utils.b.q(16, iArr, o))) {
            iL = (in.swiggy.android.orderdetails.utils.b.C(iArr) + iL) & 511;
        }
        iArr[16] = iL;
    }

    public static void V(int i2, int[] iArr) {
        while (i2 != 0) {
            long j2 = ((long) i2) & 4294967295L;
            long j3 = (((long) iArr[0]) & 4294967295L) + j2;
            iArr[0] = (int) j3;
            long j4 = j3 >> 32;
            if (j4 != 0) {
                long j5 = j4 + (((long) iArr[1]) & 4294967295L);
                iArr[1] = (int) j5;
                long j6 = (j5 >> 32) + (((long) iArr[2]) & 4294967295L);
                iArr[2] = (int) j6;
                j4 = j6 >> 32;
            }
            long j7 = (4294967295L & ((long) iArr[3])) + (j2 << 1) + j4;
            iArr[3] = (int) j7;
            i2 = (int) (j7 >> 32);
        }
        if ((iArr[3] >>> 1) < 2147483646 || !in.swiggy.android.notificationkit.processors.b.r(iArr, f89593a)) {
            return;
        }
        g(iArr);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003c  */
    public static void W(int i2, int[] iArr) {
        if (i2 == 0) {
            if (iArr[4] == -1) {
                return;
            } else {
                return;
            }
        }
        long j2 = ((long) i2) & 4294967295L;
        long j3 = (21389 * j2) + (((long) iArr[0]) & 4294967295L);
        iArr[0] = (int) j3;
        long j4 = j2 + (((long) iArr[1]) & 4294967295L) + (j3 >>> 32);
        iArr[1] = (int) j4;
        long j5 = (j4 >>> 32) + (4294967295L & ((long) iArr[2]));
        iArr[2] = (int) j5;
        if (((j5 >>> 32) != 0 ? in.swiggy.android.orderdetails.utils.b.E(5, 3, iArr) : 0) == 0) {
            if (iArr[4] == -1 || !in.swiggy.android.feature.fingerprint.e.S(iArr, f89595d)) {
                return;
            }
        }
        in.swiggy.android.orderdetails.utils.b.g(5, 21389, iArr);
    }

    public static void X(int i2, int[] iArr) {
        long j2;
        if (i2 != 0) {
            long j3 = ((long) i2) & 4294967295L;
            long j4 = (((long) iArr[0]) & 4294967295L) + j3;
            iArr[0] = (int) j4;
            long j5 = j4 >> 32;
            if (j5 != 0) {
                long j6 = j5 + (((long) iArr[1]) & 4294967295L);
                iArr[1] = (int) j6;
                j5 = j6 >> 32;
            }
            long j7 = (4294967295L & ((long) iArr[2])) + j3 + j5;
            iArr[2] = (int) j7;
            j2 = j7 >> 32;
        } else {
            j2 = 0;
        }
        if ((j2 == 0 || in.swiggy.android.orderdetails.utils.b.D(6, 3, iArr) == 0) && !(iArr[5] == -1 && in.swiggy.android.nux.fragments.b.Q(iArr, f89598g))) {
            return;
        }
        h(iArr);
    }

    public static void Y(int i2, int[] iArr) {
        long j2;
        if (i2 != 0) {
            long j3 = ((long) i2) & 4294967295L;
            long j4 = (((long) iArr[0]) & 4294967295L) - j3;
            iArr[0] = (int) j4;
            long j5 = j4 >> 32;
            if (j5 != 0) {
                long j6 = j5 + (((long) iArr[1]) & 4294967295L);
                iArr[1] = (int) j6;
                long j7 = (j6 >> 32) + (((long) iArr[2]) & 4294967295L);
                iArr[2] = (int) j7;
                j5 = j7 >> 32;
            }
            long j8 = (4294967295L & ((long) iArr[3])) + j3 + j5;
            iArr[3] = (int) j8;
            j2 = j8 >> 32;
        } else {
            j2 = 0;
        }
        if ((j2 == 0 || in.swiggy.android.orderdetails.utils.b.D(7, 4, iArr) == 0) && !(iArr[6] == -1 && in.swiggy.android.feature.home.bookinghud.f.A(iArr, f89601j))) {
            return;
        }
        i(iArr);
    }

    public static void Z(int i2, int[] iArr) {
        long j2;
        if (i2 != 0) {
            long j3 = ((long) i2) & 4294967295L;
            long j4 = (((long) iArr[0]) & 4294967295L) + j3;
            iArr[0] = (int) j4;
            long j5 = j4 >> 32;
            if (j5 != 0) {
                long j6 = j5 + (((long) iArr[1]) & 4294967295L);
                iArr[1] = (int) j6;
                long j7 = (j6 >> 32) + (((long) iArr[2]) & 4294967295L);
                iArr[2] = (int) j7;
                j5 = j7 >> 32;
            }
            long j8 = ((((long) iArr[3]) & 4294967295L) - j3) + j5;
            iArr[3] = (int) j8;
            long j9 = j8 >> 32;
            if (j9 != 0) {
                long j10 = j9 + (((long) iArr[4]) & 4294967295L);
                iArr[4] = (int) j10;
                long j11 = (j10 >> 32) + (((long) iArr[5]) & 4294967295L);
                iArr[5] = (int) j11;
                j9 = j11 >> 32;
            }
            long j12 = ((((long) iArr[6]) & 4294967295L) - j3) + j9;
            iArr[6] = (int) j12;
            long j13 = (4294967295L & ((long) iArr[7])) + j3 + (j12 >> 32);
            iArr[7] = (int) j13;
            j2 = j13 >> 32;
        } else {
            j2 = 0;
        }
        if (j2 != 0 || (iArr[7] == -1 && in.swiggy.android.nux.loginlimit.h.G(iArr, f89604m))) {
            j(iArr);
        }
    }

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        long j2 = (((long) iArr[0]) & 4294967295L) + (((long) iArr2[0]) & 4294967295L);
        iArr3[0] = (int) j2;
        long j3 = (((long) iArr[1]) & 4294967295L) + (((long) iArr2[1]) & 4294967295L) + (j2 >>> 32);
        iArr3[1] = (int) j3;
        long j4 = (((long) iArr[2]) & 4294967295L) + (((long) iArr2[2]) & 4294967295L) + (j3 >>> 32);
        iArr3[2] = (int) j4;
        long j5 = (((long) iArr[3]) & 4294967295L) + (((long) iArr2[3]) & 4294967295L) + (j4 >>> 32);
        int i2 = (int) j5;
        iArr3[3] = i2;
        if (((int) (j5 >>> 32)) != 0 || ((i2 >>> 1) >= 2147483646 && in.swiggy.android.notificationkit.processors.b.r(iArr3, f89593a))) {
            g(iArr3);
        }
    }

    public static void a0(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[8];
        in.swiggy.android.notificationkit.processors.b.L(iArr, iArr3);
        K(iArr3, iArr2);
    }

    public static void b(int[] iArr, int[] iArr2, int[] iArr3) {
        if (in.swiggy.android.feature.home.bookinghud.f.h(iArr, iArr2, iArr3) != 0 || (iArr3[6] == -1 && in.swiggy.android.feature.home.bookinghud.f.A(iArr3, f89601j))) {
            i(iArr3);
        }
    }

    public static void b0(long[] jArr, long[] jArr2) {
        long[] jArr3 = new long[8];
        in.swiggy.android.menu.header.s.p(4, jArr, jArr3);
        P(jArr3, jArr2);
    }

    public static void c(int[] iArr, int[] iArr2, int[] iArr3) {
        int iF = in.swiggy.android.orderdetails.utils.b.f(iArr, iArr2, 16, iArr3) + iArr[16] + iArr2[16];
        if (iF > 511 || (iF == 511 && in.swiggy.android.orderdetails.utils.b.q(16, iArr3, o))) {
            iF = (in.swiggy.android.orderdetails.utils.b.C(iArr3) + iF) & 511;
        }
        iArr3[16] = iF;
    }

    public static void c0(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[10];
        in.swiggy.android.feature.fingerprint.e.s0(iArr, iArr3);
        M(iArr3, iArr2);
    }

    public static void d(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr[3] ^ jArr2[3];
        jArr3[4] = jArr2[4] ^ jArr[4];
    }

    public static void d0(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[12];
        in.swiggy.android.nux.fragments.b.g0(iArr, iArr3);
        O(iArr3, iArr2);
    }

    public static void e(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr[3] ^ jArr2[3];
        jArr3[4] = jArr[4] ^ jArr2[4];
        jArr3[5] = jArr[5] ^ jArr2[5];
        jArr3[6] = jArr2[6] ^ jArr[6];
    }

    public static void e0(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[14];
        in.swiggy.android.feature.home.bookinghud.f.d0(iArr, iArr3);
        Q(iArr3, iArr2);
    }

    public static void f(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr[3] ^ jArr2[3];
        jArr3[4] = jArr[4] ^ jArr2[4];
        jArr3[5] = jArr[5] ^ jArr2[5];
        jArr3[6] = jArr[6] ^ jArr2[6];
        jArr3[7] = jArr2[7] ^ jArr[7];
    }

    public static void f0(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[16];
        in.swiggy.android.nux.loginlimit.h.T(iArr, iArr3);
        S(iArr3, iArr2);
    }

    public static void g(int[] iArr) {
        long j2 = (((long) iArr[0]) & 4294967295L) + 1;
        iArr[0] = (int) j2;
        long j3 = j2 >> 32;
        if (j3 != 0) {
            long j4 = j3 + (((long) iArr[1]) & 4294967295L);
            iArr[1] = (int) j4;
            long j5 = (j4 >> 32) + (((long) iArr[2]) & 4294967295L);
            iArr[2] = (int) j5;
            j3 = j5 >> 32;
        }
        iArr[3] = (int) ((4294967295L & ((long) iArr[3])) + 2 + j3);
    }

    public static void g0(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[33];
        v(iArr, iArr3);
        T(iArr3, iArr2);
    }

    public static void h(int[] iArr) {
        long j2 = (((long) iArr[0]) & 4294967295L) + 1;
        iArr[0] = (int) j2;
        long j3 = j2 >> 32;
        if (j3 != 0) {
            long j4 = j3 + (((long) iArr[1]) & 4294967295L);
            iArr[1] = (int) j4;
            j3 = j4 >> 32;
        }
        long j5 = (4294967295L & ((long) iArr[2])) + 1 + j3;
        iArr[2] = (int) j5;
        if ((j5 >> 32) != 0) {
            in.swiggy.android.orderdetails.utils.b.D(6, 3, iArr);
        }
    }

    public static void h0(int i2, int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[8];
        in.swiggy.android.notificationkit.processors.b.L(iArr, iArr3);
        while (true) {
            K(iArr3, iArr2);
            i2--;
            if (i2 <= 0) {
                return;
            } else {
                in.swiggy.android.notificationkit.processors.b.L(iArr2, iArr3);
            }
        }
    }

    public static void i(int[] iArr) {
        long j2 = (((long) iArr[0]) & 4294967295L) - 1;
        iArr[0] = (int) j2;
        long j3 = j2 >> 32;
        if (j3 != 0) {
            long j4 = j3 + (((long) iArr[1]) & 4294967295L);
            iArr[1] = (int) j4;
            long j5 = (j4 >> 32) + (((long) iArr[2]) & 4294967295L);
            iArr[2] = (int) j5;
            j3 = j5 >> 32;
        }
        long j6 = (4294967295L & ((long) iArr[3])) + 1 + j3;
        iArr[3] = (int) j6;
        if ((j6 >> 32) != 0) {
            in.swiggy.android.orderdetails.utils.b.D(7, 4, iArr);
        }
    }

    public static void i0(int i2, long[] jArr, long[] jArr2) {
        long[] jArr3 = new long[5];
        w(jArr, jArr3);
        while (true) {
            L(jArr3, jArr2);
            i2--;
            if (i2 <= 0) {
                return;
            } else {
                w(jArr2, jArr3);
            }
        }
    }

    public static void j(int[] iArr) {
        long j2 = (((long) iArr[0]) & 4294967295L) + 1;
        iArr[0] = (int) j2;
        long j3 = j2 >> 32;
        if (j3 != 0) {
            long j4 = j3 + (((long) iArr[1]) & 4294967295L);
            iArr[1] = (int) j4;
            long j5 = (j4 >> 32) + (((long) iArr[2]) & 4294967295L);
            iArr[2] = (int) j5;
            j3 = j5 >> 32;
        }
        long j6 = ((((long) iArr[3]) & 4294967295L) - 1) + j3;
        iArr[3] = (int) j6;
        long j7 = j6 >> 32;
        if (j7 != 0) {
            long j8 = j7 + (((long) iArr[4]) & 4294967295L);
            iArr[4] = (int) j8;
            long j9 = (j8 >> 32) + (((long) iArr[5]) & 4294967295L);
            iArr[5] = (int) j9;
            j7 = j9 >> 32;
        }
        long j10 = ((((long) iArr[6]) & 4294967295L) - 1) + j7;
        iArr[6] = (int) j10;
        iArr[7] = (int) ((4294967295L & ((long) iArr[7])) + 1 + (j10 >> 32));
    }

    public static void j0(int i2, int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[10];
        in.swiggy.android.feature.fingerprint.e.s0(iArr, iArr3);
        while (true) {
            M(iArr3, iArr2);
            i2--;
            if (i2 <= 0) {
                return;
            } else {
                in.swiggy.android.feature.fingerprint.e.s0(iArr2, iArr3);
            }
        }
    }

    public static void k(long[] jArr, long[] jArr2) {
        long j2 = jArr[0];
        long j3 = jArr[1];
        long j4 = jArr[2];
        long j5 = jArr[3];
        jArr2[0] = j2 & 562949953421311L;
        jArr2[1] = ((j2 >>> 49) ^ (j3 << 15)) & 562949953421311L;
        jArr2[2] = ((j3 >>> 34) ^ (j4 << 30)) & 562949953421311L;
        jArr2[3] = (j4 >>> 19) ^ (j5 << 45);
    }

    public static void k0(int i2, long[] jArr, long[] jArr2) {
        long[] jArr3 = new long[8];
        x(jArr, jArr3);
        while (true) {
            N(jArr3, jArr2);
            i2--;
            if (i2 <= 0) {
                return;
            } else {
                x(jArr2, jArr3);
            }
        }
    }

    public static void l(long[] jArr, long[] jArr2) {
        long j2 = jArr[0];
        long j3 = jArr[1];
        long j4 = jArr[2];
        long j5 = jArr[3];
        jArr2[0] = j2 & 1152921504606846975L;
        jArr2[1] = ((j2 >>> 60) ^ (j3 << 4)) & 1152921504606846975L;
        jArr2[2] = ((j3 >>> 56) ^ (j4 << 8)) & 1152921504606846975L;
        jArr2[3] = (j4 >>> 52) ^ (j5 << 12);
    }

    public static void l0(int i2, int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[12];
        in.swiggy.android.nux.fragments.b.g0(iArr, iArr3);
        while (true) {
            O(iArr3, iArr2);
            i2--;
            if (i2 <= 0) {
                return;
            } else {
                in.swiggy.android.nux.fragments.b.g0(iArr2, iArr3);
            }
        }
    }

    public static void m(long[] jArr, long[] jArr2) {
        long j2 = jArr[0];
        long j3 = jArr[1];
        long j4 = jArr[2];
        long j5 = jArr[3];
        long j6 = jArr[4];
        long j7 = jArr[5];
        long j8 = jArr[6];
        jArr2[0] = j2 & 576460752303423487L;
        jArr2[1] = ((j2 >>> 59) ^ (j3 << 5)) & 576460752303423487L;
        jArr2[2] = ((j3 >>> 54) ^ (j4 << 10)) & 576460752303423487L;
        jArr2[3] = ((j4 >>> 49) ^ (j5 << 15)) & 576460752303423487L;
        jArr2[4] = ((j5 >>> 44) ^ (j6 << 20)) & 576460752303423487L;
        jArr2[5] = ((j6 >>> 39) ^ (j7 << 25)) & 576460752303423487L;
        jArr2[6] = (j7 >>> 34) ^ (j8 << 30);
    }

    public static void m0(int i2, long[] jArr, long[] jArr2) {
        long[] jArr3 = new long[8];
        in.swiggy.android.menu.header.s.p(4, jArr, jArr3);
        while (true) {
            P(jArr3, jArr2);
            i2--;
            if (i2 <= 0) {
                return;
            } else {
                in.swiggy.android.menu.header.s.p(4, jArr2, jArr3);
            }
        }
    }

    public static void n(long[] jArr, long[] jArr2, long[] jArr3) {
        long j2 = jArr[0];
        long j3 = jArr[1];
        long j4 = ((jArr[2] << 40) ^ (j3 >>> 24)) & 17592186044415L;
        long j5 = ((j2 >>> 44) ^ (j3 << 20)) & 17592186044415L;
        long j6 = j2 & 17592186044415L;
        long j7 = jArr2[0];
        long j8 = jArr2[1];
        long j9 = ((j8 >>> 24) ^ (jArr2[2] << 40)) & 17592186044415L;
        long j10 = ((j7 >>> 44) ^ (j8 << 20)) & 17592186044415L;
        long j11 = j7 & 17592186044415L;
        long[] jArr4 = new long[10];
        r(jArr3, j6, j11, jArr4, 0);
        r(jArr3, j4, j9, jArr4, 2);
        long j12 = (j6 ^ j5) ^ j4;
        long j13 = (j11 ^ j10) ^ j9;
        r(jArr3, j12, j13, jArr4, 4);
        long j14 = (j5 << 1) ^ (j4 << 2);
        long j15 = (j10 << 1) ^ (j9 << 2);
        r(jArr3, j6 ^ j14, j11 ^ j15, jArr4, 6);
        r(jArr3, j12 ^ j14, j13 ^ j15, jArr4, 8);
        long j16 = jArr4[6];
        long j17 = jArr4[8] ^ j16;
        long j18 = jArr4[7];
        long j19 = j18 ^ jArr4[9];
        long j20 = (j17 << 1) ^ j16;
        long j21 = (j17 ^ (j19 << 1)) ^ j18;
        long j22 = jArr4[0];
        long j23 = jArr4[1];
        long j24 = (j23 ^ j22) ^ jArr4[4];
        long j25 = j23 ^ jArr4[5];
        long j26 = jArr4[2];
        long j27 = ((j20 ^ j22) ^ (j26 << 4)) ^ (j26 << 1);
        long j28 = jArr4[3];
        long j29 = (((j24 ^ j21) ^ (j28 << 4)) ^ (j28 << 1)) ^ (j27 >>> 44);
        long j30 = (j25 ^ j19) ^ (j29 >>> 44);
        long j31 = ((j27 & 17592186044415L) >>> 1) ^ ((j29 & 1) << 43);
        long j32 = j31 ^ (j31 << 1);
        long j33 = j32 ^ (j32 << 2);
        long j34 = j33 ^ (j33 << 4);
        long j35 = j34 ^ (j34 << 8);
        long j36 = j35 ^ (j35 << 16);
        long j37 = (j36 ^ (j36 << 32)) & 17592186044415L;
        long j38 = (((j29 & 17592186044415L) >>> 1) ^ ((j30 & 1) << 43)) ^ (j37 >>> 43);
        long j39 = j38 ^ (j38 << 1);
        long j40 = j39 ^ (j39 << 2);
        long j41 = j40 ^ (j40 << 4);
        long j42 = j41 ^ (j41 << 8);
        long j43 = j42 ^ (j42 << 16);
        long j44 = 17592186044415L & (j43 ^ (j43 << 32));
        long j45 = (j30 >>> 1) ^ (j44 >>> 43);
        long j46 = j45 ^ (j45 << 1);
        long j47 = j46 ^ (j46 << 2);
        long j48 = j47 ^ (j47 << 4);
        long j49 = j48 ^ (j48 << 8);
        long j50 = j49 ^ (j49 << 16);
        long j51 = j50 ^ (j50 << 32);
        jArr3[0] = j22;
        long j52 = (j24 ^ j37) ^ j26;
        jArr3[1] = j52;
        long j53 = ((j25 ^ j44) ^ j37) ^ j28;
        jArr3[2] = j53;
        long j54 = j44 ^ j51;
        jArr3[3] = j54;
        long j55 = j51 ^ jArr4[2];
        jArr3[4] = j55;
        long j56 = jArr4[3];
        jArr3[5] = j56;
        jArr3[0] = j22 ^ (j52 << 44);
        jArr3[1] = (j52 >>> 20) ^ (j53 << 24);
        jArr3[2] = ((j53 >>> 40) ^ (j54 << 4)) ^ (j55 << 48);
        jArr3[3] = ((j54 >>> 60) ^ (j56 << 28)) ^ (j55 >>> 16);
        jArr3[4] = j56 >>> 36;
        jArr3[5] = 0;
    }

    public static void n0(int i2, int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[16];
        in.swiggy.android.nux.loginlimit.h.T(iArr, iArr3);
        while (true) {
            S(iArr3, iArr2);
            i2--;
            if (i2 <= 0) {
                return;
            } else {
                in.swiggy.android.nux.loginlimit.h.T(iArr2, iArr3);
            }
        }
    }

    public static void o(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[4];
        long[] jArr5 = new long[4];
        k(jArr, jArr4);
        k(jArr2, jArr5);
        long[] jArr6 = new long[8];
        s(jArr6, jArr4[0], jArr5[0], jArr3, 0);
        s(jArr6, jArr4[1], jArr5[1], jArr3, 1);
        s(jArr6, jArr4[2], jArr5[2], jArr3, 2);
        s(jArr6, jArr4[3], jArr5[3], jArr3, 3);
        for (int i2 = 5; i2 > 0; i2--) {
            jArr3[i2] = jArr3[i2] ^ jArr3[i2 - 1];
        }
        s(jArr6, jArr4[0] ^ jArr4[1], jArr5[0] ^ jArr5[1], jArr3, 1);
        s(jArr6, jArr4[2] ^ jArr4[3], jArr5[2] ^ jArr5[3], jArr3, 3);
        for (int i3 = 7; i3 > 1; i3--) {
            jArr3[i3] = jArr3[i3] ^ jArr3[i3 - 2];
        }
        long j2 = jArr4[0] ^ jArr4[2];
        long j3 = jArr4[1] ^ jArr4[3];
        long j4 = jArr5[0] ^ jArr5[2];
        long j5 = jArr5[3] ^ jArr5[1];
        s(jArr6, j2 ^ j3, j4 ^ j5, jArr3, 3);
        long[] jArr7 = new long[3];
        s(jArr6, j2, j4, jArr7, 0);
        s(jArr6, j3, j5, jArr7, 1);
        long j6 = jArr7[0];
        long j7 = jArr7[1];
        long j8 = jArr7[2];
        long j9 = jArr3[2] ^ j6;
        jArr3[2] = j9;
        long j10 = jArr3[3] ^ (j6 ^ j7);
        jArr3[3] = j10;
        long j11 = jArr3[4] ^ (j7 ^ j8);
        jArr3[4] = j11;
        long j12 = jArr3[5] ^ j8;
        jArr3[5] = j12;
        long j13 = jArr3[0];
        long j14 = jArr3[1];
        long j15 = jArr3[6];
        long j16 = jArr3[7];
        jArr3[0] = j13 ^ (j14 << 49);
        jArr3[1] = (j14 >>> 15) ^ (j9 << 34);
        jArr3[2] = (j9 >>> 30) ^ (j10 << 19);
        jArr3[3] = ((j10 >>> 45) ^ (j11 << 4)) ^ (j12 << 53);
        jArr3[4] = ((j11 >>> 60) ^ (j15 << 38)) ^ (j12 >>> 11);
        jArr3[5] = (j15 >>> 26) ^ (j16 << 23);
        jArr3[6] = j16 >>> 41;
        jArr3[7] = 0;
    }

    public static void o0(int i2, long[] jArr, long[] jArr2) {
        long[] jArr3 = new long[13];
        y(jArr, jArr3);
        while (true) {
            R(jArr3, jArr2);
            i2--;
            if (i2 <= 0) {
                return;
            } else {
                y(jArr2, jArr3);
            }
        }
    }

    public static void p(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[4];
        long[] jArr5 = new long[4];
        l(jArr, jArr4);
        l(jArr2, jArr5);
        long[] jArr6 = new long[8];
        t(jArr6, jArr4[0], jArr5[0], jArr3, 0);
        t(jArr6, jArr4[1], jArr5[1], jArr3, 1);
        t(jArr6, jArr4[2], jArr5[2], jArr3, 2);
        t(jArr6, jArr4[3], jArr5[3], jArr3, 3);
        for (int i2 = 5; i2 > 0; i2--) {
            jArr3[i2] = jArr3[i2] ^ jArr3[i2 - 1];
        }
        t(jArr6, jArr4[0] ^ jArr4[1], jArr5[0] ^ jArr5[1], jArr3, 1);
        t(jArr6, jArr4[2] ^ jArr4[3], jArr5[2] ^ jArr5[3], jArr3, 3);
        for (int i3 = 7; i3 > 1; i3--) {
            jArr3[i3] = jArr3[i3] ^ jArr3[i3 - 2];
        }
        long j2 = jArr4[0] ^ jArr4[2];
        long j3 = jArr4[1] ^ jArr4[3];
        long j4 = jArr5[0] ^ jArr5[2];
        long j5 = jArr5[3] ^ jArr5[1];
        t(jArr6, j2 ^ j3, j4 ^ j5, jArr3, 3);
        long[] jArr7 = new long[3];
        t(jArr6, j2, j4, jArr7, 0);
        t(jArr6, j3, j5, jArr7, 1);
        long j6 = jArr7[0];
        long j7 = jArr7[1];
        long j8 = jArr7[2];
        long j9 = jArr3[2] ^ j6;
        jArr3[2] = j9;
        long j10 = jArr3[3] ^ (j6 ^ j7);
        jArr3[3] = j10;
        long j11 = jArr3[4] ^ (j7 ^ j8);
        jArr3[4] = j11;
        long j12 = jArr3[5] ^ j8;
        jArr3[5] = j12;
        long j13 = jArr3[0];
        long j14 = jArr3[1];
        long j15 = jArr3[6];
        long j16 = jArr3[7];
        jArr3[0] = j13 ^ (j14 << 60);
        jArr3[1] = (j14 >>> 4) ^ (j9 << 56);
        jArr3[2] = (j9 >>> 8) ^ (j10 << 52);
        jArr3[3] = (j10 >>> 12) ^ (j11 << 48);
        jArr3[4] = (j11 >>> 16) ^ (j12 << 44);
        jArr3[5] = (j12 >>> 20) ^ (j15 << 40);
        jArr3[6] = (j15 >>> 24) ^ (j16 << 36);
        jArr3[7] = j16 >>> 28;
    }

    public static void p0(int[] iArr, int[] iArr2, int[] iArr3) {
        if (in.swiggy.android.notificationkit.processors.b.M(iArr, iArr2, iArr3) != 0) {
            long j2 = (((long) iArr3[0]) & 4294967295L) - 1;
            iArr3[0] = (int) j2;
            long j3 = j2 >> 32;
            if (j3 != 0) {
                long j4 = j3 + (((long) iArr3[1]) & 4294967295L);
                iArr3[1] = (int) j4;
                long j5 = (j4 >> 32) + (((long) iArr3[2]) & 4294967295L);
                iArr3[2] = (int) j5;
                j3 = j5 >> 32;
            }
            iArr3[3] = (int) (((4294967295L & ((long) iArr3[3])) - 2) + j3);
        }
    }

    public static void q(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[7];
        long[] jArr5 = new long[7];
        m(jArr, jArr4);
        m(jArr2, jArr5);
        long[] jArr6 = new long[8];
        for (int i2 = 0; i2 < 7; i2++) {
            u(jArr6, jArr4[i2], jArr5[i2], jArr3, i2 << 1);
        }
        long j2 = jArr3[0];
        long j3 = jArr3[1];
        long j4 = jArr3[2] ^ j2;
        long j5 = j4 ^ j3;
        jArr3[1] = j5;
        long j6 = j3 ^ jArr3[3];
        long j7 = j4 ^ jArr3[4];
        long j8 = j7 ^ j6;
        jArr3[2] = j8;
        long j9 = j6 ^ jArr3[5];
        long j10 = j7 ^ jArr3[6];
        long j11 = j10 ^ j9;
        jArr3[3] = j11;
        long j12 = j9 ^ jArr3[7];
        long j13 = j10 ^ jArr3[8];
        long j14 = j13 ^ j12;
        jArr3[4] = j14;
        long j15 = j12 ^ jArr3[9];
        long j16 = j13 ^ jArr3[10];
        long j17 = j16 ^ j15;
        jArr3[5] = j17;
        long j18 = j15 ^ jArr3[11];
        long j19 = j16 ^ jArr3[12];
        long j20 = j19 ^ j18;
        jArr3[6] = j20;
        long j21 = (j18 ^ jArr3[13]) ^ j19;
        jArr3[7] = j2 ^ j21;
        jArr3[8] = j5 ^ j21;
        jArr3[9] = j8 ^ j21;
        jArr3[10] = j11 ^ j21;
        jArr3[11] = j14 ^ j21;
        jArr3[12] = j17 ^ j21;
        jArr3[13] = j20 ^ j21;
        u(jArr6, jArr4[0] ^ jArr4[1], jArr5[0] ^ jArr5[1], jArr3, 1);
        u(jArr6, jArr4[0] ^ jArr4[2], jArr5[0] ^ jArr5[2], jArr3, 2);
        u(jArr6, jArr4[0] ^ jArr4[3], jArr5[0] ^ jArr5[3], jArr3, 3);
        u(jArr6, jArr4[1] ^ jArr4[2], jArr5[1] ^ jArr5[2], jArr3, 3);
        u(jArr6, jArr4[0] ^ jArr4[4], jArr5[0] ^ jArr5[4], jArr3, 4);
        u(jArr6, jArr4[1] ^ jArr4[3], jArr5[1] ^ jArr5[3], jArr3, 4);
        u(jArr6, jArr4[0] ^ jArr4[5], jArr5[0] ^ jArr5[5], jArr3, 5);
        u(jArr6, jArr4[1] ^ jArr4[4], jArr5[1] ^ jArr5[4], jArr3, 5);
        u(jArr6, jArr4[2] ^ jArr4[3], jArr5[2] ^ jArr5[3], jArr3, 5);
        u(jArr6, jArr4[0] ^ jArr4[6], jArr5[0] ^ jArr5[6], jArr3, 6);
        u(jArr6, jArr4[1] ^ jArr4[5], jArr5[1] ^ jArr5[5], jArr3, 6);
        u(jArr6, jArr4[2] ^ jArr4[4], jArr5[2] ^ jArr5[4], jArr3, 6);
        u(jArr6, jArr4[1] ^ jArr4[6], jArr5[1] ^ jArr5[6], jArr3, 7);
        u(jArr6, jArr4[2] ^ jArr4[5], jArr5[2] ^ jArr5[5], jArr3, 7);
        u(jArr6, jArr4[3] ^ jArr4[4], jArr5[3] ^ jArr5[4], jArr3, 7);
        u(jArr6, jArr4[2] ^ jArr4[6], jArr5[2] ^ jArr5[6], jArr3, 8);
        u(jArr6, jArr4[3] ^ jArr4[5], jArr5[3] ^ jArr5[5], jArr3, 8);
        u(jArr6, jArr4[3] ^ jArr4[6], jArr5[3] ^ jArr5[6], jArr3, 9);
        u(jArr6, jArr4[4] ^ jArr4[5], jArr5[4] ^ jArr5[5], jArr3, 9);
        u(jArr6, jArr4[4] ^ jArr4[6], jArr5[4] ^ jArr5[6], jArr3, 10);
        u(jArr6, jArr4[5] ^ jArr4[6], jArr5[5] ^ jArr5[6], jArr3, 11);
        long j22 = jArr3[0];
        long j23 = jArr3[1];
        long j24 = jArr3[2];
        long j25 = jArr3[3];
        long j26 = jArr3[4];
        long j27 = jArr3[5];
        long j28 = jArr3[6];
        long j29 = jArr3[7];
        long j30 = jArr3[8];
        long j31 = jArr3[9];
        long j32 = jArr3[10];
        long j33 = jArr3[11];
        long j34 = jArr3[12];
        long j35 = jArr3[13];
        jArr3[0] = j22 ^ (j23 << 59);
        jArr3[1] = (j23 >>> 5) ^ (j24 << 54);
        jArr3[2] = (j24 >>> 10) ^ (j25 << 49);
        jArr3[3] = (j25 >>> 15) ^ (j26 << 44);
        jArr3[4] = (j26 >>> 20) ^ (j27 << 39);
        jArr3[5] = (j27 >>> 25) ^ (j28 << 34);
        jArr3[6] = (j28 >>> 30) ^ (j29 << 29);
        jArr3[7] = (j29 >>> 35) ^ (j30 << 24);
        jArr3[8] = (j30 >>> 40) ^ (j31 << 19);
        jArr3[9] = (j31 >>> 45) ^ (j32 << 14);
        jArr3[10] = (j32 >>> 50) ^ (j33 << 9);
        jArr3[11] = ((j33 >>> 55) ^ (j34 << 4)) ^ (j35 << 63);
        jArr3[12] = j35 >>> 1;
    }

    public static void q0(int[] iArr, int[] iArr2, int[] iArr3) {
        if (in.swiggy.android.feature.fingerprint.e.u0(iArr, iArr2, iArr3) != 0) {
            in.swiggy.android.orderdetails.utils.b.e0(5, 21389, iArr3);
        }
    }

    public static void r(long[] jArr, long j2, long j3, long[] jArr2, int i2) {
        jArr[1] = j3;
        long j4 = j3 << 1;
        jArr[2] = j4;
        long j5 = j4 ^ j3;
        jArr[3] = j5;
        long j6 = j3 << 2;
        jArr[4] = j6;
        jArr[5] = j6 ^ j3;
        long j7 = j5 << 1;
        jArr[6] = j7;
        jArr[7] = j7 ^ j3;
        int i3 = (int) j2;
        long j8 = (((jArr[i3 & 7] ^ (jArr[(i3 >>> 3) & 7] << 3)) ^ (jArr[(i3 >>> 6) & 7] << 6)) ^ (jArr[(i3 >>> 9) & 7] << 9)) ^ (jArr[(i3 >>> 12) & 7] << 12);
        long j9 = 0;
        int i4 = 30;
        do {
            int i5 = (int) (j2 >>> i4);
            long j10 = (((jArr[i5 & 7] ^ (jArr[(i5 >>> 3) & 7] << 3)) ^ (jArr[(i5 >>> 6) & 7] << 6)) ^ (jArr[(i5 >>> 9) & 7] << 9)) ^ (jArr[(i5 >>> 12) & 7] << 12);
            j8 ^= j10 << i4;
            j9 ^= j10 >>> (-i4);
            i4 -= 15;
        } while (i4 > 0);
        jArr2[i2] = 17592186044415L & j8;
        jArr2[i2 + 1] = (j8 >>> 44) ^ (j9 << 20);
    }

    public static void r0(int[] iArr, int[] iArr2, int[] iArr3) {
        if (in.swiggy.android.nux.fragments.b.h0(iArr, iArr2, iArr3) != 0) {
            long j2 = (((long) iArr3[0]) & 4294967295L) - 1;
            iArr3[0] = (int) j2;
            long j3 = j2 >> 32;
            if (j3 != 0) {
                long j4 = j3 + (((long) iArr3[1]) & 4294967295L);
                iArr3[1] = (int) j4;
                j3 = j4 >> 32;
            }
            long j5 = ((4294967295L & ((long) iArr3[2])) - 1) + j3;
            iArr3[2] = (int) j5;
            if ((j5 >> 32) != 0) {
                in.swiggy.android.orderdetails.utils.b.o(6, 3, iArr3);
            }
        }
    }

    public static void s(long[] jArr, long j2, long j3, long[] jArr2, int i2) {
        jArr[1] = j3;
        long j4 = j3 << 1;
        jArr[2] = j4;
        long j5 = j4 ^ j3;
        jArr[3] = j5;
        long j6 = j3 << 2;
        jArr[4] = j6;
        jArr[5] = j6 ^ j3;
        long j7 = j5 << 1;
        jArr[6] = j7;
        jArr[7] = j7 ^ j3;
        int i3 = (int) j2;
        long j8 = (jArr[(i3 >>> 3) & 7] << 3) ^ jArr[i3 & 7];
        long j9 = 0;
        int i4 = 36;
        do {
            int i5 = (int) (j2 >>> i4);
            long j10 = (((jArr[i5 & 7] ^ (jArr[(i5 >>> 3) & 7] << 3)) ^ (jArr[(i5 >>> 6) & 7] << 6)) ^ (jArr[(i5 >>> 9) & 7] << 9)) ^ (jArr[(i5 >>> 12) & 7] << 12);
            j8 ^= j10 << i4;
            j9 ^= j10 >>> (-i4);
            i4 -= 15;
        } while (i4 > 0);
        jArr2[i2] = jArr2[i2] ^ (562949953421311L & j8);
        int i6 = i2 + 1;
        jArr2[i6] = jArr2[i6] ^ ((j8 >>> 49) ^ (j9 << 15));
    }

    public static void s0(int[] iArr, int[] iArr2, int[] iArr3) {
        if (in.swiggy.android.feature.home.bookinghud.f.f0(iArr, iArr2, iArr3) != 0) {
            long j2 = (((long) iArr3[0]) & 4294967295L) + 1;
            iArr3[0] = (int) j2;
            long j3 = j2 >> 32;
            if (j3 != 0) {
                long j4 = j3 + (((long) iArr3[1]) & 4294967295L);
                iArr3[1] = (int) j4;
                long j5 = (j4 >> 32) + (((long) iArr3[2]) & 4294967295L);
                iArr3[2] = (int) j5;
                j3 = j5 >> 32;
            }
            long j6 = ((4294967295L & ((long) iArr3[3])) - 1) + j3;
            iArr3[3] = (int) j6;
            if ((j6 >> 32) != 0) {
                in.swiggy.android.orderdetails.utils.b.o(7, 4, iArr3);
            }
        }
    }

    public static void t(long[] jArr, long j2, long j3, long[] jArr2, int i2) {
        jArr[1] = j3;
        long j4 = j3 << 1;
        jArr[2] = j4;
        long j5 = j4 ^ j3;
        jArr[3] = j5;
        long j6 = j3 << 2;
        jArr[4] = j6;
        jArr[5] = j6 ^ j3;
        long j7 = j5 << 1;
        jArr[6] = j7;
        jArr[7] = j7 ^ j3;
        int i3 = (int) j2;
        long j8 = (jArr[(i3 >>> 3) & 7] << 3) ^ jArr[i3 & 7];
        long j9 = 0;
        int i4 = 54;
        do {
            int i5 = (int) (j2 >>> i4);
            long j10 = jArr[i5 & 7] ^ (jArr[(i5 >>> 3) & 7] << 3);
            j8 ^= j10 << i4;
            j9 ^= j10 >>> (-i4);
            i4 -= 6;
        } while (i4 > 0);
        jArr2[i2] = jArr2[i2] ^ (1152921504606846975L & j8);
        int i6 = i2 + 1;
        jArr2[i6] = ((((((j2 & 585610922974906400L) & ((j3 << 4) >> 63)) >>> 5) ^ j9) << 4) ^ (j8 >>> 60)) ^ jArr2[i6];
    }

    public static void t0(int[] iArr, int[] iArr2, int[] iArr3) {
        if (in.swiggy.android.nux.loginlimit.h.U(iArr, iArr2, iArr3) != 0) {
            long j2 = (((long) iArr3[0]) & 4294967295L) - 1;
            iArr3[0] = (int) j2;
            long j3 = j2 >> 32;
            if (j3 != 0) {
                long j4 = j3 + (((long) iArr3[1]) & 4294967295L);
                iArr3[1] = (int) j4;
                long j5 = (j4 >> 32) + (((long) iArr3[2]) & 4294967295L);
                iArr3[2] = (int) j5;
                j3 = j5 >> 32;
            }
            long j6 = (((long) iArr3[3]) & 4294967295L) + 1 + j3;
            iArr3[3] = (int) j6;
            long j7 = j6 >> 32;
            if (j7 != 0) {
                long j8 = j7 + (((long) iArr3[4]) & 4294967295L);
                iArr3[4] = (int) j8;
                long j9 = (j8 >> 32) + (((long) iArr3[5]) & 4294967295L);
                iArr3[5] = (int) j9;
                j7 = j9 >> 32;
            }
            long j10 = (((long) iArr3[6]) & 4294967295L) + 1 + j7;
            iArr3[6] = (int) j10;
            iArr3[7] = (int) (((((long) iArr3[7]) & 4294967295L) - 1) + (j10 >> 32));
        }
    }

    public static void u(long[] jArr, long j2, long j3, long[] jArr2, int i2) {
        jArr[1] = j3;
        long j4 = j3 << 1;
        jArr[2] = j4;
        long j5 = j4 ^ j3;
        jArr[3] = j5;
        long j6 = j3 << 2;
        jArr[4] = j6;
        jArr[5] = j6 ^ j3;
        long j7 = j5 << 1;
        jArr[6] = j7;
        jArr[7] = j7 ^ j3;
        int i3 = (int) j2;
        long j8 = (jArr[(i3 >>> 3) & 7] << 3) ^ jArr[i3 & 7];
        long j9 = 0;
        int i4 = 54;
        do {
            int i5 = (int) (j2 >>> i4);
            long j10 = jArr[i5 & 7] ^ (jArr[(i5 >>> 3) & 7] << 3);
            j8 ^= j10 << i4;
            j9 ^= j10 >>> (-i4);
            i4 -= 6;
        } while (i4 > 0);
        jArr2[i2] = jArr2[i2] ^ (576460752303423487L & j8);
        int i6 = i2 + 1;
        jArr2[i6] = jArr2[i6] ^ ((j8 >>> 59) ^ (j9 << 5));
    }

    public static void u0(int[] iArr, int[] iArr2, int[] iArr3) {
        int iD0 = (in.swiggy.android.orderdetails.utils.b.d0(iArr, iArr2, 16, iArr3) + iArr[16]) - iArr2[16];
        if (iD0 < 0) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i3 >= 16) {
                    i2 = -1;
                    break;
                }
                int i4 = iArr3[i3] - 1;
                iArr3[i3] = i4;
                if (i4 != -1) {
                    break;
                } else {
                    i3++;
                }
            }
            iD0 = (iD0 + i2) & 511;
        }
        iArr3[16] = iD0;
    }

    public static void v(int[] iArr, int[] iArr2) {
        in.swiggy.android.nux.loginlimit.h.T(iArr, iArr2);
        long j2 = 4294967295L;
        long j3 = ((long) iArr[8]) & 4294967295L;
        int i2 = 7;
        int i3 = 16;
        int i4 = 0;
        while (true) {
            int i5 = i2 - 1;
            long j4 = ((long) iArr[i2 + 8]) & j2;
            long j5 = j4 * j4;
            long j6 = j2;
            iArr2[i3 + 15] = ((int) (j5 >>> 33)) | (i4 << 31);
            int i6 = i3 - 2;
            iArr2[i3 + 14] = (int) (j5 >>> 1);
            i4 = (int) j5;
            if (i5 <= 0) {
                long j7 = j3 * j3;
                iArr2[16] = (int) j7;
                long j8 = ((long) iArr[9]) & j6;
                long j9 = ((long) iArr2[18]) & j6;
                long j10 = (j8 * j3) + ((((long) (i4 << 31)) & j6) | (j7 >>> 33));
                int i7 = (int) j10;
                iArr2[17] = (i7 << 1) | (((int) (j7 >>> 32)) & 1);
                long j11 = j9 + (j10 >>> 32);
                long j12 = ((long) iArr[10]) & j6;
                long j13 = ((long) iArr2[19]) & j6;
                long j14 = ((long) iArr2[20]) & j6;
                long j15 = (j12 * j3) + j11;
                int i8 = (int) j15;
                iArr2[18] = (i7 >>> 31) | (i8 << 1);
                long jB = j4.b(j12, j8, j15 >>> 32, j13);
                long j16 = j14 + (jB >>> 32);
                long j17 = ((long) iArr[11]) & j6;
                long j18 = (((long) iArr2[21]) & j6) + (j16 >>> 32);
                long j19 = j16 & j6;
                long j20 = (((long) iArr2[22]) & j6) + (j18 >>> 32);
                long j21 = j18 & j6;
                long j22 = (j17 * j3) + (jB & j6);
                int i9 = (int) j22;
                iArr2[19] = (i9 << 1) | (i8 >>> 31);
                long jB2 = j4.b(j17, j8, j22 >>> 32, j19);
                long jB3 = j4.b(j17, j12, jB2 >>> 32, j21);
                long j23 = j20 + (jB3 >>> 32);
                long j24 = jB3 & j6;
                long j25 = ((long) iArr[12]) & j6;
                long j26 = (((long) iArr2[23]) & j6) + (j23 >>> 32);
                long j27 = (((long) iArr2[24]) & j6) + (j26 >>> 32);
                long j28 = (j25 * j3) + (jB2 & j6);
                int i10 = (int) j28;
                iArr2[20] = (i9 >>> 31) | (i10 << 1);
                int i11 = i10 >>> 31;
                long jB4 = j4.b(j25, j8, j28 >>> 32, j24);
                long jB5 = j4.b(j25, j12, jB4 >>> 32, j23 & j6);
                long jB6 = j4.b(j25, j17, jB5 >>> 32, j26 & j6);
                long j29 = j27 + (jB6 >>> 32);
                long j30 = ((long) iArr[13]) & j6;
                long j31 = (((long) iArr2[25]) & j6) + (j29 >>> 32);
                long j32 = (((long) iArr2[26]) & j6) + (j31 >>> 32);
                long j33 = (j30 * j3) + (jB4 & j6);
                int i12 = (int) j33;
                iArr2[21] = (i12 << 1) | i11;
                long jB7 = j4.b(j30, j8, j33 >>> 32, jB5 & j6);
                long jB8 = j4.b(j30, j12, jB7 >>> 32, jB6 & j6);
                long jB9 = j4.b(j30, j17, jB8 >>> 32, j29 & j6);
                long j34 = jB8 & j6;
                long jB10 = j4.b(j30, j25, jB9 >>> 32, j31 & j6);
                long j35 = j32 + (jB10 >>> 32);
                long j36 = jB10 & j6;
                long j37 = ((long) iArr[14]) & j6;
                long j38 = (((long) iArr2[27]) & j6) + (j35 >>> 32);
                long j39 = j35 & j6;
                long j40 = (((long) iArr2[28]) & j6) + (j38 >>> 32);
                long j41 = j38 & j6;
                long j42 = (j37 * j3) + (jB7 & j6);
                int i13 = (int) j42;
                iArr2[22] = (i13 << 1) | (i12 >>> 31);
                long jB11 = j4.b(j37, j8, j42 >>> 32, j34);
                long jB12 = j4.b(j37, j12, jB11 >>> 32, jB9 & j6);
                long jB13 = j4.b(j37, j17, jB12 >>> 32, j36);
                long j43 = jB12 & j6;
                long jB14 = j4.b(j37, j25, jB13 >>> 32, j39);
                long j44 = jB13 & j6;
                long jB15 = j4.b(j37, j30, jB14 >>> 32, j41);
                long j45 = j40 + (jB15 >>> 32);
                long j46 = ((long) iArr[15]) & j6;
                long j47 = (((long) iArr2[29]) & j6) + (j45 >>> 32);
                long j48 = j45 & j6;
                long j49 = (((long) iArr2[30]) & j6) + (j47 >>> 32);
                long j50 = j47 & j6;
                long j51 = (j3 * j46) + (jB11 & j6);
                int i14 = (int) j51;
                iArr2[23] = (i13 >>> 31) | (i14 << 1);
                int i15 = i14 >>> 31;
                long jB16 = j4.b(j46, j8, j51 >>> 32, j43);
                long jB17 = j4.b(j46, j12, jB16 >>> 32, j44);
                long jB18 = j4.b(j46, j17, jB17 >>> 32, jB14 & j6);
                long jB19 = j4.b(j46, j25, jB18 >>> 32, jB15 & j6);
                long jB20 = j4.b(j46, j30, jB19 >>> 32, j48);
                long jB21 = j4.b(j46, j37, jB20 >>> 32, j50);
                long j52 = j49 + (jB21 >>> 32);
                int i16 = (int) jB16;
                iArr2[24] = (i16 << 1) | i15;
                int i17 = (int) jB17;
                iArr2[25] = (i16 >>> 31) | (i17 << 1);
                int i18 = i17 >>> 31;
                int i19 = (int) jB18;
                iArr2[26] = i18 | (i19 << 1);
                int i20 = i19 >>> 31;
                int i21 = (int) jB19;
                iArr2[27] = i20 | (i21 << 1);
                int i22 = i21 >>> 31;
                int i23 = (int) jB20;
                iArr2[28] = i22 | (i23 << 1);
                int i24 = i23 >>> 31;
                int i25 = (int) jB21;
                iArr2[29] = i24 | (i25 << 1);
                int i26 = i25 >>> 31;
                int i27 = (int) j52;
                iArr2[30] = i26 | (i27 << 1);
                iArr2[31] = (i27 >>> 31) | ((iArr2[31] + ((int) (j52 >>> 32))) << 1);
                int iL = in.swiggy.android.nux.loginlimit.h.l(iArr2, iArr2);
                int iK = in.swiggy.android.nux.loginlimit.h.k(24, iArr2, 16, iArr2, in.swiggy.android.nux.loginlimit.h.k(0, iArr2, 8, iArr2, 0) + iL) + iL;
                int[] iArr3 = new int[8];
                in.swiggy.android.nux.loginlimit.h.t(iArr, iArr, iArr3);
                int[] iArr4 = new int[16];
                in.swiggy.android.nux.loginlimit.h.T(iArr3, iArr4);
                in.swiggy.android.orderdetails.utils.b.k(32, in.swiggy.android.orderdetails.utils.b.f0(16, 8, iArr4, iArr2) + iK, 24, iArr2);
                int i28 = iArr[16];
                iArr2[32] = (i28 * i28) + in.swiggy.android.orderdetails.utils.b.M(16, iArr, i28 << 1, iArr2, 16);
                return;
            }
            i3 = i6;
            i2 = i5;
            j2 = j6;
        }
    }

    public static void v0(int[] iArr, int[] iArr2) {
        if (in.swiggy.android.orderdetails.utils.b.W(5, 0, iArr, iArr2) != 0 || (iArr2[4] == -1 && in.swiggy.android.feature.fingerprint.e.S(iArr2, f89595d))) {
            in.swiggy.android.orderdetails.utils.b.g(5, 21389, iArr2);
        }
    }

    public static void w(long[] jArr, long[] jArr2) {
        in.swiggy.android.menu.header.s.p(2, jArr, jArr2);
        int i2 = ((int) jArr[2]) & 255;
        int i3 = (i2 | (i2 << 4)) & 3855;
        int i4 = (i3 | (i3 << 2)) & 13107;
        jArr2[4] = ((long) ((i4 | (i4 << 1)) & 21845)) & 4294967295L;
    }

    public static void w0(int[] iArr, int[] iArr2) {
        if (in.swiggy.android.orderdetails.utils.b.W(7, 0, iArr, iArr2) != 0 || (iArr2[6] == -1 && in.swiggy.android.feature.home.bookinghud.f.A(iArr2, f89601j))) {
            i(iArr2);
        }
    }

    public static void x(long[] jArr, long[] jArr2) {
        in.swiggy.android.menu.header.s.p(3, jArr, jArr2);
        jArr2[6] = jArr[3] & 1;
    }

    public static void y(long[] jArr, long[] jArr2) {
        in.swiggy.android.menu.header.s.p(6, jArr, jArr2);
        jArr2[12] = in.swiggy.android.menu.header.s.n((int) jArr[6]);
    }

    public static void z(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArr4 = new int[8];
        in.swiggy.android.notificationkit.processors.b.y(iArr, iArr2, iArr4);
        K(iArr4, iArr3);
    }
}
