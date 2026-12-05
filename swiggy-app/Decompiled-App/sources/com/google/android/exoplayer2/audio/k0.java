package com.google.android.exoplayer2.audio;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16998a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f16999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f17000d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f17001e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f17002f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f17003g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f17004h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final short[] f17005i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public short[] f17006j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f17007k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public short[] f17008l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f17009m;
    public short[] n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public int v;

    public k0(int i2, int i3, int i4, float f2, float f3) {
        this.f16998a = i2;
        this.b = i3;
        this.f16999c = f2;
        this.f17000d = f3;
        this.f17001e = i2 / i4;
        this.f17002f = i2 / in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST;
        int i5 = i2 / 65;
        this.f17003g = i5;
        int i6 = i5 * 2;
        this.f17004h = i6;
        this.f17005i = new short[i6];
        this.f17006j = new short[i6 * i3];
        this.f17008l = new short[i6 * i3];
        this.n = new short[i6 * i3];
    }

    public static void e(int i2, int i3, short[] sArr, int i4, short[] sArr2, int i5, short[] sArr3, int i6) {
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = (i4 * i3) + i7;
            int i9 = (i6 * i3) + i7;
            int i10 = (i5 * i3) + i7;
            for (int i11 = 0; i11 < i2; i11++) {
                sArr[i8] = (short) (((sArr3[i9] * i11) + ((i2 - i11) * sArr2[i10])) / i2);
                i8 += i3;
                i10 += i3;
                i9 += i3;
            }
        }
    }

    public final void a(short[] sArr, int i2, int i3) {
        short[] sArrC = c(this.f17008l, this.f17009m, i3);
        this.f17008l = sArrC;
        int i4 = this.b;
        System.arraycopy(sArr, i2 * i4, sArrC, this.f17009m * i4, i4 * i3);
        this.f17009m += i3;
    }

    public final void b(short[] sArr, int i2, int i3) {
        int i4 = this.f17004h / i3;
        int i5 = this.b;
        int i6 = i3 * i5;
        int i7 = i2 * i5;
        for (int i8 = 0; i8 < i4; i8++) {
            int i9 = 0;
            for (int i10 = 0; i10 < i6; i10++) {
                i9 += sArr[androidx.compose.ui.unit.a.a(i8, i6, i7, i10)];
            }
            this.f17005i[i8] = (short) (i9 / i6);
        }
    }

    public final short[] c(short[] sArr, int i2, int i3) {
        int length = sArr.length;
        int i4 = this.b;
        int i5 = length / i4;
        return i2 + i3 <= i5 ? sArr : Arrays.copyOf(sArr, (((i5 * 3) / 2) + i3) * i4);
    }

    public final int d(short[] sArr, int i2, int i3, int i4) {
        int i5 = i2 * this.b;
        int i6 = 255;
        int i7 = 1;
        int i8 = 0;
        int i9 = 0;
        while (i3 <= i4) {
            int iAbs = 0;
            for (int i10 = 0; i10 < i3; i10++) {
                iAbs += Math.abs(sArr[i5 + i10] - sArr[(i5 + i3) + i10]);
            }
            if (iAbs * i8 < i7 * i3) {
                i8 = i3;
                i7 = iAbs;
            }
            if (iAbs * i6 > i9 * i3) {
                i6 = i3;
                i9 = iAbs;
            }
            i3++;
        }
        this.u = i7 / i8;
        this.v = i9 / i6;
        return i8;
    }

    public final void f() {
        float f2;
        float f3;
        float f4;
        double d2;
        int iD;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9 = this.f17009m;
        float f5 = this.f16999c;
        float f6 = this.f17000d;
        float f7 = f5 / f6;
        float f8 = this.f17001e * f6;
        double d3 = f7;
        int i10 = this.f16998a;
        int i11 = 1;
        int i12 = this.b;
        if (d3 > 1.00001d || d3 < 0.99999d) {
            int i13 = this.f17007k;
            int i14 = this.f17004h;
            if (i13 >= i14) {
                int i15 = 0;
                while (true) {
                    int i16 = this.r;
                    if (i16 > 0) {
                        int iMin = Math.min(i14, i16);
                        a(this.f17006j, i15, iMin);
                        this.r -= iMin;
                        i15 += iMin;
                        f3 = f7;
                        f4 = f8;
                        d2 = d3;
                        f2 = 1.0f;
                    } else {
                        short[] sArr = this.f17006j;
                        int i17 = i10 > 4000 ? i10 / 4000 : i11;
                        f2 = 1.0f;
                        int i18 = this.f17003g;
                        int i19 = this.f17002f;
                        if (i12 == i11 && i17 == i11) {
                            iD = d(sArr, i15, i19, i18);
                            f3 = f7;
                            f4 = f8;
                            d2 = d3;
                        } else {
                            b(sArr, i15, i17);
                            f3 = f7;
                            f4 = f8;
                            short[] sArr2 = this.f17005i;
                            d2 = d3;
                            int iD2 = d(sArr2, 0, i19 / i17, i18 / i17);
                            if (i17 != 1) {
                                int i20 = iD2 * i17;
                                int i21 = i17 * 4;
                                int i22 = i20 - i21;
                                int i23 = i20 + i21;
                                if (i22 >= i19) {
                                    i19 = i22;
                                }
                                if (i23 <= i18) {
                                    i18 = i23;
                                }
                                if (i12 == 1) {
                                    iD = d(sArr, i15, i19, i18);
                                } else {
                                    b(sArr, i15, 1);
                                    iD = d(sArr2, 0, i19, i18);
                                }
                            } else {
                                iD = iD2;
                            }
                        }
                        int i24 = this.u;
                        int i25 = this.v;
                        if (i24 == 0 || (i2 = this.s) == 0 || i25 > i24 * 3 || i24 * 2 <= this.t * 3) {
                            i2 = iD;
                        }
                        this.t = i24;
                        this.s = iD;
                        short[] sArr3 = this.f17006j;
                        if (d2 > 1.0d) {
                            if (f3 >= 2.0f) {
                                i4 = (int) (i2 / (f3 - 1.0f));
                            } else {
                                this.r = (int) (((2.0f - f3) * i2) / (f3 - 1.0f));
                                i4 = i2;
                            }
                            short[] sArrC = c(this.f17008l, this.f17009m, i4);
                            this.f17008l = sArrC;
                            int i26 = i15 + i2;
                            int i27 = i15;
                            int i28 = i4;
                            e(i28, this.b, sArrC, this.f17009m, sArr3, i27, sArr3, i26);
                            this.f17009m += i28;
                            i15 = i2 + i28 + i27;
                        } else {
                            int i29 = i15;
                            if (f3 < 0.5f) {
                                i3 = (int) ((i2 * f3) / (1.0f - f3));
                            } else {
                                this.r = (int) ((((2.0f * f3) - 1.0f) * i2) / (1.0f - f3));
                                i3 = i2;
                            }
                            int i30 = i2 + i3;
                            short[] sArrC2 = c(this.f17008l, this.f17009m, i30);
                            this.f17008l = sArrC2;
                            System.arraycopy(sArr3, i29 * i12, sArrC2, this.f17009m * i12, i2 * i12);
                            e(i3, this.b, this.f17008l, this.f17009m + i2, sArr3, i29 + i2, sArr3, i29);
                            this.f17009m += i30;
                            i15 = i29 + i3;
                        }
                    }
                    if (i15 + i14 > i13) {
                        break;
                    }
                    i11 = 1;
                    f7 = f3;
                    f8 = f4;
                    d3 = d2;
                }
                int i31 = this.f17007k - i15;
                short[] sArr4 = this.f17006j;
                System.arraycopy(sArr4, i15 * i12, sArr4, 0, i31 * i12);
                this.f17007k = i31;
            }
            if (f4 != f2 || this.f17009m == i9) {
            }
            int i32 = (int) (i10 / f4);
            while (true) {
                if (i32 <= 16384 && i10 <= 16384) {
                    break;
                }
                i32 /= 2;
                i10 /= 2;
            }
            int i33 = this.f17009m - i9;
            short[] sArrC3 = c(this.n, this.o, i33);
            this.n = sArrC3;
            System.arraycopy(this.f17008l, i9 * i12, sArrC3, this.o * i12, i33 * i12);
            this.f17009m = i9;
            this.o += i33;
            int i34 = 0;
            while (true) {
                i5 = this.o;
                i6 = i5 - 1;
                if (i34 >= i6) {
                    break;
                }
                while (true) {
                    i7 = this.p + 1;
                    int i35 = i7 * i32;
                    i8 = this.q;
                    if (i35 <= i8 * i10) {
                        break;
                    }
                    this.f17008l = c(this.f17008l, this.f17009m, 1);
                    for (int i36 = 0; i36 < i12; i36++) {
                        short[] sArr5 = this.f17008l;
                        int i37 = (this.f17009m * i12) + i36;
                        short[] sArr6 = this.n;
                        int i38 = (i34 * i12) + i36;
                        short s = sArr6[i38];
                        short s2 = sArr6[i38 + i12];
                        int i39 = this.q * i10;
                        int i40 = this.p;
                        int i41 = i40 * i32;
                        int i42 = (i40 + 1) * i32;
                        int i43 = i42 - i39;
                        int i44 = i42 - i41;
                        sArr5[i37] = (short) ((((i44 - i43) * s2) + (s * i43)) / i44);
                    }
                    this.q++;
                    this.f17009m++;
                }
                this.p = i7;
                if (i7 == i10) {
                    this.p = 0;
                    com.google.android.exoplayer2.util.c.i(i8 == i32);
                    this.q = 0;
                }
                i34++;
            }
            if (i6 == 0) {
                return;
            }
            short[] sArr7 = this.n;
            System.arraycopy(sArr7, i6 * i12, sArr7, 0, (i5 - i6) * i12);
            this.o -= i6;
            return;
        }
        a(this.f17006j, 0, this.f17007k);
        this.f17007k = 0;
        f4 = f8;
        f2 = 1.0f;
        if (f4 != f2) {
        }
    }
}
