package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes8.dex */
public final class p extends org.bouncycastle.math.ec.d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final BigInteger f89672j = q.f89676h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final org.bouncycastle.math.ec.m[] f89673k = {new q(org.bouncycastle.math.ec.a.b)};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final org.bouncycastle.math.ec.p f89674i;

    public p() {
        super(f89672j);
        org.bouncycastle.math.ec.m mVar = null;
        this.f89674i = new org.bouncycastle.math.ec.p(this, mVar, mVar, 10);
        this.b = new q(new BigInteger(1, org.bouncycastle.util.encoders.a.c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFE")));
        this.f89735c = new q(new BigInteger(1, org.bouncycastle.util.encoders.a.c("B4050A850C04B3ABF54132565044B0B7D7BFD8BA270B39432355FFB4")));
        this.f89736d = new BigInteger(1, org.bouncycastle.util.encoders.a.c("FFFFFFFFFFFFFFFFFFFFFFFFFFFF16A2E0B8F03E13DD29455C5C2A3D"));
        this.f89737e = BigInteger.valueOf(1L);
        this.f89738f = 2;
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.h a() {
        return new p();
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.b0 b(org.bouncycastle.math.ec.q[] qVarArr, int i2) {
        int[] iArr = new int[i2 * 14];
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            org.bouncycastle.math.ec.q qVar = qVarArr[i4];
            in.swiggy.android.feature.home.bookinghud.f.l(i3, ((q) qVar.b).f89677g, iArr);
            in.swiggy.android.feature.home.bookinghud.f.l(i3 + 7, ((q) qVar.f89752c).f89677g, iArr);
            i3 += 14;
        }
        return new org.bouncycastle.math.ec.custom.djb.a(this, i2, iArr, 9);
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.q e(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2) {
        return new org.bouncycastle.math.ec.p(this, mVar, mVar2, 10);
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.q f(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2, org.bouncycastle.math.ec.m[] mVarArr) {
        return new org.bouncycastle.math.ec.p(this, mVar, mVar2, mVarArr, 10);
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.m j(BigInteger bigInteger) {
        return new q(bigInteger);
    }

    @Override // org.bouncycastle.math.ec.h
    public final int k() {
        return f89672j.bitLength();
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.q l() {
        return this.f89674i;
    }

    @Override // org.bouncycastle.math.ec.d, org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.m q(SecureRandom secureRandom) {
        int i2;
        int i3;
        int[] iArr = new int[7];
        do {
            byte[] bArr = new byte[28];
            do {
                secureRandom.nextBytes(bArr);
                kotlin.jvm.internal.u.P(bArr, 0, iArr, 0, 7);
            } while (in.swiggy.android.orderdetails.utils.b.L(7, iArr, b.f89601j) == 0);
            i3 = 0;
            for (i2 = 0; i2 < 7; i2++) {
                i3 |= iArr[i2];
            }
        } while (((((i3 & 1) | (i3 >>> 1)) - 1) >> 31) != 0);
        return new q(iArr);
    }

    @Override // org.bouncycastle.math.ec.h
    public final boolean r(int i2) {
        return i2 == 2;
    }
}
