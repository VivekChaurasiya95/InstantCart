package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class z extends org.bouncycastle.math.ec.i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long[] f89715g;

    public z(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 113) {
            com.google.gson.internal.c.t("x value invalid for SecT113FieldElement");
            throw null;
        }
        this.f89715g = in.swiggy.android.orderdetails.utils.b.s(bigInteger, 113);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m a(org.bouncycastle.math.ec.m mVar) {
        long[] jArr = ((z) mVar).f89715g;
        long[] jArr2 = this.f89715g;
        return new z(new long[]{jArr2[0] ^ jArr[0], jArr[1] ^ jArr2[1]});
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m b() {
        long[] jArr = this.f89715g;
        return new z(new long[]{jArr[0] ^ 1, jArr[1]});
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m d(org.bouncycastle.math.ec.m mVar) {
        return j(mVar.g());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        long[] jArr = ((z) obj).f89715g;
        for (int i2 = 1; i2 >= 0; i2--) {
            if (this.f89715g[i2] != jArr[i2]) {
                return false;
            }
        }
        return true;
    }

    @Override // org.bouncycastle.math.ec.m
    public final int f() {
        return 113;
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m g() {
        long[] jArr = new long[2];
        for (int i2 = 0; i2 < 2; i2++) {
            long[] jArr2 = this.f89715g;
            if (jArr2[i2] != 0) {
                long[] jArr3 = new long[2];
                long[] jArr4 = new long[2];
                long[] jArr5 = new long[4];
                in.swiggy.android.menu.header.s.p(2, jArr2, jArr5);
                f.S(jArr5, jArr3);
                f.F(jArr3, jArr2, jArr3);
                long[] jArr6 = new long[4];
                in.swiggy.android.menu.header.s.p(2, jArr3, jArr6);
                f.S(jArr6, jArr3);
                f.F(jArr3, jArr2, jArr3);
                f.p0(3, jArr3, jArr4);
                f.F(jArr4, jArr3, jArr4);
                long[] jArr7 = new long[4];
                in.swiggy.android.menu.header.s.p(2, jArr4, jArr7);
                f.S(jArr7, jArr4);
                f.F(jArr4, jArr2, jArr4);
                f.p0(7, jArr4, jArr3);
                f.F(jArr3, jArr4, jArr3);
                f.p0(14, jArr3, jArr4);
                f.F(jArr4, jArr3, jArr4);
                f.p0(28, jArr4, jArr3);
                f.F(jArr3, jArr4, jArr3);
                f.p0(56, jArr3, jArr4);
                f.F(jArr4, jArr3, jArr4);
                long[] jArr8 = new long[4];
                in.swiggy.android.menu.header.s.p(2, jArr4, jArr8);
                f.S(jArr8, jArr);
                return new z(jArr);
            }
        }
        kotlinx.io.a.z();
        return null;
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean h() {
        long[] jArr = this.f89715g;
        return jArr[0] == 1 && jArr[1] == 0;
    }

    public final int hashCode() {
        return in.swiggy.android.widget.multisizemxn.item.n.z(this.f89715g, 2) ^ 113009;
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean i() {
        for (int i2 = 0; i2 < 2; i2++) {
            if (this.f89715g[i2] != 0) {
                return false;
            }
        }
        return true;
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m j(org.bouncycastle.math.ec.m mVar) {
        long[] jArr = new long[2];
        f.F(this.f89715g, ((z) mVar).f89715g, jArr);
        return new z(jArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m k(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2, org.bouncycastle.math.ec.m mVar3) {
        return l(mVar, mVar2, mVar3);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m l(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2, org.bouncycastle.math.ec.m mVar3) {
        long[] jArr = ((z) mVar).f89715g;
        long[] jArr2 = ((z) mVar2).f89715g;
        long[] jArr3 = ((z) mVar3).f89715g;
        long[] jArr4 = new long[4];
        long[] jArr5 = new long[8];
        f.o(this.f89715g, jArr, jArr5);
        f.g(jArr4, jArr5, jArr4);
        long[] jArr6 = new long[8];
        f.o(jArr2, jArr3, jArr6);
        f.g(jArr4, jArr6, jArr4);
        long[] jArr7 = new long[2];
        f.S(jArr4, jArr7);
        return new z(jArr7);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m m() {
        return this;
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m n() {
        long[] jArr = this.f89715g;
        long jP = in.swiggy.android.menu.header.s.P(jArr[0]);
        long jP2 = in.swiggy.android.menu.header.s.P(jArr[1]);
        long j2 = (4294967295L & jP) | (jP2 << 32);
        long j3 = (jP >>> 32) | (jP2 & (-4294967296L));
        return new z(new long[]{((j3 << 57) ^ j2) ^ (j3 << 5), (j3 >>> 59) ^ (j3 >>> 7)});
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m o() {
        long[] jArr = new long[2];
        long[] jArr2 = new long[4];
        in.swiggy.android.menu.header.s.p(2, this.f89715g, jArr2);
        f.S(jArr2, jArr);
        return new z(jArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m p(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2) {
        long[] jArr = ((z) mVar).f89715g;
        long[] jArr2 = ((z) mVar2).f89715g;
        long[] jArr3 = new long[4];
        long[] jArr4 = new long[4];
        in.swiggy.android.menu.header.s.p(2, this.f89715g, jArr4);
        f.g(jArr3, jArr4, jArr3);
        long[] jArr5 = new long[8];
        f.o(jArr, jArr2, jArr5);
        f.g(jArr3, jArr5, jArr3);
        long[] jArr6 = new long[2];
        f.S(jArr3, jArr6);
        return new z(jArr6);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m q(int i2) {
        if (i2 < 1) {
            return this;
        }
        long[] jArr = new long[2];
        f.p0(i2, this.f89715g, jArr);
        return new z(jArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean s() {
        return (this.f89715g[0] & 1) != 0;
    }

    @Override // org.bouncycastle.math.ec.m
    public final BigInteger t() {
        byte[] bArr = new byte[16];
        for (int i2 = 0; i2 < 2; i2++) {
            long j2 = this.f89715g[i2];
            if (j2 != 0) {
                kotlin.jvm.internal.u.T(j2, bArr, (1 - i2) << 3);
            }
        }
        return new BigInteger(1, bArr);
    }

    @Override // org.bouncycastle.math.ec.i
    public final org.bouncycastle.math.ec.m u() {
        long[] jArr = new long[4];
        long[] jArr2 = this.f89715g;
        long[] jArr3 = {jArr2[0], jArr2[1]};
        for (int i2 = 1; i2 < 113; i2 += 2) {
            in.swiggy.android.menu.header.s.p(2, jArr3, jArr);
            f.S(jArr, jArr3);
            in.swiggy.android.menu.header.s.p(2, jArr3, jArr);
            f.S(jArr, jArr3);
            jArr3[0] = jArr3[0] ^ jArr2[0];
            jArr3[1] = jArr3[1] ^ jArr2[1];
        }
        return new z(jArr3);
    }

    @Override // org.bouncycastle.math.ec.i
    public final int w() {
        return ((int) this.f89715g[0]) & 1;
    }

    public z(long[] jArr) {
        this.f89715g = jArr;
    }
}
