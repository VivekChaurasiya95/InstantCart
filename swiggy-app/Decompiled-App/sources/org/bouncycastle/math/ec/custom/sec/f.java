package org.bouncycastle.math.ec.custom.sec;

/* JADX INFO: loaded from: classes8.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f89620a = {Integer.MAX_VALUE, -1, -1, -1, -1};
    public static final int[] b = {1, 1073741825, 0, 0, 0, -2, -2, -1, -1, -1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f89621c = {-1, -1073741826, -1, -1, -1, 1, 1};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f89622d = {-4553, -2, -1, -1, -1, -1};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f89623e = {20729809, 9106, 1, 0, 0, 0, -9106, -3, -1, -1, -1, -1};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f89624f = {-20729809, -9107, -2, -1, -1, -1, 9105, 2};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f89625g = {-6803, -2, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f89626h = {46280809, 13606, 1, 0, 0, 0, 0, -13606, -3, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f89627i = {-46280809, -13607, -2, -1, -1, -1, -1, 13605, 2};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int[] f89628j = {-977, -2, -1, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f89629k = {954529, 1954, 1, 0, 0, 0, 0, 0, -1954, -3, -1, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f89630l = {-954529, -1955, -2, -1, -1, -1, -1, -1, 1953, 2};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f89631m = {-1, 0, 0, -1, -2, -1, -1, -1, -1, -1, -1, -1};
    public static final int[] n = {1, -2, 0, 2, 0, -2, 0, 2, 1, 0, 0, 0, -2, 1, 0, -2, -3, -1, -1, -1, -1, -1, -1, -1};
    public static final int[] o = {-1, 1, -1, -3, -1, 1, -1, -3, -2, -1, -1, -1, 1, -2, -1, 1, 2};
    public static final long[] p = {-5270498306774157648L, 5270498306774195053L, 19634136210L};
    public static final long[] q = {878416384462358536L, 3513665537849438403L, -9076969306111048948L, 585610922974906400L, 34087042};
    public static final long[] r = {3161836309350906777L, -7642453882179322845L, -3821226941089661423L, 7312758566309945096L, -556661012383879292L, 8945041530681231562L, -4750851271514160027L, 6847946401097695794L, 541669439031730457L};

    public static void A(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArr4 = new int[12];
        in.swiggy.android.nux.fragments.b.Y(iArr, iArr2, iArr4);
        N(iArr4, iArr3);
    }

    public static void B(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[10];
        m(jArr, jArr2, jArr4);
        O(jArr4, jArr3);
    }

    public static void C(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArr4 = new int[14];
        in.swiggy.android.feature.home.bookinghud.f.H(iArr, iArr2, iArr4);
        P(iArr4, iArr3);
    }

    public static void D(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[18];
        n(jArr, jArr2, jArr4);
        Q(jArr4, jArr3);
    }

    public static void E(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArr4 = new int[16];
        in.swiggy.android.nux.loginlimit.h.O(iArr, iArr2, iArr4);
        R(iArr4, iArr3);
    }

    public static void F(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[8];
        o(jArr, jArr2, jArr4);
        S(jArr4, jArr3);
    }

    public static void G(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArr4 = new int[24];
        in.swiggy.android.swiggylynx.utils.f.A(iArr, iArr2, iArr4);
        T(iArr4, iArr3);
    }

    public static void H(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[8];
        p(jArr, jArr2, jArr4);
        U(jArr4, jArr3);
    }

    public static void I(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[18];
        n(jArr, jArr2, jArr4);
        f(jArr3, jArr4, jArr3);
    }

    public static void J(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[18];
        q(jArr, jArr2, jArr4);
        Q(jArr4, jArr3);
    }

    public static long[] K(long[] jArr) {
        long j2;
        long[] jArr2 = new long[288];
        int i2 = 0;
        System.arraycopy(jArr, 0, jArr2, 9, 9);
        int i3 = 7;
        int i4 = 0;
        while (true) {
            j2 = 0;
            if (i3 <= 0) {
                break;
            }
            int i5 = i4 + 18;
            int i6 = i5 >>> 1;
            int i7 = 0;
            while (i7 < 9) {
                long j3 = jArr2[i6 + i7];
                jArr2[i5 + i7] = (j2 >>> 63) | (j3 << 1);
                i7++;
                j2 = j3;
            }
            int i8 = i4 + 26;
            long j4 = jArr2[i8];
            long j5 = j4 >>> 59;
            jArr2[i5] = ((j5 << 10) ^ (((j5 << 2) ^ j5) ^ (j5 << 5))) ^ jArr2[i5];
            jArr2[i8] = j4 & 576460752303423487L;
            int i9 = i4 + 27;
            for (int i10 = 0; i10 < 9; i10++) {
                jArr2[i9 + i10] = jArr2[9 + i10] ^ jArr2[i5 + i10];
            }
            i3--;
            i4 = i5;
        }
        while (i2 < 144) {
            long j6 = jArr2[i2];
            jArr2[144 + i2] = (j2 >>> (-4)) | (j6 << 4);
            i2++;
            j2 = j6;
        }
        return jArr2;
    }

    public static void L(int[] iArr, int[] iArr2) {
        long j2 = ((long) iArr[5]) & 4294967295L;
        long j3 = ((long) iArr[6]) & 4294967295L;
        long j4 = ((long) iArr[7]) & 4294967295L;
        long j5 = ((long) iArr[8]) & 4294967295L;
        long j6 = ((long) iArr[9]) & 4294967295L;
        long j7 = (((long) iArr[0]) & 4294967295L) + j2 + (j2 << 31);
        iArr2[0] = (int) j7;
        long j8 = (((long) iArr[1]) & 4294967295L) + j3 + (j3 << 31) + (j7 >>> 32);
        iArr2[1] = (int) j8;
        long j9 = (((long) iArr[2]) & 4294967295L) + j4 + (j4 << 31) + (j8 >>> 32);
        iArr2[2] = (int) j9;
        long j10 = (((long) iArr[3]) & 4294967295L) + j5 + (j5 << 31) + (j9 >>> 32);
        iArr2[3] = (int) j10;
        long j11 = (4294967295L & ((long) iArr[4])) + j6 + (j6 << 31) + (j10 >>> 32);
        iArr2[4] = (int) j11;
        V((int) (j11 >>> 32), iArr2);
    }

    public static void M(long[] jArr, long[] jArr2) {
        long j2 = jArr[0];
        long j3 = jArr[1];
        long j4 = jArr[2];
        long j5 = jArr[3];
        long j6 = jArr[4];
        long j7 = jArr[5];
        long j8 = j5 ^ ((((j7 >>> 35) ^ (j7 >>> 32)) ^ (j7 >>> 29)) ^ (j7 >>> 28));
        long j9 = (j4 ^ ((((j7 << 29) ^ (j7 << 32)) ^ (j7 << 35)) ^ (j7 << 36))) ^ ((j6 >>> 28) ^ (((j6 >>> 35) ^ (j6 >>> 32)) ^ (j6 >>> 29)));
        long j10 = j2 ^ ((((j8 << 29) ^ (j8 << 32)) ^ (j8 << 35)) ^ (j8 << 36));
        long j11 = (j3 ^ ((((j6 << 29) ^ (j6 << 32)) ^ (j6 << 35)) ^ (j6 << 36))) ^ ((j8 >>> 28) ^ (((j8 >>> 35) ^ (j8 >>> 32)) ^ (j8 >>> 29)));
        long j12 = j9 >>> 35;
        jArr2[0] = (((j10 ^ j12) ^ (j12 << 3)) ^ (j12 << 6)) ^ (j12 << 7);
        jArr2[1] = j11;
        jArr2[2] = 34359738367L & j9;
    }

    public static void N(int[] iArr, int[] iArr2) {
        long j2 = ((long) iArr[6]) & 4294967295L;
        long j3 = (4553 * j2) + (((long) iArr[0]) & 4294967295L);
        int i2 = (int) j3;
        iArr2[0] = i2;
        long j4 = ((long) iArr[7]) & 4294967295L;
        long j5 = (4553 * j4) + j2 + (((long) iArr[1]) & 4294967295L) + (j3 >>> 32);
        int i3 = (int) j5;
        iArr2[1] = i3;
        long j6 = ((long) iArr[8]) & 4294967295L;
        long j7 = (4553 * j6) + j4 + (((long) iArr[2]) & 4294967295L) + (j5 >>> 32);
        int i4 = (int) j7;
        iArr2[2] = i4;
        long j8 = ((long) iArr[9]) & 4294967295L;
        long j9 = (4553 * j8) + j6 + (((long) iArr[3]) & 4294967295L) + (j7 >>> 32);
        int i5 = (int) j9;
        iArr2[3] = i5;
        long j10 = ((long) iArr[10]) & 4294967295L;
        long j11 = (4553 * j10) + j8 + (((long) iArr[4]) & 4294967295L) + (j9 >>> 32);
        iArr2[4] = (int) j11;
        long j12 = ((long) iArr[11]) & 4294967295L;
        long j13 = (4553 * j12) + j10 + (((long) iArr[5]) & 4294967295L) + (j11 >>> 32);
        iArr2[5] = (int) j13;
        long j14 = (j13 >>> 32) + j12;
        long j15 = j14 & 4294967295L;
        long j16 = (4553 * j15) + (((long) i2) & 4294967295L);
        iArr2[0] = (int) j16;
        long j17 = j14 >>> 32;
        long j18 = (4553 * j17) + j15 + (((long) i3) & 4294967295L) + (j16 >>> 32);
        iArr2[1] = (int) j18;
        long j19 = j17 + (((long) i4) & 4294967295L) + (j18 >>> 32);
        iArr2[2] = (int) j19;
        long j20 = (j19 >>> 32) + (((long) i5) & 4294967295L);
        iArr2[3] = (int) j20;
        if (((j20 >>> 32) == 0 ? 0 : in.swiggy.android.orderdetails.utils.b.E(6, 4, iArr2)) != 0 || (iArr2[5] == -1 && in.swiggy.android.nux.fragments.b.Q(iArr2, f89622d))) {
            in.swiggy.android.orderdetails.utils.b.g(6, 4553, iArr2);
        }
    }

    public static void O(long[] jArr, long[] jArr2) {
        long j2 = jArr[0];
        long j3 = jArr[1];
        long j4 = jArr[2];
        long j5 = jArr[3];
        long j6 = jArr[4];
        long j7 = jArr[5];
        long j8 = jArr[6];
        long j9 = jArr[7];
        long j10 = jArr[8];
        long j11 = j6 ^ ((((j10 >>> 27) ^ (j10 >>> 22)) ^ (j10 >>> 20)) ^ (j10 >>> 15));
        long j12 = j2 ^ ((((j7 << 37) ^ (j7 << 42)) ^ (j7 << 44)) ^ (j7 << 49));
        long j13 = (j3 ^ ((((j8 << 37) ^ (j8 << 42)) ^ (j8 << 44)) ^ (j8 << 49))) ^ ((((j7 >>> 27) ^ (j7 >>> 22)) ^ (j7 >>> 20)) ^ (j7 >>> 15));
        long j14 = j11 >>> 27;
        jArr2[0] = (((j12 ^ j14) ^ (j14 << 5)) ^ (j14 << 7)) ^ (j14 << 12);
        jArr2[1] = j13;
        jArr2[2] = (j4 ^ ((((j9 << 37) ^ (j9 << 42)) ^ (j9 << 44)) ^ (j9 << 49))) ^ ((((j8 >>> 27) ^ (j8 >>> 22)) ^ (j8 >>> 20)) ^ (j8 >>> 15));
        jArr2[3] = (j5 ^ ((((j10 << 37) ^ (j10 << 42)) ^ (j10 << 44)) ^ (j10 << 49))) ^ ((((j9 >>> 27) ^ (j9 >>> 22)) ^ (j9 >>> 20)) ^ (j9 >>> 15));
        jArr2[4] = 134217727 & j11;
    }

    public static void P(int[] iArr, int[] iArr2) {
        long j2 = ((long) iArr[7]) & 4294967295L;
        long j3 = (6803 * j2) + (((long) iArr[0]) & 4294967295L);
        int i2 = (int) j3;
        iArr2[0] = i2;
        long j4 = ((long) iArr[8]) & 4294967295L;
        long j5 = (6803 * j4) + j2 + (((long) iArr[1]) & 4294967295L) + (j3 >>> 32);
        int i3 = (int) j5;
        iArr2[1] = i3;
        long j6 = ((long) iArr[9]) & 4294967295L;
        long j7 = (6803 * j6) + j4 + (((long) iArr[2]) & 4294967295L) + (j5 >>> 32);
        int i4 = (int) j7;
        iArr2[2] = i4;
        long j8 = ((long) iArr[10]) & 4294967295L;
        long j9 = (6803 * j8) + j6 + (((long) iArr[3]) & 4294967295L) + (j7 >>> 32);
        int i5 = (int) j9;
        iArr2[3] = i5;
        long j10 = ((long) iArr[11]) & 4294967295L;
        long j11 = (6803 * j10) + j8 + (((long) iArr[4]) & 4294967295L) + (j9 >>> 32);
        iArr2[4] = (int) j11;
        long j12 = ((long) iArr[12]) & 4294967295L;
        long j13 = (6803 * j12) + j10 + (((long) iArr[5]) & 4294967295L) + (j11 >>> 32);
        iArr2[5] = (int) j13;
        long j14 = ((long) iArr[13]) & 4294967295L;
        long j15 = (6803 * j14) + j12 + (((long) iArr[6]) & 4294967295L) + (j13 >>> 32);
        iArr2[6] = (int) j15;
        long j16 = (j15 >>> 32) + j14;
        long j17 = j16 & 4294967295L;
        long j18 = (6803 * j17) + (((long) i2) & 4294967295L);
        iArr2[0] = (int) j18;
        long j19 = j16 >>> 32;
        long j20 = (6803 * j19) + j17 + (((long) i3) & 4294967295L) + (j18 >>> 32);
        iArr2[1] = (int) j20;
        long j21 = j19 + (((long) i4) & 4294967295L) + (j20 >>> 32);
        iArr2[2] = (int) j21;
        long j22 = (j21 >>> 32) + (((long) i5) & 4294967295L);
        iArr2[3] = (int) j22;
        if (((j22 >>> 32) == 0 ? 0 : in.swiggy.android.orderdetails.utils.b.E(7, 4, iArr2)) != 0 || (iArr2[6] == -1 && in.swiggy.android.feature.home.bookinghud.f.A(iArr2, f89625g))) {
            in.swiggy.android.orderdetails.utils.b.g(7, 6803, iArr2);
        }
    }

    public static void Q(long[] jArr, long[] jArr2) {
        long j2 = jArr[9];
        long j3 = jArr[17];
        long j4 = (((j2 ^ (j3 >>> 59)) ^ (j3 >>> 57)) ^ (j3 >>> 54)) ^ (j3 >>> 49);
        long j5 = (j3 << 15) ^ (((jArr[8] ^ (j3 << 5)) ^ (j3 << 7)) ^ (j3 << 10));
        for (int i2 = 16; i2 >= 10; i2--) {
            long j6 = jArr[i2];
            jArr2[i2 - 8] = (((j5 ^ (j6 >>> 59)) ^ (j6 >>> 57)) ^ (j6 >>> 54)) ^ (j6 >>> 49);
            j5 = (((jArr[i2 - 9] ^ (j6 << 5)) ^ (j6 << 7)) ^ (j6 << 10)) ^ (j6 << 15);
        }
        jArr2[1] = (((j5 ^ (j4 >>> 59)) ^ (j4 >>> 57)) ^ (j4 >>> 54)) ^ (j4 >>> 49);
        long j7 = (j4 << 15) ^ (((jArr[0] ^ (j4 << 5)) ^ (j4 << 7)) ^ (j4 << 10));
        long j8 = jArr2[8];
        long j9 = j8 >>> 59;
        jArr2[0] = (((j7 ^ j9) ^ (j9 << 2)) ^ (j9 << 5)) ^ (j9 << 10);
        jArr2[8] = 576460752303423487L & j8;
    }

    public static void R(int[] iArr, int[] iArr2) {
        long j2 = ((long) iArr[8]) & 4294967295L;
        long j3 = (977 * j2) + (((long) iArr[0]) & 4294967295L);
        int i2 = (int) j3;
        iArr2[0] = i2;
        long j4 = ((long) iArr[9]) & 4294967295L;
        long j5 = (977 * j4) + j2 + (((long) iArr[1]) & 4294967295L) + (j3 >>> 32);
        int i3 = (int) j5;
        iArr2[1] = i3;
        long j6 = ((long) iArr[10]) & 4294967295L;
        long j7 = (977 * j6) + j4 + (((long) iArr[2]) & 4294967295L) + (j5 >>> 32);
        int i4 = (int) j7;
        iArr2[2] = i4;
        long j8 = ((long) iArr[11]) & 4294967295L;
        long j9 = (977 * j8) + j6 + (((long) iArr[3]) & 4294967295L) + (j7 >>> 32);
        int i5 = (int) j9;
        iArr2[3] = i5;
        long j10 = ((long) iArr[12]) & 4294967295L;
        long j11 = (977 * j10) + j8 + (((long) iArr[4]) & 4294967295L) + (j9 >>> 32);
        iArr2[4] = (int) j11;
        long j12 = ((long) iArr[13]) & 4294967295L;
        long j13 = (977 * j12) + j10 + (((long) iArr[5]) & 4294967295L) + (j11 >>> 32);
        iArr2[5] = (int) j13;
        long j14 = ((long) iArr[14]) & 4294967295L;
        long j15 = (977 * j14) + j12 + (((long) iArr[6]) & 4294967295L) + (j13 >>> 32);
        iArr2[6] = (int) j15;
        long j16 = ((long) iArr[15]) & 4294967295L;
        long j17 = (977 * j16) + j14 + (((long) iArr[7]) & 4294967295L) + (j15 >>> 32);
        iArr2[7] = (int) j17;
        long j18 = (j17 >>> 32) + j16;
        long j19 = j18 & 4294967295L;
        long j20 = (977 * j19) + (((long) i2) & 4294967295L);
        iArr2[0] = (int) j20;
        long j21 = j18 >>> 32;
        long j22 = (977 * j21) + j19 + (((long) i3) & 4294967295L) + (j20 >>> 32);
        iArr2[1] = (int) j22;
        long j23 = j21 + (((long) i4) & 4294967295L) + (j22 >>> 32);
        iArr2[2] = (int) j23;
        long j24 = (j23 >>> 32) + (((long) i5) & 4294967295L);
        iArr2[3] = (int) j24;
        if (((j24 >>> 32) == 0 ? 0 : in.swiggy.android.orderdetails.utils.b.E(8, 4, iArr2)) != 0 || (iArr2[7] == -1 && in.swiggy.android.nux.loginlimit.h.G(iArr2, f89628j))) {
            in.swiggy.android.orderdetails.utils.b.g(8, 977, iArr2);
        }
    }

    public static void S(long[] jArr, long[] jArr2) {
        long j2 = jArr[0];
        long j3 = jArr[1];
        long j4 = jArr[2];
        long j5 = jArr[3];
        long j6 = j4 ^ ((j5 >>> 40) ^ (j5 >>> 49));
        long j7 = j2 ^ ((j6 << 15) ^ (j6 << 24));
        long j8 = (j3 ^ ((j5 << 15) ^ (j5 << 24))) ^ ((j6 >>> 40) ^ (j6 >>> 49));
        long j9 = j8 >>> 49;
        jArr2[0] = (j7 ^ j9) ^ (j9 << 9);
        jArr2[1] = 562949953421311L & j8;
    }

    public static void T(int[] iArr, int[] iArr2) {
        long j2 = ((long) iArr[16]) & 4294967295L;
        long j3 = ((long) iArr[17]) & 4294967295L;
        long j4 = ((long) iArr[18]) & 4294967295L;
        long j5 = ((long) iArr[19]) & 4294967295L;
        long j6 = ((long) iArr[20]) & 4294967295L;
        long j7 = ((long) iArr[21]) & 4294967295L;
        long j8 = ((long) iArr[22]) & 4294967295L;
        long j9 = ((long) iArr[23]) & 4294967295L;
        long j10 = ((((long) iArr[12]) & 4294967295L) + j6) - 1;
        long j11 = (((long) iArr[13]) & 4294967295L) + j8;
        long j12 = (((long) iArr[14]) & 4294967295L) + j8 + j9;
        long j13 = (((long) iArr[15]) & 4294967295L) + j9;
        long j14 = j3 + j7;
        long j15 = j7 - j9;
        long j16 = j8 - j9;
        long j17 = j10 + j15;
        long j18 = (((long) iArr[0]) & 4294967295L) + j17;
        iArr2[0] = (int) j18;
        long j19 = (((((long) iArr[1]) & 4294967295L) + j9) - j10) + j11 + (j18 >> 32);
        iArr2[1] = (int) j19;
        long j20 = (((((long) iArr[2]) & 4294967295L) - j7) - j11) + j12 + (j19 >> 32);
        iArr2[2] = (int) j20;
        long j21 = ((((long) iArr[3]) & 4294967295L) - j12) + j13 + j17 + (j20 >> 32);
        iArr2[3] = (int) j21;
        long j22 = (((((((long) iArr[4]) & 4294967295L) + j2) + j7) + j11) - j13) + j17 + (j21 >> 32);
        iArr2[4] = (int) j22;
        long j23 = ((((long) iArr[5]) & 4294967295L) - j2) + j11 + j12 + j14 + (j22 >> 32);
        iArr2[5] = (int) j23;
        long j24 = (((((long) iArr[6]) & 4294967295L) + j4) - j3) + j12 + j13 + (j23 >> 32);
        iArr2[6] = (int) j24;
        long j25 = ((((((long) iArr[7]) & 4294967295L) + j2) + j5) - j4) + j13 + (j24 >> 32);
        iArr2[7] = (int) j25;
        long j26 = (((((((long) iArr[8]) & 4294967295L) + j2) + j3) + j6) - j5) + (j25 >> 32);
        iArr2[8] = (int) j26;
        long j27 = (((((long) iArr[9]) & 4294967295L) + j4) - j6) + j14 + (j26 >> 32);
        iArr2[9] = (int) j27;
        long j28 = ((((((long) iArr[10]) & 4294967295L) + j4) + j5) - j15) + j16 + (j27 >> 32);
        iArr2[10] = (int) j28;
        long j29 = ((((((long) iArr[11]) & 4294967295L) + j5) + j6) - j16) + (j28 >> 32);
        iArr2[11] = (int) j29;
        Z((int) ((j29 >> 32) + 1), iArr2);
    }

    public static void U(long[] jArr, long[] jArr2) {
        long j2 = jArr[0];
        long j3 = jArr[1];
        long j4 = jArr[2];
        long j5 = jArr[3];
        long j6 = jArr[4];
        long j7 = jArr[5];
        long j8 = jArr[6];
        long j9 = jArr[7];
        long j10 = j7 ^ (j9 >>> 31);
        long j11 = (j6 ^ ((j9 >>> 41) ^ (j9 << 33))) ^ (j8 >>> 31);
        long j12 = ((j5 ^ (j9 << 23)) ^ ((j8 >>> 41) ^ (j8 << 33))) ^ (j10 >>> 31);
        long j13 = j2 ^ (j11 << 23);
        long j14 = (j3 ^ (j10 << 23)) ^ ((j11 >>> 41) ^ (j11 << 33));
        long j15 = ((j4 ^ (j8 << 23)) ^ ((j10 >>> 41) ^ (j10 << 33))) ^ (j11 >>> 31);
        long j16 = j12 >>> 41;
        jArr2[0] = j13 ^ j16;
        jArr2[1] = (j16 << 10) ^ j14;
        jArr2[2] = j15;
        jArr2[3] = 2199023255551L & j12;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0034  */
    public static void V(int i2, int[] iArr) {
        if (i2 == 0) {
            if (iArr[4] == -1) {
                return;
            } else {
                return;
            }
        }
        long j2 = ((((long) i2) & 4294967295L) * 2147483649L) + (((long) iArr[0]) & 4294967295L);
        iArr[0] = (int) j2;
        long j3 = (j2 >>> 32) + (4294967295L & ((long) iArr[1]));
        iArr[1] = (int) j3;
        if (((j3 >>> 32) != 0 ? in.swiggy.android.orderdetails.utils.b.E(5, 2, iArr) : 0) == 0) {
            if (iArr[4] == -1 || !in.swiggy.android.feature.fingerprint.e.S(iArr, f89620a)) {
                return;
            }
        }
        in.swiggy.android.orderdetails.utils.b.l(5, -2147483647, iArr);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003c  */
    public static void W(int i2, int[] iArr) {
        if (i2 == 0) {
            if (iArr[5] == -1) {
                return;
            } else {
                return;
            }
        }
        long j2 = ((long) i2) & 4294967295L;
        long j3 = (4553 * j2) + (((long) iArr[0]) & 4294967295L);
        iArr[0] = (int) j3;
        long j4 = j2 + (((long) iArr[1]) & 4294967295L) + (j3 >>> 32);
        iArr[1] = (int) j4;
        long j5 = (j4 >>> 32) + (4294967295L & ((long) iArr[2]));
        iArr[2] = (int) j5;
        if (((j5 >>> 32) != 0 ? in.swiggy.android.orderdetails.utils.b.E(6, 3, iArr) : 0) == 0) {
            if (iArr[5] == -1 || !in.swiggy.android.nux.fragments.b.Q(iArr, f89622d)) {
                return;
            }
        }
        in.swiggy.android.orderdetails.utils.b.g(6, 4553, iArr);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003c  */
    public static void X(int i2, int[] iArr) {
        if (i2 == 0) {
            if (iArr[6] == -1) {
                return;
            } else {
                return;
            }
        }
        long j2 = ((long) i2) & 4294967295L;
        long j3 = (6803 * j2) + (((long) iArr[0]) & 4294967295L);
        iArr[0] = (int) j3;
        long j4 = j2 + (((long) iArr[1]) & 4294967295L) + (j3 >>> 32);
        iArr[1] = (int) j4;
        long j5 = (j4 >>> 32) + (4294967295L & ((long) iArr[2]));
        iArr[2] = (int) j5;
        if (((j5 >>> 32) != 0 ? in.swiggy.android.orderdetails.utils.b.E(7, 3, iArr) : 0) == 0) {
            if (iArr[6] == -1 || !in.swiggy.android.feature.home.bookinghud.f.A(iArr, f89625g)) {
                return;
            }
        }
        in.swiggy.android.orderdetails.utils.b.g(7, 6803, iArr);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003d  */
    public static void Y(int i2, int[] iArr) {
        if (i2 == 0) {
            if (iArr[7] == -1) {
                return;
            } else {
                return;
            }
        }
        long j2 = ((long) i2) & 4294967295L;
        long j3 = (977 * j2) + (((long) iArr[0]) & 4294967295L);
        iArr[0] = (int) j3;
        long j4 = j2 + (((long) iArr[1]) & 4294967295L) + (j3 >>> 32);
        iArr[1] = (int) j4;
        long j5 = (j4 >>> 32) + (4294967295L & ((long) iArr[2]));
        iArr[2] = (int) j5;
        if (((j5 >>> 32) != 0 ? in.swiggy.android.orderdetails.utils.b.E(8, 3, iArr) : 0) == 0) {
            if (iArr[7] == -1 || !in.swiggy.android.nux.loginlimit.h.G(iArr, f89628j)) {
                return;
            }
        }
        in.swiggy.android.orderdetails.utils.b.g(8, 977, iArr);
    }

    public static void Z(int i2, int[] iArr) {
        long j2;
        if (i2 != 0) {
            long j3 = ((long) i2) & 4294967295L;
            long j4 = (((long) iArr[0]) & 4294967295L) + j3;
            iArr[0] = (int) j4;
            long j5 = ((((long) iArr[1]) & 4294967295L) - j3) + (j4 >> 32);
            iArr[1] = (int) j5;
            long j6 = j5 >> 32;
            if (j6 != 0) {
                long j7 = j6 + (((long) iArr[2]) & 4294967295L);
                iArr[2] = (int) j7;
                j6 = j7 >> 32;
            }
            long j8 = (((long) iArr[3]) & 4294967295L) + j3 + j6;
            iArr[3] = (int) j8;
            long j9 = (4294967295L & ((long) iArr[4])) + j3 + (j8 >> 32);
            iArr[4] = (int) j9;
            j2 = j9 >> 32;
        } else {
            j2 = 0;
        }
        if ((j2 == 0 || in.swiggy.android.orderdetails.utils.b.D(12, 5, iArr) == 0) && !(iArr[11] == -1 && in.swiggy.android.orderdetails.utils.b.A(12, iArr, f89631m))) {
            return;
        }
        i(iArr);
    }

    public static void a(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i2 = 0; i2 < 9; i2++) {
            jArr3[i2] = jArr[i2] ^ jArr2[i2];
        }
    }

    public static void a0(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[10];
        in.swiggy.android.feature.fingerprint.e.s0(iArr, iArr3);
        L(iArr3, iArr2);
    }

    public static void b(long[] jArr, int i2, long[] jArr2, int i3, long[] jArr3, int i4) {
        for (int i5 = 0; i5 < 9; i5++) {
            int i6 = i4 + i5;
            jArr3[i6] = jArr3[i6] ^ (jArr[i2 + i5] ^ jArr2[i3 + i5]);
        }
    }

    public static void b0(long[] jArr, long[] jArr2) {
        long[] jArr3 = new long[9];
        w(jArr, jArr3);
        O(jArr3, jArr2);
    }

    public static void c(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i2 = 0; i2 < 9; i2++) {
            jArr3[i2] = jArr3[i2] ^ (jArr[i2] ^ jArr2[i2]);
        }
    }

    public static void c0(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[12];
        in.swiggy.android.nux.fragments.b.g0(iArr, iArr3);
        N(iArr3, iArr2);
    }

    public static void d(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr[3] ^ jArr2[3];
        jArr3[4] = jArr[4] ^ jArr2[4];
        jArr3[5] = jArr2[5] ^ jArr[5];
    }

    public static void d0(long[] jArr, long[] jArr2) {
        long[] jArr3 = new long[18];
        x(jArr, jArr3);
        Q(jArr3, jArr2);
    }

    public static void e(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr[3] ^ jArr2[3];
        jArr3[4] = jArr[4] ^ jArr2[4];
        jArr3[5] = jArr[5] ^ jArr2[5];
        jArr3[6] = jArr[6] ^ jArr2[6];
        jArr3[7] = jArr[7] ^ jArr2[7];
        jArr3[8] = jArr2[8] ^ jArr[8];
    }

    public static void e0(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[14];
        in.swiggy.android.feature.home.bookinghud.f.d0(iArr, iArr3);
        P(iArr3, iArr2);
    }

    public static void f(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i2 = 0; i2 < 18; i2++) {
            jArr3[i2] = jArr[i2] ^ jArr2[i2];
        }
    }

    public static void f0(long[] jArr, long[] jArr2) {
        long[] jArr3 = new long[8];
        in.swiggy.android.menu.header.s.p(4, jArr, jArr3);
        U(jArr3, jArr2);
    }

    public static void g(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr2[3] ^ jArr[3];
    }

    public static void g0(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[16];
        in.swiggy.android.nux.loginlimit.h.T(iArr, iArr3);
        R(iArr3, iArr2);
    }

    public static void h(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr[3] ^ jArr2[3];
        jArr3[4] = jArr[4] ^ jArr2[4];
        jArr3[5] = jArr[5] ^ jArr2[5];
        jArr3[6] = jArr[6] ^ jArr2[6];
        jArr3[7] = jArr2[7] ^ jArr[7];
    }

    public static void h0(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[24];
        in.swiggy.android.swiggylynx.utils.f.O(iArr, iArr3);
        T(iArr3, iArr2);
    }

    public static void i(int[] iArr) {
        long j2 = (((long) iArr[0]) & 4294967295L) + 1;
        iArr[0] = (int) j2;
        long j3 = ((((long) iArr[1]) & 4294967295L) - 1) + (j2 >> 32);
        iArr[1] = (int) j3;
        long j4 = j3 >> 32;
        if (j4 != 0) {
            long j5 = j4 + (((long) iArr[2]) & 4294967295L);
            iArr[2] = (int) j5;
            j4 = j5 >> 32;
        }
        long j6 = (((long) iArr[3]) & 4294967295L) + 1 + j4;
        iArr[3] = (int) j6;
        long j7 = (4294967295L & ((long) iArr[4])) + 1 + (j6 >> 32);
        iArr[4] = (int) j7;
        if ((j7 >> 32) != 0) {
            in.swiggy.android.orderdetails.utils.b.D(12, 5, iArr);
        }
    }

    public static void i0(int i2, int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[10];
        in.swiggy.android.feature.fingerprint.e.s0(iArr, iArr3);
        while (true) {
            L(iArr3, iArr2);
            i2--;
            if (i2 <= 0) {
                return;
            } else {
                in.swiggy.android.feature.fingerprint.e.s0(iArr2, iArr3);
            }
        }
    }

    public static void j(long[] jArr, long[] jArr2) {
        long j2 = jArr[0];
        long j3 = jArr[1];
        long j4 = jArr[2];
        long j5 = jArr[3];
        long j6 = jArr[4];
        jArr2[0] = j2 & 144115188075855871L;
        jArr2[1] = ((j2 >>> 57) ^ (j3 << 7)) & 144115188075855871L;
        jArr2[2] = ((j3 >>> 50) ^ (j4 << 14)) & 144115188075855871L;
        jArr2[3] = ((j4 >>> 43) ^ (j5 << 21)) & 144115188075855871L;
        jArr2[4] = (j5 >>> 36) ^ (j6 << 28);
    }

    public static void j0(int i2, long[] jArr, long[] jArr2) {
        long[] jArr3 = new long[6];
        in.swiggy.android.menu.header.s.p(3, jArr, jArr3);
        while (true) {
            M(jArr3, jArr2);
            i2--;
            if (i2 <= 0) {
                return;
            } else {
                in.swiggy.android.menu.header.s.p(3, jArr2, jArr3);
            }
        }
    }

    public static void k(long[] jArr, long[] jArr2) {
        long j2 = jArr[0];
        long j3 = jArr[1];
        long j4 = jArr[2];
        long j5 = jArr[3];
        jArr2[0] = j2 & 576460752303423487L;
        jArr2[1] = ((j2 >>> 59) ^ (j3 << 5)) & 576460752303423487L;
        jArr2[2] = ((j3 >>> 54) ^ (j4 << 10)) & 576460752303423487L;
        jArr2[3] = (j4 >>> 49) ^ (j5 << 15);
    }

    public static void k0(int i2, int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[12];
        in.swiggy.android.nux.fragments.b.g0(iArr, iArr3);
        while (true) {
            N(iArr3, iArr2);
            i2--;
            if (i2 <= 0) {
                return;
            } else {
                in.swiggy.android.nux.fragments.b.g0(iArr2, iArr3);
            }
        }
    }

    public static void l(long[] jArr, long[] jArr2, long[] jArr3) {
        long j2 = jArr[0];
        long j3 = jArr[1];
        long j4 = (j3 >>> 46) ^ (jArr[2] << 18);
        long j5 = ((j3 << 9) ^ (j2 >>> 55)) & 36028797018963967L;
        long j6 = j2 & 36028797018963967L;
        long j7 = jArr2[0];
        long j8 = jArr2[1];
        long j9 = (j8 >>> 46) ^ (jArr2[2] << 18);
        long j10 = ((j7 >>> 55) ^ (j8 << 9)) & 36028797018963967L;
        long j11 = j7 & 36028797018963967L;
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
        long j29 = (((j24 ^ j21) ^ (j28 << 4)) ^ (j28 << 1)) ^ (j27 >>> 55);
        long j30 = (j25 ^ j19) ^ (j29 >>> 55);
        long j31 = ((j27 & 36028797018963967L) >>> 1) ^ ((j29 & 1) << 54);
        long j32 = j31 ^ (j31 << 1);
        long j33 = j32 ^ (j32 << 2);
        long j34 = j33 ^ (j33 << 4);
        long j35 = j34 ^ (j34 << 8);
        long j36 = j35 ^ (j35 << 16);
        long j37 = (j36 ^ (j36 << 32)) & 36028797018963967L;
        long j38 = (((j29 & 36028797018963967L) >>> 1) ^ ((j30 & 1) << 54)) ^ (j37 >>> 54);
        long j39 = j38 ^ (j38 << 1);
        long j40 = j39 ^ (j39 << 2);
        long j41 = j40 ^ (j40 << 4);
        long j42 = j41 ^ (j41 << 8);
        long j43 = j42 ^ (j42 << 16);
        long j44 = 36028797018963967L & (j43 ^ (j43 << 32));
        long j45 = (j30 >>> 1) ^ (j44 >>> 54);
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
        jArr3[0] = j22 ^ (j52 << 55);
        jArr3[1] = (j52 >>> 9) ^ (j53 << 46);
        jArr3[2] = (j53 >>> 18) ^ (j54 << 37);
        jArr3[3] = (j54 >>> 27) ^ (j55 << 28);
        jArr3[4] = (j55 >>> 36) ^ (j56 << 19);
        jArr3[5] = j56 >>> 45;
    }

    public static void l0(int i2, long[] jArr, long[] jArr2) {
        long[] jArr3 = new long[9];
        w(jArr, jArr3);
        while (true) {
            O(jArr3, jArr2);
            i2--;
            if (i2 <= 0) {
                return;
            } else {
                w(jArr2, jArr3);
            }
        }
    }

    public static void m(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[5];
        long[] jArr5 = new long[5];
        j(jArr, jArr4);
        j(jArr2, jArr5);
        long[] jArr6 = new long[26];
        s(jArr3, jArr4[0], jArr5[0], jArr6, 0);
        s(jArr3, jArr4[1], jArr5[1], jArr6, 2);
        s(jArr3, jArr4[2], jArr5[2], jArr6, 4);
        s(jArr3, jArr4[3], jArr5[3], jArr6, 6);
        s(jArr3, jArr4[4], jArr5[4], jArr6, 8);
        long j2 = jArr4[0];
        long j3 = j2 ^ jArr4[1];
        long j4 = jArr5[0];
        long j5 = j4 ^ jArr5[1];
        long j6 = jArr4[2];
        long j7 = j2 ^ j6;
        long j8 = jArr5[2];
        long j9 = j4 ^ j8;
        long j10 = jArr4[4];
        long j11 = j6 ^ j10;
        long j12 = jArr5[4];
        long j13 = j8 ^ j12;
        long j14 = jArr4[3];
        long j15 = j14 ^ j10;
        long j16 = jArr5[3];
        long j17 = j16 ^ j12;
        s(jArr3, j7 ^ j14, j9 ^ j16, jArr6, 18);
        s(jArr3, j11 ^ jArr4[1], j13 ^ jArr5[1], jArr6, 20);
        long j18 = j3 ^ j15;
        long j19 = j5 ^ j17;
        long j20 = j18 ^ jArr4[2];
        long j21 = jArr5[2] ^ j19;
        s(jArr3, j18, j19, jArr6, 22);
        s(jArr3, j20, j21, jArr6, 24);
        s(jArr3, j3, j5, jArr6, 10);
        s(jArr3, j7, j9, jArr6, 12);
        s(jArr3, j11, j13, jArr6, 14);
        s(jArr3, j15, j17, jArr6, 16);
        long j22 = jArr6[0];
        jArr3[0] = j22;
        long j23 = jArr6[9];
        jArr3[9] = j23;
        long j24 = jArr6[0];
        long j25 = jArr6[1] ^ j24;
        long j26 = j25 ^ jArr6[2];
        long j27 = j26 ^ jArr6[10];
        jArr3[1] = j27;
        long j28 = jArr6[3] ^ jArr6[4];
        long j29 = j26 ^ (j28 ^ (jArr6[11] ^ jArr6[12]));
        jArr3[2] = j29;
        long j30 = j25 ^ j28;
        long j31 = jArr6[5] ^ jArr6[6];
        long j32 = jArr6[8];
        long j33 = (j30 ^ j31) ^ j32;
        long j34 = jArr6[13] ^ jArr6[14];
        long j35 = jArr6[18];
        long j36 = jArr6[22];
        long j37 = jArr6[24];
        long j38 = (j33 ^ j34) ^ ((j35 ^ j36) ^ j37);
        jArr3[3] = j38;
        long j39 = jArr6[7] ^ j32;
        long j40 = jArr6[9];
        long j41 = j39 ^ j40;
        long j42 = j41 ^ jArr6[17];
        jArr3[8] = j42;
        long j43 = (j41 ^ j31) ^ (jArr6[15] ^ jArr6[16]);
        jArr3[7] = j43;
        long j44 = jArr6[19] ^ jArr6[20];
        long j45 = jArr6[25];
        long j46 = jArr6[23];
        long j47 = j44 ^ (j45 ^ j37);
        long j48 = (j47 ^ (j35 ^ j46)) ^ (j43 ^ j27);
        jArr3[4] = j48;
        long j49 = jArr6[21];
        long j50 = (j47 ^ (j29 ^ j42)) ^ (j49 ^ j36);
        jArr3[5] = j50;
        long j51 = (((((j24 ^ j33) ^ j40) ^ j34) ^ j49) ^ j46) ^ j45;
        jArr3[6] = j51;
        jArr3[0] = j22 ^ (j27 << 57);
        jArr3[1] = (j27 >>> 7) ^ (j29 << 50);
        jArr3[2] = (j29 >>> 14) ^ (j38 << 43);
        jArr3[3] = (j38 >>> 21) ^ (j48 << 36);
        jArr3[4] = (j48 >>> 28) ^ (j50 << 29);
        jArr3[5] = (j50 >>> 35) ^ (j51 << 22);
        jArr3[6] = (j51 >>> 42) ^ (j43 << 15);
        jArr3[7] = (j43 >>> 49) ^ (j42 << 8);
        jArr3[8] = (j42 >>> 56) ^ (j23 << 1);
        jArr3[9] = j23 >>> 63;
    }

    public static void m0(int i2, int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[14];
        in.swiggy.android.feature.home.bookinghud.f.d0(iArr, iArr3);
        while (true) {
            P(iArr3, iArr2);
            i2--;
            if (i2 <= 0) {
                return;
            } else {
                in.swiggy.android.feature.home.bookinghud.f.d0(iArr2, iArr3);
            }
        }
    }

    public static void n(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[16];
        for (int i2 = 0; i2 < 9; i2++) {
            u(jArr4, jArr[i2], jArr2[i2], jArr3, i2 << 1);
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
        long j21 = j18 ^ jArr3[13];
        long j22 = j19 ^ jArr3[14];
        long j23 = j22 ^ j21;
        jArr3[7] = j23;
        long j24 = j21 ^ jArr3[15];
        long j25 = j22 ^ jArr3[16];
        long j26 = j25 ^ j24;
        jArr3[8] = j26;
        long j27 = (j24 ^ jArr3[17]) ^ j25;
        jArr3[9] = j2 ^ j27;
        jArr3[10] = j5 ^ j27;
        jArr3[11] = j8 ^ j27;
        jArr3[12] = j11 ^ j27;
        jArr3[13] = j14 ^ j27;
        jArr3[14] = j17 ^ j27;
        jArr3[15] = j20 ^ j27;
        jArr3[16] = j23 ^ j27;
        jArr3[17] = j26 ^ j27;
        u(jArr4, jArr[0] ^ jArr[1], jArr2[0] ^ jArr2[1], jArr3, 1);
        u(jArr4, jArr[0] ^ jArr[2], jArr2[0] ^ jArr2[2], jArr3, 2);
        u(jArr4, jArr[0] ^ jArr[3], jArr2[0] ^ jArr2[3], jArr3, 3);
        u(jArr4, jArr[1] ^ jArr[2], jArr2[1] ^ jArr2[2], jArr3, 3);
        u(jArr4, jArr[0] ^ jArr[4], jArr2[0] ^ jArr2[4], jArr3, 4);
        u(jArr4, jArr[1] ^ jArr[3], jArr2[1] ^ jArr2[3], jArr3, 4);
        u(jArr4, jArr[0] ^ jArr[5], jArr2[0] ^ jArr2[5], jArr3, 5);
        u(jArr4, jArr[1] ^ jArr[4], jArr2[1] ^ jArr2[4], jArr3, 5);
        u(jArr4, jArr[2] ^ jArr[3], jArr2[2] ^ jArr2[3], jArr3, 5);
        u(jArr4, jArr[0] ^ jArr[6], jArr2[0] ^ jArr2[6], jArr3, 6);
        u(jArr4, jArr[1] ^ jArr[5], jArr2[1] ^ jArr2[5], jArr3, 6);
        u(jArr4, jArr[2] ^ jArr[4], jArr2[2] ^ jArr2[4], jArr3, 6);
        u(jArr4, jArr[0] ^ jArr[7], jArr2[0] ^ jArr2[7], jArr3, 7);
        u(jArr4, jArr[1] ^ jArr[6], jArr2[1] ^ jArr2[6], jArr3, 7);
        u(jArr4, jArr[2] ^ jArr[5], jArr2[2] ^ jArr2[5], jArr3, 7);
        u(jArr4, jArr[3] ^ jArr[4], jArr2[3] ^ jArr2[4], jArr3, 7);
        u(jArr4, jArr[0] ^ jArr[8], jArr2[0] ^ jArr2[8], jArr3, 8);
        u(jArr4, jArr[1] ^ jArr[7], jArr2[1] ^ jArr2[7], jArr3, 8);
        u(jArr4, jArr[2] ^ jArr[6], jArr2[2] ^ jArr2[6], jArr3, 8);
        u(jArr4, jArr[3] ^ jArr[5], jArr2[3] ^ jArr2[5], jArr3, 8);
        u(jArr4, jArr[1] ^ jArr[8], jArr2[1] ^ jArr2[8], jArr3, 9);
        u(jArr4, jArr[2] ^ jArr[7], jArr2[2] ^ jArr2[7], jArr3, 9);
        u(jArr4, jArr[3] ^ jArr[6], jArr2[3] ^ jArr2[6], jArr3, 9);
        u(jArr4, jArr[4] ^ jArr[5], jArr2[4] ^ jArr2[5], jArr3, 9);
        u(jArr4, jArr[2] ^ jArr[8], jArr2[2] ^ jArr2[8], jArr3, 10);
        u(jArr4, jArr[3] ^ jArr[7], jArr2[3] ^ jArr2[7], jArr3, 10);
        u(jArr4, jArr[4] ^ jArr[6], jArr2[4] ^ jArr2[6], jArr3, 10);
        u(jArr4, jArr[3] ^ jArr[8], jArr2[3] ^ jArr2[8], jArr3, 11);
        u(jArr4, jArr[4] ^ jArr[7], jArr2[4] ^ jArr2[7], jArr3, 11);
        u(jArr4, jArr[5] ^ jArr[6], jArr2[5] ^ jArr2[6], jArr3, 11);
        u(jArr4, jArr[4] ^ jArr[8], jArr2[4] ^ jArr2[8], jArr3, 12);
        u(jArr4, jArr[5] ^ jArr[7], jArr2[5] ^ jArr2[7], jArr3, 12);
        u(jArr4, jArr[5] ^ jArr[8], jArr2[5] ^ jArr2[8], jArr3, 13);
        u(jArr4, jArr[6] ^ jArr[7], jArr2[6] ^ jArr2[7], jArr3, 13);
        u(jArr4, jArr[6] ^ jArr[8], jArr2[6] ^ jArr2[8], jArr3, 14);
        u(jArr4, jArr[7] ^ jArr[8], jArr2[7] ^ jArr2[8], jArr3, 15);
    }

    public static void n0(int i2, long[] jArr, long[] jArr2) {
        long[] jArr3 = new long[18];
        x(jArr, jArr3);
        while (true) {
            Q(jArr3, jArr2);
            i2--;
            if (i2 <= 0) {
                return;
            } else {
                x(jArr2, jArr3);
            }
        }
    }

    public static void o(long[] jArr, long[] jArr2, long[] jArr3) {
        long j2 = jArr[0];
        long j3 = ((jArr[1] << 7) ^ (j2 >>> 57)) & 144115188075855871L;
        long j4 = j2 & 144115188075855871L;
        long j5 = jArr2[0];
        long j6 = ((j5 >>> 57) ^ (jArr2[1] << 7)) & 144115188075855871L;
        long j7 = j5 & 144115188075855871L;
        long[] jArr4 = new long[6];
        t(jArr3, j4, j7, jArr4, 0);
        t(jArr3, j3, j6, jArr4, 2);
        t(jArr3, j4 ^ j3, j7 ^ j6, jArr4, 4);
        long j8 = jArr4[1] ^ jArr4[2];
        long j9 = jArr4[0];
        long j10 = jArr4[3];
        long j11 = (jArr4[4] ^ j9) ^ j8;
        long j12 = j8 ^ (jArr4[5] ^ j10);
        jArr3[0] = j9 ^ (j11 << 57);
        jArr3[1] = (j11 >>> 7) ^ (j12 << 50);
        jArr3[2] = (j12 >>> 14) ^ (j10 << 43);
        jArr3[3] = j10 >>> 21;
    }

    public static void o0(int i2, int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[16];
        in.swiggy.android.nux.loginlimit.h.T(iArr, iArr3);
        while (true) {
            R(iArr3, iArr2);
            i2--;
            if (i2 <= 0) {
                return;
            } else {
                in.swiggy.android.nux.loginlimit.h.T(iArr2, iArr3);
            }
        }
    }

    public static void p(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[4];
        long[] jArr5 = new long[4];
        k(jArr, jArr4);
        k(jArr2, jArr5);
        long[] jArr6 = new long[8];
        v(jArr6, jArr4[0], jArr5[0], jArr3, 0);
        v(jArr6, jArr4[1], jArr5[1], jArr3, 1);
        v(jArr6, jArr4[2], jArr5[2], jArr3, 2);
        v(jArr6, jArr4[3], jArr5[3], jArr3, 3);
        for (int i2 = 5; i2 > 0; i2--) {
            jArr3[i2] = jArr3[i2] ^ jArr3[i2 - 1];
        }
        v(jArr6, jArr4[0] ^ jArr4[1], jArr5[0] ^ jArr5[1], jArr3, 1);
        v(jArr6, jArr4[2] ^ jArr4[3], jArr5[2] ^ jArr5[3], jArr3, 3);
        for (int i3 = 7; i3 > 1; i3--) {
            jArr3[i3] = jArr3[i3] ^ jArr3[i3 - 2];
        }
        long j2 = jArr4[0] ^ jArr4[2];
        long j3 = jArr4[1] ^ jArr4[3];
        long j4 = jArr5[0] ^ jArr5[2];
        long j5 = jArr5[3] ^ jArr5[1];
        v(jArr6, j2 ^ j3, j4 ^ j5, jArr3, 3);
        long[] jArr7 = new long[3];
        v(jArr6, j2, j4, jArr7, 0);
        v(jArr6, j3, j5, jArr7, 1);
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
        jArr3[0] = j13 ^ (j14 << 59);
        jArr3[1] = (j14 >>> 5) ^ (j9 << 54);
        jArr3[2] = (j9 >>> 10) ^ (j10 << 49);
        jArr3[3] = (j10 >>> 15) ^ (j11 << 44);
        jArr3[4] = (j11 >>> 20) ^ (j12 << 39);
        jArr3[5] = (j12 >>> 25) ^ (j15 << 34);
        jArr3[6] = (j15 >>> 30) ^ (j16 << 29);
        jArr3[7] = j16 >>> 35;
    }

    public static void p0(int i2, long[] jArr, long[] jArr2) {
        long[] jArr3 = new long[4];
        in.swiggy.android.menu.header.s.p(2, jArr, jArr3);
        while (true) {
            S(jArr3, jArr2);
            i2--;
            if (i2 <= 0) {
                return;
            } else {
                in.swiggy.android.menu.header.s.p(2, jArr2, jArr3);
            }
        }
    }

    public static void q(long[] jArr, long[] jArr2, long[] jArr3) {
        int i2 = 56;
        while (true) {
            long j2 = 0;
            int i3 = 0;
            if (i2 < 0) {
                break;
            }
            for (int i4 = 1; i4 < 9; i4 += 2) {
                int i5 = (int) (jArr[i4] >>> i2);
                b(jArr2, (i5 & 15) * 9, jArr2, (((i5 >>> 4) & 15) + 16) * 9, jArr3, i4 - 1);
            }
            while (i3 < 16) {
                long j3 = jArr3[i3];
                jArr3[i3] = (j2 >>> (-8)) | (j3 << 8);
                i3++;
                j2 = j3;
            }
            i2 -= 8;
        }
        for (int i6 = 56; i6 >= 0; i6 -= 8) {
            int i7 = 0;
            while (i7 < 9) {
                int i8 = (int) (jArr[i7] >>> i6);
                int i9 = i7;
                b(jArr2, (i8 & 15) * 9, jArr2, (((i8 >>> 4) & 15) + 16) * 9, jArr3, i9);
                i7 = i9 + 2;
            }
            if (i6 > 0) {
                long j4 = 0;
                int i10 = 0;
                while (i10 < 18) {
                    long j5 = jArr3[i10];
                    jArr3[i10] = (j4 >>> (-8)) | (j5 << 8);
                    i10++;
                    j4 = j5;
                }
            }
        }
    }

    public static void q0(int i2, int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[24];
        in.swiggy.android.swiggylynx.utils.f.O(iArr, iArr3);
        while (true) {
            T(iArr3, iArr2);
            i2--;
            if (i2 <= 0) {
                return;
            } else {
                in.swiggy.android.swiggylynx.utils.f.O(iArr2, iArr3);
            }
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
        long j8 = jArr[((int) j2) & 3];
        long j9 = 0;
        int i3 = 47;
        do {
            int i4 = (int) (j2 >>> i3);
            long j10 = (jArr[i4 & 7] ^ (jArr[(i4 >>> 3) & 7] << 3)) ^ (jArr[(i4 >>> 6) & 7] << 6);
            j8 ^= j10 << i3;
            j9 ^= j10 >>> (-i3);
            i3 -= 9;
        } while (i3 > 0);
        jArr2[i2] = 36028797018963967L & j8;
        jArr2[i2 + 1] = (j8 >>> 55) ^ (j9 << 9);
    }

    public static void r0(int i2, long[] jArr, long[] jArr2) {
        long[] jArr3 = new long[8];
        in.swiggy.android.menu.header.s.p(4, jArr, jArr3);
        while (true) {
            U(jArr3, jArr2);
            i2--;
            if (i2 <= 0) {
                return;
            } else {
                in.swiggy.android.menu.header.s.p(4, jArr2, jArr3);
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
        long j8 = jArr[((int) j2) & 7];
        long j9 = 0;
        int i3 = 48;
        do {
            int i4 = (int) (j2 >>> i3);
            long j10 = (jArr[i4 & 7] ^ (jArr[(i4 >>> 3) & 7] << 3)) ^ (jArr[(i4 >>> 6) & 7] << 6);
            j8 ^= j10 << i3;
            j9 ^= j10 >>> (-i3);
            i3 -= 9;
        } while (i3 > 0);
        jArr2[i2] = 144115188075855871L & j8;
        jArr2[i2 + 1] = (((((j2 & 72198606942111744L) & ((j3 << 7) >> 63)) >>> 8) ^ j9) << 7) ^ (j8 >>> 57);
    }

    public static void s0(int[] iArr, int[] iArr2, int[] iArr3) {
        if (in.swiggy.android.feature.fingerprint.e.u0(iArr, iArr2, iArr3) != 0) {
            long j2 = (((long) iArr3[0]) & 4294967295L) - 2147483649L;
            iArr3[0] = (int) j2;
            if ((j2 >> 32) == 0) {
                return;
            }
            in.swiggy.android.orderdetails.utils.b.o(5, 1, iArr3);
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
        long j8 = jArr[((int) j2) & 7];
        long j9 = 0;
        int i3 = 48;
        do {
            int i4 = (int) (j2 >>> i3);
            long j10 = (jArr[i4 & 7] ^ (jArr[(i4 >>> 3) & 7] << 3)) ^ (jArr[(i4 >>> 6) & 7] << 6);
            j8 ^= j10 << i3;
            j9 ^= j10 >>> (-i3);
            i3 -= 9;
        } while (i3 > 0);
        jArr2[i2] = 144115188075855871L & j8;
        jArr2[i2 + 1] = (((((j2 & 72198606942111744L) & ((j3 << 7) >> 63)) >>> 8) ^ j9) << 7) ^ (j8 >>> 57);
    }

    public static void t0(int[] iArr, int[] iArr2, int[] iArr3) {
        if (in.swiggy.android.nux.fragments.b.h0(iArr, iArr2, iArr3) != 0) {
            in.swiggy.android.orderdetails.utils.b.e0(6, 4553, iArr3);
        }
    }

    public static void u(long[] jArr, long j2, long j3, long[] jArr2, int i2) {
        long j4 = j2;
        jArr[1] = j3;
        for (int i3 = 2; i3 < 16; i3 += 2) {
            long j5 = jArr[i3 >>> 1] << 1;
            jArr[i3] = j5;
            jArr[i3 + 1] = j5 ^ j3;
        }
        int i4 = (int) j4;
        long j6 = jArr[i4 & 15] ^ (jArr[(i4 >>> 4) & 15] << 4);
        long j7 = 0;
        int i5 = 56;
        do {
            int i6 = (int) (j4 >>> i5);
            long j8 = jArr[i6 & 15] ^ (jArr[(i6 >>> 4) & 15] << 4);
            j6 ^= j8 << i5;
            j7 ^= j8 >>> (-i5);
            i5 -= 8;
        } while (i5 > 0);
        for (int i7 = 0; i7 < 7; i7++) {
            j4 = (j4 & (-72340172838076674L)) >>> 1;
            j7 ^= ((j3 << i7) >> 63) & j4;
        }
        jArr2[i2] = jArr2[i2] ^ j6;
        int i8 = i2 + 1;
        jArr2[i8] = jArr2[i8] ^ j7;
    }

    public static void u0(int[] iArr, int[] iArr2, int[] iArr3) {
        if (in.swiggy.android.feature.home.bookinghud.f.f0(iArr, iArr2, iArr3) != 0) {
            in.swiggy.android.orderdetails.utils.b.e0(7, 6803, iArr3);
        }
    }

    public static void v(long[] jArr, long j2, long j3, long[] jArr2, int i2) {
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

    public static void v0(int[] iArr, int[] iArr2, int[] iArr3) {
        if (in.swiggy.android.nux.loginlimit.h.U(iArr, iArr2, iArr3) != 0) {
            in.swiggy.android.orderdetails.utils.b.e0(8, 977, iArr3);
        }
    }

    public static void w(long[] jArr, long[] jArr2) {
        in.swiggy.android.menu.header.s.p(4, jArr, jArr2);
        jArr2[8] = in.swiggy.android.menu.header.s.n((int) jArr[4]);
    }

    public static void w0(int[] iArr, int[] iArr2, int[] iArr3) {
        if (in.swiggy.android.orderdetails.utils.b.d0(iArr, iArr2, 12, iArr3) != 0) {
            long j2 = (((long) iArr3[0]) & 4294967295L) - 1;
            iArr3[0] = (int) j2;
            long j3 = (((long) iArr3[1]) & 4294967295L) + 1 + (j2 >> 32);
            iArr3[1] = (int) j3;
            long j4 = j3 >> 32;
            if (j4 != 0) {
                long j5 = j4 + (((long) iArr3[2]) & 4294967295L);
                iArr3[2] = (int) j5;
                j4 = j5 >> 32;
            }
            long j6 = ((((long) iArr3[3]) & 4294967295L) - 1) + j4;
            iArr3[3] = (int) j6;
            long j7 = ((4294967295L & ((long) iArr3[4])) - 1) + (j6 >> 32);
            iArr3[4] = (int) j7;
            if ((j7 >> 32) != 0) {
                in.swiggy.android.orderdetails.utils.b.o(12, 5, iArr3);
            }
        }
    }

    public static void x(long[] jArr, long[] jArr2) {
        in.swiggy.android.menu.header.s.p(9, jArr, jArr2);
    }

    public static void y(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArr4 = new int[10];
        in.swiggy.android.feature.fingerprint.e.d0(iArr, iArr2, iArr4);
        L(iArr4, iArr3);
    }

    public static void z(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[8];
        l(jArr, jArr2, jArr4);
        M(jArr4, jArr3);
    }
}
