package org.bouncycastle.math.ec.custom.gm;

import java.math.BigInteger;
import java.security.SecureRandom;
import kotlin.jvm.internal.u;
import org.bouncycastle.math.ec.b0;
import org.bouncycastle.math.ec.d;
import org.bouncycastle.math.ec.h;
import org.bouncycastle.math.ec.m;
import org.bouncycastle.math.ec.p;
import org.bouncycastle.math.ec.q;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final BigInteger f89578j = c.f89582h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final m[] f89579k = {new c(org.bouncycastle.math.ec.a.b)};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p f89580i;

    public a() {
        super(f89578j);
        m mVar = null;
        this.f89580i = new p(this, mVar, mVar, 2);
        this.b = new c(new BigInteger(1, org.bouncycastle.util.encoders.a.c("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF00000000FFFFFFFFFFFFFFFC")));
        this.f89735c = new c(new BigInteger(1, org.bouncycastle.util.encoders.a.c("28E9FA9E9D9F5E344D5A9E4BCF6509A7F39789F515AB8F92DDBCBD414D940E93")));
        this.f89736d = new BigInteger(1, org.bouncycastle.util.encoders.a.c("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFF7203DF6B21C6052B53BBF40939D54123"));
        this.f89737e = BigInteger.valueOf(1L);
        this.f89738f = 2;
    }

    @Override // org.bouncycastle.math.ec.h
    public final h a() {
        return new a();
    }

    @Override // org.bouncycastle.math.ec.h
    public final b0 b(q[] qVarArr, int i2) {
        int[] iArr = new int[i2 * 16];
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            q qVar = qVarArr[i4];
            in.swiggy.android.nux.loginlimit.h.o(i3, ((c) qVar.b).f89583g, iArr);
            in.swiggy.android.nux.loginlimit.h.o(i3 + 8, ((c) qVar.f89752c).f89583g, iArr);
            i3 += 16;
        }
        return new org.bouncycastle.math.ec.custom.djb.a(this, i2, iArr, 1);
    }

    @Override // org.bouncycastle.math.ec.h
    public final q e(m mVar, m mVar2) {
        return new p(this, mVar, mVar2, 2);
    }

    @Override // org.bouncycastle.math.ec.h
    public final q f(m mVar, m mVar2, m[] mVarArr) {
        return new p(this, mVar, mVar2, mVarArr, 2);
    }

    @Override // org.bouncycastle.math.ec.h
    public final m j(BigInteger bigInteger) {
        return new c(bigInteger);
    }

    @Override // org.bouncycastle.math.ec.h
    public final int k() {
        return f89578j.bitLength();
    }

    @Override // org.bouncycastle.math.ec.h
    public final q l() {
        return this.f89580i;
    }

    @Override // org.bouncycastle.math.ec.d, org.bouncycastle.math.ec.h
    public final m q(SecureRandom secureRandom) {
        int i2;
        int i3;
        int[] iArr = new int[8];
        do {
            byte[] bArr = new byte[32];
            do {
                secureRandom.nextBytes(bArr);
                u.P(bArr, 0, iArr, 0, 8);
            } while (in.swiggy.android.orderdetails.utils.b.L(8, iArr, b.f89581a) == 0);
            i3 = 0;
            for (i2 = 0; i2 < 8; i2++) {
                i3 |= iArr[i2];
            }
        } while (((((i3 & 1) | (i3 >>> 1)) - 1) >> 31) != 0);
        return new c(iArr);
    }

    @Override // org.bouncycastle.math.ec.h
    public final boolean r(int i2) {
        return i2 == 2;
    }
}
