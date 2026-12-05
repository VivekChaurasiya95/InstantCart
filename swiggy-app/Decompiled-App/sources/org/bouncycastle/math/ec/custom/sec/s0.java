package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class s0 extends org.bouncycastle.math.ec.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final org.bouncycastle.math.ec.m[] f89686k = {new r0(org.bouncycastle.math.ec.a.b)};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final org.bouncycastle.math.ec.o f89687j;

    public s0() {
        super(283, 5, 7, 12);
        this.f89687j = new org.bouncycastle.math.ec.o(this, null, null, 13);
        this.b = new r0(BigInteger.valueOf(0L));
        this.f89735c = new r0(BigInteger.valueOf(1L));
        this.f89736d = new BigInteger(1, org.bouncycastle.util.encoders.a.c("01FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFE9AE2ED07577265DFF7F94451E061E163C61"));
        this.f89737e = BigInteger.valueOf(4L);
        this.f89738f = 6;
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.h a() {
        return new s0();
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.b0 b(org.bouncycastle.math.ec.q[] qVarArr, int i2) {
        long[] jArr = new long[i2 * 10];
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            org.bouncycastle.math.ec.q qVar = qVarArr[i4];
            in.swiggy.android.listingkit.e.u(i3, ((r0) qVar.b).f89683g, jArr);
            in.swiggy.android.listingkit.e.u(i3 + 5, ((r0) qVar.f89752c).f89683g, jArr);
            i3 += 10;
        }
        return new org.bouncycastle.math.ec.custom.djb.a(this, i2, jArr, 26);
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.n c() {
        return new org.bouncycastle.math.ec.r(2);
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.q e(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2) {
        return new org.bouncycastle.math.ec.o(this, mVar, mVar2, 13);
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.q f(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2, org.bouncycastle.math.ec.m[] mVarArr) {
        return new org.bouncycastle.math.ec.o(this, mVar, mVar2, mVarArr, 13);
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.m j(BigInteger bigInteger) {
        return new r0(bigInteger);
    }

    @Override // org.bouncycastle.math.ec.h
    public final int k() {
        return 283;
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.q l() {
        return this.f89687j;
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
