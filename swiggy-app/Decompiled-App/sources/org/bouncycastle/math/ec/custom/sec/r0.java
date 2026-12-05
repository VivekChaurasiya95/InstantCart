package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class r0 extends org.bouncycastle.math.ec.i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long[] f89683g;

    public r0(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 283) {
            com.google.gson.internal.c.t("x value invalid for SecT283FieldElement");
            throw null;
        }
        this.f89683g = in.swiggy.android.orderdetails.utils.b.s(bigInteger, 283);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m a(org.bouncycastle.math.ec.m mVar) {
        long[] jArr = ((r0) mVar).f89683g;
        long[] jArr2 = this.f89683g;
        return new r0(new long[]{jArr2[0] ^ jArr[0], jArr2[1] ^ jArr[1], jArr2[2] ^ jArr[2], jArr2[3] ^ jArr[3], jArr2[4] ^ jArr[4]});
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m b() {
        long[] jArr = this.f89683g;
        return new r0(new long[]{jArr[0] ^ 1, jArr[1], jArr[2], jArr[3], jArr[4]});
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m d(org.bouncycastle.math.ec.m mVar) {
        return j(mVar.g());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r0)) {
            return false;
        }
        long[] jArr = ((r0) obj).f89683g;
        for (int i2 = 4; i2 >= 0; i2--) {
            if (this.f89683g[i2] != jArr[i2]) {
                return false;
            }
        }
        return true;
    }

    @Override // org.bouncycastle.math.ec.m
    public final int f() {
        return 283;
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m g() {
        long[] jArr = new long[5];
        for (int i2 = 0; i2 < 5; i2++) {
            long[] jArr2 = this.f89683g;
            if (jArr2[i2] != 0) {
                long[] jArr3 = new long[5];
                long[] jArr4 = new long[5];
                f.b0(jArr2, jArr3);
                f.B(jArr3, jArr2, jArr3);
                f.l0(2, jArr3, jArr4);
                f.B(jArr4, jArr3, jArr4);
                f.l0(4, jArr4, jArr3);
                f.B(jArr3, jArr4, jArr3);
                f.l0(8, jArr3, jArr4);
                f.B(jArr4, jArr3, jArr4);
                f.b0(jArr4, jArr4);
                f.B(jArr4, jArr2, jArr4);
                f.l0(17, jArr4, jArr3);
                f.B(jArr3, jArr4, jArr3);
                f.b0(jArr3, jArr3);
                f.B(jArr3, jArr2, jArr3);
                f.l0(35, jArr3, jArr4);
                f.B(jArr4, jArr3, jArr4);
                f.l0(70, jArr4, jArr3);
                f.B(jArr3, jArr4, jArr3);
                f.b0(jArr3, jArr3);
                f.B(jArr3, jArr2, jArr3);
                f.l0(141, jArr3, jArr4);
                f.B(jArr4, jArr3, jArr4);
                f.b0(jArr4, jArr);
                return new r0(jArr);
            }
        }
        kotlinx.io.a.z();
        return null;
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean h() {
        long[] jArr = this.f89683g;
        if (jArr[0] == 1) {
            for (int i2 = 1; i2 < 5; i2++) {
                if (jArr[i2] == 0) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return in.swiggy.android.widget.multisizemxn.item.n.z(this.f89683g, 5) ^ 2831275;
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean i() {
        for (int i2 = 0; i2 < 5; i2++) {
            if (this.f89683g[i2] != 0) {
                return false;
            }
        }
        return true;
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m j(org.bouncycastle.math.ec.m mVar) {
        long[] jArr = new long[5];
        f.B(this.f89683g, ((r0) mVar).f89683g, jArr);
        return new r0(jArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m k(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2, org.bouncycastle.math.ec.m mVar3) {
        return l(mVar, mVar2, mVar3);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m l(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2, org.bouncycastle.math.ec.m mVar3) {
        long[] jArr = ((r0) mVar).f89683g;
        long[] jArr2 = ((r0) mVar2).f89683g;
        long[] jArr3 = ((r0) mVar3).f89683g;
        long[] jArr4 = new long[9];
        long[] jArr5 = new long[10];
        f.m(this.f89683g, jArr, jArr5);
        f.e(jArr4, jArr5, jArr4);
        long[] jArr6 = new long[10];
        f.m(jArr2, jArr3, jArr6);
        f.e(jArr4, jArr6, jArr4);
        long[] jArr7 = new long[5];
        f.O(jArr4, jArr7);
        return new r0(jArr7);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m m() {
        return this;
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m n() {
        long[] jArr = new long[5];
        long[] jArr2 = this.f89683g;
        long jP = in.swiggy.android.menu.header.s.P(jArr2[0]);
        long jP2 = in.swiggy.android.menu.header.s.P(jArr2[1]);
        long j2 = (jP & 4294967295L) | (jP2 << 32);
        long jP3 = in.swiggy.android.menu.header.s.P(jArr2[2]);
        long jP4 = in.swiggy.android.menu.header.s.P(jArr2[3]);
        long j3 = (jP3 & 4294967295L) | (jP4 << 32);
        long jP5 = in.swiggy.android.menu.header.s.P(jArr2[4]);
        f.B(new long[]{(jP >>> 32) | (jP2 & (-4294967296L)), (jP3 >>> 32) | (jP4 & (-4294967296L)), jP5 >>> 32, 0, 0}, f.q, jArr);
        jArr[0] = jArr[0] ^ j2;
        jArr[1] = jArr[1] ^ j3;
        jArr[2] = jArr[2] ^ (4294967295L & jP5);
        return new r0(jArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m o() {
        long[] jArr = new long[5];
        f.b0(this.f89683g, jArr);
        return new r0(jArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m p(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2) {
        long[] jArr = ((r0) mVar).f89683g;
        long[] jArr2 = ((r0) mVar2).f89683g;
        long[] jArr3 = new long[9];
        long[] jArr4 = new long[9];
        f.w(this.f89683g, jArr4);
        f.e(jArr3, jArr4, jArr3);
        long[] jArr5 = new long[10];
        f.m(jArr, jArr2, jArr5);
        f.e(jArr3, jArr5, jArr3);
        long[] jArr6 = new long[5];
        f.O(jArr3, jArr6);
        return new r0(jArr6);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m q(int i2) {
        if (i2 < 1) {
            return this;
        }
        long[] jArr = new long[5];
        f.l0(i2, this.f89683g, jArr);
        return new r0(jArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean s() {
        return (this.f89683g[0] & 1) != 0;
    }

    @Override // org.bouncycastle.math.ec.m
    public final BigInteger t() {
        byte[] bArr = new byte[40];
        for (int i2 = 0; i2 < 5; i2++) {
            long j2 = this.f89683g[i2];
            if (j2 != 0) {
                kotlin.jvm.internal.u.T(j2, bArr, (4 - i2) << 3);
            }
        }
        return new BigInteger(1, bArr);
    }

    @Override // org.bouncycastle.math.ec.i
    public final org.bouncycastle.math.ec.m u() {
        long[] jArr = new long[9];
        long[] jArr2 = this.f89683g;
        long[] jArr3 = {jArr2[0], jArr2[1], jArr2[2], jArr2[3], jArr2[4]};
        for (int i2 = 1; i2 < 283; i2 += 2) {
            f.w(jArr3, jArr);
            f.O(jArr, jArr3);
            f.w(jArr3, jArr);
            f.O(jArr, jArr3);
            jArr3[0] = jArr3[0] ^ jArr2[0];
            jArr3[1] = jArr3[1] ^ jArr2[1];
            jArr3[2] = jArr3[2] ^ jArr2[2];
            jArr3[3] = jArr3[3] ^ jArr2[3];
            jArr3[4] = jArr3[4] ^ jArr2[4];
        }
        return new r0(jArr3);
    }

    @Override // org.bouncycastle.math.ec.i
    public final boolean v() {
        return true;
    }

    @Override // org.bouncycastle.math.ec.i
    public final int w() {
        long[] jArr = this.f89683g;
        return ((int) (jArr[0] ^ (jArr[4] >>> 15))) & 1;
    }

    public r0(long[] jArr) {
        this.f89683g = jArr;
    }
}
