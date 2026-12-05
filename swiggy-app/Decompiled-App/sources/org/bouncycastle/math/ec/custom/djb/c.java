package org.bouncycastle.math.ec.custom.djb;

import in.swiggy.android.nux.loginlimit.h;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f89574a = {-19, -1, -1, -1, -1, -1, -1, Integer.MAX_VALUE};
    public static final int[] b = {361, 0, 0, 0, 0, 0, 0, 0, -19, -1, -1, -1, -1, -1, -1, 1073741823};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArr4 = new int[16];
        h.O(iArr, iArr2, iArr4);
        b(iArr4, iArr3);
    }

    public static void b(int[] iArr, int[] iArr2) {
        int i2 = iArr[7];
        int i3 = i2;
        int i4 = 0;
        while (i4 < 8) {
            int i5 = iArr[8 + i4];
            iArr2[i4] = (i3 >>> 31) | (i5 << 1);
            i4++;
            i3 = i5;
        }
        long j2 = ((((long) iArr2[0]) & 4294967295L) * 19) + (((long) iArr[0]) & 4294967295L);
        iArr2[0] = (int) j2;
        long j3 = ((((long) iArr2[1]) & 4294967295L) * 19) + (((long) iArr[1]) & 4294967295L) + (j2 >>> 32);
        iArr2[1] = (int) j3;
        long j4 = ((((long) iArr2[2]) & 4294967295L) * 19) + (((long) iArr[2]) & 4294967295L) + (j3 >>> 32);
        iArr2[2] = (int) j4;
        long j5 = ((((long) iArr2[3]) & 4294967295L) * 19) + (((long) iArr[3]) & 4294967295L) + (j4 >>> 32);
        iArr2[3] = (int) j5;
        long j6 = ((((long) iArr2[4]) & 4294967295L) * 19) + (((long) iArr[4]) & 4294967295L) + (j5 >>> 32);
        iArr2[4] = (int) j6;
        long j7 = ((((long) iArr2[5]) & 4294967295L) * 19) + (((long) iArr[5]) & 4294967295L) + (j6 >>> 32);
        iArr2[5] = (int) j7;
        long j8 = ((((long) iArr2[6]) & 4294967295L) * 19) + (((long) iArr[6]) & 4294967295L) + (j7 >>> 32);
        iArr2[6] = (int) j8;
        long j9 = (19 * (((long) iArr2[7]) & 4294967295L)) + (4294967295L & ((long) iArr[7])) + (j8 >>> 32);
        int i6 = (int) j9;
        iArr2[7] = i6;
        iArr2[7] = in.swiggy.android.orderdetails.utils.b.l(7, (((i6 >>> 31) - (i2 >>> 31)) + (((int) (j9 >>> 32)) << 1)) * 19, iArr2) + (Integer.MAX_VALUE & i6);
        if (h.G(iArr2, f89574a)) {
            f(iArr2);
        }
    }

    public static void c(int i2, int[] iArr) {
        int i3 = iArr[7];
        iArr[7] = in.swiggy.android.orderdetails.utils.b.l(7, ((i2 << 1) | (i3 >>> 31)) * 19, iArr) + (i3 & Integer.MAX_VALUE);
        if (h.G(iArr, f89574a)) {
            f(iArr);
        }
    }

    public static void d(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[16];
        h.T(iArr, iArr3);
        b(iArr3, iArr2);
    }

    public static void e(int i2, int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[16];
        h.T(iArr, iArr3);
        while (true) {
            b(iArr3, iArr2);
            i2--;
            if (i2 <= 0) {
                return;
            } else {
                h.T(iArr2, iArr3);
            }
        }
    }

    public static void f(int[] iArr) {
        long j2 = (((long) iArr[0]) & 4294967295L) + 19;
        iArr[0] = (int) j2;
        long jD = j2 >> 32;
        if (jD != 0) {
            jD = in.swiggy.android.orderdetails.utils.b.D(7, 1, iArr);
        }
        iArr[7] = (int) (((((long) iArr[7]) & 4294967295L) - 2147483648L) + jD);
    }

    public static void g(int[] iArr, int[] iArr2, int[] iArr3) {
        if (h.U(iArr, iArr2, iArr3) != 0) {
            long j2 = (((long) iArr3[0]) & 4294967295L) - 19;
            iArr3[0] = (int) j2;
            long jO = j2 >> 32;
            if (jO != 0) {
                jO = in.swiggy.android.orderdetails.utils.b.o(7, 1, iArr3);
            }
            iArr3[7] = (int) ((4294967295L & ((long) iArr3[7])) + 2147483648L + jO);
        }
    }

    public static void h(int[] iArr, int[] iArr2) {
        in.swiggy.android.orderdetails.utils.b.W(8, 0, iArr, iArr2);
        if (h.G(iArr2, f89574a)) {
            f(iArr2);
        }
    }
}
