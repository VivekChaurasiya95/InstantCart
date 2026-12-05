package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class a1 extends org.bouncycastle.math.ec.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final org.bouncycastle.math.ec.m[] f89589k = {new x0(org.bouncycastle.math.ec.a.b)};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final x0 f89590l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final x0 f89591m;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final org.bouncycastle.math.ec.o f89592j;

    static {
        x0 x0Var = new x0(new BigInteger(1, org.bouncycastle.util.encoders.a.c("02F40E7E2221F295DE297117B7F3D62F5C6A97FFCB8CEFF1CD6BA8CE4A9A18AD84FFABBD8EFA59332BE7AD6756A66E294AFD185A78FF12AA520E4DE739BACA0C7FFEFF7F2955727A")));
        f89590l = x0Var;
        f89591m = (x0) x0Var.n();
    }

    public a1() {
        super(571, 2, 5, 10);
        this.f89592j = new org.bouncycastle.math.ec.o(this, null, null, 18);
        this.b = new x0(BigInteger.valueOf(1L));
        this.f89735c = f89590l;
        this.f89736d = new BigInteger(1, org.bouncycastle.util.encoders.a.c("03FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFE661CE18FF55987308059B186823851EC7DD9CA1161DE93D5174D66E8382E9BB2FE84E47"));
        this.f89737e = BigInteger.valueOf(2L);
        this.f89738f = 6;
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.h a() {
        return new a1();
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.b0 b(org.bouncycastle.math.ec.q[] qVarArr, int i2) {
        long[] jArr = new long[i2 * 18];
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            org.bouncycastle.math.ec.q qVar = qVarArr[i4];
            in.swiggy.android.widget.grid.meals.view.di.a.j(i3, ((x0) qVar.b).f89708g, jArr);
            in.swiggy.android.widget.grid.meals.view.di.a.j(i3 + 9, ((x0) qVar.f89752c).f89708g, jArr);
            i3 += 18;
        }
        return new y0(this, i2, jArr, 1);
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.q e(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2) {
        return new org.bouncycastle.math.ec.o(this, mVar, mVar2, 18);
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.q f(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2, org.bouncycastle.math.ec.m[] mVarArr) {
        return new org.bouncycastle.math.ec.o(this, mVar, mVar2, mVarArr, 18);
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.m j(BigInteger bigInteger) {
        return new x0(bigInteger);
    }

    @Override // org.bouncycastle.math.ec.h
    public final int k() {
        return 571;
    }

    @Override // org.bouncycastle.math.ec.h
    public final org.bouncycastle.math.ec.q l() {
        return this.f89592j;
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
