package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class b0 extends org.bouncycastle.math.ec.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final org.bouncycastle.math.ec.m[] f89605k = {new z(org.bouncycastle.math.ec.a.b)};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final org.bouncycastle.math.ec.o f89606j;

    public b0() {
        super(113, 9, 0, 0);
        this.f89606j = new org.bouncycastle.math.ec.o(this, null, null, 2);
        this.b = new z(new BigInteger(1, org.bouncycastle.util.encoders.a.c("00689918DBEC7E5A0DD6DFC0AA55C7")));
        this.f89735c = new z(new BigInteger(1, org.bouncycastle.util.encoders.a.c("0095E9A9EC9B297BD4BF36E059184F")));
        this.f89736d = new BigInteger(1, org.bouncycastle.util.encoders.a.c("010000000000000108789B2496AF93"));
        this.f89737e = BigInteger.valueOf(2L);
        this.f89738f = 6;
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.h a() {
        return new b0();
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.b0 b(org.bouncycastle.math.ec.q[] qVarArr, int i2) {
        long[] jArr = new long[i2 * 4];
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            org.bouncycastle.math.ec.q qVar = qVarArr[i4];
            in.swiggy.android.notificationkit.processors.b.n(i3, ((z) qVar.b).f89715g, jArr);
            in.swiggy.android.notificationkit.processors.b.n(i3 + 2, ((z) qVar.f89752c).f89715g, jArr);
            i3 += 4;
        }
        return new org.bouncycastle.math.ec.custom.djb.a(this, i2, jArr, 15);
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.q e(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2) {
        return new org.bouncycastle.math.ec.o(this, mVar, mVar2, 2);
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.q f(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2, org.bouncycastle.math.ec.m[] mVarArr) {
        return new org.bouncycastle.math.ec.o(this, mVar, mVar2, mVarArr, 2);
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.m j(BigInteger bigInteger) {
        return new z(bigInteger);
    }

    @Override // org.bouncycastle.math.ec.h
    public final int k() {
        return 113;
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.q l() {
        return this.f89606j;
    }

    @Override // org.bouncycastle.math.ec.h
    public final boolean r(int i2) {
        return i2 == 6;
    }

    @Override // org.bouncycastle.math.ec.c
    public final boolean t() {
        return false;
    }
}
