package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends org.bouncycastle.math.ec.j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f89633h = new BigInteger(1, org.bouncycastle.util.encoders.a.c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF7FFFFFFF"));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f89634g;

    public g(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f89633h) >= 0) {
            com.google.gson.internal.c.t("x value invalid for SecP160R1FieldElement");
            throw null;
        }
        int[] iArrJ = in.swiggy.android.feature.fingerprint.e.J(bigInteger);
        if (iArrJ[4] == -1) {
            int[] iArr = f.f89620a;
            if (in.swiggy.android.feature.fingerprint.e.S(iArrJ, iArr)) {
                in.swiggy.android.feature.fingerprint.e.v0(iArr, iArrJ);
            }
        }
        this.f89634g = iArrJ;
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m a(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[5];
        if (in.swiggy.android.feature.fingerprint.e.v(this.f89634g, ((g) mVar).f89634g, iArr) != 0 || (iArr[4] == -1 && in.swiggy.android.feature.fingerprint.e.S(iArr, f.f89620a))) {
            in.swiggy.android.orderdetails.utils.b.l(5, -2147483647, iArr);
        }
        return new g(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m b() {
        int[] iArr = new int[5];
        if (in.swiggy.android.orderdetails.utils.b.B(5, this.f89634g, iArr) != 0 || (iArr[4] == -1 && in.swiggy.android.feature.fingerprint.e.S(iArr, f.f89620a))) {
            in.swiggy.android.orderdetails.utils.b.l(5, -2147483647, iArr);
        }
        return new g(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m d(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[5];
        in.swiggy.android.feature.egregiouscart.d.p(f.f89620a, ((g) mVar).f89634g, iArr);
        f.y(iArr, this.f89634g, iArr);
        return new g(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            return in.swiggy.android.feature.fingerprint.e.I(this.f89634g, ((g) obj).f89634g);
        }
        return false;
    }

    @Override // org.bouncycastle.math.ec.m
    public final int f() {
        return f89633h.bitLength();
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m g() {
        int[] iArr = new int[5];
        in.swiggy.android.feature.egregiouscart.d.p(f.f89620a, this.f89634g, iArr);
        return new g(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean h() {
        return in.swiggy.android.feature.fingerprint.e.Y(this.f89634g);
    }

    public final int hashCode() {
        return in.swiggy.android.widget.multisizemxn.item.n.w(5, this.f89634g) ^ f89633h.hashCode();
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean i() {
        return in.swiggy.android.feature.fingerprint.e.a0(this.f89634g);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m j(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[5];
        f.y(this.f89634g, ((g) mVar).f89634g, iArr);
        return new g(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m m() {
        int[] iArr;
        int[] iArr2 = new int[5];
        int[] iArr3 = f.f89620a;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            iArr = this.f89634g;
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
        return new g(iArr2);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m n() {
        int[] iArr = this.f89634g;
        if (in.swiggy.android.feature.fingerprint.e.a0(iArr) || in.swiggy.android.feature.fingerprint.e.Y(iArr)) {
            return this;
        }
        int[] iArr2 = new int[5];
        f.a0(iArr, iArr2);
        f.y(iArr2, iArr, iArr2);
        int[] iArr3 = new int[5];
        f.i0(2, iArr2, iArr3);
        f.y(iArr3, iArr2, iArr3);
        f.i0(4, iArr3, iArr2);
        f.y(iArr2, iArr3, iArr2);
        f.i0(8, iArr2, iArr3);
        f.y(iArr3, iArr2, iArr3);
        f.i0(16, iArr3, iArr2);
        f.y(iArr2, iArr3, iArr2);
        f.i0(32, iArr2, iArr3);
        f.y(iArr3, iArr2, iArr3);
        f.i0(64, iArr3, iArr2);
        f.y(iArr2, iArr3, iArr2);
        f.a0(iArr2, iArr3);
        f.y(iArr3, iArr, iArr3);
        f.i0(29, iArr3, iArr3);
        f.a0(iArr3, iArr2);
        if (in.swiggy.android.feature.fingerprint.e.I(iArr, iArr2)) {
            return new g(iArr3);
        }
        return null;
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m o() {
        int[] iArr = new int[5];
        f.a0(this.f89634g, iArr);
        return new g(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m r(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[5];
        f.s0(this.f89634g, ((g) mVar).f89634g, iArr);
        return new g(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean s() {
        return in.swiggy.android.feature.fingerprint.e.K(this.f89634g) == 1;
    }

    @Override // org.bouncycastle.math.ec.m
    public final BigInteger t() {
        return in.swiggy.android.feature.fingerprint.e.w0(this.f89634g);
    }

    public g(int[] iArr) {
        this.f89634g = iArr;
    }
}
