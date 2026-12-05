package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class g0 extends org.bouncycastle.math.ec.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final org.bouncycastle.math.ec.m[] f89635k = {new f0(org.bouncycastle.math.ec.a.b)};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final org.bouncycastle.math.ec.o f89636j;

    public g0() {
        super(163, 3, 6, 7);
        this.f89636j = new org.bouncycastle.math.ec.o(this, null, null, 5);
        f0 f0Var = new f0(BigInteger.valueOf(1L));
        this.b = f0Var;
        this.f89735c = f0Var;
        this.f89736d = new BigInteger(1, org.bouncycastle.util.encoders.a.c("04000000000000000000020108A2E0CC0D99F8A5EF"));
        this.f89737e = BigInteger.valueOf(2L);
        this.f89738f = 6;
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.h a() {
        return new g0();
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.b0 b(org.bouncycastle.math.ec.q[] qVarArr, int i2) {
        long[] jArr = new long[i2 * 6];
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            org.bouncycastle.math.ec.q qVar = qVarArr[i4];
            in.swiggy.android.nux.fragments.b.y(i3, ((f0) qVar.b).f89632g, jArr);
            in.swiggy.android.nux.fragments.b.y(i3 + 3, ((f0) qVar.f89752c).f89632g, jArr);
            i3 += 6;
        }
        return new org.bouncycastle.math.ec.custom.djb.a(this, i2, jArr, 18);
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.n c() {
        return new org.bouncycastle.math.ec.r(2);
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.q e(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2) {
        return new org.bouncycastle.math.ec.o(this, mVar, mVar2, 5);
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.q f(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2, org.bouncycastle.math.ec.m[] mVarArr) {
        return new org.bouncycastle.math.ec.o(this, mVar, mVar2, mVarArr, 5);
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.m j(BigInteger bigInteger) {
        return new f0(bigInteger);
    }

    @Override // org.bouncycastle.math.ec.h
    public final int k() {
        return 163;
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.q l() {
        return this.f89636j;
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
