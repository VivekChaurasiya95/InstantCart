package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class w0 extends org.bouncycastle.math.ec.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final org.bouncycastle.math.ec.m[] f89703k = {new u0(org.bouncycastle.math.ec.a.b)};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final org.bouncycastle.math.ec.o f89704j;

    public w0() {
        super(409, 87, 0, 0);
        this.f89704j = new org.bouncycastle.math.ec.o(this, null, null, 16);
        this.b = new u0(BigInteger.valueOf(1L));
        this.f89735c = new u0(new BigInteger(1, org.bouncycastle.util.encoders.a.c("0021A5C2C8EE9FEB5C4B9A753B7B476B7FD6422EF1F3DD674761FA99D6AC27C8A9A197B272822F6CD57A55AA4F50AE317B13545F")));
        this.f89736d = new BigInteger(1, org.bouncycastle.util.encoders.a.c("010000000000000000000000000000000000000000000000000001E2AAD6A612F33307BE5FA47C3C9E052F838164CD37D9A21173"));
        this.f89737e = BigInteger.valueOf(2L);
        this.f89738f = 6;
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.h a() {
        return new w0();
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.b0 b(org.bouncycastle.math.ec.q[] qVarArr, int i2) {
        long[] jArr = new long[i2 * 14];
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            org.bouncycastle.math.ec.q qVar = qVarArr[i4];
            in.swiggy.android.menupage.fragment.g.h(i3, ((u0) qVar.b).f89695g, jArr);
            in.swiggy.android.menupage.fragment.g.h(i3 + 7, ((u0) qVar.f89752c).f89695g, jArr);
            i3 += 14;
        }
        return new org.bouncycastle.math.ec.custom.djb.a(this, i2, jArr, 29);
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.q e(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2) {
        return new org.bouncycastle.math.ec.o(this, mVar, mVar2, 16);
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.q f(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2, org.bouncycastle.math.ec.m[] mVarArr) {
        return new org.bouncycastle.math.ec.o(this, mVar, mVar2, mVarArr, 16);
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.m j(BigInteger bigInteger) {
        return new u0(bigInteger);
    }

    @Override // org.bouncycastle.math.ec.h
    public final int k() {
        return 409;
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.q l() {
        return this.f89704j;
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
