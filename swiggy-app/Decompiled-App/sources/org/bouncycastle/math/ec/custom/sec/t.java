package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes8.dex */
public final class t extends org.bouncycastle.math.ec.d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final BigInteger f89688j = u.f89693h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final org.bouncycastle.math.ec.m[] f89689k = {new u(org.bouncycastle.math.ec.a.b)};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final org.bouncycastle.math.ec.p f89690i;

    public t() {
        super(f89688j);
        org.bouncycastle.math.ec.m mVar = null;
        this.f89690i = new org.bouncycastle.math.ec.p(this, mVar, mVar, 12);
        this.b = new u(new BigInteger(1, org.bouncycastle.util.encoders.a.c("FFFFFFFF00000001000000000000000000000000FFFFFFFFFFFFFFFFFFFFFFFC")));
        this.f89735c = new u(new BigInteger(1, org.bouncycastle.util.encoders.a.c("5AC635D8AA3A93E7B3EBBD55769886BC651D06B0CC53B0F63BCE3C3E27D2604B")));
        this.f89736d = new BigInteger(1, org.bouncycastle.util.encoders.a.c("FFFFFFFF00000000FFFFFFFFFFFFFFFFBCE6FAADA7179E84F3B9CAC2FC632551"));
        this.f89737e = BigInteger.valueOf(1L);
        this.f89738f = 2;
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.h a() {
        return new t();
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.b0 b(org.bouncycastle.math.ec.q[] qVarArr, int i2) {
        int[] iArr = new int[i2 * 16];
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            org.bouncycastle.math.ec.q qVar = qVarArr[i4];
            in.swiggy.android.nux.loginlimit.h.o(i3, ((u) qVar.b).f89694g, iArr);
            in.swiggy.android.nux.loginlimit.h.o(i3 + 8, ((u) qVar.f89752c).f89694g, iArr);
            i3 += 16;
        }
        return new org.bouncycastle.math.ec.custom.djb.a(this, i2, iArr, 11);
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.q e(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2) {
        return new org.bouncycastle.math.ec.p(this, mVar, mVar2, 12);
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.q f(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2, org.bouncycastle.math.ec.m[] mVarArr) {
        return new org.bouncycastle.math.ec.p(this, mVar, mVar2, mVarArr, 12);
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.m j(BigInteger bigInteger) {
        return new u(bigInteger);
    }

    @Override // org.bouncycastle.math.ec.h
    public final int k() {
        return f89688j.bitLength();
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.q l() {
        return this.f89690i;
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
            } while (in.swiggy.android.orderdetails.utils.b.L(8, iArr, b.f89604m) == 0);
            i3 = 0;
            for (i2 = 0; i2 < 8; i2++) {
                i3 |= iArr[i2];
            }
        } while (((((i3 & 1) | (i3 >>> 1)) - 1) >> 31) != 0);
        return new u(iArr);
    }

    @Override // org.bouncycastle.math.ec.h
    public final boolean r(int i2) {
        return i2 == 2;
    }
}
