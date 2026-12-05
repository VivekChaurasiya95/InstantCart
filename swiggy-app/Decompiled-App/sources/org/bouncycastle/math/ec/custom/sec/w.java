package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class w extends org.bouncycastle.math.ec.j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f89701h = new BigInteger(1, org.bouncycastle.util.encoders.a.c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFF0000000000000000FFFFFFFF"));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f89702g;

    public w(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f89701h) >= 0) {
            com.google.gson.internal.c.t("x value invalid for SecP384R1FieldElement");
            throw null;
        }
        int[] iArrR = in.swiggy.android.orderdetails.utils.b.r(bigInteger, 384);
        if (iArrR[11] == -1) {
            int[] iArr = f.f89631m;
            if (in.swiggy.android.orderdetails.utils.b.A(12, iArrR, iArr)) {
                in.swiggy.android.orderdetails.utils.b.g0(12, iArr, iArrR);
            }
        }
        this.f89702g = iArrR;
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m a(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[12];
        if (in.swiggy.android.orderdetails.utils.b.f(this.f89702g, ((w) mVar).f89702g, 12, iArr) != 0 || (iArr[11] == -1 && in.swiggy.android.orderdetails.utils.b.A(12, iArr, f.f89631m))) {
            f.i(iArr);
        }
        return new w(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m b() {
        int[] iArr = new int[12];
        if (in.swiggy.android.orderdetails.utils.b.B(12, this.f89702g, iArr) != 0 || (iArr[11] == -1 && in.swiggy.android.orderdetails.utils.b.A(12, iArr, f.f89631m))) {
            f.i(iArr);
        }
        return new w(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m d(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[12];
        in.swiggy.android.feature.egregiouscart.d.p(f.f89631m, ((w) mVar).f89702g, iArr);
        f.G(iArr, this.f89702g, iArr);
        return new w(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w) {
            return in.swiggy.android.orderdetails.utils.b.q(12, this.f89702g, ((w) obj).f89702g);
        }
        return false;
    }

    @Override // org.bouncycastle.math.ec.m
    public final int f() {
        return f89701h.bitLength();
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m g() {
        int[] iArr = new int[12];
        in.swiggy.android.feature.egregiouscart.d.p(f.f89631m, this.f89702g, iArr);
        return new w(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean h() {
        return in.swiggy.android.orderdetails.utils.b.J(12, this.f89702g);
    }

    public final int hashCode() {
        return in.swiggy.android.widget.multisizemxn.item.n.w(12, this.f89702g) ^ f89701h.hashCode();
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean i() {
        return in.swiggy.android.orderdetails.utils.b.K(12, this.f89702g);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m j(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[12];
        f.G(this.f89702g, ((w) mVar).f89702g, iArr);
        return new w(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m m() {
        int[] iArr;
        int[] iArr2 = new int[12];
        int[] iArr3 = f.f89631m;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            iArr = this.f89702g;
            if (i2 >= 12) {
                break;
            }
            i3 |= iArr[i2];
            i2++;
        }
        if (((((i3 >>> 1) | (i3 & 1)) - 1) >> 31) != 0) {
            in.swiggy.android.orderdetails.utils.b.d0(iArr3, iArr3, 12, iArr2);
        } else {
            in.swiggy.android.orderdetails.utils.b.d0(iArr3, iArr, 12, iArr2);
        }
        return new w(iArr2);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m n() {
        int[] iArr = this.f89702g;
        if (in.swiggy.android.orderdetails.utils.b.K(12, iArr) || in.swiggy.android.orderdetails.utils.b.J(12, iArr)) {
            return this;
        }
        int[] iArr2 = new int[12];
        int[] iArr3 = new int[12];
        int[] iArr4 = new int[12];
        int[] iArr5 = new int[12];
        f.h0(iArr, iArr2);
        f.G(iArr2, iArr, iArr2);
        f.q0(2, iArr2, iArr3);
        f.G(iArr3, iArr2, iArr3);
        f.h0(iArr3, iArr3);
        f.G(iArr3, iArr, iArr3);
        f.q0(5, iArr3, iArr4);
        f.G(iArr4, iArr3, iArr4);
        f.q0(5, iArr4, iArr5);
        f.G(iArr5, iArr3, iArr5);
        f.q0(15, iArr5, iArr3);
        f.G(iArr3, iArr5, iArr3);
        f.q0(2, iArr3, iArr4);
        f.G(iArr2, iArr4, iArr2);
        f.q0(28, iArr4, iArr4);
        f.G(iArr3, iArr4, iArr3);
        f.q0(60, iArr3, iArr4);
        f.G(iArr4, iArr3, iArr4);
        f.q0(120, iArr4, iArr3);
        f.G(iArr3, iArr4, iArr3);
        f.q0(15, iArr3, iArr3);
        f.G(iArr3, iArr5, iArr3);
        f.q0(33, iArr3, iArr3);
        f.G(iArr3, iArr2, iArr3);
        f.q0(64, iArr3, iArr3);
        f.G(iArr3, iArr, iArr3);
        f.q0(30, iArr3, iArr2);
        f.h0(iArr2, iArr3);
        if (in.swiggy.android.orderdetails.utils.b.q(12, iArr, iArr3)) {
            return new w(iArr2);
        }
        return null;
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m o() {
        int[] iArr = new int[12];
        f.h0(this.f89702g, iArr);
        return new w(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m r(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[12];
        f.w0(this.f89702g, ((w) mVar).f89702g, iArr);
        return new w(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean s() {
        return in.swiggy.android.orderdetails.utils.b.u(this.f89702g) == 1;
    }

    @Override // org.bouncycastle.math.ec.m
    public final BigInteger t() {
        return in.swiggy.android.orderdetails.utils.b.h0(12, this.f89702g);
    }

    public w(int[] iArr) {
        this.f89702g = iArr;
    }
}
