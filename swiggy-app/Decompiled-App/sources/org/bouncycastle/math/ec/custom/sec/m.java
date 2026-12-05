package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class m extends org.bouncycastle.math.ec.j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f89659h = new BigInteger(1, org.bouncycastle.util.encoders.a.c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f89660g;

    public m(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f89659h) >= 0) {
            com.google.gson.internal.c.t("x value invalid for SecP192R1FieldElement");
            throw null;
        }
        int[] iArrE = in.swiggy.android.nux.fragments.b.E(bigInteger);
        if (iArrE[5] == -1) {
            int[] iArr = b.f89598g;
            if (in.swiggy.android.nux.fragments.b.Q(iArrE, iArr)) {
                in.swiggy.android.nux.fragments.b.j0(iArr, iArrE);
            }
        }
        this.f89660g = iArrE;
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m a(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[6];
        if (in.swiggy.android.nux.fragments.b.l(this.f89660g, ((m) mVar).f89660g, iArr) != 0 || (iArr[5] == -1 && in.swiggy.android.nux.fragments.b.Q(iArr, b.f89598g))) {
            b.h(iArr);
        }
        return new m(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m b() {
        int[] iArr = new int[6];
        if (in.swiggy.android.orderdetails.utils.b.B(6, this.f89660g, iArr) != 0 || (iArr[5] == -1 && in.swiggy.android.nux.fragments.b.Q(iArr, b.f89598g))) {
            b.h(iArr);
        }
        return new m(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m d(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[6];
        in.swiggy.android.feature.egregiouscart.d.p(b.f89598g, ((m) mVar).f89660g, iArr);
        b.D(iArr, this.f89660g, iArr);
        return new m(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof m) {
            return in.swiggy.android.nux.fragments.b.C(this.f89660g, ((m) obj).f89660g);
        }
        return false;
    }

    @Override // org.bouncycastle.math.ec.m
    public final int f() {
        return f89659h.bitLength();
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m g() {
        int[] iArr = new int[6];
        in.swiggy.android.feature.egregiouscart.d.p(b.f89598g, this.f89660g, iArr);
        return new m(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean h() {
        return in.swiggy.android.nux.fragments.b.S(this.f89660g);
    }

    public final int hashCode() {
        return in.swiggy.android.widget.multisizemxn.item.n.w(6, this.f89660g) ^ f89659h.hashCode();
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean i() {
        return in.swiggy.android.nux.fragments.b.T(this.f89660g);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m j(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[6];
        b.D(this.f89660g, ((m) mVar).f89660g, iArr);
        return new m(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m m() {
        int[] iArr;
        int[] iArr2 = new int[6];
        int[] iArr3 = b.f89598g;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            iArr = this.f89660g;
            if (i2 >= 6) {
                break;
            }
            i3 |= iArr[i2];
            i2++;
        }
        if (((((i3 >>> 1) | (i3 & 1)) - 1) >> 31) != 0) {
            in.swiggy.android.nux.fragments.b.h0(iArr3, iArr3, iArr2);
        } else {
            in.swiggy.android.nux.fragments.b.h0(iArr3, iArr, iArr2);
        }
        return new m(iArr2);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m n() {
        int[] iArr = this.f89660g;
        if (in.swiggy.android.nux.fragments.b.T(iArr) || in.swiggy.android.nux.fragments.b.S(iArr)) {
            return this;
        }
        int[] iArr2 = new int[6];
        int[] iArr3 = new int[6];
        b.d0(iArr, iArr2);
        b.D(iArr2, iArr, iArr2);
        b.l0(2, iArr2, iArr3);
        b.D(iArr3, iArr2, iArr3);
        b.l0(4, iArr3, iArr2);
        b.D(iArr2, iArr3, iArr2);
        b.l0(8, iArr2, iArr3);
        b.D(iArr3, iArr2, iArr3);
        b.l0(16, iArr3, iArr2);
        b.D(iArr2, iArr3, iArr2);
        b.l0(32, iArr2, iArr3);
        b.D(iArr3, iArr2, iArr3);
        b.l0(64, iArr3, iArr2);
        b.D(iArr2, iArr3, iArr2);
        b.l0(62, iArr2, iArr2);
        b.d0(iArr2, iArr3);
        if (in.swiggy.android.nux.fragments.b.C(iArr, iArr3)) {
            return new m(iArr2);
        }
        return null;
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m o() {
        int[] iArr = new int[6];
        b.d0(this.f89660g, iArr);
        return new m(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m r(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[6];
        b.r0(this.f89660g, ((m) mVar).f89660g, iArr);
        return new m(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean s() {
        return in.swiggy.android.nux.fragments.b.F(this.f89660g) == 1;
    }

    @Override // org.bouncycastle.math.ec.m
    public final BigInteger t() {
        return in.swiggy.android.nux.fragments.b.k0(this.f89660g);
    }

    public m(int[] iArr) {
        this.f89660g = iArr;
    }
}
