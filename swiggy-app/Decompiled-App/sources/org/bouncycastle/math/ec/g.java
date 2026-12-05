package org.bouncycastle.math.ec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public BigInteger f89731i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public BigInteger f89732j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p f89733k;

    public g(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5) {
        super(bigInteger);
        this.f89731i = bigInteger;
        int iBitLength = bigInteger.bitLength();
        m mVar = null;
        this.f89732j = (iBitLength < 96 || bigInteger.shiftRight(iBitLength + (-64)).longValue() != -1) ? null : a.b.shiftLeft(iBitLength).subtract(bigInteger);
        this.f89733k = new p(this, mVar, mVar, 0);
        this.b = j(bigInteger2);
        this.f89735c = j(bigInteger3);
        this.f89736d = bigInteger4;
        this.f89737e = bigInteger5;
        this.f89738f = 4;
    }

    @Override // org.bouncycastle.math.ec.h
    public final h a() {
        BigInteger bigInteger = this.f89731i;
        BigInteger bigInteger2 = this.f89732j;
        m mVar = this.b;
        m mVar2 = this.f89735c;
        BigInteger bigInteger3 = this.f89736d;
        BigInteger bigInteger4 = this.f89737e;
        g gVar = new g(bigInteger);
        gVar.f89731i = bigInteger;
        gVar.f89732j = bigInteger2;
        m mVar3 = null;
        gVar.f89733k = new p(gVar, mVar3, mVar3, 0);
        gVar.b = mVar;
        gVar.f89735c = mVar2;
        gVar.f89736d = bigInteger3;
        gVar.f89737e = bigInteger4;
        gVar.f89738f = 4;
        return gVar;
    }

    @Override // org.bouncycastle.math.ec.h
    public final q e(m mVar, m mVar2) {
        return new p(this, mVar, mVar2, 0);
    }

    @Override // org.bouncycastle.math.ec.h
    public final q f(m mVar, m mVar2, m[] mVarArr) {
        return new p(this, mVar, mVar2, mVarArr, 0);
    }

    @Override // org.bouncycastle.math.ec.h
    public final m j(BigInteger bigInteger) {
        return new l(this.f89731i, this.f89732j, bigInteger);
    }

    @Override // org.bouncycastle.math.ec.h
    public final int k() {
        return this.f89731i.bitLength();
    }

    @Override // org.bouncycastle.math.ec.h
    public final q l() {
        return this.f89733k;
    }

    @Override // org.bouncycastle.math.ec.h
    public final q m(q qVar) {
        int i2;
        return (this == qVar.f89751a || this.f89738f != 2 || qVar.j() || !((i2 = qVar.f89751a.f89738f) == 2 || i2 == 3 || i2 == 4)) ? super.m(qVar) : new p(this, j(qVar.b.t()), j(qVar.f89752c.t()), new m[]{j(qVar.f89753d[0].t())}, 0);
    }

    @Override // org.bouncycastle.math.ec.h
    public final boolean r(int i2) {
        return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 4;
    }
}
