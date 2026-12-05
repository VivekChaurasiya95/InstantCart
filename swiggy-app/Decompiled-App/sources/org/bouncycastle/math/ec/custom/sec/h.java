package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes8.dex */
public final class h extends org.bouncycastle.math.ec.d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final BigInteger f89637j = i.f89642h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final org.bouncycastle.math.ec.m[] f89638k = {new i(org.bouncycastle.math.ec.a.b)};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final org.bouncycastle.math.ec.p f89639i;

    public h() {
        super(f89637j);
        org.bouncycastle.math.ec.m mVar = null;
        this.f89639i = new org.bouncycastle.math.ec.p(this, mVar, mVar, 6);
        this.b = new i(new BigInteger(1, org.bouncycastle.util.encoders.a.c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFAC70")));
        this.f89735c = new i(new BigInteger(1, org.bouncycastle.util.encoders.a.c("B4E134D3FB59EB8BAB57274904664D5AF50388BA")));
        this.f89736d = new BigInteger(1, org.bouncycastle.util.encoders.a.c("0100000000000000000000351EE786A818F3A1A16B"));
        this.f89737e = BigInteger.valueOf(1L);
        this.f89738f = 2;
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.h a() {
        return new h();
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.b0 b(org.bouncycastle.math.ec.q[] qVarArr, int i2) {
        int[] iArr = new int[i2 * 10];
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            org.bouncycastle.math.ec.q qVar = qVarArr[i4];
            in.swiggy.android.feature.fingerprint.e.F(i3, ((i) qVar.b).f89643g, iArr);
            in.swiggy.android.feature.fingerprint.e.F(i3 + 5, ((i) qVar.f89752c).f89643g, iArr);
            i3 += 10;
        }
        return new org.bouncycastle.math.ec.custom.djb.a(this, i2, iArr, 5);
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.q e(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2) {
        return new org.bouncycastle.math.ec.p(this, mVar, mVar2, 6);
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.q f(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2, org.bouncycastle.math.ec.m[] mVarArr) {
        return new org.bouncycastle.math.ec.p(this, mVar, mVar2, mVarArr, 6);
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.m j(BigInteger bigInteger) {
        return new i(bigInteger);
    }

    @Override // org.bouncycastle.math.ec.h
    public final int k() {
        return f89637j.bitLength();
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.q l() {
        return this.f89639i;
    }

    @Override // org.bouncycastle.math.ec.d, org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.m q(SecureRandom secureRandom) {
        int i2;
        int i3;
        int[] iArr = new int[5];
        do {
            byte[] bArr = new byte[20];
            do {
                secureRandom.nextBytes(bArr);
                kotlin.jvm.internal.u.P(bArr, 0, iArr, 0, 5);
            } while (in.swiggy.android.orderdetails.utils.b.L(5, iArr, b.f89595d) == 0);
            i3 = 0;
            for (i2 = 0; i2 < 5; i2++) {
                i3 |= iArr[i2];
            }
        } while (((((i3 & 1) | (i3 >>> 1)) - 1) >> 31) != 0);
        return new i(iArr);
    }

    @Override // org.bouncycastle.math.ec.h
    public final boolean r(int i2) {
        return i2 == 2;
    }
}
