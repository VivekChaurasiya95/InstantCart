package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class i extends org.bouncycastle.math.ec.j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f89642h = new BigInteger(1, org.bouncycastle.util.encoders.a.c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFAC73"));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f89643g;

    public i(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f89642h) >= 0) {
            com.google.gson.internal.c.t("x value invalid for SecP160R2FieldElement");
            throw null;
        }
        int[] iArrJ = in.swiggy.android.feature.fingerprint.e.J(bigInteger);
        if (iArrJ[4] == -1) {
            int[] iArr = b.f89595d;
            if (in.swiggy.android.feature.fingerprint.e.S(iArrJ, iArr)) {
                in.swiggy.android.feature.fingerprint.e.v0(iArr, iArrJ);
            }
        }
        this.f89643g = iArrJ;
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m a(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[5];
        if (in.swiggy.android.feature.fingerprint.e.v(this.f89643g, ((i) mVar).f89643g, iArr) != 0 || (iArr[4] == -1 && in.swiggy.android.feature.fingerprint.e.S(iArr, b.f89595d))) {
            in.swiggy.android.orderdetails.utils.b.g(5, 21389, iArr);
        }
        return new i(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m b() {
        int[] iArr = new int[5];
        if (in.swiggy.android.orderdetails.utils.b.B(5, this.f89643g, iArr) != 0 || (iArr[4] == -1 && in.swiggy.android.feature.fingerprint.e.S(iArr, b.f89595d))) {
            in.swiggy.android.orderdetails.utils.b.g(5, 21389, iArr);
        }
        return new i(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m d(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[5];
        in.swiggy.android.feature.egregiouscart.d.p(b.f89595d, ((i) mVar).f89643g, iArr);
        b.B(iArr, this.f89643g, iArr);
        return new i(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            return in.swiggy.android.feature.fingerprint.e.I(this.f89643g, ((i) obj).f89643g);
        }
        return false;
    }

    @Override // org.bouncycastle.math.ec.m
    public final int f() {
        return f89642h.bitLength();
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m g() {
        int[] iArr = new int[5];
        in.swiggy.android.feature.egregiouscart.d.p(b.f89595d, this.f89643g, iArr);
        return new i(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean h() {
        return in.swiggy.android.feature.fingerprint.e.Y(this.f89643g);
    }

    public final int hashCode() {
        return in.swiggy.android.widget.multisizemxn.item.n.w(5, this.f89643g) ^ f89642h.hashCode();
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean i() {
        return in.swiggy.android.feature.fingerprint.e.a0(this.f89643g);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m j(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[5];
        b.B(this.f89643g, ((i) mVar).f89643g, iArr);
        return new i(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m m() {
        int[] iArr;
        int[] iArr2 = new int[5];
        int[] iArr3 = b.f89595d;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            iArr = this.f89643g;
            if (i2 >= 5) {
                break;
            }
            i3 |= iArr[i2];
            i2++;
        }
        if (((((i3 >>> 1) | (i3 & 1)) - 1) >> 31) != 0) {
            in.swiggy.android.feature.fingerprint.e.u0(iArr3, iArr3, iArr2);
        } else {
            in.swiggy.android.feature.fingerprint.e.u0(iArr3, iArr, iArr2);
        }
        return new i(iArr2);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m n() {
        int[] iArr = this.f89643g;
        if (in.swiggy.android.feature.fingerprint.e.a0(iArr) || in.swiggy.android.feature.fingerprint.e.Y(iArr)) {
            return this;
        }
        int[] iArr2 = new int[5];
        b.c0(iArr, iArr2);
        b.B(iArr2, iArr, iArr2);
        int[] iArr3 = new int[5];
        b.c0(iArr2, iArr3);
        b.B(iArr3, iArr, iArr3);
        int[] iArr4 = new int[5];
        b.c0(iArr3, iArr4);
        b.B(iArr4, iArr, iArr4);
        int[] iArr5 = new int[5];
        b.j0(3, iArr4, iArr5);
        b.B(iArr5, iArr3, iArr5);
        b.j0(7, iArr5, iArr4);
        b.B(iArr4, iArr5, iArr4);
        b.j0(3, iArr4, iArr5);
        b.B(iArr5, iArr3, iArr5);
        int[] iArr6 = new int[5];
        b.j0(14, iArr5, iArr6);
        b.B(iArr6, iArr4, iArr6);
        b.j0(31, iArr6, iArr4);
        b.B(iArr4, iArr6, iArr4);
        b.j0(62, iArr4, iArr6);
        b.B(iArr6, iArr4, iArr6);
        b.j0(3, iArr6, iArr4);
        b.B(iArr4, iArr3, iArr4);
        b.j0(18, iArr4, iArr4);
        b.B(iArr4, iArr5, iArr4);
        b.j0(2, iArr4, iArr4);
        b.B(iArr4, iArr, iArr4);
        b.j0(3, iArr4, iArr4);
        b.B(iArr4, iArr2, iArr4);
        b.j0(6, iArr4, iArr4);
        b.B(iArr4, iArr3, iArr4);
        b.j0(2, iArr4, iArr4);
        b.B(iArr4, iArr, iArr4);
        b.c0(iArr4, iArr2);
        if (in.swiggy.android.feature.fingerprint.e.I(iArr, iArr2)) {
            return new i(iArr4);
        }
        return null;
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m o() {
        int[] iArr = new int[5];
        b.c0(this.f89643g, iArr);
        return new i(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m r(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[5];
        b.q0(this.f89643g, ((i) mVar).f89643g, iArr);
        return new i(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean s() {
        return in.swiggy.android.feature.fingerprint.e.K(this.f89643g) == 1;
    }

    @Override // org.bouncycastle.math.ec.m
    public final BigInteger t() {
        return in.swiggy.android.feature.fingerprint.e.w0(this.f89643g);
    }

    public i(int[] iArr) {
        this.f89643g = iArr;
    }
}
