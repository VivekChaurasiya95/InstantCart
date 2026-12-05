package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class c0 extends org.bouncycastle.math.ec.i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long[] f89609g;

    public c0(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 131) {
            com.google.gson.internal.c.t("x value invalid for SecT131FieldElement");
            throw null;
        }
        this.f89609g = in.swiggy.android.orderdetails.utils.b.s(bigInteger, 131);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m a(org.bouncycastle.math.ec.m mVar) {
        long[] jArr = ((c0) mVar).f89609g;
        long[] jArr2 = this.f89609g;
        return new c0(new long[]{jArr2[0] ^ jArr[0], jArr2[1] ^ jArr[1], jArr[2] ^ jArr2[2]});
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m b() {
        long[] jArr = this.f89609g;
        return new c0(new long[]{jArr[0] ^ 1, jArr[1], jArr[2]});
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m d(org.bouncycastle.math.ec.m mVar) {
        return j(mVar.g());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        long[] jArr = ((c0) obj).f89609g;
        for (int i2 = 2; i2 >= 0; i2--) {
            if (this.f89609g[i2] != jArr[i2]) {
                return false;
            }
        }
        return true;
    }

    @Override // org.bouncycastle.math.ec.m
    public final int f() {
        return 131;
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m g() {
        long[] jArr = new long[3];
        long[] jArr2 = this.f89609g;
        if (in.swiggy.android.nux.fragments.b.U(jArr2)) {
            kotlinx.io.a.z();
            return null;
        }
        long[] jArr3 = new long[3];
        long[] jArr4 = new long[3];
        long[] jArr5 = new long[5];
        b.w(jArr2, jArr5);
        b.L(jArr5, jArr3);
        b.A(jArr3, jArr2, jArr3);
        b.i0(2, jArr3, jArr4);
        b.A(jArr4, jArr3, jArr4);
        b.i0(4, jArr4, jArr3);
        b.A(jArr3, jArr4, jArr3);
        b.i0(8, jArr3, jArr4);
        b.A(jArr4, jArr3, jArr4);
        b.i0(16, jArr4, jArr3);
        b.A(jArr3, jArr4, jArr3);
        b.i0(32, jArr3, jArr4);
        b.A(jArr4, jArr3, jArr4);
        long[] jArr6 = new long[5];
        b.w(jArr4, jArr6);
        b.L(jArr6, jArr4);
        b.A(jArr4, jArr2, jArr4);
        b.i0(65, jArr4, jArr3);
        b.A(jArr3, jArr4, jArr3);
        long[] jArr7 = new long[5];
        b.w(jArr3, jArr7);
        b.L(jArr7, jArr);
        return new c0(jArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean h() {
        long[] jArr = this.f89609g;
        if (jArr[0] == 1) {
            for (int i2 = 1; i2 < 3; i2++) {
                if (jArr[i2] == 0) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return in.swiggy.android.widget.multisizemxn.item.n.z(this.f89609g, 3) ^ 131832;
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean i() {
        return in.swiggy.android.nux.fragments.b.U(this.f89609g);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m j(org.bouncycastle.math.ec.m mVar) {
        long[] jArr = new long[3];
        b.A(this.f89609g, ((c0) mVar).f89609g, jArr);
        return new c0(jArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m k(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2, org.bouncycastle.math.ec.m mVar3) {
        return l(mVar, mVar2, mVar3);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m l(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2, org.bouncycastle.math.ec.m mVar3) {
        long[] jArr = ((c0) mVar).f89609g;
        long[] jArr2 = ((c0) mVar2).f89609g;
        long[] jArr3 = ((c0) mVar3).f89609g;
        long[] jArr4 = new long[5];
        long[] jArr5 = new long[8];
        b.n(this.f89609g, jArr, jArr5);
        b.d(jArr4, jArr5, jArr4);
        long[] jArr6 = new long[8];
        b.n(jArr2, jArr3, jArr6);
        b.d(jArr4, jArr6, jArr4);
        long[] jArr7 = new long[3];
        b.L(jArr4, jArr7);
        return new c0(jArr7);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m m() {
        return this;
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m n() {
        long[] jArr = new long[3];
        long[] jArr2 = this.f89609g;
        long jP = in.swiggy.android.menu.header.s.P(jArr2[0]);
        long jP2 = in.swiggy.android.menu.header.s.P(jArr2[1]);
        long j2 = (jP & 4294967295L) | (jP2 << 32);
        long jP3 = in.swiggy.android.menu.header.s.P(jArr2[2]);
        b.A(new long[]{(jP >>> 32) | (jP2 & (-4294967296L)), jP3 >>> 32, 0}, b.p, jArr);
        jArr[0] = jArr[0] ^ j2;
        jArr[1] = jArr[1] ^ (jP3 & 4294967295L);
        return new c0(jArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m o() {
        long[] jArr = new long[3];
        long[] jArr2 = new long[5];
        b.w(this.f89609g, jArr2);
        b.L(jArr2, jArr);
        return new c0(jArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m p(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2) {
        long[] jArr = ((c0) mVar).f89609g;
        long[] jArr2 = ((c0) mVar2).f89609g;
        long[] jArr3 = new long[5];
        long[] jArr4 = new long[5];
        b.w(this.f89609g, jArr4);
        b.d(jArr3, jArr4, jArr3);
        long[] jArr5 = new long[8];
        b.n(jArr, jArr2, jArr5);
        b.d(jArr3, jArr5, jArr3);
        long[] jArr6 = new long[3];
        b.L(jArr3, jArr6);
        return new c0(jArr6);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m q(int i2) {
        if (i2 < 1) {
            return this;
        }
        long[] jArr = new long[3];
        b.i0(i2, this.f89609g, jArr);
        return new c0(jArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean s() {
        return (this.f89609g[0] & 1) != 0;
    }

    @Override // org.bouncycastle.math.ec.m
    public final BigInteger t() {
        return in.swiggy.android.nux.fragments.b.l0(this.f89609g);
    }

    @Override // org.bouncycastle.math.ec.i
    public final org.bouncycastle.math.ec.m u() {
        long[] jArr = new long[5];
        long[] jArr2 = this.f89609g;
        long[] jArr3 = {jArr2[0], jArr2[1], jArr2[2]};
        for (int i2 = 1; i2 < 131; i2 += 2) {
            b.w(jArr3, jArr);
            b.L(jArr, jArr3);
            b.w(jArr3, jArr);
            b.L(jArr, jArr3);
            jArr3[0] = jArr3[0] ^ jArr2[0];
            jArr3[1] = jArr3[1] ^ jArr2[1];
            jArr3[2] = jArr3[2] ^ jArr2[2];
        }
        return new c0(jArr3);
    }

    @Override // org.bouncycastle.math.ec.i
    public final boolean v() {
        return true;
    }

    @Override // org.bouncycastle.math.ec.i
    public final int w() {
        long[] jArr = this.f89609g;
        return ((int) ((jArr[0] ^ (jArr[1] >>> 59)) ^ (jArr[2] >>> 1))) & 1;
    }

    public c0(long[] jArr) {
        this.f89609g = jArr;
    }
}
