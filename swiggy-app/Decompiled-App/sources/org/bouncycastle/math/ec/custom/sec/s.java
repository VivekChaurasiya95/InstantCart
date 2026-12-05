package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class s extends org.bouncycastle.math.ec.j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f89684h = new BigInteger(1, org.bouncycastle.util.encoders.a.c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFC2F"));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f89685g;

    public s(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f89684h) >= 0) {
            com.google.gson.internal.c.t("x value invalid for SecP256K1FieldElement");
            throw null;
        }
        int[] iArrZ = in.swiggy.android.nux.loginlimit.h.z(bigInteger);
        if (iArrZ[7] == -1) {
            int[] iArr = f.f89628j;
            if (in.swiggy.android.nux.loginlimit.h.G(iArrZ, iArr)) {
                in.swiggy.android.nux.loginlimit.h.W(iArr, iArrZ);
            }
        }
        this.f89685g = iArrZ;
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m a(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[8];
        if (in.swiggy.android.nux.loginlimit.h.i(this.f89685g, ((s) mVar).f89685g, iArr) != 0 || (iArr[7] == -1 && in.swiggy.android.nux.loginlimit.h.G(iArr, f.f89628j))) {
            in.swiggy.android.orderdetails.utils.b.g(8, 977, iArr);
        }
        return new s(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m b() {
        int[] iArr = new int[8];
        if (in.swiggy.android.orderdetails.utils.b.B(8, this.f89685g, iArr) != 0 || (iArr[7] == -1 && in.swiggy.android.nux.loginlimit.h.G(iArr, f.f89628j))) {
            in.swiggy.android.orderdetails.utils.b.g(8, 977, iArr);
        }
        return new s(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m d(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[8];
        in.swiggy.android.feature.egregiouscart.d.p(f.f89628j, ((s) mVar).f89685g, iArr);
        f.E(iArr, this.f89685g, iArr);
        return new s(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof s) {
            return in.swiggy.android.nux.loginlimit.h.x(this.f89685g, ((s) obj).f89685g);
        }
        return false;
    }

    @Override // org.bouncycastle.math.ec.m
    public final int f() {
        return f89684h.bitLength();
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m g() {
        int[] iArr = new int[8];
        in.swiggy.android.feature.egregiouscart.d.p(f.f89628j, this.f89685g, iArr);
        return new s(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean h() {
        return in.swiggy.android.nux.loginlimit.h.J(this.f89685g);
    }

    public final int hashCode() {
        return in.swiggy.android.widget.multisizemxn.item.n.w(8, this.f89685g) ^ f89684h.hashCode();
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean i() {
        return in.swiggy.android.nux.loginlimit.h.L(this.f89685g);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m j(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[8];
        f.E(this.f89685g, ((s) mVar).f89685g, iArr);
        return new s(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m m() {
        int[] iArr;
        int[] iArr2 = new int[8];
        int[] iArr3 = f.f89628j;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            iArr = this.f89685g;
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
        return new s(iArr2);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m n() {
        int[] iArr = this.f89685g;
        if (in.swiggy.android.nux.loginlimit.h.L(iArr) || in.swiggy.android.nux.loginlimit.h.J(iArr)) {
            return this;
        }
        int[] iArr2 = new int[8];
        f.g0(iArr, iArr2);
        f.E(iArr2, iArr, iArr2);
        int[] iArr3 = new int[8];
        f.g0(iArr2, iArr3);
        f.E(iArr3, iArr, iArr3);
        int[] iArr4 = new int[8];
        f.o0(3, iArr3, iArr4);
        f.E(iArr4, iArr3, iArr4);
        f.o0(3, iArr4, iArr4);
        f.E(iArr4, iArr3, iArr4);
        f.o0(2, iArr4, iArr4);
        f.E(iArr4, iArr2, iArr4);
        int[] iArr5 = new int[8];
        f.o0(11, iArr4, iArr5);
        f.E(iArr5, iArr4, iArr5);
        f.o0(22, iArr5, iArr4);
        f.E(iArr4, iArr5, iArr4);
        int[] iArr6 = new int[8];
        f.o0(44, iArr4, iArr6);
        f.E(iArr6, iArr4, iArr6);
        int[] iArr7 = new int[8];
        f.o0(88, iArr6, iArr7);
        f.E(iArr7, iArr6, iArr7);
        f.o0(44, iArr7, iArr6);
        f.E(iArr6, iArr4, iArr6);
        f.o0(3, iArr6, iArr4);
        f.E(iArr4, iArr3, iArr4);
        f.o0(23, iArr4, iArr4);
        f.E(iArr4, iArr5, iArr4);
        f.o0(6, iArr4, iArr4);
        f.E(iArr4, iArr2, iArr4);
        f.o0(2, iArr4, iArr4);
        f.g0(iArr4, iArr2);
        if (in.swiggy.android.nux.loginlimit.h.x(iArr, iArr2)) {
            return new s(iArr4);
        }
        return null;
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m o() {
        int[] iArr = new int[8];
        f.g0(this.f89685g, iArr);
        return new s(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m r(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[8];
        f.v0(this.f89685g, ((s) mVar).f89685g, iArr);
        return new s(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean s() {
        return in.swiggy.android.nux.loginlimit.h.B(this.f89685g) == 1;
    }

    @Override // org.bouncycastle.math.ec.m
    public final BigInteger t() {
        return in.swiggy.android.nux.loginlimit.h.Y(this.f89685g);
    }

    public s(int[] iArr) {
        this.f89685g = iArr;
    }
}
