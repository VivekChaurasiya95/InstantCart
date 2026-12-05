package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class u0 extends org.bouncycastle.math.ec.i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long[] f89695g;

    public u0(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 409) {
            com.google.gson.internal.c.t("x value invalid for SecT409FieldElement");
            throw null;
        }
        this.f89695g = in.swiggy.android.orderdetails.utils.b.s(bigInteger, 409);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m a(org.bouncycastle.math.ec.m mVar) {
        long[] jArr = ((u0) mVar).f89695g;
        long[] jArr2 = this.f89695g;
        return new u0(new long[]{jArr2[0] ^ jArr[0], jArr2[1] ^ jArr[1], jArr2[2] ^ jArr[2], jArr2[3] ^ jArr[3], jArr2[4] ^ jArr[4], jArr2[5] ^ jArr[5], jArr2[6] ^ jArr[6]});
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m b() {
        long[] jArr = this.f89695g;
        return new u0(new long[]{jArr[0] ^ 1, jArr[1], jArr[2], jArr[3], jArr[4], jArr[5], jArr[6]});
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m d(org.bouncycastle.math.ec.m mVar) {
        return j(mVar.g());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        long[] jArr = ((u0) obj).f89695g;
        for (int i2 = 6; i2 >= 0; i2--) {
            if (this.f89695g[i2] != jArr[i2]) {
                return false;
            }
        }
        return true;
    }

    @Override // org.bouncycastle.math.ec.m
    public final int f() {
        return 409;
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m g() {
        long[] jArr = new long[7];
        for (int i2 = 0; i2 < 7; i2++) {
            long[] jArr2 = this.f89695g;
            if (jArr2[i2] != 0) {
                long[] jArr3 = new long[7];
                long[] jArr4 = new long[7];
                long[] jArr5 = new long[7];
                long[] jArr6 = new long[13];
                b.y(jArr2, jArr6);
                b.R(jArr6, jArr3);
                b.o0(1, jArr3, jArr4);
                b.G(jArr3, jArr4, jArr3);
                b.o0(1, jArr4, jArr4);
                b.G(jArr3, jArr4, jArr3);
                b.o0(3, jArr3, jArr4);
                b.G(jArr3, jArr4, jArr3);
                b.o0(6, jArr3, jArr4);
                b.G(jArr3, jArr4, jArr3);
                b.o0(12, jArr3, jArr4);
                b.G(jArr3, jArr4, jArr5);
                b.o0(24, jArr5, jArr3);
                b.o0(24, jArr3, jArr4);
                b.G(jArr3, jArr4, jArr3);
                b.o0(48, jArr3, jArr4);
                b.G(jArr3, jArr4, jArr3);
                b.o0(96, jArr3, jArr4);
                b.G(jArr3, jArr4, jArr3);
                b.o0(192, jArr3, jArr4);
                b.G(jArr3, jArr4, jArr3);
                b.G(jArr3, jArr5, jArr);
                return new u0(jArr);
            }
        }
        kotlinx.io.a.z();
        return null;
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean h() {
        long[] jArr = this.f89695g;
        if (jArr[0] == 1) {
            for (int i2 = 1; i2 < 7; i2++) {
                if (jArr[i2] == 0) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return in.swiggy.android.widget.multisizemxn.item.n.z(this.f89695g, 7) ^ 4090087;
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean i() {
        for (int i2 = 0; i2 < 7; i2++) {
            if (this.f89695g[i2] != 0) {
                return false;
            }
        }
        return true;
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m j(org.bouncycastle.math.ec.m mVar) {
        long[] jArr = new long[7];
        b.G(this.f89695g, ((u0) mVar).f89695g, jArr);
        return new u0(jArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m k(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2, org.bouncycastle.math.ec.m mVar3) {
        return l(mVar, mVar2, mVar3);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m l(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2, org.bouncycastle.math.ec.m mVar3) {
        long[] jArr = ((u0) mVar).f89695g;
        long[] jArr2 = ((u0) mVar2).f89695g;
        long[] jArr3 = ((u0) mVar3).f89695g;
        long[] jArr4 = new long[13];
        long[] jArr5 = new long[14];
        b.q(this.f89695g, jArr, jArr5);
        for (int i2 = 0; i2 < 13; i2++) {
            jArr4[i2] = jArr4[i2] ^ jArr5[i2];
        }
        long[] jArr6 = new long[14];
        b.q(jArr2, jArr3, jArr6);
        for (int i3 = 0; i3 < 13; i3++) {
            jArr4[i3] = jArr4[i3] ^ jArr6[i3];
        }
        long[] jArr7 = new long[7];
        b.R(jArr4, jArr7);
        return new u0(jArr7);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m m() {
        return this;
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m n() {
        long[] jArr = this.f89695g;
        long jP = in.swiggy.android.menu.header.s.P(jArr[0]);
        long jP2 = in.swiggy.android.menu.header.s.P(jArr[1]);
        long j2 = (jP & 4294967295L) | (jP2 << 32);
        long j3 = (jP >>> 32) | (jP2 & (-4294967296L));
        long jP3 = in.swiggy.android.menu.header.s.P(jArr[2]);
        long jP4 = in.swiggy.android.menu.header.s.P(jArr[3]);
        long j4 = (jP3 & 4294967295L) | (jP4 << 32);
        long j5 = (jP3 >>> 32) | (jP4 & (-4294967296L));
        long jP5 = in.swiggy.android.menu.header.s.P(jArr[4]);
        long jP6 = in.swiggy.android.menu.header.s.P(jArr[5]);
        long j6 = (jP5 >>> 32) | (jP6 & (-4294967296L));
        long jP7 = in.swiggy.android.menu.header.s.P(jArr[6]);
        long j7 = jP7 >>> 32;
        return new u0(new long[]{j2 ^ (j3 << 44), (j4 ^ (j5 << 44)) ^ (j3 >>> 20), (((jP5 & 4294967295L) | (jP6 << 32)) ^ (j6 << 44)) ^ (j5 >>> 20), (((jP7 & 4294967295L) ^ (j7 << 44)) ^ (j6 >>> 20)) ^ (j3 << 13), ((jP7 >>> 52) ^ (j5 << 13)) ^ (j3 >>> 51), (j6 << 13) ^ (j5 >>> 51), (j7 << 13) ^ (j6 >>> 51)});
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m o() {
        long[] jArr = new long[7];
        long[] jArr2 = new long[13];
        b.y(this.f89695g, jArr2);
        b.R(jArr2, jArr);
        return new u0(jArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m p(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2) {
        long[] jArr = ((u0) mVar).f89695g;
        long[] jArr2 = ((u0) mVar2).f89695g;
        long[] jArr3 = new long[13];
        long[] jArr4 = new long[13];
        b.y(this.f89695g, jArr4);
        for (int i2 = 0; i2 < 13; i2++) {
            jArr3[i2] = jArr3[i2] ^ jArr4[i2];
        }
        long[] jArr5 = new long[14];
        b.q(jArr, jArr2, jArr5);
        for (int i3 = 0; i3 < 13; i3++) {
            jArr3[i3] = jArr3[i3] ^ jArr5[i3];
        }
        long[] jArr6 = new long[7];
        b.R(jArr3, jArr6);
        return new u0(jArr6);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m q(int i2) {
        if (i2 < 1) {
            return this;
        }
        long[] jArr = new long[7];
        b.o0(i2, this.f89695g, jArr);
        return new u0(jArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean s() {
        return (this.f89695g[0] & 1) != 0;
    }

    @Override // org.bouncycastle.math.ec.m
    public final BigInteger t() {
        byte[] bArr = new byte[56];
        for (int i2 = 0; i2 < 7; i2++) {
            long j2 = this.f89695g[i2];
            if (j2 != 0) {
                kotlin.jvm.internal.u.T(j2, bArr, (6 - i2) << 3);
            }
        }
        return new BigInteger(1, bArr);
    }

    @Override // org.bouncycastle.math.ec.i
    public final org.bouncycastle.math.ec.m u() {
        long[] jArr = new long[13];
        long[] jArr2 = this.f89695g;
        long[] jArr3 = {jArr2[0], jArr2[1], jArr2[2], jArr2[3], jArr2[4], jArr2[5], jArr2[6]};
        for (int i2 = 1; i2 < 409; i2 += 2) {
            b.y(jArr3, jArr);
            b.R(jArr, jArr3);
            b.y(jArr3, jArr);
            b.R(jArr, jArr3);
            jArr3[0] = jArr3[0] ^ jArr2[0];
            jArr3[1] = jArr3[1] ^ jArr2[1];
            jArr3[2] = jArr3[2] ^ jArr2[2];
            jArr3[3] = jArr3[3] ^ jArr2[3];
            jArr3[4] = jArr3[4] ^ jArr2[4];
            jArr3[5] = jArr3[5] ^ jArr2[5];
            jArr3[6] = jArr3[6] ^ jArr2[6];
        }
        return new u0(jArr3);
    }

    @Override // org.bouncycastle.math.ec.i
    public final boolean v() {
        return true;
    }

    @Override // org.bouncycastle.math.ec.i
    public final int w() {
        return ((int) this.f89695g[0]) & 1;
    }

    public u0(long[] jArr) {
        this.f89695g = jArr;
    }
}
