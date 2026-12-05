package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class f0 extends org.bouncycastle.math.ec.i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long[] f89632g;

    public f0(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 163) {
            com.google.gson.internal.c.t("x value invalid for SecT163FieldElement");
            throw null;
        }
        this.f89632g = in.swiggy.android.orderdetails.utils.b.s(bigInteger, 163);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m a(org.bouncycastle.math.ec.m mVar) {
        long[] jArr = ((f0) mVar).f89632g;
        long[] jArr2 = this.f89632g;
        return new f0(new long[]{jArr2[0] ^ jArr[0], jArr2[1] ^ jArr[1], jArr[2] ^ jArr2[2]});
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m b() {
        long[] jArr = this.f89632g;
        return new f0(new long[]{jArr[0] ^ 1, jArr[1], jArr[2]});
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m d(org.bouncycastle.math.ec.m mVar) {
        return j(mVar.g());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        long[] jArr = ((f0) obj).f89632g;
        for (int i2 = 2; i2 >= 0; i2--) {
            if (this.f89632g[i2] != jArr[i2]) {
                return false;
            }
        }
        return true;
    }

    @Override // org.bouncycastle.math.ec.m
    public final int f() {
        return 163;
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m g() {
        long[] jArr = new long[3];
        long[] jArr2 = this.f89632g;
        if (in.swiggy.android.nux.fragments.b.U(jArr2)) {
            kotlinx.io.a.z();
            return null;
        }
        long[] jArr3 = new long[3];
        long[] jArr4 = new long[3];
        long[] jArr5 = new long[6];
        in.swiggy.android.menu.header.s.p(3, jArr2, jArr5);
        f.M(jArr5, jArr3);
        f.j0(1, jArr3, jArr4);
        f.z(jArr3, jArr4, jArr3);
        f.j0(1, jArr4, jArr4);
        f.z(jArr3, jArr4, jArr3);
        f.j0(3, jArr3, jArr4);
        f.z(jArr3, jArr4, jArr3);
        f.j0(3, jArr4, jArr4);
        f.z(jArr3, jArr4, jArr3);
        f.j0(9, jArr3, jArr4);
        f.z(jArr3, jArr4, jArr3);
        f.j0(9, jArr4, jArr4);
        f.z(jArr3, jArr4, jArr3);
        f.j0(27, jArr3, jArr4);
        f.z(jArr3, jArr4, jArr3);
        f.j0(27, jArr4, jArr4);
        f.z(jArr3, jArr4, jArr3);
        f.j0(81, jArr3, jArr4);
        f.z(jArr3, jArr4, jArr);
        return new f0(jArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean h() {
        long[] jArr = this.f89632g;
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
        return in.swiggy.android.widget.multisizemxn.item.n.z(this.f89632g, 3) ^ 163763;
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean i() {
        return in.swiggy.android.nux.fragments.b.U(this.f89632g);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m j(org.bouncycastle.math.ec.m mVar) {
        long[] jArr = new long[3];
        f.z(this.f89632g, ((f0) mVar).f89632g, jArr);
        return new f0(jArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m k(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2, org.bouncycastle.math.ec.m mVar3) {
        return l(mVar, mVar2, mVar3);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m l(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2, org.bouncycastle.math.ec.m mVar3) {
        long[] jArr = ((f0) mVar).f89632g;
        long[] jArr2 = ((f0) mVar2).f89632g;
        long[] jArr3 = ((f0) mVar3).f89632g;
        long[] jArr4 = new long[6];
        long[] jArr5 = new long[8];
        f.l(this.f89632g, jArr, jArr5);
        f.d(jArr4, jArr5, jArr4);
        long[] jArr6 = new long[8];
        f.l(jArr2, jArr3, jArr6);
        f.d(jArr4, jArr6, jArr4);
        long[] jArr7 = new long[3];
        f.M(jArr4, jArr7);
        return new f0(jArr7);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m m() {
        return this;
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m n() {
        long[] jArr = new long[3];
        long[] jArr2 = this.f89632g;
        long jP = in.swiggy.android.menu.header.s.P(jArr2[0]);
        long jP2 = in.swiggy.android.menu.header.s.P(jArr2[1]);
        long j2 = (jP & 4294967295L) | (jP2 << 32);
        long jP3 = in.swiggy.android.menu.header.s.P(jArr2[2]);
        f.z(new long[]{(jP >>> 32) | (jP2 & (-4294967296L)), jP3 >>> 32, 0}, f.p, jArr);
        jArr[0] = jArr[0] ^ j2;
        jArr[1] = jArr[1] ^ (jP3 & 4294967295L);
        return new f0(jArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m o() {
        long[] jArr = new long[3];
        long[] jArr2 = new long[6];
        in.swiggy.android.menu.header.s.p(3, this.f89632g, jArr2);
        f.M(jArr2, jArr);
        return new f0(jArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m p(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2) {
        long[] jArr = ((f0) mVar).f89632g;
        long[] jArr2 = ((f0) mVar2).f89632g;
        long[] jArr3 = new long[6];
        long[] jArr4 = new long[6];
        in.swiggy.android.menu.header.s.p(3, this.f89632g, jArr4);
        f.d(jArr3, jArr4, jArr3);
        long[] jArr5 = new long[8];
        f.l(jArr, jArr2, jArr5);
        f.d(jArr3, jArr5, jArr3);
        long[] jArr6 = new long[3];
        f.M(jArr3, jArr6);
        return new f0(jArr6);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m q(int i2) {
        if (i2 < 1) {
            return this;
        }
        long[] jArr = new long[3];
        f.j0(i2, this.f89632g, jArr);
        return new f0(jArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean s() {
        return (this.f89632g[0] & 1) != 0;
    }

    @Override // org.bouncycastle.math.ec.m
    public final BigInteger t() {
        return in.swiggy.android.nux.fragments.b.l0(this.f89632g);
    }

    @Override // org.bouncycastle.math.ec.i
    public final org.bouncycastle.math.ec.m u() {
        long[] jArr = new long[6];
        long[] jArr2 = this.f89632g;
        long[] jArr3 = {jArr2[0], jArr2[1], jArr2[2]};
        for (int i2 = 1; i2 < 163; i2 += 2) {
            in.swiggy.android.menu.header.s.p(3, jArr3, jArr);
            f.M(jArr, jArr3);
            in.swiggy.android.menu.header.s.p(3, jArr3, jArr);
            f.M(jArr, jArr3);
            jArr3[0] = jArr3[0] ^ jArr2[0];
            jArr3[1] = jArr3[1] ^ jArr2[1];
            jArr3[2] = jArr3[2] ^ jArr2[2];
        }
        return new f0(jArr3);
    }

    @Override // org.bouncycastle.math.ec.i
    public final boolean v() {
        return true;
    }

    @Override // org.bouncycastle.math.ec.i
    public final int w() {
        long[] jArr = this.f89632g;
        return ((int) (jArr[0] ^ (jArr[2] >>> 29))) & 1;
    }

    public f0(long[] jArr) {
        this.f89632g = jArr;
    }
}
