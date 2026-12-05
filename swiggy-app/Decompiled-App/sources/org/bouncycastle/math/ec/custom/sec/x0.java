package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class x0 extends org.bouncycastle.math.ec.i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long[] f89708g;

    public x0(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 571) {
            com.google.gson.internal.c.t("x value invalid for SecT571FieldElement");
            throw null;
        }
        this.f89708g = in.swiggy.android.orderdetails.utils.b.s(bigInteger, 571);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m a(org.bouncycastle.math.ec.m mVar) {
        long[] jArr = new long[9];
        f.a(this.f89708g, ((x0) mVar).f89708g, jArr);
        return new x0(jArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m b() {
        long[] jArr = new long[9];
        long[] jArr2 = this.f89708g;
        jArr[0] = jArr2[0] ^ 1;
        for (int i2 = 1; i2 < 9; i2++) {
            jArr[i2] = jArr2[i2];
        }
        return new x0(jArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m d(org.bouncycastle.math.ec.m mVar) {
        return j(mVar.g());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x0)) {
            return false;
        }
        long[] jArr = this.f89708g;
        long[] jArr2 = ((x0) obj).f89708g;
        for (int i2 = 8; i2 >= 0; i2--) {
            if (jArr[i2] != jArr2[i2]) {
                return false;
            }
        }
        return true;
    }

    @Override // org.bouncycastle.math.ec.m
    public final int f() {
        return 571;
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m g() {
        long[] jArr = new long[9];
        long[] jArr2 = this.f89708g;
        if (in.swiggy.android.widget.grid.meals.view.di.a.s(jArr2)) {
            kotlinx.io.a.z();
            return null;
        }
        long[] jArr3 = new long[9];
        long[] jArr4 = new long[9];
        long[] jArr5 = new long[9];
        f.d0(jArr2, jArr5);
        f.d0(jArr5, jArr3);
        f.d0(jArr3, jArr4);
        f.D(jArr3, jArr4, jArr3);
        f.n0(2, jArr3, jArr4);
        f.D(jArr3, jArr4, jArr3);
        f.D(jArr3, jArr5, jArr3);
        f.n0(5, jArr3, jArr4);
        f.D(jArr3, jArr4, jArr3);
        f.n0(5, jArr4, jArr4);
        f.D(jArr3, jArr4, jArr3);
        f.n0(15, jArr3, jArr4);
        f.D(jArr3, jArr4, jArr5);
        f.n0(30, jArr5, jArr3);
        f.n0(30, jArr3, jArr4);
        f.D(jArr3, jArr4, jArr3);
        f.n0(60, jArr3, jArr4);
        f.D(jArr3, jArr4, jArr3);
        f.n0(60, jArr4, jArr4);
        f.D(jArr3, jArr4, jArr3);
        f.n0(180, jArr3, jArr4);
        f.D(jArr3, jArr4, jArr3);
        f.n0(180, jArr4, jArr4);
        f.D(jArr3, jArr4, jArr3);
        f.D(jArr3, jArr5, jArr);
        return new x0(jArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean h() {
        long[] jArr = this.f89708g;
        if (jArr[0] == 1) {
            for (int i2 = 1; i2 < 9; i2++) {
                if (jArr[i2] == 0) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return in.swiggy.android.widget.multisizemxn.item.n.z(this.f89708g, 9) ^ 5711052;
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean i() {
        return in.swiggy.android.widget.grid.meals.view.di.a.s(this.f89708g);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m j(org.bouncycastle.math.ec.m mVar) {
        long[] jArr = new long[9];
        f.D(this.f89708g, ((x0) mVar).f89708g, jArr);
        return new x0(jArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m k(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2, org.bouncycastle.math.ec.m mVar3) {
        return l(mVar, mVar2, mVar3);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m l(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2, org.bouncycastle.math.ec.m mVar3) {
        long[] jArr = this.f89708g;
        long[] jArr2 = ((x0) mVar).f89708g;
        long[] jArr3 = ((x0) mVar2).f89708g;
        long[] jArr4 = ((x0) mVar3).f89708g;
        long[] jArr5 = new long[18];
        f.I(jArr, jArr2, jArr5);
        f.I(jArr3, jArr4, jArr5);
        long[] jArr6 = new long[9];
        f.Q(jArr5, jArr6);
        return new x0(jArr6);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m m() {
        return this;
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m n() {
        long[] jArr = new long[9];
        long[] jArr2 = this.f89708g;
        long[] jArr3 = new long[9];
        long[] jArr4 = new long[9];
        int i2 = 0;
        for (int i3 = 0; i3 < 4; i3++) {
            int i4 = i2 + 1;
            long jP = in.swiggy.android.menu.header.s.P(jArr2[i2]);
            i2 += 2;
            long jP2 = in.swiggy.android.menu.header.s.P(jArr2[i4]);
            jArr3[i3] = (4294967295L & jP) | (jP2 << 32);
            jArr4[i3] = (jP >>> 32) | ((-4294967296L) & jP2);
        }
        long jP3 = in.swiggy.android.menu.header.s.P(jArr2[i2]);
        jArr3[4] = 4294967295L & jP3;
        jArr4[4] = jP3 >>> 32;
        f.D(jArr4, f.r, jArr);
        f.a(jArr, jArr3, jArr);
        return new x0(jArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m o() {
        long[] jArr = new long[9];
        f.d0(this.f89708g, jArr);
        return new x0(jArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m p(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2) {
        long[] jArr = this.f89708g;
        long[] jArr2 = ((x0) mVar).f89708g;
        long[] jArr3 = ((x0) mVar2).f89708g;
        long[] jArr4 = new long[18];
        long[] jArr5 = new long[18];
        f.x(jArr, jArr5);
        f.f(jArr4, jArr5, jArr4);
        f.I(jArr2, jArr3, jArr4);
        long[] jArr6 = new long[9];
        f.Q(jArr4, jArr6);
        return new x0(jArr6);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m q(int i2) {
        if (i2 < 1) {
            return this;
        }
        long[] jArr = new long[9];
        f.n0(i2, this.f89708g, jArr);
        return new x0(jArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean s() {
        return (this.f89708g[0] & 1) != 0;
    }

    @Override // org.bouncycastle.math.ec.m
    public final BigInteger t() {
        long[] jArr = this.f89708g;
        byte[] bArr = new byte[72];
        for (int i2 = 0; i2 < 9; i2++) {
            long j2 = jArr[i2];
            if (j2 != 0) {
                kotlin.jvm.internal.u.T(j2, bArr, (8 - i2) << 3);
            }
        }
        return new BigInteger(1, bArr);
    }

    @Override // org.bouncycastle.math.ec.i
    public final org.bouncycastle.math.ec.m u() {
        long[] jArr = new long[9];
        long[] jArr2 = this.f89708g;
        long[] jArr3 = new long[18];
        jArr[0] = jArr2[0];
        jArr[1] = jArr2[1];
        jArr[2] = jArr2[2];
        jArr[3] = jArr2[3];
        jArr[4] = jArr2[4];
        jArr[5] = jArr2[5];
        jArr[6] = jArr2[6];
        jArr[7] = jArr2[7];
        jArr[8] = jArr2[8];
        for (int i2 = 1; i2 < 571; i2 += 2) {
            f.x(jArr, jArr3);
            f.Q(jArr3, jArr);
            f.x(jArr, jArr3);
            f.Q(jArr3, jArr);
            for (int i3 = 0; i3 < 9; i3++) {
                jArr[i3] = jArr[i3] ^ jArr2[i3];
            }
        }
        return new x0(jArr);
    }

    @Override // org.bouncycastle.math.ec.i
    public final boolean v() {
        return true;
    }

    @Override // org.bouncycastle.math.ec.i
    public final int w() {
        long[] jArr = this.f89708g;
        long j2 = jArr[0];
        long j3 = jArr[8];
        return ((int) ((j2 ^ (j3 >>> 49)) ^ (j3 >>> 57))) & 1;
    }

    public x0(long[] jArr) {
        this.f89708g = jArr;
    }
}
