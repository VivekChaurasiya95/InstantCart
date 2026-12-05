package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes8.dex */
public final class l extends org.bouncycastle.math.ec.d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final BigInteger f89654j = m.f89659h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final org.bouncycastle.math.ec.m[] f89655k = {new m(org.bouncycastle.math.ec.a.b)};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final org.bouncycastle.math.ec.p f89656i;

    public l() {
        super(f89654j);
        org.bouncycastle.math.ec.m mVar = null;
        this.f89656i = new org.bouncycastle.math.ec.p(this, mVar, mVar, 8);
        this.b = new m(new BigInteger(1, org.bouncycastle.util.encoders.a.c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFC")));
        this.f89735c = new m(new BigInteger(1, org.bouncycastle.util.encoders.a.c("64210519E59C80E70FA7E9AB72243049FEB8DEECC146B9B1")));
        this.f89736d = new BigInteger(1, org.bouncycastle.util.encoders.a.c("FFFFFFFFFFFFFFFFFFFFFFFF99DEF836146BC9B1B4D22831"));
        this.f89737e = BigInteger.valueOf(1L);
        this.f89738f = 2;
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.h a() {
        return new l();
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.b0 b(org.bouncycastle.math.ec.q[] qVarArr, int i2) {
        int[] iArr = new int[i2 * 12];
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            org.bouncycastle.math.ec.q qVar = qVarArr[i4];
            in.swiggy.android.nux.fragments.b.x(i3, ((m) qVar.b).f89660g, iArr);
            in.swiggy.android.nux.fragments.b.x(i3 + 6, ((m) qVar.f89752c).f89660g, iArr);
            i3 += 12;
        }
        return new org.bouncycastle.math.ec.custom.djb.a(this, i2, iArr, 7);
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.q e(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2) {
        return new org.bouncycastle.math.ec.p(this, mVar, mVar2, 8);
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.q f(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2, org.bouncycastle.math.ec.m[] mVarArr) {
        return new org.bouncycastle.math.ec.p(this, mVar, mVar2, mVarArr, 8);
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.m j(BigInteger bigInteger) {
        return new m(bigInteger);
    }

    @Override // org.bouncycastle.math.ec.h
    public final int k() {
        return f89654j.bitLength();
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.q l() {
        return this.f89656i;
    }

    @Override // org.bouncycastle.math.ec.d, org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.m q(SecureRandom secureRandom) {
        int i2;
        int i3;
        int[] iArr = new int[6];
        do {
            byte[] bArr = new byte[24];
            do {
                secureRandom.nextBytes(bArr);
                kotlin.jvm.internal.u.P(bArr, 0, iArr, 0, 6);
            } while (in.swiggy.android.orderdetails.utils.b.L(6, iArr, b.f89598g) == 0);
            i3 = 0;
            for (i2 = 0; i2 < 6; i2++) {
                i3 |= iArr[i2];
            }
        } while (((((i3 & 1) | (i3 >>> 1)) - 1) >> 31) != 0);
        return new m(iArr);
    }

    @Override // org.bouncycastle.math.ec.h
    public final boolean r(int i2) {
        return i2 == 2;
    }
}
