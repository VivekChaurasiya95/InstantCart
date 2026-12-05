package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class n0 extends org.bouncycastle.math.ec.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final org.bouncycastle.math.ec.m[] f89665k = {new m0(org.bouncycastle.math.ec.a.b)};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final org.bouncycastle.math.ec.o f89666j;

    public n0() {
        super(233, 74, 0, 0);
        this.f89666j = new org.bouncycastle.math.ec.o(this, null, null, 10);
        this.b = new m0(BigInteger.valueOf(0L));
        this.f89735c = new m0(BigInteger.valueOf(1L));
        this.f89736d = new BigInteger(1, org.bouncycastle.util.encoders.a.c("8000000000000000000000000000069D5BB915BCD46EFB1AD5F173ABDF"));
        this.f89737e = BigInteger.valueOf(4L);
        this.f89738f = 6;
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.h a() {
        return new n0();
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.b0 b(org.bouncycastle.math.ec.q[] qVarArr, int i2) {
        long[] jArr = new long[i2 * 8];
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            org.bouncycastle.math.ec.q qVar = qVarArr[i4];
            in.swiggy.android.nux.loginlimit.h.p(i3, ((m0) qVar.b).f89661g, jArr);
            in.swiggy.android.nux.loginlimit.h.p(i3 + 4, ((m0) qVar.f89752c).f89661g, jArr);
            i3 += 8;
        }
        return new org.bouncycastle.math.ec.custom.djb.a(this, i2, jArr, 23);
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.n c() {
        return new org.bouncycastle.math.ec.r(2);
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.q e(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2) {
        return new org.bouncycastle.math.ec.o(this, mVar, mVar2, 10);
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.q f(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2, org.bouncycastle.math.ec.m[] mVarArr) {
        return new org.bouncycastle.math.ec.o(this, mVar, mVar2, mVarArr, 10);
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.m j(BigInteger bigInteger) {
        return new m0(bigInteger);
    }

    @Override // org.bouncycastle.math.ec.h
    public final int k() {
        return 233;
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.q l() {
        return this.f89666j;
    }

    @Override // org.bouncycastle.math.ec.h
    public final boolean r(int i2) {
        return i2 == 6;
    }

    @Override // org.bouncycastle.math.ec.c
    public final boolean t() {
        return true;
    }
}
