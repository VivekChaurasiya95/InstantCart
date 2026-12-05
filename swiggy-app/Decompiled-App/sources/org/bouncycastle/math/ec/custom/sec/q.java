package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import java.util.Random;

/* JADX INFO: loaded from: classes8.dex */
public final class q extends org.bouncycastle.math.ec.j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f89676h = new BigInteger(1, org.bouncycastle.util.encoders.a.c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF000000000000000000000001"));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f89677g;

    public q(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f89676h) >= 0) {
            com.google.gson.internal.c.t("x value invalid for SecP224R1FieldElement");
            throw null;
        }
        int[] iArrO = in.swiggy.android.feature.home.bookinghud.f.o(bigInteger);
        if (iArrO[6] == -1) {
            int[] iArr = b.f89601j;
            if (in.swiggy.android.feature.home.bookinghud.f.A(iArrO, iArr)) {
                long j2 = (((long) iArrO[0]) & 4294967295L) - (((long) iArr[0]) & 4294967295L);
                iArrO[0] = (int) j2;
                long j3 = ((((long) iArrO[1]) & 4294967295L) - (((long) iArr[1]) & 4294967295L)) + (j2 >> 32);
                iArrO[1] = (int) j3;
                long j4 = ((((long) iArrO[2]) & 4294967295L) - (((long) iArr[2]) & 4294967295L)) + (j3 >> 32);
                iArrO[2] = (int) j4;
                long j5 = ((((long) iArrO[3]) & 4294967295L) - (((long) iArr[3]) & 4294967295L)) + (j4 >> 32);
                iArrO[3] = (int) j5;
                long j6 = ((((long) iArrO[4]) & 4294967295L) - (((long) iArr[4]) & 4294967295L)) + (j5 >> 32);
                iArrO[4] = (int) j6;
                long j7 = ((((long) iArrO[5]) & 4294967295L) - (((long) iArr[5]) & 4294967295L)) + (j6 >> 32);
                iArrO[5] = (int) j7;
                iArrO[6] = (int) (((((long) iArrO[6]) & 4294967295L) - (((long) iArr[6]) & 4294967295L)) + (j7 >> 32));
            }
        }
        this.f89677g = iArrO;
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m a(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[7];
        b.b(this.f89677g, ((q) mVar).f89677g, iArr);
        return new q(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m b() {
        int[] iArr = new int[7];
        if (in.swiggy.android.orderdetails.utils.b.B(7, this.f89677g, iArr) != 0 || (iArr[6] == -1 && in.swiggy.android.feature.home.bookinghud.f.A(iArr, b.f89601j))) {
            b.i(iArr);
        }
        return new q(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m d(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[7];
        in.swiggy.android.feature.egregiouscart.d.p(b.f89601j, ((q) mVar).f89677g, iArr);
        b.F(iArr, this.f89677g, iArr);
        return new q(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q) {
            return in.swiggy.android.feature.home.bookinghud.f.n(this.f89677g, ((q) obj).f89677g);
        }
        return false;
    }

    @Override // org.bouncycastle.math.ec.m
    public final int f() {
        return f89676h.bitLength();
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m g() {
        int[] iArr = new int[7];
        in.swiggy.android.feature.egregiouscart.d.p(b.f89601j, this.f89677g, iArr);
        return new q(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean h() {
        return in.swiggy.android.feature.home.bookinghud.f.C(this.f89677g);
    }

    public final int hashCode() {
        return in.swiggy.android.widget.multisizemxn.item.n.w(7, this.f89677g) ^ f89676h.hashCode();
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean i() {
        return in.swiggy.android.feature.home.bookinghud.f.D(this.f89677g);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m j(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[7];
        b.F(this.f89677g, ((q) mVar).f89677g, iArr);
        return new q(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m m() {
        int[] iArr;
        int[] iArr2 = new int[7];
        int[] iArr3 = b.f89601j;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            iArr = this.f89677g;
            if (i2 >= 7) {
                break;
            }
            i3 |= iArr[i2];
            i2++;
        }
        if (((((i3 >>> 1) | (i3 & 1)) - 1) >> 31) != 0) {
            in.swiggy.android.feature.home.bookinghud.f.f0(iArr3, iArr3, iArr2);
        } else {
            in.swiggy.android.feature.home.bookinghud.f.f0(iArr3, iArr, iArr2);
        }
        return new q(iArr2);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m n() {
        int[] iArr;
        int[] iArr2;
        int[] iArr3 = b.f89601j;
        int[] iArr4 = this.f89677g;
        if (in.swiggy.android.feature.home.bookinghud.f.D(iArr4) || in.swiggy.android.feature.home.bookinghud.f.C(iArr4)) {
            return this;
        }
        int[] iArr5 = new int[7];
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < 7; i4++) {
            i3 |= iArr4[i4];
        }
        if (((((i3 >>> 1) | (i3 & 1)) - 1) >> 31) != 0) {
            in.swiggy.android.feature.home.bookinghud.f.f0(iArr3, iArr3, iArr5);
        } else {
            in.swiggy.android.feature.home.bookinghud.f.f0(iArr3, iArr4, iArr5);
        }
        Random random = new Random();
        int[] iArr6 = new int[7];
        int i5 = iArr3[6];
        int i6 = i5 | (i5 >>> 1);
        int i7 = i6 | (i6 >>> 2);
        int i8 = i7 | (i7 >>> 4);
        int i9 = i8 | (i8 >>> 8);
        int i10 = (i9 >>> 16) | i9;
        do {
            for (int i11 = 0; i11 != 7; i11++) {
                iArr6[i11] = random.nextInt();
            }
            iArr6[6] = iArr6[6] & i10;
        } while (in.swiggy.android.orderdetails.utils.b.A(7, iArr6, iArr3));
        int[] iArr7 = new int[7];
        int[] iArr8 = new int[7];
        int[] iArr9 = new int[7];
        in.swiggy.android.feature.home.bookinghud.f.m(iArr4, iArr8);
        for (int i12 = 0; i12 < 7; i12++) {
            in.swiggy.android.feature.home.bookinghud.f.m(iArr8, iArr9);
            int i13 = 1 << i12;
            int[] iArr10 = new int[14];
            do {
                in.swiggy.android.feature.home.bookinghud.f.d0(iArr8, iArr10);
                b.Q(iArr10, iArr8);
                i13--;
            } while (i13 > 0);
            b.F(iArr8, iArr9, iArr8);
        }
        int[] iArr11 = new int[14];
        in.swiggy.android.feature.home.bookinghud.f.d0(iArr8, iArr11);
        b.Q(iArr11, iArr8);
        int i14 = 95;
        while (true) {
            i14--;
            if (i14 <= 0) {
                break;
            }
            in.swiggy.android.feature.home.bookinghud.f.d0(iArr8, iArr11);
            b.Q(iArr11, iArr8);
        }
        if (!in.swiggy.android.feature.home.bookinghud.f.C(iArr8)) {
            return null;
        }
        loop6: while (true) {
            int[] iArr12 = new int[7];
            in.swiggy.android.feature.home.bookinghud.f.m(iArr6, iArr12);
            int[] iArr13 = new int[7];
            iArr13[i2] = 1;
            int[] iArr14 = new int[7];
            in.swiggy.android.feature.home.bookinghud.f.m(iArr5, iArr14);
            int[] iArr15 = new int[7];
            int[] iArr16 = new int[7];
            for (int i15 = i2; i15 < 7; i15++) {
                in.swiggy.android.feature.home.bookinghud.f.m(iArr12, iArr15);
                in.swiggy.android.feature.home.bookinghud.f.m(iArr13, iArr16);
                int i16 = 1 << i15;
                while (true) {
                    i16--;
                    if (i16 >= 0) {
                        b.F(iArr13, iArr12, iArr13);
                        b.w0(iArr13, iArr13);
                        b.e0(iArr12, iArr7);
                        b.b(iArr14, iArr7, iArr12);
                        b.F(iArr14, iArr7, iArr14);
                        b.Y(in.swiggy.android.orderdetails.utils.b.X(7, iArr14), iArr14);
                    }
                }
                b.F(iArr13, iArr16, iArr7);
                b.F(iArr7, iArr5, iArr7);
                b.F(iArr12, iArr15, iArr14);
                b.b(iArr14, iArr7, iArr14);
                b.F(iArr12, iArr16, iArr7);
                in.swiggy.android.feature.home.bookinghud.f.m(iArr14, iArr12);
                b.F(iArr13, iArr15, iArr13);
                b.b(iArr13, iArr7, iArr13);
                b.e0(iArr13, iArr14);
                b.F(iArr14, iArr5, iArr14);
            }
            iArr = new int[7];
            iArr2 = new int[7];
            for (int i17 = 1; i17 < 96; i17++) {
                in.swiggy.android.feature.home.bookinghud.f.m(iArr12, iArr);
                in.swiggy.android.feature.home.bookinghud.f.m(iArr13, iArr2);
                b.F(iArr13, iArr12, iArr13);
                b.w0(iArr13, iArr13);
                b.e0(iArr12, iArr7);
                b.b(iArr14, iArr7, iArr12);
                b.F(iArr14, iArr7, iArr14);
                b.Y(in.swiggy.android.orderdetails.utils.b.X(7, iArr14), iArr14);
                if (in.swiggy.android.feature.home.bookinghud.f.D(iArr12)) {
                    break loop6;
                }
            }
            if (in.swiggy.android.orderdetails.utils.b.B(7, iArr6, iArr6) != 0 || (iArr6[6] == -1 && in.swiggy.android.feature.home.bookinghud.f.A(iArr6, iArr3))) {
                b.i(iArr6);
            }
            i2 = 0;
        }
        in.swiggy.android.feature.egregiouscart.d.p(iArr3, iArr2, iArr7);
        b.F(iArr7, iArr, iArr7);
        b.e0(iArr7, iArr6);
        if (in.swiggy.android.feature.home.bookinghud.f.n(iArr4, iArr6)) {
            return new q(iArr7);
        }
        return null;
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m o() {
        int[] iArr = new int[7];
        b.e0(this.f89677g, iArr);
        return new q(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m r(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[7];
        b.s0(this.f89677g, ((q) mVar).f89677g, iArr);
        return new q(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean s() {
        return in.swiggy.android.feature.home.bookinghud.f.r(this.f89677g) == 1;
    }

    @Override // org.bouncycastle.math.ec.m
    public final BigInteger t() {
        return in.swiggy.android.feature.home.bookinghud.f.h0(this.f89677g);
    }

    public q(int[] iArr) {
        this.f89677g = iArr;
    }
}
