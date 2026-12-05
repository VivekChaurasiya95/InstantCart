package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes8.dex */
public final class r extends org.bouncycastle.math.ec.d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final BigInteger f89680j = s.f89684h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final org.bouncycastle.math.ec.m[] f89681k = {new s(org.bouncycastle.math.ec.a.b)};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final org.bouncycastle.math.ec.p f89682i;

    public r() {
        super(f89680j);
        org.bouncycastle.math.ec.m mVar = null;
        this.f89682i = new org.bouncycastle.math.ec.p(this, mVar, mVar, 11);
        this.b = new s(org.bouncycastle.math.ec.a.f89546a);
        this.f89735c = new s(BigInteger.valueOf(7L));
        this.f89736d = new BigInteger(1, org.bouncycastle.util.encoders.a.c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEBAAEDCE6AF48A03BBFD25E8CD0364141"));
        this.f89737e = BigInteger.valueOf(1L);
        this.f89738f = 2;
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.h a() {
        return new r();
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.b0 b(org.bouncycastle.math.ec.q[] qVarArr, int i2) {
        int[] iArr = new int[i2 * 16];
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            org.bouncycastle.math.ec.q qVar = qVarArr[i4];
            in.swiggy.android.nux.loginlimit.h.o(i3, ((s) qVar.b).f89685g, iArr);
            in.swiggy.android.nux.loginlimit.h.o(i3 + 8, ((s) qVar.f89752c).f89685g, iArr);
            i3 += 16;
        }
        return new org.bouncycastle.math.ec.custom.djb.a(this, i2, iArr, 10);
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.q e(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2) {
        return new org.bouncycastle.math.ec.p(this, mVar, mVar2, 11);
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.q f(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2, org.bouncycastle.math.ec.m[] mVarArr) {
        return new org.bouncycastle.math.ec.p(this, mVar, mVar2, mVarArr, 11);
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.m j(BigInteger bigInteger) {
        return new s(bigInteger);
    }

    @Override // org.bouncycastle.math.ec.h
    public final int k() {
        return f89680j.bitLength();
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.q l() {
        return this.f89682i;
    }

    @Override // org.bouncycastle.math.ec.d, org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.m q(SecureRandom secureRandom) {
        int i2;
        int i3;
        int[] iArr = new int[8];
        do {
            byte[] bArr = new byte[32];
            do {
                secureRandom.nextBytes(bArr);
                kotlin.jvm.internal.u.P(bArr, 0, iArr, 0, 8);
            } while (in.swiggy.android.orderdetails.utils.b.L(8, iArr, f.f89628j) == 0);
            i3 = 0;
            for (i2 = 0; i2 < 8; i2++) {
                i3 |= iArr[i2];
            }
        } while (((((i3 & 1) | (i3 >>> 1)) - 1) >> 31) != 0);
        return new s(iArr);
    }

    @Override // org.bouncycastle.math.ec.h
    public final boolean r(int i2) {
        return i2 == 2;
    }
}
