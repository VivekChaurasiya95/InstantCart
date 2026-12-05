package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class o extends org.bouncycastle.math.ec.j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f89667h = new BigInteger(1, org.bouncycastle.util.encoders.a.c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFE56D"));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f89668i = {868209154, -587542221, 579297866, -1014948952, -1470801668, 514782679, -1897982644};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f89669g;

    public o(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f89667h) >= 0) {
            com.google.gson.internal.c.t("x value invalid for SecP224K1FieldElement");
            throw null;
        }
        int[] iArrO = in.swiggy.android.feature.home.bookinghud.f.o(bigInteger);
        if (iArrO[6] == -1 && in.swiggy.android.feature.home.bookinghud.f.A(iArrO, f.f89625g)) {
            in.swiggy.android.orderdetails.utils.b.g(7, 6803, iArrO);
        }
        this.f89669g = iArrO;
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m a(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[7];
        if (in.swiggy.android.feature.home.bookinghud.f.h(this.f89669g, ((o) mVar).f89669g, iArr) != 0 || (iArr[6] == -1 && in.swiggy.android.feature.home.bookinghud.f.A(iArr, f.f89625g))) {
            in.swiggy.android.orderdetails.utils.b.g(7, 6803, iArr);
        }
        return new o(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m b() {
        int[] iArr = new int[7];
        if (in.swiggy.android.orderdetails.utils.b.B(7, this.f89669g, iArr) != 0 || (iArr[6] == -1 && in.swiggy.android.feature.home.bookinghud.f.A(iArr, f.f89625g))) {
            in.swiggy.android.orderdetails.utils.b.g(7, 6803, iArr);
        }
        return new o(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m d(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[7];
        in.swiggy.android.feature.egregiouscart.d.p(f.f89625g, ((o) mVar).f89669g, iArr);
        f.C(iArr, this.f89669g, iArr);
        return new o(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o) {
            return in.swiggy.android.feature.home.bookinghud.f.n(this.f89669g, ((o) obj).f89669g);
        }
        return false;
    }

    @Override // org.bouncycastle.math.ec.m
    public final int f() {
        return f89667h.bitLength();
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m g() {
        int[] iArr = new int[7];
        in.swiggy.android.feature.egregiouscart.d.p(f.f89625g, this.f89669g, iArr);
        return new o(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean h() {
        return in.swiggy.android.feature.home.bookinghud.f.C(this.f89669g);
    }

    public final int hashCode() {
        return in.swiggy.android.widget.multisizemxn.item.n.w(7, this.f89669g) ^ f89667h.hashCode();
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean i() {
        return in.swiggy.android.feature.home.bookinghud.f.D(this.f89669g);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m j(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[7];
        f.C(this.f89669g, ((o) mVar).f89669g, iArr);
        return new o(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m m() {
        int[] iArr;
        int[] iArr2 = new int[7];
        int[] iArr3 = f.f89625g;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            iArr = this.f89669g;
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
        return new o(iArr2);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m n() {
        int[] iArr = this.f89669g;
        if (in.swiggy.android.feature.home.bookinghud.f.D(iArr) || in.swiggy.android.feature.home.bookinghud.f.C(iArr)) {
            return this;
        }
        int[] iArr2 = new int[7];
        f.e0(iArr, iArr2);
        f.C(iArr2, iArr, iArr2);
        f.e0(iArr2, iArr2);
        f.C(iArr2, iArr, iArr2);
        int[] iArr3 = new int[7];
        f.e0(iArr2, iArr3);
        f.C(iArr3, iArr, iArr3);
        int[] iArr4 = new int[7];
        f.m0(4, iArr3, iArr4);
        f.C(iArr4, iArr3, iArr4);
        int[] iArr5 = new int[7];
        f.m0(3, iArr4, iArr5);
        f.C(iArr5, iArr2, iArr5);
        f.m0(8, iArr5, iArr5);
        f.C(iArr5, iArr4, iArr5);
        f.m0(4, iArr5, iArr4);
        f.C(iArr4, iArr3, iArr4);
        f.m0(19, iArr4, iArr3);
        f.C(iArr3, iArr5, iArr3);
        int[] iArr6 = new int[7];
        f.m0(42, iArr3, iArr6);
        f.C(iArr6, iArr3, iArr6);
        f.m0(23, iArr6, iArr3);
        f.C(iArr3, iArr4, iArr3);
        f.m0(84, iArr3, iArr4);
        f.C(iArr4, iArr6, iArr4);
        f.m0(20, iArr4, iArr4);
        f.C(iArr4, iArr5, iArr4);
        f.m0(3, iArr4, iArr4);
        f.C(iArr4, iArr, iArr4);
        f.m0(2, iArr4, iArr4);
        f.C(iArr4, iArr, iArr4);
        f.m0(4, iArr4, iArr4);
        f.C(iArr4, iArr2, iArr4);
        f.e0(iArr4, iArr4);
        f.e0(iArr4, iArr6);
        if (in.swiggy.android.feature.home.bookinghud.f.n(iArr, iArr6)) {
            return new o(iArr4);
        }
        f.C(iArr4, f89668i, iArr4);
        f.e0(iArr4, iArr6);
        if (in.swiggy.android.feature.home.bookinghud.f.n(iArr, iArr6)) {
            return new o(iArr4);
        }
        return null;
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m o() {
        int[] iArr = new int[7];
        f.e0(this.f89669g, iArr);
        return new o(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m r(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[7];
        f.u0(this.f89669g, ((o) mVar).f89669g, iArr);
        return new o(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean s() {
        return in.swiggy.android.feature.home.bookinghud.f.r(this.f89669g) == 1;
    }

    @Override // org.bouncycastle.math.ec.m
    public final BigInteger t() {
        return in.swiggy.android.feature.home.bookinghud.f.h0(this.f89669g);
    }

    public o(int[] iArr) {
        this.f89669g = iArr;
    }
}
