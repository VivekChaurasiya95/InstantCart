package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class j0 extends org.bouncycastle.math.ec.i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long[] f89649g;

    public j0(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 193) {
            com.google.gson.internal.c.t("x value invalid for SecT193FieldElement");
            throw null;
        }
        this.f89649g = in.swiggy.android.orderdetails.utils.b.s(bigInteger, 193);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m a(org.bouncycastle.math.ec.m mVar) {
        long[] jArr = ((j0) mVar).f89649g;
        long[] jArr2 = this.f89649g;
        return new j0(new long[]{jArr2[0] ^ jArr[0], jArr2[1] ^ jArr[1], jArr2[2] ^ jArr[2], jArr[3] ^ jArr2[3]});
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m b() {
        long[] jArr = this.f89649g;
        return new j0(new long[]{jArr[0] ^ 1, jArr[1], jArr[2], jArr[3]});
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m d(org.bouncycastle.math.ec.m mVar) {
        return j(mVar.g());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j0) {
            return in.swiggy.android.nux.loginlimit.h.y(this.f89649g, ((j0) obj).f89649g);
        }
        return false;
    }

    @Override // org.bouncycastle.math.ec.m
    public final int f() {
        return 193;
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m g() {
        long[] jArr = new long[4];
        long[] jArr2 = this.f89649g;
        if (in.swiggy.android.nux.loginlimit.h.M(jArr2)) {
            kotlinx.io.a.z();
            return null;
        }
        long[] jArr3 = new long[4];
        long[] jArr4 = new long[4];
        long[] jArr5 = new long[8];
        b.x(jArr2, jArr5);
        b.N(jArr5, jArr3);
        b.k0(1, jArr3, jArr4);
        b.C(jArr3, jArr4, jArr3);
        b.k0(1, jArr4, jArr4);
        b.C(jArr3, jArr4, jArr3);
        b.k0(3, jArr3, jArr4);
        b.C(jArr3, jArr4, jArr3);
        b.k0(6, jArr3, jArr4);
        b.C(jArr3, jArr4, jArr3);
        b.k0(12, jArr3, jArr4);
        b.C(jArr3, jArr4, jArr3);
        b.k0(24, jArr3, jArr4);
        b.C(jArr3, jArr4, jArr3);
        b.k0(48, jArr3, jArr4);
        b.C(jArr3, jArr4, jArr3);
        b.k0(96, jArr3, jArr4);
        b.C(jArr3, jArr4, jArr);
        return new j0(jArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean h() {
        return in.swiggy.android.nux.loginlimit.h.K(this.f89649g);
    }

    public final int hashCode() {
        return in.swiggy.android.widget.multisizemxn.item.n.z(this.f89649g, 4) ^ 1930015;
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean i() {
        return in.swiggy.android.nux.loginlimit.h.M(this.f89649g);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m j(org.bouncycastle.math.ec.m mVar) {
        long[] jArr = new long[4];
        b.C(this.f89649g, ((j0) mVar).f89649g, jArr);
        return new j0(jArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m k(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2, org.bouncycastle.math.ec.m mVar3) {
        return l(mVar, mVar2, mVar3);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m l(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2, org.bouncycastle.math.ec.m mVar3) {
        long[] jArr = ((j0) mVar).f89649g;
        long[] jArr2 = ((j0) mVar2).f89649g;
        long[] jArr3 = ((j0) mVar3).f89649g;
        long[] jArr4 = new long[8];
        long[] jArr5 = new long[8];
        b.o(this.f89649g, jArr, jArr5);
        b.e(jArr4, jArr5, jArr4);
        long[] jArr6 = new long[8];
        b.o(jArr2, jArr3, jArr6);
        b.e(jArr4, jArr6, jArr4);
        long[] jArr7 = new long[4];
        b.N(jArr4, jArr7);
        return new j0(jArr7);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m m() {
        return this;
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m n() {
        long[] jArr = this.f89649g;
        long jP = in.swiggy.android.menu.header.s.P(jArr[0]);
        long jP2 = in.swiggy.android.menu.header.s.P(jArr[1]);
        long j2 = (jP & 4294967295L) | (jP2 << 32);
        long j3 = (jP >>> 32) | (jP2 & (-4294967296L));
        long jP3 = in.swiggy.android.menu.header.s.P(jArr[2]);
        long j4 = jP3 >>> 32;
        return new j0(new long[]{j2 ^ (j3 << 8), ((((jP3 & 4294967295L) ^ (jArr[3] << 32)) ^ (j4 << 8)) ^ (j3 >>> 56)) ^ (j3 << 33), (j3 >>> 31) ^ (j4 << 33), jP3 >>> 63});
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m o() {
        long[] jArr = new long[4];
        long[] jArr2 = new long[8];
        b.x(this.f89649g, jArr2);
        b.N(jArr2, jArr);
        return new j0(jArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m p(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2) {
        long[] jArr = ((j0) mVar).f89649g;
        long[] jArr2 = ((j0) mVar2).f89649g;
        long[] jArr3 = new long[8];
        long[] jArr4 = new long[8];
        b.x(this.f89649g, jArr4);
        b.e(jArr3, jArr4, jArr3);
        long[] jArr5 = new long[8];
        b.o(jArr, jArr2, jArr5);
        b.e(jArr3, jArr5, jArr3);
        long[] jArr6 = new long[4];
        b.N(jArr3, jArr6);
        return new j0(jArr6);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m q(int i2) {
        if (i2 < 1) {
            return this;
        }
        long[] jArr = new long[4];
        b.k0(i2, this.f89649g, jArr);
        return new j0(jArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean s() {
        return (this.f89649g[0] & 1) != 0;
    }

    @Override // org.bouncycastle.math.ec.m
    public final BigInteger t() {
        return in.swiggy.android.nux.loginlimit.h.Z(this.f89649g);
    }

    @Override // org.bouncycastle.math.ec.i
    public final org.bouncycastle.math.ec.m u() {
        long[] jArr = new long[4];
        long[] jArr2 = new long[8];
        long[] jArr3 = this.f89649g;
        in.swiggy.android.nux.loginlimit.h.q(jArr3, jArr);
        for (int i2 = 1; i2 < 193; i2 += 2) {
            b.x(jArr, jArr2);
            b.N(jArr2, jArr);
            b.x(jArr, jArr2);
            b.N(jArr2, jArr);
            jArr[0] = jArr[0] ^ jArr3[0];
            jArr[1] = jArr[1] ^ jArr3[1];
            jArr[2] = jArr[2] ^ jArr3[2];
            jArr[3] = jArr[3] ^ jArr3[3];
        }
        return new j0(jArr);
    }

    @Override // org.bouncycastle.math.ec.i
    public final boolean v() {
        return true;
    }

    @Override // org.bouncycastle.math.ec.i
    public final int w() {
        return ((int) this.f89649g[0]) & 1;
    }

    public j0(long[] jArr) {
        this.f89649g = jArr;
    }
}
