package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class y extends org.bouncycastle.math.ec.j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f89709h = new BigInteger(1, org.bouncycastle.util.encoders.a.c("01FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF"));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f89710g;

    public y(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f89709h) >= 0) {
            com.google.gson.internal.c.t("x value invalid for SecP521R1FieldElement");
            throw null;
        }
        int[] iArrR = in.swiggy.android.orderdetails.utils.b.r(bigInteger, 521);
        if (in.swiggy.android.orderdetails.utils.b.q(17, iArrR, b.o)) {
            for (int i2 = 0; i2 < 17; i2++) {
                iArrR[i2] = 0;
            }
        }
        this.f89710g = iArrR;
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m a(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[17];
        b.c(this.f89710g, ((y) mVar).f89710g, iArr);
        return new y(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m b() {
        int[] iArr = new int[17];
        int[] iArr2 = this.f89710g;
        int iB = in.swiggy.android.orderdetails.utils.b.B(16, iArr2, iArr) + iArr2[16];
        if (iB > 511 || (iB == 511 && in.swiggy.android.orderdetails.utils.b.q(16, iArr, b.o))) {
            iB = (in.swiggy.android.orderdetails.utils.b.C(iArr) + iB) & 511;
        }
        iArr[16] = iB;
        return new y(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m d(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[17];
        in.swiggy.android.feature.egregiouscart.d.p(b.o, ((y) mVar).f89710g, iArr);
        b.I(iArr, this.f89710g, iArr);
        return new y(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof y) {
            return in.swiggy.android.orderdetails.utils.b.q(17, this.f89710g, ((y) obj).f89710g);
        }
        return false;
    }

    @Override // org.bouncycastle.math.ec.m
    public final int f() {
        return f89709h.bitLength();
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m g() {
        int[] iArr = new int[17];
        in.swiggy.android.feature.egregiouscart.d.p(b.o, this.f89710g, iArr);
        return new y(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean h() {
        return in.swiggy.android.orderdetails.utils.b.J(17, this.f89710g);
    }

    public final int hashCode() {
        return in.swiggy.android.widget.multisizemxn.item.n.w(17, this.f89710g) ^ f89709h.hashCode();
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean i() {
        return in.swiggy.android.orderdetails.utils.b.K(17, this.f89710g);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m j(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[17];
        b.I(this.f89710g, ((y) mVar).f89710g, iArr);
        return new y(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m m() {
        int[] iArr;
        int[] iArr2 = new int[17];
        int[] iArr3 = b.o;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            iArr = this.f89710g;
            if (i2 >= 17) {
                break;
            }
            i3 |= iArr[i2];
            i2++;
        }
        if (((((i3 >>> 1) | (i3 & 1)) - 1) >> 31) != 0) {
            in.swiggy.android.orderdetails.utils.b.d0(iArr3, iArr3, 17, iArr2);
        } else {
            in.swiggy.android.orderdetails.utils.b.d0(iArr3, iArr, 17, iArr2);
        }
        return new y(iArr2);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m n() {
        int[] iArr = this.f89710g;
        if (in.swiggy.android.orderdetails.utils.b.K(17, iArr) || in.swiggy.android.orderdetails.utils.b.J(17, iArr)) {
            return this;
        }
        int[] iArr2 = new int[17];
        int[] iArr3 = new int[17];
        int[] iArr4 = new int[33];
        b.v(iArr, iArr4);
        b.T(iArr4, iArr2);
        int i2 = 519;
        while (true) {
            i2--;
            if (i2 <= 0) {
                break;
            }
            b.v(iArr2, iArr4);
            b.T(iArr4, iArr2);
        }
        b.g0(iArr2, iArr3);
        if (in.swiggy.android.orderdetails.utils.b.q(17, iArr, iArr3)) {
            return new y(iArr2);
        }
        return null;
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m o() {
        int[] iArr = new int[17];
        b.g0(this.f89710g, iArr);
        return new y(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m r(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[17];
        b.u0(this.f89710g, ((y) mVar).f89710g, iArr);
        return new y(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean s() {
        return in.swiggy.android.orderdetails.utils.b.u(this.f89710g) == 1;
    }

    @Override // org.bouncycastle.math.ec.m
    public final BigInteger t() {
        return in.swiggy.android.orderdetails.utils.b.h0(17, this.f89710g);
    }

    public y(int[] iArr) {
        this.f89710g = iArr;
    }
}
