package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class k0 extends org.bouncycastle.math.ec.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final org.bouncycastle.math.ec.m[] f89652k = {new j0(org.bouncycastle.math.ec.a.b)};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final org.bouncycastle.math.ec.o f89653j;

    public k0() {
        super(193, 15, 0, 0);
        this.f89653j = new org.bouncycastle.math.ec.o(this, null, null, 8);
        this.b = new j0(new BigInteger(1, org.bouncycastle.util.encoders.a.c("0017858FEB7A98975169E171F77B4087DE098AC8A911DF7B01")));
        this.f89735c = new j0(new BigInteger(1, org.bouncycastle.util.encoders.a.c("00FDFB49BFE6C3A89FACADAA7A1E5BBC7CC1C2E5D831478814")));
        this.f89736d = new BigInteger(1, org.bouncycastle.util.encoders.a.c("01000000000000000000000000C7F34A778F443ACC920EBA49"));
        this.f89737e = BigInteger.valueOf(2L);
        this.f89738f = 6;
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.h a() {
        return new k0();
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.b0 b(org.bouncycastle.math.ec.q[] qVarArr, int i2) {
        long[] jArr = new long[i2 * 8];
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            org.bouncycastle.math.ec.q qVar = qVarArr[i4];
            in.swiggy.android.nux.loginlimit.h.p(i3, ((j0) qVar.b).f89649g, jArr);
            in.swiggy.android.nux.loginlimit.h.p(i3 + 4, ((j0) qVar.f89752c).f89649g, jArr);
            i3 += 8;
        }
        return new org.bouncycastle.math.ec.custom.djb.a(this, i2, jArr, 21);
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.q e(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2) {
        return new org.bouncycastle.math.ec.o(this, mVar, mVar2, 8);
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.q f(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2, org.bouncycastle.math.ec.m[] mVarArr) {
        return new org.bouncycastle.math.ec.o(this, mVar, mVar2, mVarArr, 8);
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.m j(BigInteger bigInteger) {
        return new j0(bigInteger);
    }

    @Override // org.bouncycastle.math.ec.h
    public final int k() {
        return 193;
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.q l() {
        return this.f89653j;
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
