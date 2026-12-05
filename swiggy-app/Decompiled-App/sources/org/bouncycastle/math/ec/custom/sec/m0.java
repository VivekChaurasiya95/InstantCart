package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class m0 extends org.bouncycastle.math.ec.i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long[] f89661g;

    public m0(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 233) {
            com.google.gson.internal.c.t("x value invalid for SecT233FieldElement");
            throw null;
        }
        this.f89661g = in.swiggy.android.orderdetails.utils.b.s(bigInteger, 233);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m a(org.bouncycastle.math.ec.m mVar) {
        long[] jArr = ((m0) mVar).f89661g;
        long[] jArr2 = this.f89661g;
        return new m0(new long[]{jArr2[0] ^ jArr[0], jArr2[1] ^ jArr[1], jArr2[2] ^ jArr[2], jArr[3] ^ jArr2[3]});
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m b() {
        long[] jArr = this.f89661g;
        return new m0(new long[]{jArr[0] ^ 1, jArr[1], jArr[2], jArr[3]});
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m d(org.bouncycastle.math.ec.m mVar) {
        return j(mVar.g());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof m0) {
            return in.swiggy.android.nux.loginlimit.h.y(this.f89661g, ((m0) obj).f89661g);
        }
        return false;
    }

    @Override // org.bouncycastle.math.ec.m
    public final int f() {
        return 233;
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m g() {
        long[] jArr = new long[4];
        long[] jArr2 = this.f89661g;
        if (in.swiggy.android.nux.loginlimit.h.M(jArr2)) {
            kotlinx.io.a.z();
            return null;
        }
        long[] jArr3 = new long[4];
        long[] jArr4 = new long[4];
        f.f0(jArr2, jArr3);
        f.H(jArr3, jArr2, jArr3);
        f.f0(jArr3, jArr3);
        f.H(jArr3, jArr2, jArr3);
        f.r0(3, jArr3, jArr4);
        f.H(jArr4, jArr3, jArr4);
        f.f0(jArr4, jArr4);
        f.H(jArr4, jArr2, jArr4);
        f.r0(7, jArr4, jArr3);
        f.H(jArr3, jArr4, jArr3);
        f.r0(14, jArr3, jArr4);
        f.H(jArr4, jArr3, jArr4);
        f.f0(jArr4, jArr4);
        f.H(jArr4, jArr2, jArr4);
        f.r0(29, jArr4, jArr3);
        f.H(jArr3, jArr4, jArr3);
        f.r0(58, jArr3, jArr4);
        f.H(jArr4, jArr3, jArr4);
        f.r0(116, jArr4, jArr3);
        f.H(jArr3, jArr4, jArr3);
        f.f0(jArr3, jArr);
        return new m0(jArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean h() {
        return in.swiggy.android.nux.loginlimit.h.K(this.f89661g);
    }

    public final int hashCode() {
        return in.swiggy.android.widget.multisizemxn.item.n.z(this.f89661g, 4) ^ 2330074;
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean i() {
        return in.swiggy.android.nux.loginlimit.h.M(this.f89661g);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m j(org.bouncycastle.math.ec.m mVar) {
        long[] jArr = new long[4];
        f.H(this.f89661g, ((m0) mVar).f89661g, jArr);
        return new m0(jArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m k(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2, org.bouncycastle.math.ec.m mVar3) {
        return l(mVar, mVar2, mVar3);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m l(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2, org.bouncycastle.math.ec.m mVar3) {
        long[] jArr = ((m0) mVar).f89661g;
        long[] jArr2 = ((m0) mVar2).f89661g;
        long[] jArr3 = ((m0) mVar3).f89661g;
        long[] jArr4 = new long[8];
        long[] jArr5 = new long[8];
        f.p(this.f89661g, jArr, jArr5);
        f.h(jArr4, jArr5, jArr4);
        long[] jArr6 = new long[8];
        f.p(jArr2, jArr3, jArr6);
        f.h(jArr4, jArr6, jArr4);
        long[] jArr7 = new long[4];
        f.U(jArr4, jArr7);
        return new m0(jArr7);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m m() {
        return this;
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m n() {
        long[] jArr = new long[4];
        long[] jArr2 = this.f89661g;
        long jP = in.swiggy.android.menu.header.s.P(jArr2[0]);
        long jP2 = in.swiggy.android.menu.header.s.P(jArr2[1]);
        long j2 = (jP & 4294967295L) | (jP2 << 32);
        long j3 = (jP >>> 32) | (jP2 & (-4294967296L));
        long jP3 = in.swiggy.android.menu.header.s.P(jArr2[2]);
        int i2 = 3;
        long jP4 = in.swiggy.android.menu.header.s.P(jArr2[3]);
        long j4 = (4294967295L & jP3) | (jP4 << 32);
        long j5 = (jP3 >>> 32) | (jP4 & (-4294967296L));
        long j6 = j5 >>> 27;
        long j7 = j5 ^ ((j3 >>> 27) | (j5 << 37));
        long j8 = j3 ^ (j3 << 37);
        long[] jArr3 = new long[8];
        int[] iArr = {32, 117, 191};
        int i3 = 0;
        while (i3 < i2) {
            int i4 = iArr[i3];
            int i5 = i4 >>> 6;
            int i6 = i4 & 63;
            jArr3[i5] = jArr3[i5] ^ (j8 << i6);
            int i7 = i5 + 1;
            int i8 = i2;
            int i9 = -i6;
            jArr3[i7] = jArr3[i7] ^ ((j7 << i6) | (j8 >>> i9));
            int i10 = i5 + 2;
            jArr3[i10] = jArr3[i10] ^ ((j6 << i6) | (j7 >>> i9));
            int i11 = i5 + 3;
            jArr3[i11] = jArr3[i11] ^ (j6 >>> i9);
            i3++;
            i2 = i8;
        }
        f.U(jArr3, jArr);
        jArr[0] = jArr[0] ^ j2;
        jArr[1] = jArr[1] ^ j4;
        return new m0(jArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m o() {
        long[] jArr = new long[4];
        f.f0(this.f89661g, jArr);
        return new m0(jArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m p(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2) {
        long[] jArr = ((m0) mVar).f89661g;
        long[] jArr2 = ((m0) mVar2).f89661g;
        long[] jArr3 = new long[8];
        long[] jArr4 = new long[8];
        in.swiggy.android.menu.header.s.p(4, this.f89661g, jArr4);
        f.h(jArr3, jArr4, jArr3);
        long[] jArr5 = new long[8];
        f.p(jArr, jArr2, jArr5);
        f.h(jArr3, jArr5, jArr3);
        long[] jArr6 = new long[4];
        f.U(jArr3, jArr6);
        return new m0(jArr6);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m q(int i2) {
        if (i2 < 1) {
            return this;
        }
        long[] jArr = new long[4];
        f.r0(i2, this.f89661g, jArr);
        return new m0(jArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean s() {
        return (this.f89661g[0] & 1) != 0;
    }

    @Override // org.bouncycastle.math.ec.m
    public final BigInteger t() {
        return in.swiggy.android.nux.loginlimit.h.Z(this.f89661g);
    }

    @Override // org.bouncycastle.math.ec.i
    public final org.bouncycastle.math.ec.m u() {
        long[] jArr = new long[4];
        long[] jArr2 = new long[8];
        long[] jArr3 = this.f89661g;
        in.swiggy.android.nux.loginlimit.h.q(jArr3, jArr);
        for (int i2 = 1; i2 < 233; i2 += 2) {
            in.swiggy.android.menu.header.s.p(4, jArr, jArr2);
            f.U(jArr2, jArr);
            in.swiggy.android.menu.header.s.p(4, jArr, jArr2);
            f.U(jArr2, jArr);
            jArr[0] = jArr[0] ^ jArr3[0];
            jArr[1] = jArr[1] ^ jArr3[1];
            jArr[2] = jArr[2] ^ jArr3[2];
            jArr[3] = jArr[3] ^ jArr3[3];
        }
        return new m0(jArr);
    }

    @Override // org.bouncycastle.math.ec.i
    public final boolean v() {
        return true;
    }

    @Override // org.bouncycastle.math.ec.i
    public final int w() {
        long[] jArr = this.f89661g;
        return ((int) (jArr[0] ^ (jArr[2] >>> 31))) & 1;
    }

    public m0(long[] jArr) {
        this.f89661g = jArr;
    }
}
