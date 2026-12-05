package org.bouncycastle.math.ec.custom.djb;

import java.math.BigInteger;
import java.security.SecureRandom;
import kotlin.jvm.internal.u;
import org.bouncycastle.math.ec.b0;
import org.bouncycastle.math.ec.h;
import org.bouncycastle.math.ec.m;
import org.bouncycastle.math.ec.p;
import org.bouncycastle.math.ec.q;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends org.bouncycastle.math.ec.d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final BigInteger f89569j = d.f89575h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final BigInteger f89570k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final BigInteger f89571l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final m[] f89572m;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p f89573i;

    static {
        BigInteger bigInteger = new BigInteger(1, org.bouncycastle.util.encoders.a.c("2AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA984914A144"));
        f89570k = bigInteger;
        f89571l = new BigInteger(1, org.bouncycastle.util.encoders.a.c("7B425ED097B425ED097B425ED097B425ED097B425ED097B4260B5E9C7710C864"));
        f89572m = new m[]{new d(org.bouncycastle.math.ec.a.b), new d(bigInteger)};
    }

    public b() {
        super(f89569j);
        m mVar = null;
        this.f89573i = new p(this, mVar, mVar, 1);
        this.b = new d(f89570k);
        this.f89735c = new d(f89571l);
        this.f89736d = new BigInteger(1, org.bouncycastle.util.encoders.a.c("1000000000000000000000000000000014DEF9DEA2F79CD65812631A5CF5D3ED"));
        this.f89737e = BigInteger.valueOf(8L);
        this.f89738f = 4;
    }

    @Override // org.bouncycastle.math.ec.h
    public final h a() {
        return new b();
    }

    @Override // org.bouncycastle.math.ec.h
    public final b0 b(q[] qVarArr, int i2) {
        int[] iArr = new int[i2 * 16];
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            q qVar = qVarArr[i5];
            in.swiggy.android.nux.loginlimit.h.o(i4, ((d) qVar.b).f89577g, iArr);
            in.swiggy.android.nux.loginlimit.h.o(i4 + 8, ((d) qVar.f89752c).f89577g, iArr);
            i4 += 16;
        }
        return new a(this, i2, iArr, i3);
    }

    @Override // org.bouncycastle.math.ec.h
    public final q e(m mVar, m mVar2) {
        return new p(this, mVar, mVar2, 1);
    }

    @Override // org.bouncycastle.math.ec.h
    public final q f(m mVar, m mVar2, m[] mVarArr) {
        return new p(this, mVar, mVar2, mVarArr, 1);
    }

    @Override // org.bouncycastle.math.ec.h
    public final m j(BigInteger bigInteger) {
        return new d(bigInteger);
    }

    @Override // org.bouncycastle.math.ec.h
    public final int k() {
        return f89569j.bitLength();
    }

    @Override // org.bouncycastle.math.ec.h
    public final q l() {
        return this.f89573i;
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
                iArr[7] = iArr[7] & Integer.MAX_VALUE;
            } while (in.swiggy.android.orderdetails.utils.b.L(8, iArr, c.f89574a) == 0);
            i3 = 0;
            for (i2 = 0; i2 < 8; i2++) {
                i3 |= iArr[i2];
            }
        } while (((((i3 & 1) | (i3 >>> 1)) - 1) >> 31) != 0);
        return new d(iArr);
    }

    @Override // org.bouncycastle.math.ec.h
    public final boolean r(int i2) {
        return i2 == 4;
    }
}
