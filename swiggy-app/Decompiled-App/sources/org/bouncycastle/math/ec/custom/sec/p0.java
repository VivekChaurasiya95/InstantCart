package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class p0 extends org.bouncycastle.math.ec.i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long[] f89675g;

    public p0(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 239) {
            com.google.gson.internal.c.t("x value invalid for SecT239FieldElement");
            throw null;
        }
        this.f89675g = in.swiggy.android.orderdetails.utils.b.s(bigInteger, 239);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m a(org.bouncycastle.math.ec.m mVar) {
        long[] jArr = ((p0) mVar).f89675g;
        long[] jArr2 = this.f89675g;
        return new p0(new long[]{jArr2[0] ^ jArr[0], jArr2[1] ^ jArr[1], jArr2[2] ^ jArr[2], jArr[3] ^ jArr2[3]});
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m b() {
        long[] jArr = this.f89675g;
        return new p0(new long[]{jArr[0] ^ 1, jArr[1], jArr[2], jArr[3]});
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m d(org.bouncycastle.math.ec.m mVar) {
        return j(mVar.g());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p0) {
            return in.swiggy.android.nux.loginlimit.h.y(this.f89675g, ((p0) obj).f89675g);
        }
        return false;
    }

    @Override // org.bouncycastle.math.ec.m
    public final int f() {
        return 239;
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m g() {
        long[] jArr = new long[4];
        long[] jArr2 = this.f89675g;
        if (in.swiggy.android.nux.loginlimit.h.M(jArr2)) {
            kotlinx.io.a.z();
            return null;
        }
        long[] jArr3 = new long[4];
        long[] jArr4 = new long[4];
        b.b0(jArr2, jArr3);
        b.E(jArr3, jArr2, jArr3);
        b.b0(jArr3, jArr3);
        b.E(jArr3, jArr2, jArr3);
        b.m0(3, jArr3, jArr4);
        b.E(jArr4, jArr3, jArr4);
        b.b0(jArr4, jArr4);
        b.E(jArr4, jArr2, jArr4);
        b.m0(7, jArr4, jArr3);
        b.E(jArr3, jArr4, jArr3);
        b.m0(14, jArr3, jArr4);
        b.E(jArr4, jArr3, jArr4);
        b.b0(jArr4, jArr4);
        b.E(jArr4, jArr2, jArr4);
        b.m0(29, jArr4, jArr3);
        b.E(jArr3, jArr4, jArr3);
        b.b0(jArr3, jArr3);
        b.E(jArr3, jArr2, jArr3);
        b.m0(59, jArr3, jArr4);
        b.E(jArr4, jArr3, jArr4);
        b.b0(jArr4, jArr4);
        b.E(jArr4, jArr2, jArr4);
        b.m0(119, jArr4, jArr3);
        b.E(jArr3, jArr4, jArr3);
        b.b0(jArr3, jArr);
        return new p0(jArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean h() {
        return in.swiggy.android.nux.loginlimit.h.K(this.f89675g);
    }

    public final int hashCode() {
        return in.swiggy.android.widget.multisizemxn.item.n.z(this.f89675g, 4) ^ 23900158;
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean i() {
        return in.swiggy.android.nux.loginlimit.h.M(this.f89675g);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m j(org.bouncycastle.math.ec.m mVar) {
        long[] jArr = new long[4];
        b.E(this.f89675g, ((p0) mVar).f89675g, jArr);
        return new p0(jArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m k(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2, org.bouncycastle.math.ec.m mVar3) {
        return l(mVar, mVar2, mVar3);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m l(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2, org.bouncycastle.math.ec.m mVar3) {
        long[] jArr = ((p0) mVar).f89675g;
        long[] jArr2 = ((p0) mVar2).f89675g;
        long[] jArr3 = ((p0) mVar3).f89675g;
        long[] jArr4 = new long[8];
        long[] jArr5 = new long[8];
        b.p(this.f89675g, jArr, jArr5);
        b.f(jArr4, jArr5, jArr4);
        long[] jArr6 = new long[8];
        b.p(jArr2, jArr3, jArr6);
        b.f(jArr4, jArr6, jArr4);
        long[] jArr7 = new long[4];
        b.P(jArr4, jArr7);
        return new p0(jArr7);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m m() {
        return this;
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m n() {
        long[] jArr = new long[4];
        long[] jArr2 = this.f89675g;
        boolean z = false;
        long jP = in.swiggy.android.menu.header.s.P(jArr2[0]);
        boolean z2 = true;
        long jP2 = in.swiggy.android.menu.header.s.P(jArr2[1]);
        long j2 = (jP & 4294967295L) | (jP2 << 32);
        long j3 = (jP >>> 32) | (jP2 & (-4294967296L));
        long jP3 = in.swiggy.android.menu.header.s.P(jArr2[2]);
        long jP4 = in.swiggy.android.menu.header.s.P(jArr2[3]);
        long j4 = (jP3 & 4294967295L) | (jP4 << 32);
        long j5 = (jP3 >>> 32) | (jP4 & (-4294967296L));
        long j6 = j5 >>> 49;
        long j7 = (j3 >>> 49) | (j5 << 15);
        long j8 = j5 ^ (j3 << 15);
        long[] jArr3 = new long[8];
        int[] iArr = {39, 120};
        int i2 = 0;
        while (i2 < 2) {
            int i3 = iArr[i2];
            int i4 = i3 >>> 6;
            boolean z3 = z;
            int i5 = i3 & 63;
            jArr3[i4] = jArr3[i4] ^ (j3 << i5);
            int i6 = i4 + 1;
            boolean z4 = z2;
            int i7 = -i5;
            jArr3[i6] = jArr3[i6] ^ ((j8 << i5) | (j3 >>> i7));
            int i8 = i4 + 2;
            jArr3[i8] = jArr3[i8] ^ ((j7 << i5) | (j8 >>> i7));
            int i9 = i4 + 3;
            jArr3[i9] = jArr3[i9] ^ ((j6 << i5) | (j7 >>> i7));
            int i10 = i4 + 4;
            jArr3[i10] = jArr3[i10] ^ (j6 >>> i7);
            i2++;
            z = z3;
            z2 = z4;
        }
        boolean z5 = z;
        boolean z6 = z2;
        b.P(jArr3, jArr);
        jArr[z5 ? 1 : 0] = jArr[z5 ? 1 : 0] ^ j2;
        jArr[z6 ? 1 : 0] = jArr[z6 ? 1 : 0] ^ j4;
        return new p0(jArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m o() {
        long[] jArr = new long[4];
        b.b0(this.f89675g, jArr);
        return new p0(jArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m p(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2) {
        long[] jArr = ((p0) mVar).f89675g;
        long[] jArr2 = ((p0) mVar2).f89675g;
        long[] jArr3 = new long[8];
        long[] jArr4 = new long[8];
        in.swiggy.android.menu.header.s.p(4, this.f89675g, jArr4);
        b.f(jArr3, jArr4, jArr3);
        long[] jArr5 = new long[8];
        b.p(jArr, jArr2, jArr5);
        b.f(jArr3, jArr5, jArr3);
        long[] jArr6 = new long[4];
        b.P(jArr3, jArr6);
        return new p0(jArr6);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m q(int i2) {
        if (i2 < 1) {
            return this;
        }
        long[] jArr = new long[4];
        b.m0(i2, this.f89675g, jArr);
        return new p0(jArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean s() {
        return (this.f89675g[0] & 1) != 0;
    }

    @Override // org.bouncycastle.math.ec.m
    public final BigInteger t() {
        return in.swiggy.android.nux.loginlimit.h.Z(this.f89675g);
    }

    @Override // org.bouncycastle.math.ec.i
    public final org.bouncycastle.math.ec.m u() {
        long[] jArr = new long[4];
        long[] jArr2 = new long[8];
        long[] jArr3 = this.f89675g;
        in.swiggy.android.nux.loginlimit.h.q(jArr3, jArr);
        for (int i2 = 1; i2 < 239; i2 += 2) {
            in.swiggy.android.menu.header.s.p(4, jArr, jArr2);
            b.P(jArr2, jArr);
            in.swiggy.android.menu.header.s.p(4, jArr, jArr2);
            b.P(jArr2, jArr);
            jArr[0] = jArr[0] ^ jArr3[0];
            jArr[1] = jArr[1] ^ jArr3[1];
            jArr[2] = jArr[2] ^ jArr3[2];
            jArr[3] = jArr[3] ^ jArr3[3];
        }
        return new p0(jArr);
    }

    @Override // org.bouncycastle.math.ec.i
    public final boolean v() {
        return true;
    }

    @Override // org.bouncycastle.math.ec.i
    public final int w() {
        long[] jArr = this.f89675g;
        return ((int) ((jArr[0] ^ (jArr[1] >>> 17)) ^ (jArr[2] >>> 34))) & 1;
    }

    public p0(long[] jArr) {
        this.f89675g = jArr;
    }
}
