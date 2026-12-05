package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class u extends org.bouncycastle.math.ec.j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f89693h = new BigInteger(1, org.bouncycastle.util.encoders.a.c("FFFFFFFF00000001000000000000000000000000FFFFFFFFFFFFFFFFFFFFFFFF"));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f89694g;

    public u(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f89693h) >= 0) {
            com.google.gson.internal.c.t("x value invalid for SecP256R1FieldElement");
            throw null;
        }
        int[] iArrZ = in.swiggy.android.nux.loginlimit.h.z(bigInteger);
        if (iArrZ[7] == -1) {
            int[] iArr = b.f89604m;
            if (in.swiggy.android.nux.loginlimit.h.G(iArrZ, iArr)) {
                in.swiggy.android.nux.loginlimit.h.W(iArr, iArrZ);
            }
        }
        this.f89694g = iArrZ;
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m a(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[8];
        if (in.swiggy.android.nux.loginlimit.h.i(this.f89694g, ((u) mVar).f89694g, iArr) != 0 || (iArr[7] == -1 && in.swiggy.android.nux.loginlimit.h.G(iArr, b.f89604m))) {
            b.j(iArr);
        }
        return new u(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m b() {
        int[] iArr = new int[8];
        if (in.swiggy.android.orderdetails.utils.b.B(8, this.f89694g, iArr) != 0 || (iArr[7] == -1 && in.swiggy.android.nux.loginlimit.h.G(iArr, b.f89604m))) {
            b.j(iArr);
        }
        return new u(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m d(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[8];
        in.swiggy.android.feature.egregiouscart.d.p(b.f89604m, ((u) mVar).f89694g, iArr);
        b.H(iArr, this.f89694g, iArr);
        return new u(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof u) {
            return in.swiggy.android.nux.loginlimit.h.x(this.f89694g, ((u) obj).f89694g);
        }
        return false;
    }

    @Override // org.bouncycastle.math.ec.m
    public final int f() {
        return f89693h.bitLength();
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m g() {
        int[] iArr = new int[8];
        in.swiggy.android.feature.egregiouscart.d.p(b.f89604m, this.f89694g, iArr);
        return new u(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean h() {
        return in.swiggy.android.nux.loginlimit.h.J(this.f89694g);
    }

    public final int hashCode() {
        return in.swiggy.android.widget.multisizemxn.item.n.w(8, this.f89694g) ^ f89693h.hashCode();
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean i() {
        return in.swiggy.android.nux.loginlimit.h.L(this.f89694g);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m j(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[8];
        b.H(this.f89694g, ((u) mVar).f89694g, iArr);
        return new u(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m m() {
        int[] iArr;
        int[] iArr2 = new int[8];
        int[] iArr3 = b.f89604m;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            iArr = this.f89694g;
            if (i2 >= 8) {
                break;
            }
            i3 |= iArr[i2];
            i2++;
        }
        if (((((i3 >>> 1) | (i3 & 1)) - 1) >> 31) != 0) {
            in.swiggy.android.nux.loginlimit.h.U(iArr3, iArr3, iArr2);
        } else {
            in.swiggy.android.nux.loginlimit.h.U(iArr3, iArr, iArr2);
        }
        return new u(iArr2);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m n() {
        int[] iArr = this.f89694g;
        if (in.swiggy.android.nux.loginlimit.h.L(iArr) || in.swiggy.android.nux.loginlimit.h.J(iArr)) {
            return this;
        }
        int[] iArr2 = new int[8];
        int[] iArr3 = new int[8];
        b.f0(iArr, iArr2);
        b.H(iArr2, iArr, iArr2);
        b.n0(2, iArr2, iArr3);
        b.H(iArr3, iArr2, iArr3);
        b.n0(4, iArr3, iArr2);
        b.H(iArr2, iArr3, iArr2);
        b.n0(8, iArr2, iArr3);
        b.H(iArr3, iArr2, iArr3);
        b.n0(16, iArr3, iArr2);
        b.H(iArr2, iArr3, iArr2);
        b.n0(32, iArr2, iArr2);
        b.H(iArr2, iArr, iArr2);
        b.n0(96, iArr2, iArr2);
        b.H(iArr2, iArr, iArr2);
        b.n0(94, iArr2, iArr2);
        b.f0(iArr2, iArr3);
        if (in.swiggy.android.nux.loginlimit.h.x(iArr, iArr3)) {
            return new u(iArr2);
        }
        return null;
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m o() {
        int[] iArr = new int[8];
        b.f0(this.f89694g, iArr);
        return new u(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m r(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[8];
        b.t0(this.f89694g, ((u) mVar).f89694g, iArr);
        return new u(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean s() {
        return in.swiggy.android.nux.loginlimit.h.B(this.f89694g) == 1;
    }

    @Override // org.bouncycastle.math.ec.m
    public final BigInteger t() {
        return in.swiggy.android.nux.loginlimit.h.Y(this.f89694g);
    }

    public u(int[] iArr) {
        this.f89694g = iArr;
    }
}
