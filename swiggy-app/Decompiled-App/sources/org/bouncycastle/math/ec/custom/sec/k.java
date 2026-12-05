package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class k extends org.bouncycastle.math.ec.j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f89650h = new BigInteger(1, org.bouncycastle.util.encoders.a.c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFEE37"));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f89651g;

    public k(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f89650h) >= 0) {
            com.google.gson.internal.c.t("x value invalid for SecP192K1FieldElement");
            throw null;
        }
        int[] iArrE = in.swiggy.android.nux.fragments.b.E(bigInteger);
        if (iArrE[5] == -1) {
            int[] iArr = f.f89622d;
            if (in.swiggy.android.nux.fragments.b.Q(iArrE, iArr)) {
                in.swiggy.android.nux.fragments.b.j0(iArr, iArrE);
            }
        }
        this.f89651g = iArrE;
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m a(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[6];
        if (in.swiggy.android.nux.fragments.b.l(this.f89651g, ((k) mVar).f89651g, iArr) != 0 || (iArr[5] == -1 && in.swiggy.android.nux.fragments.b.Q(iArr, f.f89622d))) {
            in.swiggy.android.orderdetails.utils.b.g(6, 4553, iArr);
        }
        return new k(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m b() {
        int[] iArr = new int[6];
        if (in.swiggy.android.orderdetails.utils.b.B(6, this.f89651g, iArr) != 0 || (iArr[5] == -1 && in.swiggy.android.nux.fragments.b.Q(iArr, f.f89622d))) {
            in.swiggy.android.orderdetails.utils.b.g(6, 4553, iArr);
        }
        return new k(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m d(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[6];
        in.swiggy.android.feature.egregiouscart.d.p(f.f89622d, ((k) mVar).f89651g, iArr);
        f.A(iArr, this.f89651g, iArr);
        return new k(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k) {
            return in.swiggy.android.nux.fragments.b.C(this.f89651g, ((k) obj).f89651g);
        }
        return false;
    }

    @Override // org.bouncycastle.math.ec.m
    public final int f() {
        return f89650h.bitLength();
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m g() {
        int[] iArr = new int[6];
        in.swiggy.android.feature.egregiouscart.d.p(f.f89622d, this.f89651g, iArr);
        return new k(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean h() {
        return in.swiggy.android.nux.fragments.b.S(this.f89651g);
    }

    public final int hashCode() {
        return in.swiggy.android.widget.multisizemxn.item.n.w(6, this.f89651g) ^ f89650h.hashCode();
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean i() {
        return in.swiggy.android.nux.fragments.b.T(this.f89651g);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m j(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[6];
        f.A(this.f89651g, ((k) mVar).f89651g, iArr);
        return new k(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m m() {
        int[] iArr;
        int[] iArr2 = new int[6];
        int[] iArr3 = f.f89622d;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            iArr = this.f89651g;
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
        return new k(iArr2);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m n() {
        int[] iArr = this.f89651g;
        if (in.swiggy.android.nux.fragments.b.T(iArr) || in.swiggy.android.nux.fragments.b.S(iArr)) {
            return this;
        }
        int[] iArr2 = new int[6];
        f.c0(iArr, iArr2);
        f.A(iArr2, iArr, iArr2);
        int[] iArr3 = new int[6];
        f.c0(iArr2, iArr3);
        f.A(iArr3, iArr, iArr3);
        int[] iArr4 = new int[6];
        f.k0(3, iArr3, iArr4);
        f.A(iArr4, iArr3, iArr4);
        f.k0(2, iArr4, iArr4);
        f.A(iArr4, iArr2, iArr4);
        f.k0(8, iArr4, iArr2);
        f.A(iArr2, iArr4, iArr2);
        f.k0(3, iArr2, iArr4);
        f.A(iArr4, iArr3, iArr4);
        int[] iArr5 = new int[6];
        f.k0(16, iArr4, iArr5);
        f.A(iArr5, iArr2, iArr5);
        f.k0(35, iArr5, iArr2);
        f.A(iArr2, iArr5, iArr2);
        f.k0(70, iArr2, iArr5);
        f.A(iArr5, iArr2, iArr5);
        f.k0(19, iArr5, iArr2);
        f.A(iArr2, iArr4, iArr2);
        f.k0(20, iArr2, iArr2);
        f.A(iArr2, iArr4, iArr2);
        f.k0(4, iArr2, iArr2);
        f.A(iArr2, iArr3, iArr2);
        f.k0(6, iArr2, iArr2);
        f.A(iArr2, iArr3, iArr2);
        f.c0(iArr2, iArr2);
        f.c0(iArr2, iArr3);
        if (in.swiggy.android.nux.fragments.b.C(iArr, iArr3)) {
            return new k(iArr2);
        }
        return null;
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m o() {
        int[] iArr = new int[6];
        f.c0(this.f89651g, iArr);
        return new k(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m r(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[6];
        f.t0(this.f89651g, ((k) mVar).f89651g, iArr);
        return new k(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean s() {
        return in.swiggy.android.nux.fragments.b.F(this.f89651g) == 1;
    }

    @Override // org.bouncycastle.math.ec.m
    public final BigInteger t() {
        return in.swiggy.android.nux.fragments.b.k0(this.f89651g);
    }

    public k(int[] iArr) {
        this.f89651g = iArr;
    }
}
