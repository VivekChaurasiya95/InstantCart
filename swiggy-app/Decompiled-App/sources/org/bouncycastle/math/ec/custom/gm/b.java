package org.bouncycastle.math.ec.custom.gm;

import in.swiggy.android.nux.loginlimit.h;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f89581a = {-1, -1, 0, -1, -1, -1, -1, -2};
    public static final int[] b = {1, 0, -2, 1, 1, -2, 0, 2, -2, -3, 3, -2, -1, -1, 0, -2};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (h.i(iArr, iArr2, iArr3) != 0 || ((iArr3[7] >>> 1) >= Integer.MAX_VALUE && h.G(iArr3, f89581a))) {
            b(iArr3);
        }
    }

    public static void b(int[] iArr) {
        long j2 = (((long) iArr[0]) & 4294967295L) + 1;
        iArr[0] = (int) j2;
        long j3 = j2 >> 32;
        if (j3 != 0) {
            long j4 = j3 + (((long) iArr[1]) & 4294967295L);
            iArr[1] = (int) j4;
            j3 = j4 >> 32;
        }
        long j5 = ((((long) iArr[2]) & 4294967295L) - 1) + j3;
        iArr[2] = (int) j5;
        long j6 = (((long) iArr[3]) & 4294967295L) + 1 + (j5 >> 32);
        iArr[3] = (int) j6;
        long j7 = j6 >> 32;
        if (j7 != 0) {
            long j8 = j7 + (((long) iArr[4]) & 4294967295L);
            iArr[4] = (int) j8;
            long j9 = (j8 >> 32) + (((long) iArr[5]) & 4294967295L);
            iArr[5] = (int) j9;
            long j10 = (j9 >> 32) + (((long) iArr[6]) & 4294967295L);
            iArr[6] = (int) j10;
            j7 = j10 >> 32;
        }
        iArr[7] = (int) ((4294967295L & ((long) iArr[7])) + 1 + j7);
    }

    public static void c(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArr4 = new int[16];
        h.O(iArr, iArr2, iArr4);
        d(iArr4, iArr3);
    }

    public static void d(int[] iArr, int[] iArr2) {
        long j2 = ((long) iArr[8]) & 4294967295L;
        long j3 = ((long) iArr[9]) & 4294967295L;
        long j4 = ((long) iArr[10]) & 4294967295L;
        long j5 = ((long) iArr[11]) & 4294967295L;
        long j6 = ((long) iArr[12]) & 4294967295L;
        long j7 = ((long) iArr[13]) & 4294967295L;
        long j8 = ((long) iArr[14]) & 4294967295L;
        long j9 = ((long) iArr[15]) & 4294967295L;
        long j10 = j4 + j5;
        long j11 = j7 + j8;
        long j12 = j11 + (j9 << 1);
        long j13 = j2 + j3 + j11;
        long j14 = j10 + j6 + j9 + j13;
        long j15 = (((long) iArr[0]) & 4294967295L) + j14 + j7 + j8 + j9;
        iArr2[0] = (int) j15;
        long j16 = (((((long) iArr[1]) & 4294967295L) + j14) - j2) + j8 + j9 + (j15 >> 32);
        iArr2[1] = (int) j16;
        long j17 = ((((long) iArr[2]) & 4294967295L) - j13) + (j16 >> 32);
        iArr2[2] = (int) j17;
        long j18 = ((((((long) iArr[3]) & 4294967295L) + j14) - j3) - j4) + j7 + (j17 >> 32);
        iArr2[3] = (int) j18;
        long j19 = ((((((long) iArr[4]) & 4294967295L) + j14) - j10) - j2) + j8 + (j18 >> 32);
        iArr2[4] = (int) j19;
        long j20 = (((long) iArr[5]) & 4294967295L) + j12 + j4 + (j19 >> 32);
        iArr2[5] = (int) j20;
        long j21 = (((long) iArr[6]) & 4294967295L) + j5 + j8 + j9 + (j20 >> 32);
        iArr2[6] = (int) j21;
        long j22 = (((long) iArr[7]) & 4294967295L) + j14 + j12 + j6 + (j21 >> 32);
        iArr2[7] = (int) j22;
        e((int) (j22 >> 32), iArr2);
    }

    public static void e(int i2, int[] iArr) {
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
            long j7 = ((((long) iArr[2]) & 4294967295L) - j3) + j5;
            iArr[2] = (int) j7;
            long j8 = (((long) iArr[3]) & 4294967295L) + j3 + (j7 >> 32);
            iArr[3] = (int) j8;
            long j9 = j8 >> 32;
            if (j9 != 0) {
                long j10 = j9 + (((long) iArr[4]) & 4294967295L);
                iArr[4] = (int) j10;
                long j11 = (j10 >> 32) + (((long) iArr[5]) & 4294967295L);
                iArr[5] = (int) j11;
                long j12 = (j11 >> 32) + (((long) iArr[6]) & 4294967295L);
                iArr[6] = (int) j12;
                j9 = j12 >> 32;
            }
            long j13 = (4294967295L & ((long) iArr[7])) + j3 + j9;
            iArr[7] = (int) j13;
            j2 = j13 >> 32;
        } else {
            j2 = 0;
        }
        if (j2 != 0 || ((iArr[7] >>> 1) >= Integer.MAX_VALUE && h.G(iArr, f89581a))) {
            b(iArr);
        }
    }

    public static void f(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[16];
        h.T(iArr, iArr3);
        d(iArr3, iArr2);
    }

    public static void g(int i2, int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[16];
        h.T(iArr, iArr3);
        while (true) {
            d(iArr3, iArr2);
            i2--;
            if (i2 <= 0) {
                return;
            } else {
                h.T(iArr2, iArr3);
            }
        }
    }

    public static void h(int[] iArr, int[] iArr2, int[] iArr3) {
        if (h.U(iArr, iArr2, iArr3) != 0) {
            long j2 = (((long) iArr3[0]) & 4294967295L) - 1;
            iArr3[0] = (int) j2;
            long j3 = j2 >> 32;
            if (j3 != 0) {
                long j4 = j3 + (((long) iArr3[1]) & 4294967295L);
                iArr3[1] = (int) j4;
                j3 = j4 >> 32;
            }
            long j5 = (((long) iArr3[2]) & 4294967295L) + 1 + j3;
            iArr3[2] = (int) j5;
            long j6 = ((((long) iArr3[3]) & 4294967295L) - 1) + (j5 >> 32);
            iArr3[3] = (int) j6;
            long j7 = j6 >> 32;
            if (j7 != 0) {
                long j8 = j7 + (((long) iArr3[4]) & 4294967295L);
                iArr3[4] = (int) j8;
                long j9 = (j8 >> 32) + (((long) iArr3[5]) & 4294967295L);
                iArr3[5] = (int) j9;
                long j10 = (j9 >> 32) + (((long) iArr3[6]) & 4294967295L);
                iArr3[6] = (int) j10;
                j7 = j10 >> 32;
            }
            iArr3[7] = (int) (((4294967295L & ((long) iArr3[7])) - 1) + j7);
        }
    }
}
