package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class t0 extends org.bouncycastle.math.ec.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final org.bouncycastle.math.ec.m[] f89691k = {new r0(org.bouncycastle.math.ec.a.b)};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final org.bouncycastle.math.ec.o f89692j;

    public t0() {
        super(283, 5, 7, 12);
        this.f89692j = new org.bouncycastle.math.ec.o(this, null, null, 14);
        this.b = new r0(BigInteger.valueOf(1L));
        this.f89735c = new r0(new BigInteger(1, org.bouncycastle.util.encoders.a.c("027B680AC8B8596DA5A4AF8A19A0303FCA97FD7645309FA2A581485AF6263E313B79A2F5")));
        this.f89736d = new BigInteger(1, org.bouncycastle.util.encoders.a.c("03FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEF90399660FC938A90165B042A7CEFADB307"));
        this.f89737e = BigInteger.valueOf(2L);
        this.f89738f = 6;
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.h a() {
        return new t0();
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
        return new org.bouncycastle.math.ec.custom.djb.a(this, i2, jArr, 27);
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.q e(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2) {
        return new org.bouncycastle.math.ec.o(this, mVar, mVar2, 14);
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.q f(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2, org.bouncycastle.math.ec.m[] mVarArr) {
        return new org.bouncycastle.math.ec.o(this, mVar, mVar2, mVarArr, 14);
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
        return this.f89692j;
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
