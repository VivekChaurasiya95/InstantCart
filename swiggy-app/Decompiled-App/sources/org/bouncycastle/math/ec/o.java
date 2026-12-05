package org.bouncycastle.math.ec;

import in.swiggy.android.dagger.j4;
import java.math.BigInteger;
import org.bouncycastle.math.ec.custom.sec.a1;
import org.bouncycastle.math.ec.custom.sec.x0;

/* JADX INFO: loaded from: classes8.dex */
public final class o extends q {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f89748g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(h hVar, m mVar, m mVar2, int i2) {
        super(hVar, mVar, mVar2);
        this.f89748g = i2;
    }

    private final q A(q qVar) {
        m mVarJ;
        m mVarJ2;
        m mVarJ3;
        m mVarJ4;
        m mVar;
        m mVar2;
        if (j()) {
            return qVar;
        }
        if (qVar.j()) {
            return this;
        }
        m mVar3 = qVar.b;
        m mVarJ5 = this.b;
        boolean zI = mVarJ5.i();
        h hVar = this.f89751a;
        if (zI) {
            return mVar3.i() ? hVar.l() : qVar.a(this);
        }
        m mVar4 = this.f89753d[0];
        m mVar5 = qVar.f89752c;
        m mVarH = qVar.h();
        boolean zH = mVar4.h();
        if (zH) {
            mVarJ = mVar3;
            mVarJ2 = mVar5;
        } else {
            mVarJ = mVar3.j(mVar4);
            mVarJ2 = mVar5.j(mVar4);
        }
        boolean zH2 = mVarH.h();
        m mVar6 = this.f89752c;
        if (zH2) {
            mVarJ3 = mVar6;
        } else {
            mVarJ5 = mVarJ5.j(mVarH);
            mVarJ3 = mVar6.j(mVarH);
        }
        m mVarA = mVarJ3.a(mVarJ2);
        m mVarA2 = mVarJ5.a(mVarJ);
        if (mVarA2.i()) {
            return mVarA.i() ? w() : hVar.l();
        }
        int i2 = 15;
        if (mVar3.i()) {
            q qVarN = n();
            m mVar7 = qVarN.b;
            m mVarG = qVarN.g();
            m mVarD = mVarG.a(mVar5).d(mVar7);
            m mVarO = j4.o(mVarD, mVarD, mVar7);
            if (mVarO.i()) {
                return new o(hVar, mVarO, hVar.f89735c, i2);
            }
            m mVarA3 = mVarD.j(mVar7.a(mVarO)).a(mVarO).a(mVarG).d(mVarO).a(mVarO);
            mVarJ4 = hVar.j(a.b);
            mVar = mVarA3;
            mVar2 = mVarO;
        } else {
            m mVarO2 = mVarA2.o();
            m mVarJ6 = mVarA.j(mVarJ5);
            m mVarJ7 = mVarA.j(mVarJ);
            m mVarJ8 = mVarJ6.j(mVarJ7);
            if (mVarJ8.i()) {
                return new o(hVar, mVarJ8, hVar.f89735c, i2);
            }
            m mVarJ9 = mVarA.j(mVarO2);
            mVarJ4 = !zH2 ? mVarJ9.j(mVarH) : mVarJ9;
            m mVarP = mVarJ7.a(mVarO2).p(mVarJ4, mVar6.a(mVar4));
            if (!zH) {
                mVarJ4 = mVarJ4.j(mVar4);
            }
            mVar = mVarP;
            mVar2 = mVarJ8;
        }
        return new o(hVar, mVar2, mVar, new m[]{mVarJ4}, 15);
    }

    private final q B(q qVar) {
        m mVarJ;
        m mVarJ2;
        m mVarJ3;
        m mVarJ4;
        m mVar;
        m mVar2;
        if (j()) {
            return qVar;
        }
        if (qVar.j()) {
            return this;
        }
        m mVar3 = qVar.b;
        m mVarJ5 = this.b;
        boolean zI = mVarJ5.i();
        h hVar = this.f89751a;
        if (zI) {
            return mVar3.i() ? hVar.l() : qVar.a(this);
        }
        m mVar4 = this.f89753d[0];
        m mVar5 = qVar.f89752c;
        m mVarH = qVar.h();
        boolean zH = mVar4.h();
        if (zH) {
            mVarJ = mVar3;
            mVarJ2 = mVar5;
        } else {
            mVarJ = mVar3.j(mVar4);
            mVarJ2 = mVar5.j(mVar4);
        }
        boolean zH2 = mVarH.h();
        m mVar6 = this.f89752c;
        if (zH2) {
            mVarJ3 = mVar6;
        } else {
            mVarJ5 = mVarJ5.j(mVarH);
            mVarJ3 = mVar6.j(mVarH);
        }
        m mVarA = mVarJ3.a(mVarJ2);
        m mVarA2 = mVarJ5.a(mVarJ);
        if (mVarA2.i()) {
            return mVarA.i() ? w() : hVar.l();
        }
        int i2 = 16;
        if (mVar3.i()) {
            q qVarN = n();
            m mVar7 = qVarN.b;
            m mVarG = qVarN.g();
            m mVarD = mVarG.a(mVar5).d(mVar7);
            m mVarB = mVarD.o().a(mVarD).a(mVar7).b();
            if (mVarB.i()) {
                return new o(hVar, mVarB, hVar.f89735c.n(), i2);
            }
            m mVarA3 = mVarD.j(mVar7.a(mVarB)).a(mVarB).a(mVarG).d(mVarB).a(mVarB);
            mVarJ4 = hVar.j(a.b);
            mVar = mVarA3;
            mVar2 = mVarB;
        } else {
            m mVarO = mVarA2.o();
            m mVarJ6 = mVarA.j(mVarJ5);
            m mVarJ7 = mVarA.j(mVarJ);
            m mVarJ8 = mVarJ6.j(mVarJ7);
            if (mVarJ8.i()) {
                return new o(hVar, mVarJ8, hVar.f89735c.n(), i2);
            }
            m mVarJ9 = mVarA.j(mVarO);
            mVarJ4 = !zH2 ? mVarJ9.j(mVarH) : mVarJ9;
            m mVarP = mVarJ7.a(mVarO).p(mVarJ4, mVar6.a(mVar4));
            if (!zH) {
                mVarJ4 = mVarJ4.j(mVar4);
            }
            mVar = mVarP;
            mVar2 = mVarJ8;
        }
        return new o(hVar, mVar2, mVar, new m[]{mVarJ4}, 16);
    }

    private final q C(q qVar) {
        long[] jArr;
        long[] jArr2;
        long[] jArr3;
        x0 x0Var;
        x0 x0Var2;
        x0 x0Var3;
        if (j()) {
            return qVar;
        }
        if (qVar.j()) {
            return this;
        }
        x0 x0Var4 = (x0) this.b;
        x0 x0Var5 = (x0) qVar.b;
        boolean zS = in.swiggy.android.widget.grid.meals.view.di.a.s(x0Var4.f89708g);
        h hVar = this.f89751a;
        if (zS) {
            return in.swiggy.android.widget.grid.meals.view.di.a.s(x0Var5.f89708g) ? hVar.l() : qVar.a(this);
        }
        x0 x0Var6 = (x0) this.f89752c;
        x0 x0Var7 = (x0) this.f89753d[0];
        x0 x0Var8 = (x0) qVar.f89752c;
        x0 x0Var9 = (x0) qVar.h();
        long[] jArr4 = new long[9];
        long[] jArr5 = new long[9];
        long[] jArr6 = new long[9];
        long[] jArr7 = new long[9];
        boolean zH = x0Var7.h();
        long[] jArr8 = x0Var7.f89708g;
        long[] jArrK = zH ? null : org.bouncycastle.math.ec.custom.sec.f.K(jArr8);
        if (jArrK == null) {
            jArr2 = x0Var5.f89708g;
            jArr = x0Var8.f89708g;
        } else {
            org.bouncycastle.math.ec.custom.sec.f.J(x0Var5.f89708g, jArrK, jArr5);
            org.bouncycastle.math.ec.custom.sec.f.J(x0Var8.f89708g, jArrK, jArr7);
            jArr = jArr7;
            jArr2 = jArr5;
        }
        long[] jArrK2 = x0Var9.h() ? null : org.bouncycastle.math.ec.custom.sec.f.K(x0Var9.f89708g);
        long[] jArr9 = x0Var4.f89708g;
        if (jArrK2 == null) {
            jArr3 = x0Var6.f89708g;
        } else {
            org.bouncycastle.math.ec.custom.sec.f.J(jArr9, jArrK2, jArr4);
            org.bouncycastle.math.ec.custom.sec.f.J(x0Var6.f89708g, jArrK2, jArr6);
            jArr9 = jArr4;
            jArr3 = jArr6;
        }
        org.bouncycastle.math.ec.custom.sec.f.a(jArr3, jArr, jArr6);
        org.bouncycastle.math.ec.custom.sec.f.a(jArr9, jArr2, jArr7);
        if (in.swiggy.android.widget.grid.meals.view.di.a.s(jArr7)) {
            return in.swiggy.android.widget.grid.meals.view.di.a.s(jArr6) ? w() : hVar.l();
        }
        boolean zS2 = in.swiggy.android.widget.grid.meals.view.di.a.s(x0Var5.f89708g);
        int i2 = 17;
        if (zS2) {
            q qVarN = n();
            x0 x0Var10 = (x0) qVarN.b;
            m mVarG = qVarN.g();
            m mVarD = mVarG.a(x0Var8).d(x0Var10);
            x0 x0Var11 = (x0) mVarD.o().a(mVarD).a(x0Var10);
            if (in.swiggy.android.widget.grid.meals.view.di.a.s(x0Var11.f89708g)) {
                return new o(hVar, x0Var11, hVar.f89735c, i2);
            }
            x0Var = (x0) mVarD.j(x0Var10.a(x0Var11)).a(x0Var11).a(mVarG).d(x0Var11).a(x0Var11);
            x0Var3 = (x0) hVar.j(a.b);
            x0Var2 = x0Var11;
        } else {
            org.bouncycastle.math.ec.custom.sec.f.d0(jArr7, jArr7);
            long[] jArrK3 = org.bouncycastle.math.ec.custom.sec.f.K(jArr6);
            org.bouncycastle.math.ec.custom.sec.f.J(jArr9, jArrK3, jArr4);
            org.bouncycastle.math.ec.custom.sec.f.J(jArr2, jArrK3, jArr5);
            x0 x0Var12 = new x0(jArr4);
            org.bouncycastle.math.ec.custom.sec.f.D(jArr4, jArr5, jArr4);
            if (in.swiggy.android.widget.grid.meals.view.di.a.s(jArr4)) {
                return new o(hVar, x0Var12, hVar.f89735c, i2);
            }
            x0 x0Var13 = new x0(jArr6);
            org.bouncycastle.math.ec.custom.sec.f.J(jArr7, jArrK3, jArr6);
            if (jArrK2 != null) {
                org.bouncycastle.math.ec.custom.sec.f.J(jArr6, jArrK2, jArr6);
            }
            long[] jArr10 = new long[18];
            org.bouncycastle.math.ec.custom.sec.f.a(jArr5, jArr7, jArr7);
            long[] jArr11 = new long[18];
            org.bouncycastle.math.ec.custom.sec.f.x(jArr7, jArr11);
            org.bouncycastle.math.ec.custom.sec.f.f(jArr10, jArr11, jArr10);
            org.bouncycastle.math.ec.custom.sec.f.a(x0Var6.f89708g, jArr8, jArr7);
            org.bouncycastle.math.ec.custom.sec.f.I(jArr7, jArr6, jArr10);
            x0Var = new x0(jArr7);
            org.bouncycastle.math.ec.custom.sec.f.Q(jArr10, jArr7);
            if (jArrK != null) {
                org.bouncycastle.math.ec.custom.sec.f.J(jArr6, jArrK, jArr6);
            }
            x0Var2 = x0Var12;
            x0Var3 = x0Var13;
        }
        return new o(hVar, x0Var2, x0Var, new m[]{x0Var3}, 17);
    }

    private final q y(q qVar) {
        m mVarJ;
        m mVarJ2;
        m mVarJ3;
        m mVarJ4;
        m mVar;
        m mVar2;
        if (j()) {
            return qVar;
        }
        if (qVar.j()) {
            return this;
        }
        m mVar3 = qVar.b;
        m mVarJ5 = this.b;
        boolean zI = mVarJ5.i();
        h hVar = this.f89751a;
        if (zI) {
            return mVar3.i() ? hVar.l() : qVar.a(this);
        }
        m mVar4 = this.f89753d[0];
        m mVar5 = qVar.f89752c;
        m mVarH = qVar.h();
        boolean zH = mVar4.h();
        if (zH) {
            mVarJ = mVar3;
            mVarJ2 = mVar5;
        } else {
            mVarJ = mVar3.j(mVar4);
            mVarJ2 = mVar5.j(mVar4);
        }
        boolean zH2 = mVarH.h();
        m mVar6 = this.f89752c;
        if (zH2) {
            mVarJ3 = mVar6;
        } else {
            mVarJ5 = mVarJ5.j(mVarH);
            mVarJ3 = mVar6.j(mVarH);
        }
        m mVarA = mVarJ3.a(mVarJ2);
        m mVarA2 = mVarJ5.a(mVarJ);
        if (mVarA2.i()) {
            return mVarA.i() ? w() : hVar.l();
        }
        int i2 = 13;
        if (mVar3.i()) {
            q qVarN = n();
            m mVar7 = qVarN.b;
            m mVarG = qVarN.g();
            m mVarD = mVarG.a(mVar5).d(mVar7);
            m mVarO = j4.o(mVarD, mVarD, mVar7);
            if (mVarO.i()) {
                return new o(hVar, mVarO, hVar.f89735c, i2);
            }
            m mVarA3 = mVarD.j(mVar7.a(mVarO)).a(mVarO).a(mVarG).d(mVarO).a(mVarO);
            mVarJ4 = hVar.j(a.b);
            mVar = mVarA3;
            mVar2 = mVarO;
        } else {
            m mVarO2 = mVarA2.o();
            m mVarJ6 = mVarA.j(mVarJ5);
            m mVarJ7 = mVarA.j(mVarJ);
            m mVarJ8 = mVarJ6.j(mVarJ7);
            if (mVarJ8.i()) {
                return new o(hVar, mVarJ8, hVar.f89735c, i2);
            }
            m mVarJ9 = mVarA.j(mVarO2);
            mVarJ4 = !zH2 ? mVarJ9.j(mVarH) : mVarJ9;
            m mVarP = mVarJ7.a(mVarO2).p(mVarJ4, mVar6.a(mVar4));
            if (!zH) {
                mVarJ4 = mVarJ4.j(mVar4);
            }
            mVar = mVarP;
            mVar2 = mVarJ8;
        }
        return new o(hVar, mVar2, mVar, new m[]{mVarJ4}, 13);
    }

    private final q z(q qVar) {
        m mVarJ;
        m mVarJ2;
        m mVarJ3;
        m mVarJ4;
        m mVar;
        m mVar2;
        if (j()) {
            return qVar;
        }
        if (qVar.j()) {
            return this;
        }
        m mVar3 = qVar.b;
        m mVarJ5 = this.b;
        boolean zI = mVarJ5.i();
        h hVar = this.f89751a;
        if (zI) {
            return mVar3.i() ? hVar.l() : qVar.a(this);
        }
        m mVar4 = this.f89753d[0];
        m mVar5 = qVar.f89752c;
        m mVarH = qVar.h();
        boolean zH = mVar4.h();
        if (zH) {
            mVarJ = mVar3;
            mVarJ2 = mVar5;
        } else {
            mVarJ = mVar3.j(mVar4);
            mVarJ2 = mVar5.j(mVar4);
        }
        boolean zH2 = mVarH.h();
        m mVar6 = this.f89752c;
        if (zH2) {
            mVarJ3 = mVar6;
        } else {
            mVarJ5 = mVarJ5.j(mVarH);
            mVarJ3 = mVar6.j(mVarH);
        }
        m mVarA = mVarJ3.a(mVarJ2);
        m mVarA2 = mVarJ5.a(mVarJ);
        if (mVarA2.i()) {
            return mVarA.i() ? w() : hVar.l();
        }
        int i2 = 14;
        if (mVar3.i()) {
            q qVarN = n();
            m mVar7 = qVarN.b;
            m mVarG = qVarN.g();
            m mVarD = mVarG.a(mVar5).d(mVar7);
            m mVarB = mVarD.o().a(mVarD).a(mVar7).b();
            if (mVarB.i()) {
                return new o(hVar, mVarB, hVar.f89735c.n(), i2);
            }
            m mVarA3 = mVarD.j(mVar7.a(mVarB)).a(mVarB).a(mVarG).d(mVarB).a(mVarB);
            mVarJ4 = hVar.j(a.b);
            mVar = mVarA3;
            mVar2 = mVarB;
        } else {
            m mVarO = mVarA2.o();
            m mVarJ6 = mVarA.j(mVarJ5);
            m mVarJ7 = mVarA.j(mVarJ);
            m mVarJ8 = mVarJ6.j(mVarJ7);
            if (mVarJ8.i()) {
                return new o(hVar, mVarJ8, hVar.f89735c.n(), i2);
            }
            m mVarJ9 = mVarA.j(mVarO);
            mVarJ4 = !zH2 ? mVarJ9.j(mVarH) : mVarJ9;
            m mVarP = mVarJ7.a(mVarO).p(mVarJ4, mVar6.a(mVar4));
            if (!zH) {
                mVarJ4 = mVarJ4.j(mVar4);
            }
            mVar = mVarP;
            mVar2 = mVarJ8;
        }
        return new o(hVar, mVar2, mVar, new m[]{mVarJ4}, 14);
    }

    public final o D(int i2) {
        if (j()) {
            return this;
        }
        h hVar = this.f89751a;
        int i3 = hVar.f89738f;
        m mVar = this.f89752c;
        m mVar2 = this.b;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 5) {
                    if (i3 != 6) {
                        defpackage.e.f("unsupported coordinate system");
                        return null;
                    }
                }
            }
            return (o) hVar.f(mVar2.q(i2), mVar.q(i2), new m[]{this.f89753d[0].q(i2)});
        }
        return (o) hVar.e(mVar2.q(i2), mVar.q(i2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:621:0x0f1b, code lost:
    
        if (r7.i() != false) goto L622;
     */
    /* JADX WARN: Code restructure failed: missing block: B:655:0x100a, code lost:
    
        if (r4.i() != false) goto L622;
     */
    /* JADX WARN: Code restructure failed: missing block: B:669:0x1064, code lost:
    
        if (r2.i() != false) goto L622;
     */
    /* JADX WARN: Code restructure failed: missing block: B:767:?, code lost:
    
        return w();
     */
    @Override // org.bouncycastle.math.ec.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final q a(q qVar) {
        o oVar;
        m mVarJ;
        m mVarJ2;
        m mVarJ3;
        m mVarP;
        m mVarJ4;
        m mVar;
        m mVarJ5;
        m mVarJ6;
        m mVarJ7;
        m mVarJ8;
        m mVar2;
        m mVar3;
        m mVarJ9;
        m mVarJ10;
        m mVarJ11;
        m mVarJ12;
        m mVar4;
        m mVar5;
        m mVarJ13;
        m mVarJ14;
        m mVarJ15;
        m mVarJ16;
        m mVar6;
        m mVar7;
        m mVarJ17;
        m mVarJ18;
        m mVarJ19;
        m mVarJ20;
        m mVar8;
        m mVar9;
        m mVarJ21;
        m mVarJ22;
        m mVarJ23;
        m mVarJ24;
        m mVar10;
        m mVar11;
        m mVarJ25;
        m mVarJ26;
        m mVarJ27;
        m mVarJ28;
        m mVar12;
        m mVar13;
        m mVarJ29;
        m mVarJ30;
        m mVarJ31;
        m mVarJ32;
        m mVar14;
        m mVar15;
        m mVarJ33;
        m mVarJ34;
        m mVarJ35;
        m mVarJ36;
        m mVar16;
        m mVar17;
        m mVarJ37;
        m mVarJ38;
        m mVarJ39;
        m mVarJ40;
        m mVar18;
        m mVar19;
        m mVarJ41;
        m mVarJ42;
        m mVarJ43;
        m mVarJ44;
        m mVar20;
        m mVar21;
        m mVarJ45;
        m mVarJ46;
        m mVarJ47;
        m mVarJ48;
        m mVar22;
        m mVar23;
        m mVarJ49;
        m mVarJ50;
        m mVarJ51;
        m mVarJ52;
        m mVar24;
        m mVar25;
        long[] jArr;
        long[] jArr2;
        long[] jArr3;
        x0 x0Var;
        x0 x0Var2;
        x0 x0Var3;
        int i2 = this.f89748g;
        int i3 = 6;
        int i4 = 9;
        m[] mVarArr = this.f89753d;
        m mVar26 = this.f89752c;
        m mVarJ53 = this.b;
        int i5 = 0;
        switch (i2) {
            case 0:
                if (j()) {
                    return qVar;
                }
                boolean zJ = qVar.j();
                m[] mVarArr2 = qVar.f89753d;
                m mVar27 = qVar.f89752c;
                if (zJ) {
                    return this;
                }
                h hVar = this.f89751a;
                int i6 = hVar.f89738f;
                m mVar28 = qVar.b;
                if (i6 == 0) {
                    m mVarA = mVarJ53.a(mVar28);
                    m mVarA2 = mVar26.a(mVar27);
                    if (!mVarA.i()) {
                        m mVarD = mVarA2.d(mVarA);
                        m mVarA3 = j4.o(mVarD, mVarD, mVarA).a(hVar.b);
                        return new o(hVar, mVarA3, mVarD.j(mVarJ53.a(mVarA3)).a(mVarA3).a(mVar26), 0);
                    }
                } else {
                    if (i6 != 1) {
                        if (i6 != 6) {
                            defpackage.e.f("unsupported coordinate system");
                            return null;
                        }
                        if (!mVarJ53.i()) {
                            m mVar29 = mVarArr[0];
                            m mVar30 = mVarArr2[0];
                            boolean zH = mVar29.h();
                            if (zH) {
                                mVarJ = mVar27;
                                mVarJ2 = mVar28;
                            } else {
                                mVarJ2 = mVar28.j(mVar29);
                                mVarJ = mVar27.j(mVar29);
                            }
                            boolean zH2 = mVar30.h();
                            if (zH2) {
                                mVarJ3 = mVar26;
                            } else {
                                mVarJ53 = mVarJ53.j(mVar30);
                                mVarJ3 = mVar26.j(mVar30);
                            }
                            m mVarA4 = mVarJ3.a(mVarJ);
                            m mVarA5 = mVarJ53.a(mVarJ2);
                            if (!mVarA5.i()) {
                                if (mVar28.i()) {
                                    q qVarN = n();
                                    m mVar31 = qVarN.b;
                                    m mVarG = qVarN.g();
                                    m mVarD2 = mVarG.a(mVar27).d(mVar31);
                                    m mVarA6 = j4.o(mVarD2, mVarD2, mVar31).a(hVar.b);
                                    if (mVarA6.i()) {
                                        return new o(hVar, mVarA6, hVar.f89735c.n(), i5);
                                    }
                                    m mVarA7 = mVarD2.j(mVar31.a(mVarA6)).a(mVarA6).a(mVarG).d(mVarA6).a(mVarA6);
                                    mVarJ4 = hVar.j(a.b);
                                    mVarP = mVarA7;
                                    mVar = mVarA6;
                                } else {
                                    m mVarO = mVarA5.o();
                                    m mVarJ54 = mVarA4.j(mVarJ53);
                                    m mVarJ55 = mVarA4.j(mVarJ2);
                                    m mVarJ56 = mVarJ54.j(mVarJ55);
                                    if (mVarJ56.i()) {
                                        return new o(hVar, mVarJ56, hVar.f89735c.n(), 0);
                                    }
                                    m mVarJ57 = mVarA4.j(mVarO);
                                    m mVarJ58 = !zH2 ? mVarJ57.j(mVar30) : mVarJ57;
                                    mVarP = mVarJ55.a(mVarO).p(mVarJ58, mVar26.a(mVar29));
                                    mVarJ4 = !zH ? mVarJ58.j(mVar29) : mVarJ58;
                                    mVar = mVarJ56;
                                }
                                oVar = new o(hVar, mVar, mVarP, new m[]{mVarJ4}, 0);
                                return oVar;
                            }
                            break;
                        } else if (!mVar28.i()) {
                            return qVar.a(this);
                        }
                        return hVar.l();
                    }
                    m mVarJ59 = mVarArr[0];
                    m mVar32 = mVarArr2[0];
                    boolean zH3 = mVar32.h();
                    m mVarA8 = mVarJ59.j(mVar27).a(zH3 ? mVar26 : mVar26.j(mVar32));
                    m mVarA9 = mVarJ59.j(mVar28).a(zH3 ? mVarJ53 : mVarJ53.j(mVar32));
                    if (!mVarA9.i()) {
                        m mVarO2 = mVarA9.o();
                        m mVarJ60 = mVarO2.j(mVarA9);
                        if (!zH3) {
                            mVarJ59 = mVarJ59.j(mVar32);
                        }
                        m mVarA10 = mVarA8.a(mVarA9);
                        m mVarA11 = mVarA10.l(mVarA8, mVarO2, hVar.b).j(mVarJ59).a(mVarJ60);
                        m mVarJ61 = mVarA9.j(mVarA11);
                        if (!zH3) {
                            mVarO2 = mVarO2.j(mVar32);
                        }
                        oVar = new o(hVar, mVarJ61, mVarA8.l(mVarJ53, mVarA9, mVar26).l(mVarO2, mVarA10, mVarA11), new m[]{mVarJ60.j(mVarJ59)}, 0);
                        return oVar;
                    }
                }
                break;
                break;
            case 1:
                if (j()) {
                    return qVar;
                }
                if (qVar.j()) {
                    return this;
                }
                m mVar33 = qVar.b;
                boolean zI = mVarJ53.i();
                h hVar2 = this.f89751a;
                if (!zI) {
                    m mVar34 = mVarArr[0];
                    m mVar35 = qVar.f89752c;
                    m mVarH = qVar.h();
                    boolean zH4 = mVar34.h();
                    if (zH4) {
                        mVarJ5 = mVar33;
                        mVarJ6 = mVar35;
                    } else {
                        mVarJ5 = mVar33.j(mVar34);
                        mVarJ6 = mVar35.j(mVar34);
                    }
                    boolean zH5 = mVarH.h();
                    if (zH5) {
                        mVarJ7 = mVar26;
                    } else {
                        mVarJ53 = mVarJ53.j(mVarH);
                        mVarJ7 = mVar26.j(mVarH);
                    }
                    m mVarA12 = mVarJ7.a(mVarJ6);
                    m mVarA13 = mVarJ53.a(mVarJ5);
                    if (!mVarA13.i()) {
                        if (mVar33.i()) {
                            q qVarN2 = n();
                            m mVar36 = qVarN2.b;
                            m mVarG2 = qVarN2.g();
                            m mVarD3 = mVarG2.a(mVar35).d(mVar36);
                            m mVarA14 = j4.o(mVarD3, mVarD3, mVar36).a(hVar2.b);
                            if (mVarA14.i()) {
                                return new o(hVar2, mVarA14, hVar2.f89735c.n(), 1);
                            }
                            m mVarA15 = mVarD3.j(mVar36.a(mVarA14)).a(mVarA14).a(mVarG2).d(mVarA14).a(mVarA14);
                            mVarJ8 = hVar2.j(a.b);
                            mVar2 = mVarA15;
                            mVar3 = mVarA14;
                        } else {
                            m mVarO3 = mVarA13.o();
                            m mVarJ62 = mVarA12.j(mVarJ53);
                            m mVarJ63 = mVarA12.j(mVarJ5);
                            m mVarJ64 = mVarJ62.j(mVarJ63);
                            if (mVarJ64.i()) {
                                return new o(hVar2, mVarJ64, hVar2.f89735c.n(), 1);
                            }
                            m mVarJ65 = mVarA12.j(mVarO3);
                            mVarJ8 = !zH5 ? mVarJ65.j(mVarH) : mVarJ65;
                            m mVarP2 = mVarJ63.a(mVarO3).p(mVarJ8, mVar26.a(mVar34));
                            if (!zH4) {
                                mVarJ8 = mVarJ8.j(mVar34);
                            }
                            mVar2 = mVarP2;
                            mVar3 = mVarJ64;
                        }
                        return new o(hVar2, mVar3, mVar2, new m[]{mVarJ8}, 1);
                    }
                    if (mVarA12.i()) {
                        return w();
                    }
                } else if (!mVar33.i()) {
                    return qVar.a(this);
                }
                return hVar2.l();
            case 2:
                if (j()) {
                    return qVar;
                }
                if (qVar.j()) {
                    return this;
                }
                m mVar37 = qVar.b;
                boolean zI2 = mVarJ53.i();
                h hVar3 = this.f89751a;
                if (!zI2) {
                    m mVar38 = mVarArr[0];
                    m mVar39 = qVar.f89752c;
                    m mVarH2 = qVar.h();
                    boolean zH6 = mVar38.h();
                    if (zH6) {
                        mVarJ9 = mVar37;
                        mVarJ10 = mVar39;
                    } else {
                        mVarJ9 = mVar37.j(mVar38);
                        mVarJ10 = mVar39.j(mVar38);
                    }
                    boolean zH7 = mVarH2.h();
                    if (zH7) {
                        mVarJ11 = mVar26;
                    } else {
                        mVarJ53 = mVarJ53.j(mVarH2);
                        mVarJ11 = mVar26.j(mVarH2);
                    }
                    m mVarA16 = mVarJ11.a(mVarJ10);
                    m mVarA17 = mVarJ53.a(mVarJ9);
                    if (!mVarA17.i()) {
                        int i7 = 2;
                        if (mVar37.i()) {
                            q qVarN3 = n();
                            m mVar40 = qVarN3.b;
                            m mVarG3 = qVarN3.g();
                            m mVarD4 = mVarG3.a(mVar39).d(mVar40);
                            m mVarA18 = j4.o(mVarD4, mVarD4, mVar40).a(hVar3.b);
                            if (mVarA18.i()) {
                                return new o(hVar3, mVarA18, hVar3.f89735c.n(), i7);
                            }
                            m mVarA19 = mVarD4.j(mVar40.a(mVarA18)).a(mVarA18).a(mVarG3).d(mVarA18).a(mVarA18);
                            mVarJ12 = hVar3.j(a.b);
                            mVar4 = mVarA19;
                            mVar5 = mVarA18;
                        } else {
                            m mVarO4 = mVarA17.o();
                            m mVarJ66 = mVarA16.j(mVarJ53);
                            m mVarJ67 = mVarA16.j(mVarJ9);
                            m mVarJ68 = mVarJ66.j(mVarJ67);
                            if (mVarJ68.i()) {
                                return new o(hVar3, mVarJ68, hVar3.f89735c.n(), i7);
                            }
                            m mVarJ69 = mVarA16.j(mVarO4);
                            mVarJ12 = !zH7 ? mVarJ69.j(mVarH2) : mVarJ69;
                            m mVarP3 = mVarJ67.a(mVarO4).p(mVarJ12, mVar26.a(mVar38));
                            if (!zH6) {
                                mVarJ12 = mVarJ12.j(mVar38);
                            }
                            mVar4 = mVarP3;
                            mVar5 = mVarJ68;
                        }
                        return new o(hVar3, mVar5, mVar4, new m[]{mVarJ12}, 2);
                    }
                    if (mVarA16.i()) {
                        return w();
                    }
                } else if (!mVar37.i()) {
                    return qVar.a(this);
                }
                return hVar3.l();
            case 3:
                if (j()) {
                    return qVar;
                }
                if (qVar.j()) {
                    return this;
                }
                m mVar41 = qVar.b;
                boolean zI3 = mVarJ53.i();
                h hVar4 = this.f89751a;
                if (!zI3) {
                    m mVar42 = mVarArr[0];
                    m mVar43 = qVar.f89752c;
                    m mVarH3 = qVar.h();
                    boolean zH8 = mVar42.h();
                    if (zH8) {
                        mVarJ13 = mVar41;
                        mVarJ14 = mVar43;
                    } else {
                        mVarJ13 = mVar41.j(mVar42);
                        mVarJ14 = mVar43.j(mVar42);
                    }
                    boolean zH9 = mVarH3.h();
                    if (zH9) {
                        mVarJ15 = mVar26;
                    } else {
                        mVarJ53 = mVarJ53.j(mVarH3);
                        mVarJ15 = mVar26.j(mVarH3);
                    }
                    m mVarA20 = mVarJ15.a(mVarJ14);
                    m mVarA21 = mVarJ53.a(mVarJ13);
                    if (!mVarA21.i()) {
                        int i8 = 3;
                        if (mVar41.i()) {
                            q qVarN4 = n();
                            m mVar44 = qVarN4.b;
                            m mVarG4 = qVarN4.g();
                            m mVarD5 = mVarG4.a(mVar43).d(mVar44);
                            m mVarA22 = j4.o(mVarD5, mVarD5, mVar44).a(hVar4.b);
                            if (mVarA22.i()) {
                                return new o(hVar4, mVarA22, hVar4.f89735c.n(), i8);
                            }
                            m mVarA23 = mVarD5.j(mVar44.a(mVarA22)).a(mVarA22).a(mVarG4).d(mVarA22).a(mVarA22);
                            mVarJ16 = hVar4.j(a.b);
                            mVar6 = mVarA23;
                            mVar7 = mVarA22;
                        } else {
                            m mVarO5 = mVarA21.o();
                            m mVarJ70 = mVarA20.j(mVarJ53);
                            m mVarJ71 = mVarA20.j(mVarJ13);
                            m mVarJ72 = mVarJ70.j(mVarJ71);
                            if (mVarJ72.i()) {
                                return new o(hVar4, mVarJ72, hVar4.f89735c.n(), i8);
                            }
                            m mVarJ73 = mVarA20.j(mVarO5);
                            mVarJ16 = !zH9 ? mVarJ73.j(mVarH3) : mVarJ73;
                            m mVarP4 = mVarJ71.a(mVarO5).p(mVarJ16, mVar26.a(mVar42));
                            if (!zH8) {
                                mVarJ16 = mVarJ16.j(mVar42);
                            }
                            mVar6 = mVarP4;
                            mVar7 = mVarJ72;
                        }
                        return new o(hVar4, mVar7, mVar6, new m[]{mVarJ16}, 3);
                    }
                    if (mVarA20.i()) {
                        return w();
                    }
                } else if (!mVar41.i()) {
                    return qVar.a(this);
                }
                return hVar4.l();
            case 4:
                if (j()) {
                    return qVar;
                }
                if (qVar.j()) {
                    return this;
                }
                m mVar45 = qVar.b;
                boolean zI4 = mVarJ53.i();
                h hVar5 = this.f89751a;
                if (!zI4) {
                    m mVar46 = mVarArr[0];
                    m mVar47 = qVar.f89752c;
                    m mVarH4 = qVar.h();
                    boolean zH10 = mVar46.h();
                    if (zH10) {
                        mVarJ17 = mVar45;
                        mVarJ18 = mVar47;
                    } else {
                        mVarJ17 = mVar45.j(mVar46);
                        mVarJ18 = mVar47.j(mVar46);
                    }
                    boolean zH11 = mVarH4.h();
                    if (zH11) {
                        mVarJ19 = mVar26;
                    } else {
                        mVarJ53 = mVarJ53.j(mVarH4);
                        mVarJ19 = mVar26.j(mVarH4);
                    }
                    m mVarA24 = mVarJ19.a(mVarJ18);
                    m mVarA25 = mVarJ53.a(mVarJ17);
                    if (!mVarA25.i()) {
                        int i9 = 4;
                        if (mVar45.i()) {
                            q qVarN5 = n();
                            m mVar48 = qVarN5.b;
                            m mVarG5 = qVarN5.g();
                            m mVarD6 = mVarG5.a(mVar47).d(mVar48);
                            m mVarA26 = j4.o(mVarD6, mVarD6, mVar48).a(hVar5.b);
                            if (mVarA26.i()) {
                                return new o(hVar5, mVarA26, hVar5.f89735c.n(), i9);
                            }
                            m mVarA27 = mVarD6.j(mVar48.a(mVarA26)).a(mVarA26).a(mVarG5).d(mVarA26).a(mVarA26);
                            mVarJ20 = hVar5.j(a.b);
                            mVar8 = mVarA27;
                            mVar9 = mVarA26;
                        } else {
                            m mVarO6 = mVarA25.o();
                            m mVarJ74 = mVarA24.j(mVarJ53);
                            m mVarJ75 = mVarA24.j(mVarJ17);
                            m mVarJ76 = mVarJ74.j(mVarJ75);
                            if (mVarJ76.i()) {
                                return new o(hVar5, mVarJ76, hVar5.f89735c.n(), i9);
                            }
                            m mVarJ77 = mVarA24.j(mVarO6);
                            mVarJ20 = !zH11 ? mVarJ77.j(mVarH4) : mVarJ77;
                            m mVarP5 = mVarJ75.a(mVarO6).p(mVarJ20, mVar26.a(mVar46));
                            if (!zH10) {
                                mVarJ20 = mVarJ20.j(mVar46);
                            }
                            mVar8 = mVarP5;
                            mVar9 = mVarJ76;
                        }
                        return new o(hVar5, mVar9, mVar8, new m[]{mVarJ20}, 4);
                    }
                    if (mVarA24.i()) {
                        return w();
                    }
                } else if (!mVar45.i()) {
                    return qVar.a(this);
                }
                return hVar5.l();
            case 5:
                if (j()) {
                    return qVar;
                }
                if (qVar.j()) {
                    return this;
                }
                m mVar49 = qVar.b;
                boolean zI5 = mVarJ53.i();
                h hVar6 = this.f89751a;
                if (!zI5) {
                    m mVar50 = mVarArr[0];
                    m mVar51 = qVar.f89752c;
                    m mVarH5 = qVar.h();
                    boolean zH12 = mVar50.h();
                    if (zH12) {
                        mVarJ21 = mVar49;
                        mVarJ22 = mVar51;
                    } else {
                        mVarJ21 = mVar49.j(mVar50);
                        mVarJ22 = mVar51.j(mVar50);
                    }
                    boolean zH13 = mVarH5.h();
                    if (zH13) {
                        mVarJ23 = mVar26;
                    } else {
                        mVarJ53 = mVarJ53.j(mVarH5);
                        mVarJ23 = mVar26.j(mVarH5);
                    }
                    m mVarA28 = mVarJ23.a(mVarJ22);
                    m mVarA29 = mVarJ53.a(mVarJ21);
                    if (!mVarA29.i()) {
                        int i10 = 5;
                        if (mVar49.i()) {
                            q qVarN6 = n();
                            m mVar52 = qVarN6.b;
                            m mVarG6 = qVarN6.g();
                            m mVarD7 = mVarG6.a(mVar51).d(mVar52);
                            m mVarB = mVarD7.o().a(mVarD7).a(mVar52).b();
                            if (mVarB.i()) {
                                return new o(hVar6, mVarB, hVar6.f89735c, i10);
                            }
                            m mVarA30 = mVarD7.j(mVar52.a(mVarB)).a(mVarB).a(mVarG6).d(mVarB).a(mVarB);
                            mVarJ24 = hVar6.j(a.b);
                            mVar10 = mVarA30;
                            mVar11 = mVarB;
                        } else {
                            m mVarO7 = mVarA29.o();
                            m mVarJ78 = mVarA28.j(mVarJ53);
                            m mVarJ79 = mVarA28.j(mVarJ21);
                            m mVarJ80 = mVarJ78.j(mVarJ79);
                            if (mVarJ80.i()) {
                                return new o(hVar6, mVarJ80, hVar6.f89735c, i10);
                            }
                            m mVarJ81 = mVarA28.j(mVarO7);
                            mVarJ24 = !zH13 ? mVarJ81.j(mVarH5) : mVarJ81;
                            m mVarP6 = mVarJ79.a(mVarO7).p(mVarJ24, mVar26.a(mVar50));
                            if (!zH12) {
                                mVarJ24 = mVarJ24.j(mVar50);
                            }
                            mVar10 = mVarP6;
                            mVar11 = mVarJ80;
                        }
                        return new o(hVar6, mVar11, mVar10, new m[]{mVarJ24}, 5);
                    }
                    if (mVarA28.i()) {
                        return w();
                    }
                } else if (!mVar49.i()) {
                    return qVar.a(this);
                }
                return hVar6.l();
            case 6:
                if (j()) {
                    return qVar;
                }
                if (qVar.j()) {
                    return this;
                }
                m mVar53 = qVar.b;
                boolean zI6 = mVarJ53.i();
                h hVar7 = this.f89751a;
                if (!zI6) {
                    m mVar54 = mVarArr[0];
                    m mVar55 = qVar.f89752c;
                    m mVarH6 = qVar.h();
                    boolean zH14 = mVar54.h();
                    if (zH14) {
                        mVarJ25 = mVar53;
                        mVarJ26 = mVar55;
                    } else {
                        mVarJ25 = mVar53.j(mVar54);
                        mVarJ26 = mVar55.j(mVar54);
                    }
                    boolean zH15 = mVarH6.h();
                    if (zH15) {
                        mVarJ27 = mVar26;
                    } else {
                        mVarJ53 = mVarJ53.j(mVarH6);
                        mVarJ27 = mVar26.j(mVarH6);
                    }
                    m mVarA31 = mVarJ27.a(mVarJ26);
                    m mVarA32 = mVarJ53.a(mVarJ25);
                    if (!mVarA32.i()) {
                        if (mVar53.i()) {
                            q qVarN7 = n();
                            m mVar56 = qVarN7.b;
                            m mVarG7 = qVarN7.g();
                            m mVarD8 = mVarG7.a(mVar55).d(mVar56);
                            m mVarA33 = j4.o(mVarD8, mVarD8, mVar56).a(hVar7.b);
                            if (mVarA33.i()) {
                                return new o(hVar7, mVarA33, hVar7.f89735c.n(), i3);
                            }
                            m mVarA34 = mVarD8.j(mVar56.a(mVarA33)).a(mVarA33).a(mVarG7).d(mVarA33).a(mVarA33);
                            mVarJ28 = hVar7.j(a.b);
                            mVar12 = mVarA34;
                            mVar13 = mVarA33;
                        } else {
                            m mVarO8 = mVarA32.o();
                            m mVarJ82 = mVarA31.j(mVarJ53);
                            m mVarJ83 = mVarA31.j(mVarJ25);
                            m mVarJ84 = mVarJ82.j(mVarJ83);
                            if (mVarJ84.i()) {
                                return new o(hVar7, mVarJ84, hVar7.f89735c.n(), i3);
                            }
                            m mVarJ85 = mVarA31.j(mVarO8);
                            mVarJ28 = !zH15 ? mVarJ85.j(mVarH6) : mVarJ85;
                            m mVarP7 = mVarJ83.a(mVarO8).p(mVarJ28, mVar26.a(mVar54));
                            if (!zH14) {
                                mVarJ28 = mVarJ28.j(mVar54);
                            }
                            mVar12 = mVarP7;
                            mVar13 = mVarJ84;
                        }
                        return new o(hVar7, mVar13, mVar12, new m[]{mVarJ28}, 6);
                    }
                    if (mVarA31.i()) {
                        return w();
                    }
                } else if (!mVar53.i()) {
                    return qVar.a(this);
                }
                return hVar7.l();
            case 7:
                if (j()) {
                    return qVar;
                }
                if (qVar.j()) {
                    return this;
                }
                m mVar57 = qVar.b;
                boolean zI7 = mVarJ53.i();
                h hVar8 = this.f89751a;
                if (!zI7) {
                    m mVar58 = mVarArr[0];
                    m mVar59 = qVar.f89752c;
                    m mVarH7 = qVar.h();
                    boolean zH16 = mVar58.h();
                    if (zH16) {
                        mVarJ29 = mVar57;
                        mVarJ30 = mVar59;
                    } else {
                        mVarJ29 = mVar57.j(mVar58);
                        mVarJ30 = mVar59.j(mVar58);
                    }
                    boolean zH17 = mVarH7.h();
                    if (zH17) {
                        mVarJ31 = mVar26;
                    } else {
                        mVarJ53 = mVarJ53.j(mVarH7);
                        mVarJ31 = mVar26.j(mVarH7);
                    }
                    m mVarA35 = mVarJ31.a(mVarJ30);
                    m mVarA36 = mVarJ53.a(mVarJ29);
                    if (!mVarA36.i()) {
                        int i11 = 7;
                        if (mVar57.i()) {
                            q qVarN8 = n();
                            m mVar60 = qVarN8.b;
                            m mVarG8 = qVarN8.g();
                            m mVarD9 = mVarG8.a(mVar59).d(mVar60);
                            m mVarB2 = mVarD9.o().a(mVarD9).a(mVar60).b();
                            if (mVarB2.i()) {
                                return new o(hVar8, mVarB2, hVar8.f89735c.n(), i11);
                            }
                            m mVarA37 = mVarD9.j(mVar60.a(mVarB2)).a(mVarB2).a(mVarG8).d(mVarB2).a(mVarB2);
                            mVarJ32 = hVar8.j(a.b);
                            mVar14 = mVarA37;
                            mVar15 = mVarB2;
                        } else {
                            m mVarO9 = mVarA36.o();
                            m mVarJ86 = mVarA35.j(mVarJ53);
                            m mVarJ87 = mVarA35.j(mVarJ29);
                            m mVarJ88 = mVarJ86.j(mVarJ87);
                            if (mVarJ88.i()) {
                                return new o(hVar8, mVarJ88, hVar8.f89735c.n(), i11);
                            }
                            m mVarJ89 = mVarA35.j(mVarO9);
                            mVarJ32 = !zH17 ? mVarJ89.j(mVarH7) : mVarJ89;
                            m mVarP8 = mVarJ87.a(mVarO9).p(mVarJ32, mVar26.a(mVar58));
                            if (!zH16) {
                                mVarJ32 = mVarJ32.j(mVar58);
                            }
                            mVar14 = mVarP8;
                            mVar15 = mVarJ88;
                        }
                        return new o(hVar8, mVar15, mVar14, new m[]{mVarJ32}, 7);
                    }
                    if (mVarA35.i()) {
                        return w();
                    }
                } else if (!mVar57.i()) {
                    return qVar.a(this);
                }
                return hVar8.l();
            case 8:
                if (j()) {
                    return qVar;
                }
                if (qVar.j()) {
                    return this;
                }
                m mVar61 = qVar.b;
                boolean zI8 = mVarJ53.i();
                h hVar9 = this.f89751a;
                if (!zI8) {
                    m mVar62 = mVarArr[0];
                    m mVar63 = qVar.f89752c;
                    m mVarH8 = qVar.h();
                    boolean zH18 = mVar62.h();
                    if (zH18) {
                        mVarJ33 = mVar61;
                        mVarJ34 = mVar63;
                    } else {
                        mVarJ33 = mVar61.j(mVar62);
                        mVarJ34 = mVar63.j(mVar62);
                    }
                    boolean zH19 = mVarH8.h();
                    if (zH19) {
                        mVarJ35 = mVar26;
                    } else {
                        mVarJ53 = mVarJ53.j(mVarH8);
                        mVarJ35 = mVar26.j(mVarH8);
                    }
                    m mVarA38 = mVarJ35.a(mVarJ34);
                    m mVarA39 = mVarJ53.a(mVarJ33);
                    if (!mVarA39.i()) {
                        int i12 = 8;
                        if (mVar61.i()) {
                            q qVarN9 = n();
                            m mVar64 = qVarN9.b;
                            m mVarG9 = qVarN9.g();
                            m mVarD10 = mVarG9.a(mVar63).d(mVar64);
                            m mVarA40 = j4.o(mVarD10, mVarD10, mVar64).a(hVar9.b);
                            if (mVarA40.i()) {
                                return new o(hVar9, mVarA40, hVar9.f89735c.n(), i12);
                            }
                            m mVarA41 = mVarD10.j(mVar64.a(mVarA40)).a(mVarA40).a(mVarG9).d(mVarA40).a(mVarA40);
                            mVarJ36 = hVar9.j(a.b);
                            mVar16 = mVarA41;
                            mVar17 = mVarA40;
                        } else {
                            m mVarO10 = mVarA39.o();
                            m mVarJ90 = mVarA38.j(mVarJ53);
                            m mVarJ91 = mVarA38.j(mVarJ33);
                            m mVarJ92 = mVarJ90.j(mVarJ91);
                            if (mVarJ92.i()) {
                                return new o(hVar9, mVarJ92, hVar9.f89735c.n(), i12);
                            }
                            m mVarJ93 = mVarA38.j(mVarO10);
                            mVarJ36 = !zH19 ? mVarJ93.j(mVarH8) : mVarJ93;
                            m mVarP9 = mVarJ91.a(mVarO10).p(mVarJ36, mVar26.a(mVar62));
                            if (!zH18) {
                                mVarJ36 = mVarJ36.j(mVar62);
                            }
                            mVar16 = mVarP9;
                            mVar17 = mVarJ92;
                        }
                        return new o(hVar9, mVar17, mVar16, new m[]{mVarJ36}, 8);
                    }
                    if (mVarA38.i()) {
                        return w();
                    }
                } else if (!mVar61.i()) {
                    return qVar.a(this);
                }
                return hVar9.l();
            case 9:
                if (j()) {
                    return qVar;
                }
                if (qVar.j()) {
                    return this;
                }
                m mVar65 = qVar.b;
                boolean zI9 = mVarJ53.i();
                h hVar10 = this.f89751a;
                if (!zI9) {
                    m mVar66 = mVarArr[0];
                    m mVar67 = qVar.f89752c;
                    m mVarH9 = qVar.h();
                    boolean zH20 = mVar66.h();
                    if (zH20) {
                        mVarJ37 = mVar65;
                        mVarJ38 = mVar67;
                    } else {
                        mVarJ37 = mVar65.j(mVar66);
                        mVarJ38 = mVar67.j(mVar66);
                    }
                    boolean zH21 = mVarH9.h();
                    if (zH21) {
                        mVarJ39 = mVar26;
                    } else {
                        mVarJ53 = mVarJ53.j(mVarH9);
                        mVarJ39 = mVar26.j(mVarH9);
                    }
                    m mVarA42 = mVarJ39.a(mVarJ38);
                    m mVarA43 = mVarJ53.a(mVarJ37);
                    if (!mVarA43.i()) {
                        if (mVar65.i()) {
                            q qVarN10 = n();
                            m mVar68 = qVarN10.b;
                            m mVarG10 = qVarN10.g();
                            m mVarD11 = mVarG10.a(mVar67).d(mVar68);
                            m mVarA44 = j4.o(mVarD11, mVarD11, mVar68).a(hVar10.b);
                            if (mVarA44.i()) {
                                return new o(hVar10, mVarA44, hVar10.f89735c.n(), i4);
                            }
                            m mVarA45 = mVarD11.j(mVar68.a(mVarA44)).a(mVarA44).a(mVarG10).d(mVarA44).a(mVarA44);
                            mVarJ40 = hVar10.j(a.b);
                            mVar18 = mVarA45;
                            mVar19 = mVarA44;
                        } else {
                            m mVarO11 = mVarA43.o();
                            m mVarJ94 = mVarA42.j(mVarJ53);
                            m mVarJ95 = mVarA42.j(mVarJ37);
                            m mVarJ96 = mVarJ94.j(mVarJ95);
                            if (mVarJ96.i()) {
                                return new o(hVar10, mVarJ96, hVar10.f89735c.n(), i4);
                            }
                            m mVarJ97 = mVarA42.j(mVarO11);
                            mVarJ40 = !zH21 ? mVarJ97.j(mVarH9) : mVarJ97;
                            m mVarP10 = mVarJ95.a(mVarO11).p(mVarJ40, mVar26.a(mVar66));
                            if (!zH20) {
                                mVarJ40 = mVarJ40.j(mVar66);
                            }
                            mVar18 = mVarP10;
                            mVar19 = mVarJ96;
                        }
                        return new o(hVar10, mVar19, mVar18, new m[]{mVarJ40}, 9);
                    }
                    if (mVarA42.i()) {
                        return w();
                    }
                } else if (!mVar65.i()) {
                    return qVar.a(this);
                }
                return hVar10.l();
            case 10:
                if (j()) {
                    return qVar;
                }
                if (qVar.j()) {
                    return this;
                }
                m mVar69 = qVar.b;
                boolean zI10 = mVarJ53.i();
                h hVar11 = this.f89751a;
                if (!zI10) {
                    m mVar70 = mVarArr[0];
                    m mVar71 = qVar.f89752c;
                    m mVarH10 = qVar.h();
                    boolean zH22 = mVar70.h();
                    if (zH22) {
                        mVarJ41 = mVar69;
                        mVarJ42 = mVar71;
                    } else {
                        mVarJ41 = mVar69.j(mVar70);
                        mVarJ42 = mVar71.j(mVar70);
                    }
                    boolean zH23 = mVarH10.h();
                    if (zH23) {
                        mVarJ43 = mVar26;
                    } else {
                        mVarJ53 = mVarJ53.j(mVarH10);
                        mVarJ43 = mVar26.j(mVarH10);
                    }
                    m mVarA46 = mVarJ43.a(mVarJ42);
                    m mVarA47 = mVarJ53.a(mVarJ41);
                    if (!mVarA47.i()) {
                        int i13 = 10;
                        if (mVar69.i()) {
                            q qVarN11 = n();
                            m mVar72 = qVarN11.b;
                            m mVarG11 = qVarN11.g();
                            m mVarD12 = mVarG11.a(mVar71).d(mVar72);
                            m mVarO12 = j4.o(mVarD12, mVarD12, mVar72);
                            if (mVarO12.i()) {
                                return new o(hVar11, mVarO12, hVar11.f89735c, i13);
                            }
                            m mVarA48 = mVarD12.j(mVar72.a(mVarO12)).a(mVarO12).a(mVarG11).d(mVarO12).a(mVarO12);
                            mVarJ44 = hVar11.j(a.b);
                            mVar20 = mVarA48;
                            mVar21 = mVarO12;
                        } else {
                            m mVarO13 = mVarA47.o();
                            m mVarJ98 = mVarA46.j(mVarJ53);
                            m mVarJ99 = mVarA46.j(mVarJ41);
                            m mVarJ100 = mVarJ98.j(mVarJ99);
                            if (mVarJ100.i()) {
                                return new o(hVar11, mVarJ100, hVar11.f89735c, i13);
                            }
                            m mVarJ101 = mVarA46.j(mVarO13);
                            mVarJ44 = !zH23 ? mVarJ101.j(mVarH10) : mVarJ101;
                            m mVarP11 = mVarJ99.a(mVarO13).p(mVarJ44, mVar26.a(mVar70));
                            if (!zH22) {
                                mVarJ44 = mVarJ44.j(mVar70);
                            }
                            mVar20 = mVarP11;
                            mVar21 = mVarJ100;
                        }
                        return new o(hVar11, mVar21, mVar20, new m[]{mVarJ44}, 10);
                    }
                    if (mVarA46.i()) {
                        return w();
                    }
                } else if (!mVar69.i()) {
                    return qVar.a(this);
                }
                return hVar11.l();
            case 11:
                if (j()) {
                    return qVar;
                }
                if (qVar.j()) {
                    return this;
                }
                m mVar73 = qVar.b;
                boolean zI11 = mVarJ53.i();
                h hVar12 = this.f89751a;
                if (!zI11) {
                    m mVar74 = mVarArr[0];
                    m mVar75 = qVar.f89752c;
                    m mVarH11 = qVar.h();
                    boolean zH24 = mVar74.h();
                    if (zH24) {
                        mVarJ45 = mVar73;
                        mVarJ46 = mVar75;
                    } else {
                        mVarJ45 = mVar73.j(mVar74);
                        mVarJ46 = mVar75.j(mVar74);
                    }
                    boolean zH25 = mVarH11.h();
                    if (zH25) {
                        mVarJ47 = mVar26;
                    } else {
                        mVarJ53 = mVarJ53.j(mVarH11);
                        mVarJ47 = mVar26.j(mVarH11);
                    }
                    m mVarA49 = mVarJ47.a(mVarJ46);
                    m mVarA50 = mVarJ53.a(mVarJ45);
                    if (!mVarA50.i()) {
                        int i14 = 11;
                        if (mVar73.i()) {
                            q qVarN12 = n();
                            m mVar76 = qVarN12.b;
                            m mVarG12 = qVarN12.g();
                            m mVarD13 = mVarG12.a(mVar75).d(mVar76);
                            m mVarB3 = mVarD13.o().a(mVarD13).a(mVar76).b();
                            if (mVarB3.i()) {
                                return new o(hVar12, mVarB3, hVar12.f89735c.n(), i14);
                            }
                            m mVarA51 = mVarD13.j(mVar76.a(mVarB3)).a(mVarB3).a(mVarG12).d(mVarB3).a(mVarB3);
                            mVarJ48 = hVar12.j(a.b);
                            mVar22 = mVarA51;
                            mVar23 = mVarB3;
                        } else {
                            m mVarO14 = mVarA50.o();
                            m mVarJ102 = mVarA49.j(mVarJ53);
                            m mVarJ103 = mVarA49.j(mVarJ45);
                            m mVarJ104 = mVarJ102.j(mVarJ103);
                            if (mVarJ104.i()) {
                                return new o(hVar12, mVarJ104, hVar12.f89735c.n(), i14);
                            }
                            m mVarJ105 = mVarA49.j(mVarO14);
                            mVarJ48 = !zH25 ? mVarJ105.j(mVarH11) : mVarJ105;
                            m mVarP12 = mVarJ103.a(mVarO14).p(mVarJ48, mVar26.a(mVar74));
                            if (!zH24) {
                                mVarJ48 = mVarJ48.j(mVar74);
                            }
                            mVar22 = mVarP12;
                            mVar23 = mVarJ104;
                        }
                        return new o(hVar12, mVar23, mVar22, new m[]{mVarJ48}, 11);
                    }
                    if (mVarA49.i()) {
                        return w();
                    }
                } else if (!mVar73.i()) {
                    return qVar.a(this);
                }
                return hVar12.l();
            case 12:
                if (j()) {
                    return qVar;
                }
                if (qVar.j()) {
                    return this;
                }
                m mVar77 = qVar.b;
                boolean zI12 = mVarJ53.i();
                h hVar13 = this.f89751a;
                if (!zI12) {
                    m mVar78 = mVarArr[0];
                    m mVar79 = qVar.f89752c;
                    m mVarH12 = qVar.h();
                    boolean zH26 = mVar78.h();
                    if (zH26) {
                        mVarJ49 = mVar77;
                        mVarJ50 = mVar79;
                    } else {
                        mVarJ49 = mVar77.j(mVar78);
                        mVarJ50 = mVar79.j(mVar78);
                    }
                    boolean zH27 = mVarH12.h();
                    if (zH27) {
                        mVarJ51 = mVar26;
                    } else {
                        mVarJ53 = mVarJ53.j(mVarH12);
                        mVarJ51 = mVar26.j(mVarH12);
                    }
                    m mVarA52 = mVarJ51.a(mVarJ50);
                    m mVarA53 = mVarJ53.a(mVarJ49);
                    if (!mVarA53.i()) {
                        int i15 = 12;
                        if (mVar77.i()) {
                            q qVarN13 = n();
                            m mVar80 = qVarN13.b;
                            m mVarG13 = qVarN13.g();
                            m mVarD14 = mVarG13.a(mVar79).d(mVar80);
                            m mVarO15 = j4.o(mVarD14, mVarD14, mVar80);
                            if (mVarO15.i()) {
                                return new o(hVar13, mVarO15, hVar13.f89735c, i15);
                            }
                            m mVarA54 = mVarD14.j(mVar80.a(mVarO15)).a(mVarO15).a(mVarG13).d(mVarO15).a(mVarO15);
                            mVarJ52 = hVar13.j(a.b);
                            mVar24 = mVarA54;
                            mVar25 = mVarO15;
                        } else {
                            m mVarO16 = mVarA53.o();
                            m mVarJ106 = mVarA52.j(mVarJ53);
                            m mVarJ107 = mVarA52.j(mVarJ49);
                            m mVarJ108 = mVarJ106.j(mVarJ107);
                            if (mVarJ108.i()) {
                                return new o(hVar13, mVarJ108, hVar13.f89735c, i15);
                            }
                            m mVarJ109 = mVarA52.j(mVarO16);
                            mVarJ52 = !zH27 ? mVarJ109.j(mVarH12) : mVarJ109;
                            m mVarP13 = mVarJ107.a(mVarO16).p(mVarJ52, mVar26.a(mVar78));
                            if (!zH26) {
                                mVarJ52 = mVarJ52.j(mVar78);
                            }
                            mVar24 = mVarP13;
                            mVar25 = mVarJ108;
                        }
                        return new o(hVar13, mVar25, mVar24, new m[]{mVarJ52}, 12);
                    }
                    if (mVarA52.i()) {
                        return w();
                    }
                } else if (!mVar77.i()) {
                    return qVar.a(this);
                }
                return hVar13.l();
            case 13:
                return y(qVar);
            case 14:
                return z(qVar);
            case 15:
                return A(qVar);
            case 16:
                return B(qVar);
            case 17:
                return C(qVar);
            default:
                if (j()) {
                    return qVar;
                }
                if (qVar.j()) {
                    return this;
                }
                x0 x0Var4 = (x0) mVarJ53;
                x0 x0Var5 = (x0) qVar.b;
                boolean zS = in.swiggy.android.widget.grid.meals.view.di.a.s(x0Var4.f89708g);
                h hVar14 = this.f89751a;
                if (!zS) {
                    x0 x0Var6 = (x0) mVar26;
                    x0 x0Var7 = (x0) mVarArr[0];
                    x0 x0Var8 = (x0) qVar.f89752c;
                    x0 x0Var9 = (x0) qVar.h();
                    long[] jArr4 = new long[9];
                    long[] jArr5 = new long[9];
                    long[] jArr6 = new long[9];
                    long[] jArr7 = new long[9];
                    boolean zH28 = x0Var7.h();
                    long[] jArr8 = x0Var7.f89708g;
                    long[] jArrK = zH28 ? null : org.bouncycastle.math.ec.custom.sec.f.K(jArr8);
                    if (jArrK == null) {
                        jArr2 = x0Var5.f89708g;
                        jArr = x0Var8.f89708g;
                    } else {
                        org.bouncycastle.math.ec.custom.sec.f.J(x0Var5.f89708g, jArrK, jArr5);
                        org.bouncycastle.math.ec.custom.sec.f.J(x0Var8.f89708g, jArrK, jArr7);
                        jArr = jArr7;
                        jArr2 = jArr5;
                    }
                    long[] jArrK2 = x0Var9.h() ? null : org.bouncycastle.math.ec.custom.sec.f.K(x0Var9.f89708g);
                    long[] jArr9 = x0Var4.f89708g;
                    if (jArrK2 == null) {
                        jArr3 = x0Var6.f89708g;
                    } else {
                        org.bouncycastle.math.ec.custom.sec.f.J(jArr9, jArrK2, jArr4);
                        org.bouncycastle.math.ec.custom.sec.f.J(x0Var6.f89708g, jArrK2, jArr6);
                        jArr9 = jArr4;
                        jArr3 = jArr6;
                    }
                    org.bouncycastle.math.ec.custom.sec.f.a(jArr3, jArr, jArr6);
                    org.bouncycastle.math.ec.custom.sec.f.a(jArr9, jArr2, jArr7);
                    if (!in.swiggy.android.widget.grid.meals.view.di.a.s(jArr7)) {
                        int i16 = 18;
                        if (in.swiggy.android.widget.grid.meals.view.di.a.s(x0Var5.f89708g)) {
                            q qVarN14 = n();
                            x0 x0Var10 = (x0) qVarN14.b;
                            m mVarG14 = qVarN14.g();
                            m mVarD15 = mVarG14.a(x0Var8).d(x0Var10);
                            x0Var = (x0) mVarD15.o().a(mVarD15).a(x0Var10).b();
                            if (in.swiggy.android.widget.grid.meals.view.di.a.s(x0Var.f89708g)) {
                                return new o(hVar14, x0Var, a1.f89591m, i16);
                            }
                            x0 x0Var11 = (x0) mVarD15.j(x0Var10.a(x0Var)).a(x0Var).a(mVarG14).d(x0Var).a(x0Var);
                            x0Var3 = (x0) hVar14.j(a.b);
                            x0Var2 = x0Var11;
                        } else {
                            org.bouncycastle.math.ec.custom.sec.f.d0(jArr7, jArr7);
                            long[] jArrK3 = org.bouncycastle.math.ec.custom.sec.f.K(jArr6);
                            org.bouncycastle.math.ec.custom.sec.f.J(jArr9, jArrK3, jArr4);
                            org.bouncycastle.math.ec.custom.sec.f.J(jArr2, jArrK3, jArr5);
                            x0Var = new x0(jArr4);
                            org.bouncycastle.math.ec.custom.sec.f.D(jArr4, jArr5, jArr4);
                            if (in.swiggy.android.widget.grid.meals.view.di.a.s(jArr4)) {
                                return new o(hVar14, x0Var, a1.f89591m, i16);
                            }
                            x0 x0Var12 = new x0(jArr6);
                            org.bouncycastle.math.ec.custom.sec.f.J(jArr7, jArrK3, jArr6);
                            if (jArrK2 != null) {
                                org.bouncycastle.math.ec.custom.sec.f.J(jArr6, jArrK2, jArr6);
                            }
                            long[] jArr10 = new long[18];
                            org.bouncycastle.math.ec.custom.sec.f.a(jArr5, jArr7, jArr7);
                            long[] jArr11 = new long[18];
                            org.bouncycastle.math.ec.custom.sec.f.x(jArr7, jArr11);
                            org.bouncycastle.math.ec.custom.sec.f.f(jArr10, jArr11, jArr10);
                            org.bouncycastle.math.ec.custom.sec.f.a(x0Var6.f89708g, jArr8, jArr7);
                            org.bouncycastle.math.ec.custom.sec.f.I(jArr7, jArr6, jArr10);
                            x0 x0Var13 = new x0(jArr7);
                            org.bouncycastle.math.ec.custom.sec.f.Q(jArr10, jArr7);
                            if (jArrK != null) {
                                org.bouncycastle.math.ec.custom.sec.f.J(jArr6, jArrK, jArr6);
                            }
                            x0Var2 = x0Var13;
                            x0Var3 = x0Var12;
                        }
                        return new o(hVar14, x0Var, x0Var2, new m[]{x0Var3}, 18);
                    }
                    if (in.swiggy.android.widget.grid.meals.view.di.a.s(jArr6)) {
                        return w();
                    }
                } else if (!in.swiggy.android.widget.grid.meals.view.di.a.s(x0Var5.f89708g)) {
                    return qVar.a(this);
                }
                return hVar14.l();
        }
    }

    @Override // org.bouncycastle.math.ec.q
    public final m g() {
        int i2 = this.f89748g;
        m[] mVarArr = this.f89753d;
        m mVar = this.f89752c;
        m mVar2 = this.b;
        switch (i2) {
            case 0:
                int iE = e();
                if ((iE != 5 && iE != 6) || j() || mVar2.i()) {
                    return mVar;
                }
                m mVarJ = mVar.a(mVar2).j(mVar2);
                if (6 != iE) {
                    return mVarJ;
                }
                m mVar3 = mVarArr[0];
                return !mVar3.h() ? mVarJ.d(mVar3) : mVarJ;
            case 1:
                if (j() || mVar2.i()) {
                    return mVar;
                }
                m mVarJ2 = mVar.a(mVar2).j(mVar2);
                m mVar4 = mVarArr[0];
                return !mVar4.h() ? mVarJ2.d(mVar4) : mVarJ2;
            case 2:
                if (j() || mVar2.i()) {
                    return mVar;
                }
                m mVarJ3 = mVar.a(mVar2).j(mVar2);
                m mVar5 = mVarArr[0];
                return !mVar5.h() ? mVarJ3.d(mVar5) : mVarJ3;
            case 3:
                if (j() || mVar2.i()) {
                    return mVar;
                }
                m mVarJ4 = mVar.a(mVar2).j(mVar2);
                m mVar6 = mVarArr[0];
                return !mVar6.h() ? mVarJ4.d(mVar6) : mVarJ4;
            case 4:
                if (j() || mVar2.i()) {
                    return mVar;
                }
                m mVarJ5 = mVar.a(mVar2).j(mVar2);
                m mVar7 = mVarArr[0];
                return !mVar7.h() ? mVarJ5.d(mVar7) : mVarJ5;
            case 5:
                if (j() || mVar2.i()) {
                    return mVar;
                }
                m mVarJ6 = mVar.a(mVar2).j(mVar2);
                m mVar8 = mVarArr[0];
                return !mVar8.h() ? mVarJ6.d(mVar8) : mVarJ6;
            case 6:
                if (j() || mVar2.i()) {
                    return mVar;
                }
                m mVarJ7 = mVar.a(mVar2).j(mVar2);
                m mVar9 = mVarArr[0];
                return !mVar9.h() ? mVarJ7.d(mVar9) : mVarJ7;
            case 7:
                if (j() || mVar2.i()) {
                    return mVar;
                }
                m mVarJ8 = mVar.a(mVar2).j(mVar2);
                m mVar10 = mVarArr[0];
                return !mVar10.h() ? mVarJ8.d(mVar10) : mVarJ8;
            case 8:
                if (j() || mVar2.i()) {
                    return mVar;
                }
                m mVarJ9 = mVar.a(mVar2).j(mVar2);
                m mVar11 = mVarArr[0];
                return !mVar11.h() ? mVarJ9.d(mVar11) : mVarJ9;
            case 9:
                if (j() || mVar2.i()) {
                    return mVar;
                }
                m mVarJ10 = mVar.a(mVar2).j(mVar2);
                m mVar12 = mVarArr[0];
                return !mVar12.h() ? mVarJ10.d(mVar12) : mVarJ10;
            case 10:
                if (j() || mVar2.i()) {
                    return mVar;
                }
                m mVarJ11 = mVar.a(mVar2).j(mVar2);
                m mVar13 = mVarArr[0];
                return !mVar13.h() ? mVarJ11.d(mVar13) : mVarJ11;
            case 11:
                if (j() || mVar2.i()) {
                    return mVar;
                }
                m mVarJ12 = mVar.a(mVar2).j(mVar2);
                m mVar14 = mVarArr[0];
                return !mVar14.h() ? mVarJ12.d(mVar14) : mVarJ12;
            case 12:
                if (j() || mVar2.i()) {
                    return mVar;
                }
                m mVarJ13 = mVar.a(mVar2).j(mVar2);
                m mVar15 = mVarArr[0];
                return !mVar15.h() ? mVarJ13.d(mVar15) : mVarJ13;
            case 13:
                if (j() || mVar2.i()) {
                    return mVar;
                }
                m mVarJ14 = mVar.a(mVar2).j(mVar2);
                m mVar16 = mVarArr[0];
                return !mVar16.h() ? mVarJ14.d(mVar16) : mVarJ14;
            case 14:
                if (j() || mVar2.i()) {
                    return mVar;
                }
                m mVarJ15 = mVar.a(mVar2).j(mVar2);
                m mVar17 = mVarArr[0];
                return !mVar17.h() ? mVarJ15.d(mVar17) : mVarJ15;
            case 15:
                if (j() || mVar2.i()) {
                    return mVar;
                }
                m mVarJ16 = mVar.a(mVar2).j(mVar2);
                m mVar18 = mVarArr[0];
                return !mVar18.h() ? mVarJ16.d(mVar18) : mVarJ16;
            case 16:
                if (j() || mVar2.i()) {
                    return mVar;
                }
                m mVarJ17 = mVar.a(mVar2).j(mVar2);
                m mVar19 = mVarArr[0];
                return !mVar19.h() ? mVarJ17.d(mVar19) : mVarJ17;
            case 17:
                if (j() || mVar2.i()) {
                    return mVar;
                }
                m mVarJ18 = mVar.a(mVar2).j(mVar2);
                m mVar20 = mVarArr[0];
                return !mVar20.h() ? mVarJ18.d(mVar20) : mVarJ18;
            default:
                if (j() || mVar2.i()) {
                    return mVar;
                }
                m mVarJ19 = mVar.a(mVar2).j(mVar2);
                m mVar21 = mVarArr[0];
                return !mVar21.h() ? mVarJ19.d(mVar21) : mVarJ19;
        }
    }

    @Override // org.bouncycastle.math.ec.q
    public final q m() {
        o oVar;
        int i2 = this.f89748g;
        m[] mVarArr = this.f89753d;
        m mVar = this.f89752c;
        int i3 = 0;
        switch (i2) {
            case 0:
                if (j()) {
                    return this;
                }
                m mVar2 = this.b;
                if (mVar2.i()) {
                    return this;
                }
                int iE = e();
                h hVar = this.f89751a;
                if (iE == 0) {
                    return new o(hVar, mVar2, mVar.a(mVar2), i3);
                }
                if (iE == 1) {
                    oVar = new o(hVar, mVar2, mVar.a(mVar2), new m[]{mVarArr[0]}, 0);
                } else {
                    if (iE == 5) {
                        return new o(hVar, mVar2, mVar.b(), i3);
                    }
                    if (iE != 6) {
                        defpackage.e.f("unsupported coordinate system");
                        return null;
                    }
                    m mVar3 = mVarArr[0];
                    oVar = new o(hVar, mVar2, mVar.a(mVar3), new m[]{mVar3}, 0);
                }
                return oVar;
            case 1:
                if (j()) {
                    return this;
                }
                m mVar4 = this.b;
                if (mVar4.i()) {
                    return this;
                }
                m mVar5 = mVarArr[0];
                return new o(this.f89751a, mVar4, mVar.a(mVar5), new m[]{mVar5}, 1);
            case 2:
                if (j()) {
                    return this;
                }
                m mVar6 = this.b;
                if (mVar6.i()) {
                    return this;
                }
                m mVar7 = mVarArr[0];
                return new o(this.f89751a, mVar6, mVar.a(mVar7), new m[]{mVar7}, 2);
            case 3:
                if (j()) {
                    return this;
                }
                m mVar8 = this.b;
                if (mVar8.i()) {
                    return this;
                }
                m mVar9 = mVarArr[0];
                return new o(this.f89751a, mVar8, mVar.a(mVar9), new m[]{mVar9}, 3);
            case 4:
                if (j()) {
                    return this;
                }
                m mVar10 = this.b;
                if (mVar10.i()) {
                    return this;
                }
                m mVar11 = mVarArr[0];
                return new o(this.f89751a, mVar10, mVar.a(mVar11), new m[]{mVar11}, 4);
            case 5:
                if (j()) {
                    return this;
                }
                m mVar12 = this.b;
                if (mVar12.i()) {
                    return this;
                }
                m mVar13 = mVarArr[0];
                return new o(this.f89751a, mVar12, mVar.a(mVar13), new m[]{mVar13}, 5);
            case 6:
                if (j()) {
                    return this;
                }
                m mVar14 = this.b;
                if (mVar14.i()) {
                    return this;
                }
                m mVar15 = mVarArr[0];
                return new o(this.f89751a, mVar14, mVar.a(mVar15), new m[]{mVar15}, 6);
            case 7:
                if (j()) {
                    return this;
                }
                m mVar16 = this.b;
                if (mVar16.i()) {
                    return this;
                }
                m mVar17 = mVarArr[0];
                return new o(this.f89751a, mVar16, mVar.a(mVar17), new m[]{mVar17}, 7);
            case 8:
                if (j()) {
                    return this;
                }
                m mVar18 = this.b;
                if (mVar18.i()) {
                    return this;
                }
                m mVar19 = mVarArr[0];
                return new o(this.f89751a, mVar18, mVar.a(mVar19), new m[]{mVar19}, 8);
            case 9:
                if (j()) {
                    return this;
                }
                m mVar20 = this.b;
                if (mVar20.i()) {
                    return this;
                }
                m mVar21 = mVarArr[0];
                return new o(this.f89751a, mVar20, mVar.a(mVar21), new m[]{mVar21}, 9);
            case 10:
                if (j()) {
                    return this;
                }
                m mVar22 = this.b;
                if (mVar22.i()) {
                    return this;
                }
                m mVar23 = mVarArr[0];
                return new o(this.f89751a, mVar22, mVar.a(mVar23), new m[]{mVar23}, 10);
            case 11:
                if (j()) {
                    return this;
                }
                m mVar24 = this.b;
                if (mVar24.i()) {
                    return this;
                }
                m mVar25 = mVarArr[0];
                return new o(this.f89751a, mVar24, mVar.a(mVar25), new m[]{mVar25}, 11);
            case 12:
                if (j()) {
                    return this;
                }
                m mVar26 = this.b;
                if (mVar26.i()) {
                    return this;
                }
                m mVar27 = mVarArr[0];
                return new o(this.f89751a, mVar26, mVar.a(mVar27), new m[]{mVar27}, 12);
            case 13:
                if (j()) {
                    return this;
                }
                m mVar28 = this.b;
                if (mVar28.i()) {
                    return this;
                }
                m mVar29 = mVarArr[0];
                return new o(this.f89751a, mVar28, mVar.a(mVar29), new m[]{mVar29}, 13);
            case 14:
                if (j()) {
                    return this;
                }
                m mVar30 = this.b;
                if (mVar30.i()) {
                    return this;
                }
                m mVar31 = mVarArr[0];
                return new o(this.f89751a, mVar30, mVar.a(mVar31), new m[]{mVar31}, 14);
            case 15:
                if (j()) {
                    return this;
                }
                m mVar32 = this.b;
                if (mVar32.i()) {
                    return this;
                }
                m mVar33 = mVarArr[0];
                return new o(this.f89751a, mVar32, mVar.a(mVar33), new m[]{mVar33}, 15);
            case 16:
                if (j()) {
                    return this;
                }
                m mVar34 = this.b;
                if (mVar34.i()) {
                    return this;
                }
                m mVar35 = mVarArr[0];
                return new o(this.f89751a, mVar34, mVar.a(mVar35), new m[]{mVar35}, 16);
            case 17:
                if (j()) {
                    return this;
                }
                m mVar36 = this.b;
                if (mVar36.i()) {
                    return this;
                }
                m mVar37 = mVarArr[0];
                return new o(this.f89751a, mVar36, mVar.a(mVar37), new m[]{mVar37}, 17);
            default:
                if (j()) {
                    return this;
                }
                m mVar38 = this.b;
                if (mVar38.i()) {
                    return this;
                }
                m mVar39 = mVarArr[0];
                return new o(this.f89751a, mVar38, mVar.a(mVar39), new m[]{mVar39}, 18);
        }
    }

    @Override // org.bouncycastle.math.ec.q
    public final boolean p() {
        m mVarL;
        m mVarP;
        h hVar = this.f89751a;
        m mVarJ = hVar.b;
        m mVarJ2 = hVar.f89735c;
        int i2 = hVar.f89738f;
        m mVar = this.f89752c;
        m[] mVarArr = this.f89753d;
        m mVar2 = this.b;
        if (i2 != 6) {
            m mVarJ3 = mVar.a(mVar2).j(mVar);
            if (i2 != 0) {
                if (i2 != 1) {
                    defpackage.e.f("unsupported coordinate system");
                    return false;
                }
                m mVar3 = mVarArr[0];
                if (!mVar3.h()) {
                    m mVarJ4 = mVar3.j(mVar3.o());
                    mVarJ3 = mVarJ3.j(mVar3);
                    mVarJ = mVarJ.j(mVar3);
                    mVarJ2 = mVarJ2.j(mVarJ4);
                }
            }
            return mVarJ3.equals(mVar2.a(mVarJ).j(mVar2.o()).a(mVarJ2));
        }
        m mVar4 = mVarArr[0];
        boolean zH = mVar4.h();
        if (mVar2.i()) {
            m mVarO = mVar.o();
            if (!zH) {
                mVarJ2 = mVarJ2.j(mVar4.o());
            }
            return mVarO.equals(mVarJ2);
        }
        m mVarO2 = mVar2.o();
        if (zH) {
            mVarL = j4.o(mVar, mVar, mVarJ);
            mVarP = mVarO2.o().a(mVarJ2);
        } else {
            m mVarO3 = mVar4.o();
            m mVarO4 = mVarO3.o();
            mVarL = mVar.a(mVar4).l(mVar, mVarJ, mVarO3);
            mVarP = mVarO2.p(mVarJ2, mVarO4);
        }
        return mVarL.j(mVarO2).equals(mVarP);
    }

    @Override // org.bouncycastle.math.ec.q
    public final boolean q() {
        h hVar = this.f89751a;
        BigInteger bigInteger = hVar.f89737e;
        if (a.f89547c.equals(bigInteger)) {
            q qVarN = n();
            qVarN.b();
            return ((i) qVarN.b).w() != 0;
        }
        if (!a.f89549e.equals(bigInteger)) {
            return super.q();
        }
        q qVarN2 = n();
        qVarN2.b();
        m mVar = qVarN2.b;
        m mVarU = ((c) hVar).u(mVar.a(hVar.b));
        if (mVarU == null) {
            return false;
        }
        return ((i) mVar.j(mVarU).a(qVarN2.d())).w() == 0;
    }

    @Override // org.bouncycastle.math.ec.q
    public final q r(m mVar) {
        if (j()) {
            return this;
        }
        int iE = e();
        h hVar = this.f89751a;
        m[] mVarArr = this.f89753d;
        m mVar2 = this.f89752c;
        m mVar3 = this.b;
        if (iE == 5) {
            return hVar.f(mVar3, mVar2.a(mVar3).d(mVar).a(mVar3.j(mVar)), mVarArr);
        }
        if (iE != 6) {
            return super.r(mVar);
        }
        m mVar4 = mVarArr[0];
        m mVarJ = mVar3.j(mVar.o());
        return hVar.f(mVarJ, mVar2.a(mVar3).a(mVarJ), new m[]{mVar4.j(mVar)});
    }

    @Override // org.bouncycastle.math.ec.q
    public final q s(m mVar) {
        if (j()) {
            return this;
        }
        int iE = e();
        if (iE != 5 && iE != 6) {
            return super.s(mVar);
        }
        m mVar2 = this.f89752c;
        m mVar3 = this.b;
        return this.f89751a.f(mVar3, mVar2.a(mVar3).j(mVar).a(mVar3), this.f89753d);
    }

    @Override // org.bouncycastle.math.ec.q
    public final q t(q qVar) {
        return qVar.j() ? this : a(qVar.m());
    }

    @Override // org.bouncycastle.math.ec.q
    public final q w() {
        o oVar;
        m mVarA;
        int i2 = this.f89748g;
        int i3 = 6;
        int i4 = 9;
        int i5 = 1;
        m[] mVarArr = this.f89753d;
        m mVarJ = this.f89752c;
        m mVarJ2 = this.b;
        int i6 = 0;
        switch (i2) {
            case 0:
                if (j()) {
                    return this;
                }
                boolean zI = mVarJ2.i();
                h hVar = this.f89751a;
                if (zI) {
                    return hVar.l();
                }
                int i7 = hVar.f89738f;
                if (i7 == 0) {
                    m mVarA2 = mVarJ.d(mVarJ2).a(mVarJ2);
                    m mVarA3 = mVarA2.o().a(mVarA2).a(hVar.b);
                    return new o(hVar, mVarA3, mVarJ2.p(mVarA3, mVarA2.b()), i6);
                }
                if (i7 == 1) {
                    m mVar = mVarArr[0];
                    boolean zH = mVar.h();
                    m mVarJ3 = zH ? mVarJ2 : mVarJ2.j(mVar);
                    if (!zH) {
                        mVarJ = mVarJ.j(mVar);
                    }
                    m mVarO = mVarJ2.o();
                    m mVarA4 = mVarO.a(mVarJ);
                    m mVarO2 = mVarJ3.o();
                    m mVarA5 = mVarA4.a(mVarJ3);
                    m mVarL = mVarA5.l(mVarA4, mVarO2, hVar.b);
                    oVar = new o(hVar, mVarJ3.j(mVarL), mVarO.o().l(mVarJ3, mVarL, mVarA5), new m[]{mVarJ3.j(mVarO2)}, 0);
                } else {
                    if (i7 != 6) {
                        defpackage.e.f("unsupported coordinate system");
                        return null;
                    }
                    m mVar2 = mVarArr[0];
                    boolean zH2 = mVar2.h();
                    m mVarJ4 = zH2 ? mVarJ : mVarJ.j(mVar2);
                    m mVarO3 = zH2 ? mVar2 : mVar2.o();
                    m mVar3 = hVar.b;
                    m mVarJ5 = zH2 ? mVar3 : mVar3.j(mVarO3);
                    m mVarO4 = j4.o(mVarJ, mVarJ4, mVarJ5);
                    if (mVarO4.i()) {
                        return new o(hVar, mVarO4, hVar.f89735c.n(), i6);
                    }
                    m mVarO5 = mVarO4.o();
                    m mVarJ6 = zH2 ? mVarO4 : mVarO4.j(mVarO3);
                    m mVar4 = hVar.f89735c;
                    if (mVar4.c() < (hVar.k() >> 1)) {
                        m mVarO6 = mVarJ.a(mVarJ2).o();
                        mVarA = mVarO6.a(mVarO4).a(mVarO3).j(mVarO6).a(mVar4.h() ? mVarJ5.a(mVarO3).o() : mVarJ5.p(mVar4, mVarO3.o())).a(mVarO5);
                        if (!mVar3.i()) {
                            if (!mVar3.h()) {
                                mVarA = mVarA.a(mVar3.b().j(mVarJ6));
                            }
                        }
                        oVar = new o(hVar, mVarO5, mVarA, new m[]{mVarJ6}, 0);
                    } else {
                        if (!zH2) {
                            mVarJ2 = mVarJ2.j(mVar2);
                        }
                        mVarA = mVarJ2.p(mVarO4, mVarJ4).a(mVarO5);
                    }
                    mVarA = mVarA.a(mVarJ6);
                    oVar = new o(hVar, mVarO5, mVarA, new m[]{mVarJ6}, 0);
                }
                return oVar;
            case 1:
                if (j()) {
                    return this;
                }
                boolean zI2 = mVarJ2.i();
                h hVar2 = this.f89751a;
                if (zI2) {
                    return hVar2.l();
                }
                m mVar5 = mVarArr[0];
                boolean zH3 = mVar5.h();
                m mVarJ7 = zH3 ? mVarJ : mVarJ.j(mVar5);
                m mVarO7 = zH3 ? mVar5 : mVar5.o();
                m mVarJ8 = hVar2.b;
                if (!zH3) {
                    mVarJ8 = mVarJ8.j(mVarO7);
                }
                m mVarO8 = j4.o(mVarJ, mVarJ7, mVarJ8);
                if (mVarO8.i()) {
                    return new o(hVar2, mVarO8, hVar2.f89735c.n(), i5);
                }
                m mVarO9 = mVarO8.o();
                m mVarJ9 = zH3 ? mVarO8 : mVarO8.j(mVarO7);
                if (!zH3) {
                    mVarJ2 = mVarJ2.j(mVar5);
                }
                return new o(hVar2, mVarO9, mVarJ2.p(mVarO8, mVarJ7).a(mVarO9).a(mVarJ9), new m[]{mVarJ9}, 1);
            case 2:
                if (j()) {
                    return this;
                }
                boolean zI3 = mVarJ2.i();
                h hVar3 = this.f89751a;
                if (zI3) {
                    return hVar3.l();
                }
                m mVar6 = mVarArr[0];
                boolean zH4 = mVar6.h();
                m mVarJ10 = zH4 ? mVarJ : mVarJ.j(mVar6);
                m mVarO10 = zH4 ? mVar6 : mVar6.o();
                m mVarJ11 = hVar3.b;
                if (!zH4) {
                    mVarJ11 = mVarJ11.j(mVarO10);
                }
                m mVarO11 = j4.o(mVarJ, mVarJ10, mVarJ11);
                if (mVarO11.i()) {
                    return new o(hVar3, mVarO11, hVar3.f89735c.n(), 2);
                }
                m mVarO12 = mVarO11.o();
                m mVarJ12 = zH4 ? mVarO11 : mVarO11.j(mVarO10);
                if (!zH4) {
                    mVarJ2 = mVarJ2.j(mVar6);
                }
                return new o(hVar3, mVarO12, mVarJ2.p(mVarO11, mVarJ10).a(mVarO12).a(mVarJ12), new m[]{mVarJ12}, 2);
            case 3:
                if (j()) {
                    return this;
                }
                boolean zI4 = mVarJ2.i();
                h hVar4 = this.f89751a;
                if (zI4) {
                    return hVar4.l();
                }
                m mVar7 = mVarArr[0];
                boolean zH5 = mVar7.h();
                m mVarJ13 = zH5 ? mVarJ : mVarJ.j(mVar7);
                m mVarO13 = zH5 ? mVar7 : mVar7.o();
                m mVarJ14 = hVar4.b;
                if (!zH5) {
                    mVarJ14 = mVarJ14.j(mVarO13);
                }
                m mVarO14 = j4.o(mVarJ, mVarJ13, mVarJ14);
                if (mVarO14.i()) {
                    return new o(hVar4, mVarO14, hVar4.f89735c.n(), 3);
                }
                m mVarO15 = mVarO14.o();
                m mVarJ15 = zH5 ? mVarO14 : mVarO14.j(mVarO13);
                if (!zH5) {
                    mVarJ2 = mVarJ2.j(mVar7);
                }
                return new o(hVar4, mVarO15, mVarJ2.p(mVarO14, mVarJ13).a(mVarO15).a(mVarJ15), new m[]{mVarJ15}, 3);
            case 4:
                if (j()) {
                    return this;
                }
                boolean zI5 = mVarJ2.i();
                h hVar5 = this.f89751a;
                if (zI5) {
                    return hVar5.l();
                }
                m mVar8 = mVarArr[0];
                boolean zH6 = mVar8.h();
                m mVarJ16 = zH6 ? mVarJ : mVarJ.j(mVar8);
                m mVarO16 = zH6 ? mVar8 : mVar8.o();
                m mVarJ17 = hVar5.b;
                if (!zH6) {
                    mVarJ17 = mVarJ17.j(mVarO16);
                }
                m mVarO17 = j4.o(mVarJ, mVarJ16, mVarJ17);
                if (mVarO17.i()) {
                    return new o(hVar5, mVarO17, hVar5.f89735c.n(), 4);
                }
                m mVarO18 = mVarO17.o();
                m mVarJ18 = zH6 ? mVarO17 : mVarO17.j(mVarO16);
                if (!zH6) {
                    mVarJ2 = mVarJ2.j(mVar8);
                }
                return new o(hVar5, mVarO18, mVarJ2.p(mVarO17, mVarJ16).a(mVarO18).a(mVarJ18), new m[]{mVarJ18}, 4);
            case 5:
                if (j()) {
                    return this;
                }
                boolean zI6 = mVarJ2.i();
                h hVar6 = this.f89751a;
                if (zI6) {
                    return hVar6.l();
                }
                m mVarO19 = mVarArr[0];
                boolean zH7 = mVarO19.h();
                m mVarJ19 = zH7 ? mVarJ : mVarJ.j(mVarO19);
                if (!zH7) {
                    mVarO19 = mVarO19.o();
                }
                m mVarO20 = j4.o(mVarJ, mVarJ19, mVarO19);
                if (mVarO20.i()) {
                    return new o(hVar6, mVarO20, hVar6.f89735c, 5);
                }
                m mVarO21 = mVarO20.o();
                m mVarJ20 = zH7 ? mVarO20 : mVarO20.j(mVarO19);
                m mVarO22 = mVarJ.a(mVarJ2).o();
                return new o(hVar6, mVarO21, mVarO22.a(mVarO20).a(mVarO19).j(mVarO22).a(mVarO21), new m[]{mVarJ20}, 5);
            case 6:
                if (j()) {
                    return this;
                }
                boolean zI7 = mVarJ2.i();
                h hVar7 = this.f89751a;
                if (zI7) {
                    return hVar7.l();
                }
                m mVar9 = mVarArr[0];
                boolean zH8 = mVar9.h();
                m mVarJ21 = zH8 ? mVarJ : mVarJ.j(mVar9);
                m mVarO23 = zH8 ? mVar9 : mVar9.o();
                m mVarJ22 = hVar7.b;
                if (!zH8) {
                    mVarJ22 = mVarJ22.j(mVarO23);
                }
                m mVarO24 = j4.o(mVarJ, mVarJ21, mVarJ22);
                if (mVarO24.i()) {
                    return new o(hVar7, mVarO24, hVar7.f89735c.n(), i3);
                }
                m mVarO25 = mVarO24.o();
                m mVarJ23 = zH8 ? mVarO24 : mVarO24.j(mVarO23);
                if (!zH8) {
                    mVarJ2 = mVarJ2.j(mVar9);
                }
                return new o(hVar7, mVarO25, mVarJ2.p(mVarO24, mVarJ21).a(mVarO25).a(mVarJ23), new m[]{mVarJ23}, 6);
            case 7:
                if (j()) {
                    return this;
                }
                boolean zI8 = mVarJ2.i();
                h hVar8 = this.f89751a;
                if (zI8) {
                    return hVar8.l();
                }
                m mVar10 = mVarArr[0];
                boolean zH9 = mVar10.h();
                m mVarJ24 = zH9 ? mVarJ : mVarJ.j(mVar10);
                m mVarO26 = zH9 ? mVar10 : mVar10.o();
                m mVarO27 = j4.o(mVarJ, mVarJ24, mVarO26);
                if (mVarO27.i()) {
                    return new o(hVar8, mVarO27, hVar8.f89735c.n(), 7);
                }
                m mVarO28 = mVarO27.o();
                m mVarJ25 = zH9 ? mVarO27 : mVarO27.j(mVarO26);
                if (!zH9) {
                    mVarJ2 = mVarJ2.j(mVar10);
                }
                return new o(hVar8, mVarO28, mVarJ2.p(mVarO27, mVarJ24).a(mVarO28).a(mVarJ25), new m[]{mVarJ25}, 7);
            case 8:
                if (j()) {
                    return this;
                }
                boolean zI9 = mVarJ2.i();
                h hVar9 = this.f89751a;
                if (zI9) {
                    return hVar9.l();
                }
                m mVar11 = mVarArr[0];
                boolean zH10 = mVar11.h();
                m mVarJ26 = zH10 ? mVarJ : mVarJ.j(mVar11);
                m mVarO29 = zH10 ? mVar11 : mVar11.o();
                m mVarJ27 = hVar9.b;
                if (!zH10) {
                    mVarJ27 = mVarJ27.j(mVarO29);
                }
                m mVarO30 = j4.o(mVarJ, mVarJ26, mVarJ27);
                if (mVarO30.i()) {
                    return new o(hVar9, mVarO30, hVar9.f89735c.n(), 8);
                }
                m mVarO31 = mVarO30.o();
                m mVarJ28 = zH10 ? mVarO30 : mVarO30.j(mVarO29);
                if (!zH10) {
                    mVarJ2 = mVarJ2.j(mVar11);
                }
                return new o(hVar9, mVarO31, mVarJ2.p(mVarO30, mVarJ26).a(mVarO31).a(mVarJ28), new m[]{mVarJ28}, 8);
            case 9:
                if (j()) {
                    return this;
                }
                boolean zI10 = mVarJ2.i();
                h hVar10 = this.f89751a;
                if (zI10) {
                    return hVar10.l();
                }
                m mVar12 = mVarArr[0];
                boolean zH11 = mVar12.h();
                m mVarJ29 = zH11 ? mVarJ : mVarJ.j(mVar12);
                m mVarO32 = zH11 ? mVar12 : mVar12.o();
                m mVarJ30 = hVar10.b;
                if (!zH11) {
                    mVarJ30 = mVarJ30.j(mVarO32);
                }
                m mVarO33 = j4.o(mVarJ, mVarJ29, mVarJ30);
                if (mVarO33.i()) {
                    return new o(hVar10, mVarO33, hVar10.f89735c.n(), i4);
                }
                m mVarO34 = mVarO33.o();
                m mVarJ31 = zH11 ? mVarO33 : mVarO33.j(mVarO32);
                if (!zH11) {
                    mVarJ2 = mVarJ2.j(mVar12);
                }
                return new o(hVar10, mVarO34, mVarJ2.p(mVarO33, mVarJ29).a(mVarO34).a(mVarJ31), new m[]{mVarJ31}, 9);
            case 10:
                if (j()) {
                    return this;
                }
                boolean zI11 = mVarJ2.i();
                h hVar11 = this.f89751a;
                if (zI11) {
                    return hVar11.l();
                }
                m mVarO35 = mVarArr[0];
                boolean zH12 = mVarO35.h();
                m mVarO36 = zH12 ? mVarO35 : mVarO35.o();
                m mVarA6 = zH12 ? mVarJ.o().a(mVarJ) : mVarJ.a(mVarO35).j(mVarJ);
                if (mVarA6.i()) {
                    return new o(hVar11, mVarA6, hVar11.f89735c, 10);
                }
                m mVarO37 = mVarA6.o();
                m mVarJ32 = zH12 ? mVarA6 : mVarA6.j(mVarO36);
                m mVarO38 = mVarJ.a(mVarJ2).o();
                if (!zH12) {
                    mVarO35 = mVarO36.o();
                }
                return new o(hVar11, mVarO37, mVarO38.a(mVarA6).a(mVarO36).j(mVarO38).a(mVarO35).a(mVarO37).a(mVarJ32), new m[]{mVarJ32}, 10);
            case 11:
                if (j()) {
                    return this;
                }
                boolean zI12 = mVarJ2.i();
                h hVar12 = this.f89751a;
                if (zI12) {
                    return hVar12.l();
                }
                m mVar13 = mVarArr[0];
                boolean zH13 = mVar13.h();
                m mVarJ33 = zH13 ? mVarJ : mVarJ.j(mVar13);
                m mVarO39 = zH13 ? mVar13 : mVar13.o();
                m mVarO40 = j4.o(mVarJ, mVarJ33, mVarO39);
                if (mVarO40.i()) {
                    return new o(hVar12, mVarO40, hVar12.f89735c.n(), 11);
                }
                m mVarO41 = mVarO40.o();
                m mVarJ34 = zH13 ? mVarO40 : mVarO40.j(mVarO39);
                if (!zH13) {
                    mVarJ2 = mVarJ2.j(mVar13);
                }
                return new o(hVar12, mVarO41, mVarJ2.p(mVarO40, mVarJ33).a(mVarO41).a(mVarJ34), new m[]{mVarJ34}, 11);
            case 12:
                if (j()) {
                    return this;
                }
                boolean zI13 = mVarJ2.i();
                h hVar13 = this.f89751a;
                if (zI13) {
                    return hVar13.l();
                }
                m mVarO42 = mVarArr[0];
                boolean zH14 = mVarO42.h();
                m mVarO43 = zH14 ? mVarO42 : mVarO42.o();
                m mVarA7 = zH14 ? mVarJ.o().a(mVarJ) : mVarJ.a(mVarO42).j(mVarJ);
                if (mVarA7.i()) {
                    return new o(hVar13, mVarA7, hVar13.f89735c, 12);
                }
                m mVarO44 = mVarA7.o();
                m mVarJ35 = zH14 ? mVarA7 : mVarA7.j(mVarO43);
                m mVarO45 = mVarJ.a(mVarJ2).o();
                if (!zH14) {
                    mVarO42 = mVarO43.o();
                }
                return new o(hVar13, mVarO44, mVarO45.a(mVarA7).a(mVarO43).j(mVarO45).a(mVarO42).a(mVarO44).a(mVarJ35), new m[]{mVarJ35}, 12);
            case 13:
                if (j()) {
                    return this;
                }
                boolean zI14 = mVarJ2.i();
                h hVar14 = this.f89751a;
                if (zI14) {
                    return hVar14.l();
                }
                m mVarO46 = mVarArr[0];
                boolean zH15 = mVarO46.h();
                m mVarO47 = zH15 ? mVarO46 : mVarO46.o();
                m mVarA8 = zH15 ? mVarJ.o().a(mVarJ) : mVarJ.a(mVarO46).j(mVarJ);
                if (mVarA8.i()) {
                    return new o(hVar14, mVarA8, hVar14.f89735c, 13);
                }
                m mVarO48 = mVarA8.o();
                m mVarJ36 = zH15 ? mVarA8 : mVarA8.j(mVarO47);
                m mVarO49 = mVarJ.a(mVarJ2).o();
                if (!zH15) {
                    mVarO46 = mVarO47.o();
                }
                return new o(hVar14, mVarO48, mVarO49.a(mVarA8).a(mVarO47).j(mVarO49).a(mVarO46).a(mVarO48).a(mVarJ36), new m[]{mVarJ36}, 13);
            case 14:
                if (j()) {
                    return this;
                }
                boolean zI15 = mVarJ2.i();
                h hVar15 = this.f89751a;
                if (zI15) {
                    return hVar15.l();
                }
                m mVar14 = mVarArr[0];
                boolean zH16 = mVar14.h();
                m mVarJ37 = zH16 ? mVarJ : mVarJ.j(mVar14);
                m mVarO50 = zH16 ? mVar14 : mVar14.o();
                m mVarO51 = j4.o(mVarJ, mVarJ37, mVarO50);
                if (mVarO51.i()) {
                    return new o(hVar15, mVarO51, hVar15.f89735c.n(), 14);
                }
                m mVarO52 = mVarO51.o();
                m mVarJ38 = zH16 ? mVarO51 : mVarO51.j(mVarO50);
                if (!zH16) {
                    mVarJ2 = mVarJ2.j(mVar14);
                }
                return new o(hVar15, mVarO52, mVarJ2.p(mVarO51, mVarJ37).a(mVarO52).a(mVarJ38), new m[]{mVarJ38}, 14);
            case 15:
                if (j()) {
                    return this;
                }
                boolean zI16 = mVarJ2.i();
                h hVar16 = this.f89751a;
                if (zI16) {
                    return hVar16.l();
                }
                m mVarO53 = mVarArr[0];
                boolean zH17 = mVarO53.h();
                m mVarO54 = zH17 ? mVarO53 : mVarO53.o();
                m mVarA9 = zH17 ? mVarJ.o().a(mVarJ) : mVarJ.a(mVarO53).j(mVarJ);
                if (mVarA9.i()) {
                    return new o(hVar16, mVarA9, hVar16.f89735c, 15);
                }
                m mVarO55 = mVarA9.o();
                m mVarJ39 = zH17 ? mVarA9 : mVarA9.j(mVarO54);
                m mVarO56 = mVarJ.a(mVarJ2).o();
                if (!zH17) {
                    mVarO53 = mVarO54.o();
                }
                return new o(hVar16, mVarO55, mVarO56.a(mVarA9).a(mVarO54).j(mVarO56).a(mVarO53).a(mVarO55).a(mVarJ39), new m[]{mVarJ39}, 15);
            case 16:
                if (j()) {
                    return this;
                }
                boolean zI17 = mVarJ2.i();
                h hVar17 = this.f89751a;
                if (zI17) {
                    return hVar17.l();
                }
                m mVar15 = mVarArr[0];
                boolean zH18 = mVar15.h();
                m mVarJ40 = zH18 ? mVarJ : mVarJ.j(mVar15);
                m mVarO57 = zH18 ? mVar15 : mVar15.o();
                m mVarO58 = j4.o(mVarJ, mVarJ40, mVarO57);
                if (mVarO58.i()) {
                    return new o(hVar17, mVarO58, hVar17.f89735c.n(), 16);
                }
                m mVarO59 = mVarO58.o();
                m mVarJ41 = zH18 ? mVarO58 : mVarO58.j(mVarO57);
                if (!zH18) {
                    mVarJ2 = mVarJ2.j(mVar15);
                }
                return new o(hVar17, mVarO59, mVarJ2.p(mVarO58, mVarJ40).a(mVarO59).a(mVarJ41), new m[]{mVarJ41}, 16);
            case 17:
                if (j()) {
                    return this;
                }
                boolean zI18 = mVarJ2.i();
                h hVar18 = this.f89751a;
                if (zI18) {
                    return hVar18.l();
                }
                m mVarO60 = mVarArr[0];
                boolean zH19 = mVarO60.h();
                m mVarO61 = zH19 ? mVarO60 : mVarO60.o();
                m mVarA10 = zH19 ? mVarJ.o().a(mVarJ) : mVarJ.a(mVarO60).j(mVarJ);
                if (mVarA10.i()) {
                    return new o(hVar18, mVarA10, hVar18.f89735c, 17);
                }
                m mVarO62 = mVarA10.o();
                m mVarJ42 = zH19 ? mVarA10 : mVarA10.j(mVarO61);
                m mVarO63 = mVarJ.a(mVarJ2).o();
                if (!zH19) {
                    mVarO60 = mVarO61.o();
                }
                return new o(hVar18, mVarO62, mVarO63.a(mVarA10).a(mVarO61).j(mVarO63).a(mVarO60).a(mVarO62).a(mVarJ42), new m[]{mVarJ42}, 17);
            default:
                if (j()) {
                    return this;
                }
                x0 x0Var = (x0) mVarJ2;
                boolean zS = in.swiggy.android.widget.grid.meals.view.di.a.s(x0Var.f89708g);
                h hVar19 = this.f89751a;
                if (zS) {
                    return hVar19.l();
                }
                x0 x0Var2 = (x0) mVarJ;
                x0 x0Var3 = (x0) mVarArr[0];
                long[] jArr = new long[9];
                long[] jArr2 = new long[9];
                boolean zH20 = x0Var3.h();
                long[] jArr3 = x0Var3.f89708g;
                long[] jArrK = zH20 ? null : org.bouncycastle.math.ec.custom.sec.f.K(jArr3);
                long[] jArr4 = x0Var2.f89708g;
                if (jArrK != null) {
                    org.bouncycastle.math.ec.custom.sec.f.J(jArr4, jArrK, jArr);
                    org.bouncycastle.math.ec.custom.sec.f.d0(jArr3, jArr2);
                    jArr4 = jArr;
                    jArr3 = jArr2;
                }
                long[] jArr5 = new long[9];
                org.bouncycastle.math.ec.custom.sec.f.d0(x0Var2.f89708g, jArr5);
                org.bouncycastle.math.ec.custom.sec.f.c(jArr4, jArr3, jArr5);
                int i8 = 18;
                if (in.swiggy.android.widget.grid.meals.view.di.a.s(jArr5)) {
                    return new o(hVar19, new x0(jArr5), a1.f89591m, i8);
                }
                long[] jArr6 = new long[18];
                org.bouncycastle.math.ec.custom.sec.f.I(jArr5, jArr4, jArr6);
                x0 x0Var4 = new x0(jArr);
                org.bouncycastle.math.ec.custom.sec.f.d0(jArr5, jArr);
                x0 x0Var5 = new x0(jArr5);
                if (jArrK != null) {
                    org.bouncycastle.math.ec.custom.sec.f.D(jArr5, jArr3, jArr5);
                }
                long[] jArr7 = x0Var.f89708g;
                if (jArrK != null) {
                    org.bouncycastle.math.ec.custom.sec.f.J(jArr7, jArrK, jArr2);
                    jArr7 = jArr2;
                }
                long[] jArr8 = new long[18];
                org.bouncycastle.math.ec.custom.sec.f.x(jArr7, jArr8);
                org.bouncycastle.math.ec.custom.sec.f.f(jArr6, jArr8, jArr6);
                org.bouncycastle.math.ec.custom.sec.f.Q(jArr6, jArr2);
                org.bouncycastle.math.ec.custom.sec.f.c(jArr, jArr5, jArr2);
                return new o(hVar19, x0Var4, new x0(jArr2), new m[]{x0Var5}, 18);
        }
    }

    @Override // org.bouncycastle.math.ec.q
    public final q x(q qVar) {
        int i2 = this.f89748g;
        int i3 = 6;
        int i4 = 9;
        int i5 = 1;
        m[] mVarArr = this.f89753d;
        m mVar = this.f89752c;
        m mVar2 = this.b;
        int i6 = 0;
        switch (i2) {
            case 0:
                if (!j()) {
                    if (qVar.j()) {
                        return w();
                    }
                    if (!mVar2.i()) {
                        h hVar = this.f89751a;
                        if (hVar.f89738f == 6) {
                            m mVar3 = qVar.b;
                            m mVar4 = qVar.f89753d[0];
                            if (!mVar3.i() && mVar4.h()) {
                                m mVar5 = mVarArr[0];
                                m mVar6 = qVar.f89752c;
                                m mVarO = mVar2.o();
                                m mVarO2 = mVar.o();
                                m mVarO3 = mVar5.o();
                                m mVarA = hVar.b.j(mVarO3).a(mVarO2).a(mVar.j(mVar5));
                                m mVarB = mVar6.b();
                                m mVarL = hVar.b.a(mVarB).j(mVarO3).a(mVarO2).l(mVarA, mVarO, mVarO3);
                                m mVarJ = mVar3.j(mVarO3);
                                m mVarO4 = mVarJ.a(mVarA).o();
                                if (mVarO4.i()) {
                                    return mVarL.i() ? qVar.w() : hVar.l();
                                }
                                if (mVarL.i()) {
                                    return new o(hVar, mVarL, hVar.f89735c.n(), i6);
                                }
                                m mVarJ2 = mVarL.o().j(mVarJ);
                                m mVarJ3 = mVarL.j(mVarO4).j(mVarO3);
                                return new o(hVar, mVarJ2, mVarL.a(mVarO4).o().l(mVarA, mVarB, mVarJ3), new m[]{mVarJ3}, 0);
                            }
                        }
                        return w().a(qVar);
                    }
                }
                return qVar;
            case 1:
                if (!j()) {
                    if (qVar.j()) {
                        return w();
                    }
                    if (!mVar2.i()) {
                        m mVar7 = qVar.b;
                        m mVarH = qVar.h();
                        if (mVar7.i() || !mVarH.h()) {
                            return w().a(qVar);
                        }
                        m mVar8 = mVarArr[0];
                        m mVar9 = qVar.f89752c;
                        m mVarO5 = mVar2.o();
                        m mVarO6 = mVar.o();
                        m mVarO7 = mVar8.o();
                        m mVarJ4 = mVar.j(mVar8);
                        h hVar2 = this.f89751a;
                        m mVarA2 = hVar2.b.j(mVarO7).a(mVarO6).a(mVarJ4);
                        m mVarB2 = mVar9.b();
                        m mVarL2 = hVar2.b.a(mVarB2).j(mVarO7).a(mVarO6).l(mVarA2, mVarO5, mVarO7);
                        m mVarJ5 = mVar7.j(mVarO7);
                        m mVarO8 = mVarJ5.a(mVarA2).o();
                        if (mVarO8.i()) {
                            return mVarL2.i() ? qVar.w() : hVar2.l();
                        }
                        if (mVarL2.i()) {
                            return new o(hVar2, mVarL2, hVar2.f89735c.n(), i5);
                        }
                        m mVarJ6 = mVarL2.o().j(mVarJ5);
                        m mVarJ7 = mVarL2.j(mVarO8).j(mVarO7);
                        return new o(hVar2, mVarJ6, mVarL2.a(mVarO8).o().l(mVarA2, mVarB2, mVarJ7), new m[]{mVarJ7}, 1);
                    }
                }
                return qVar;
            case 2:
                if (!j()) {
                    if (qVar.j()) {
                        return w();
                    }
                    if (!mVar2.i()) {
                        m mVar10 = qVar.b;
                        m mVarH2 = qVar.h();
                        if (mVar10.i() || !mVarH2.h()) {
                            return w().a(qVar);
                        }
                        m mVar11 = mVarArr[0];
                        m mVar12 = qVar.f89752c;
                        m mVarO9 = mVar2.o();
                        m mVarO10 = mVar.o();
                        m mVarO11 = mVar11.o();
                        m mVarJ8 = mVar.j(mVar11);
                        h hVar3 = this.f89751a;
                        m mVarA3 = hVar3.b.j(mVarO11).a(mVarO10).a(mVarJ8);
                        m mVarB3 = mVar12.b();
                        m mVarL3 = hVar3.b.a(mVarB3).j(mVarO11).a(mVarO10).l(mVarA3, mVarO9, mVarO11);
                        m mVarJ9 = mVar10.j(mVarO11);
                        m mVarO12 = mVarJ9.a(mVarA3).o();
                        if (mVarO12.i()) {
                            return mVarL3.i() ? qVar.w() : hVar3.l();
                        }
                        if (mVarL3.i()) {
                            return new o(hVar3, mVarL3, hVar3.f89735c.n(), 2);
                        }
                        m mVarJ10 = mVarL3.o().j(mVarJ9);
                        m mVarJ11 = mVarL3.j(mVarO12).j(mVarO11);
                        return new o(hVar3, mVarJ10, mVarL3.a(mVarO12).o().l(mVarA3, mVarB3, mVarJ11), new m[]{mVarJ11}, 2);
                    }
                }
                return qVar;
            case 3:
                if (!j()) {
                    if (qVar.j()) {
                        return w();
                    }
                    if (!mVar2.i()) {
                        m mVar13 = qVar.b;
                        m mVarH3 = qVar.h();
                        if (mVar13.i() || !mVarH3.h()) {
                            return w().a(qVar);
                        }
                        m mVar14 = mVarArr[0];
                        m mVar15 = qVar.f89752c;
                        m mVarO13 = mVar2.o();
                        m mVarO14 = mVar.o();
                        m mVarO15 = mVar14.o();
                        m mVarJ12 = mVar.j(mVar14);
                        h hVar4 = this.f89751a;
                        m mVarA4 = hVar4.b.j(mVarO15).a(mVarO14).a(mVarJ12);
                        m mVarB4 = mVar15.b();
                        m mVarL4 = hVar4.b.a(mVarB4).j(mVarO15).a(mVarO14).l(mVarA4, mVarO13, mVarO15);
                        m mVarJ13 = mVar13.j(mVarO15);
                        m mVarO16 = mVarJ13.a(mVarA4).o();
                        if (mVarO16.i()) {
                            return mVarL4.i() ? qVar.w() : hVar4.l();
                        }
                        if (mVarL4.i()) {
                            return new o(hVar4, mVarL4, hVar4.f89735c.n(), 3);
                        }
                        m mVarJ14 = mVarL4.o().j(mVarJ13);
                        m mVarJ15 = mVarL4.j(mVarO16).j(mVarO15);
                        return new o(hVar4, mVarJ14, mVarL4.a(mVarO16).o().l(mVarA4, mVarB4, mVarJ15), new m[]{mVarJ15}, 3);
                    }
                }
                return qVar;
            case 4:
                if (!j()) {
                    if (qVar.j()) {
                        return w();
                    }
                    if (!mVar2.i()) {
                        m mVar16 = qVar.b;
                        m mVarH4 = qVar.h();
                        if (mVar16.i() || !mVarH4.h()) {
                            return w().a(qVar);
                        }
                        m mVar17 = mVarArr[0];
                        m mVar18 = qVar.f89752c;
                        m mVarO17 = mVar2.o();
                        m mVarO18 = mVar.o();
                        m mVarO19 = mVar17.o();
                        m mVarJ16 = mVar.j(mVar17);
                        h hVar5 = this.f89751a;
                        m mVarA5 = hVar5.b.j(mVarO19).a(mVarO18).a(mVarJ16);
                        m mVarB5 = mVar18.b();
                        m mVarL5 = hVar5.b.a(mVarB5).j(mVarO19).a(mVarO18).l(mVarA5, mVarO17, mVarO19);
                        m mVarJ17 = mVar16.j(mVarO19);
                        m mVarO20 = mVarJ17.a(mVarA5).o();
                        if (mVarO20.i()) {
                            return mVarL5.i() ? qVar.w() : hVar5.l();
                        }
                        if (mVarL5.i()) {
                            return new o(hVar5, mVarL5, hVar5.f89735c.n(), 4);
                        }
                        m mVarJ18 = mVarL5.o().j(mVarJ17);
                        m mVarJ19 = mVarL5.j(mVarO20).j(mVarO19);
                        return new o(hVar5, mVarJ18, mVarL5.a(mVarO20).o().l(mVarA5, mVarB5, mVarJ19), new m[]{mVarJ19}, 4);
                    }
                }
                return qVar;
            case 5:
                if (!j()) {
                    if (qVar.j()) {
                        return w();
                    }
                    if (!mVar2.i()) {
                        m mVar19 = qVar.b;
                        m mVarH5 = qVar.h();
                        if (mVar19.i() || !mVarH5.h()) {
                            return w().a(qVar);
                        }
                        m mVar20 = mVarArr[0];
                        m mVar21 = qVar.f89752c;
                        m mVarO21 = mVar2.o();
                        m mVarO22 = mVar.o();
                        m mVarO23 = mVar20.o();
                        m mVarA6 = mVarO23.a(mVarO22).a(mVar.j(mVar20));
                        m mVarL6 = mVar21.j(mVarO23).a(mVarO22).l(mVarA6, mVarO21, mVarO23);
                        m mVarJ20 = mVar19.j(mVarO23);
                        m mVarO24 = mVarJ20.a(mVarA6).o();
                        boolean zI = mVarO24.i();
                        h hVar6 = this.f89751a;
                        boolean zI2 = mVarL6.i();
                        if (zI) {
                            return zI2 ? qVar.w() : hVar6.l();
                        }
                        if (zI2) {
                            return new o(hVar6, mVarL6, hVar6.f89735c, 5);
                        }
                        m mVarJ21 = mVarL6.o().j(mVarJ20);
                        m mVarJ22 = mVarL6.j(mVarO24).j(mVarO23);
                        return new o(hVar6, mVarJ21, mVarL6.a(mVarO24).o().l(mVarA6, mVar21.b(), mVarJ22), new m[]{mVarJ22}, 5);
                    }
                }
                return qVar;
            case 6:
                if (!j()) {
                    if (qVar.j()) {
                        return w();
                    }
                    if (!mVar2.i()) {
                        m mVar22 = qVar.b;
                        m mVarH6 = qVar.h();
                        if (mVar22.i() || !mVarH6.h()) {
                            return w().a(qVar);
                        }
                        m mVar23 = mVarArr[0];
                        m mVar24 = qVar.f89752c;
                        m mVarO25 = mVar2.o();
                        m mVarO26 = mVar.o();
                        m mVarO27 = mVar23.o();
                        m mVarJ23 = mVar.j(mVar23);
                        h hVar7 = this.f89751a;
                        m mVarA7 = hVar7.b.j(mVarO27).a(mVarO26).a(mVarJ23);
                        m mVarB6 = mVar24.b();
                        m mVarL7 = hVar7.b.a(mVarB6).j(mVarO27).a(mVarO26).l(mVarA7, mVarO25, mVarO27);
                        m mVarJ24 = mVar22.j(mVarO27);
                        m mVarO28 = mVarJ24.a(mVarA7).o();
                        if (mVarO28.i()) {
                            return mVarL7.i() ? qVar.w() : hVar7.l();
                        }
                        if (mVarL7.i()) {
                            return new o(hVar7, mVarL7, hVar7.f89735c.n(), i3);
                        }
                        m mVarJ25 = mVarL7.o().j(mVarJ24);
                        m mVarJ26 = mVarL7.j(mVarO28).j(mVarO27);
                        return new o(hVar7, mVarJ25, mVarL7.a(mVarO28).o().l(mVarA7, mVarB6, mVarJ26), new m[]{mVarJ26}, 6);
                    }
                }
                return qVar;
            case 7:
                if (!j()) {
                    if (qVar.j()) {
                        return w();
                    }
                    if (!mVar2.i()) {
                        m mVar25 = qVar.b;
                        m mVarH7 = qVar.h();
                        if (mVar25.i() || !mVarH7.h()) {
                            return w().a(qVar);
                        }
                        m mVar26 = mVarArr[0];
                        m mVar27 = qVar.f89752c;
                        m mVarO29 = mVar2.o();
                        m mVarO30 = mVar.o();
                        m mVarO31 = mVar26.o();
                        m mVarA8 = mVarO31.a(mVarO30).a(mVar.j(mVar26));
                        m mVarL8 = mVar27.j(mVarO31).a(mVarO30).l(mVarA8, mVarO29, mVarO31);
                        m mVarJ27 = mVar25.j(mVarO31);
                        m mVarO32 = mVarJ27.a(mVarA8).o();
                        boolean zI3 = mVarO32.i();
                        h hVar8 = this.f89751a;
                        boolean zI4 = mVarL8.i();
                        if (zI3) {
                            return zI4 ? qVar.w() : hVar8.l();
                        }
                        if (zI4) {
                            return new o(hVar8, mVarL8, hVar8.f89735c.n(), 7);
                        }
                        m mVarJ28 = mVarL8.o().j(mVarJ27);
                        m mVarJ29 = mVarL8.j(mVarO32).j(mVarO31);
                        return new o(hVar8, mVarJ28, mVarL8.a(mVarO32).o().l(mVarA8, mVar27.b(), mVarJ29), new m[]{mVarJ29}, 7);
                    }
                }
                return qVar;
            case 8:
                if (!j()) {
                    if (qVar.j()) {
                        return w();
                    }
                    if (!mVar2.i()) {
                        m mVar28 = qVar.b;
                        m mVarH8 = qVar.h();
                        if (mVar28.i() || !mVarH8.h()) {
                            return w().a(qVar);
                        }
                        m mVar29 = mVarArr[0];
                        m mVar30 = qVar.f89752c;
                        m mVarO33 = mVar2.o();
                        m mVarO34 = mVar.o();
                        m mVarO35 = mVar29.o();
                        m mVarJ30 = mVar.j(mVar29);
                        h hVar9 = this.f89751a;
                        m mVarA9 = hVar9.b.j(mVarO35).a(mVarO34).a(mVarJ30);
                        m mVarB7 = mVar30.b();
                        m mVarL9 = hVar9.b.a(mVarB7).j(mVarO35).a(mVarO34).l(mVarA9, mVarO33, mVarO35);
                        m mVarJ31 = mVar28.j(mVarO35);
                        m mVarO36 = mVarJ31.a(mVarA9).o();
                        if (mVarO36.i()) {
                            return mVarL9.i() ? qVar.w() : hVar9.l();
                        }
                        if (mVarL9.i()) {
                            return new o(hVar9, mVarL9, hVar9.f89735c.n(), 8);
                        }
                        m mVarJ32 = mVarL9.o().j(mVarJ31);
                        m mVarJ33 = mVarL9.j(mVarO36).j(mVarO35);
                        return new o(hVar9, mVarJ32, mVarL9.a(mVarO36).o().l(mVarA9, mVarB7, mVarJ33), new m[]{mVarJ33}, 8);
                    }
                }
                return qVar;
            case 9:
                if (!j()) {
                    if (qVar.j()) {
                        return w();
                    }
                    if (!mVar2.i()) {
                        m mVar31 = qVar.b;
                        m mVarH9 = qVar.h();
                        if (mVar31.i() || !mVarH9.h()) {
                            return w().a(qVar);
                        }
                        m mVar32 = mVarArr[0];
                        m mVar33 = qVar.f89752c;
                        m mVarO37 = mVar2.o();
                        m mVarO38 = mVar.o();
                        m mVarO39 = mVar32.o();
                        m mVarJ34 = mVar.j(mVar32);
                        h hVar10 = this.f89751a;
                        m mVarA10 = hVar10.b.j(mVarO39).a(mVarO38).a(mVarJ34);
                        m mVarB8 = mVar33.b();
                        m mVarL10 = hVar10.b.a(mVarB8).j(mVarO39).a(mVarO38).l(mVarA10, mVarO37, mVarO39);
                        m mVarJ35 = mVar31.j(mVarO39);
                        m mVarO40 = mVarJ35.a(mVarA10).o();
                        if (mVarO40.i()) {
                            return mVarL10.i() ? qVar.w() : hVar10.l();
                        }
                        if (mVarL10.i()) {
                            return new o(hVar10, mVarL10, hVar10.f89735c.n(), i4);
                        }
                        m mVarJ36 = mVarL10.o().j(mVarJ35);
                        m mVarJ37 = mVarL10.j(mVarO40).j(mVarO39);
                        return new o(hVar10, mVarJ36, mVarL10.a(mVarO40).o().l(mVarA10, mVarB8, mVarJ37), new m[]{mVarJ37}, 9);
                    }
                }
                return qVar;
            case 10:
                if (!j()) {
                    if (qVar.j()) {
                        return w();
                    }
                    if (!mVar2.i()) {
                        m mVar34 = qVar.b;
                        m mVarH10 = qVar.h();
                        if (mVar34.i() || !mVarH10.h()) {
                            return w().a(qVar);
                        }
                        m mVar35 = mVarArr[0];
                        m mVar36 = qVar.f89752c;
                        m mVarO41 = mVar2.o();
                        m mVarO42 = mVar.o();
                        m mVarO43 = mVar35.o();
                        m mVarA11 = mVarO42.a(mVar.j(mVar35));
                        m mVarB9 = mVar36.b();
                        m mVarL11 = mVarB9.j(mVarO43).a(mVarO42).l(mVarA11, mVarO41, mVarO43);
                        m mVarJ38 = mVar34.j(mVarO43);
                        m mVarO44 = mVarJ38.a(mVarA11).o();
                        boolean zI5 = mVarO44.i();
                        h hVar11 = this.f89751a;
                        boolean zI6 = mVarL11.i();
                        if (zI5) {
                            return zI6 ? qVar.w() : hVar11.l();
                        }
                        if (zI6) {
                            return new o(hVar11, mVarL11, hVar11.f89735c, 10);
                        }
                        m mVarJ39 = mVarL11.o().j(mVarJ38);
                        m mVarJ40 = mVarL11.j(mVarO44).j(mVarO43);
                        return new o(hVar11, mVarJ39, mVarL11.a(mVarO44).o().l(mVarA11, mVarB9, mVarJ40), new m[]{mVarJ40}, 10);
                    }
                }
                return qVar;
            case 11:
                if (!j()) {
                    if (qVar.j()) {
                        return w();
                    }
                    if (!mVar2.i()) {
                        m mVar37 = qVar.b;
                        m mVarH11 = qVar.h();
                        if (mVar37.i() || !mVarH11.h()) {
                            return w().a(qVar);
                        }
                        m mVar38 = mVarArr[0];
                        m mVar39 = qVar.f89752c;
                        m mVarO45 = mVar2.o();
                        m mVarO46 = mVar.o();
                        m mVarO47 = mVar38.o();
                        m mVarA12 = mVarO47.a(mVarO46).a(mVar.j(mVar38));
                        m mVarL12 = mVar39.j(mVarO47).a(mVarO46).l(mVarA12, mVarO45, mVarO47);
                        m mVarJ41 = mVar37.j(mVarO47);
                        m mVarO48 = mVarJ41.a(mVarA12).o();
                        boolean zI7 = mVarO48.i();
                        h hVar12 = this.f89751a;
                        boolean zI8 = mVarL12.i();
                        if (zI7) {
                            return zI8 ? qVar.w() : hVar12.l();
                        }
                        if (zI8) {
                            return new o(hVar12, mVarL12, hVar12.f89735c.n(), 11);
                        }
                        m mVarJ42 = mVarL12.o().j(mVarJ41);
                        m mVarJ43 = mVarL12.j(mVarO48).j(mVarO47);
                        return new o(hVar12, mVarJ42, mVarL12.a(mVarO48).o().l(mVarA12, mVar39.b(), mVarJ43), new m[]{mVarJ43}, 11);
                    }
                }
                return qVar;
            case 12:
                if (!j()) {
                    if (qVar.j()) {
                        return w();
                    }
                    if (!mVar2.i()) {
                        m mVar40 = qVar.b;
                        m mVarH12 = qVar.h();
                        if (mVar40.i() || !mVarH12.h()) {
                            return w().a(qVar);
                        }
                        m mVar41 = mVarArr[0];
                        m mVar42 = qVar.f89752c;
                        m mVarO49 = mVar2.o();
                        m mVarO50 = mVar.o();
                        m mVarO51 = mVar41.o();
                        m mVarA13 = mVarO50.a(mVar.j(mVar41));
                        m mVarB10 = mVar42.b();
                        m mVarL13 = mVarB10.j(mVarO51).a(mVarO50).l(mVarA13, mVarO49, mVarO51);
                        m mVarJ44 = mVar40.j(mVarO51);
                        m mVarO52 = mVarJ44.a(mVarA13).o();
                        boolean zI9 = mVarO52.i();
                        h hVar13 = this.f89751a;
                        boolean zI10 = mVarL13.i();
                        if (zI9) {
                            return zI10 ? qVar.w() : hVar13.l();
                        }
                        if (zI10) {
                            return new o(hVar13, mVarL13, hVar13.f89735c, 12);
                        }
                        m mVarJ45 = mVarL13.o().j(mVarJ44);
                        m mVarJ46 = mVarL13.j(mVarO52).j(mVarO51);
                        return new o(hVar13, mVarJ45, mVarL13.a(mVarO52).o().l(mVarA13, mVarB10, mVarJ46), new m[]{mVarJ46}, 12);
                    }
                }
                return qVar;
            case 13:
                if (!j()) {
                    if (qVar.j()) {
                        return w();
                    }
                    if (!mVar2.i()) {
                        m mVar43 = qVar.b;
                        m mVarH13 = qVar.h();
                        if (mVar43.i() || !mVarH13.h()) {
                            return w().a(qVar);
                        }
                        m mVar44 = mVarArr[0];
                        m mVar45 = qVar.f89752c;
                        m mVarO53 = mVar2.o();
                        m mVarO54 = mVar.o();
                        m mVarO55 = mVar44.o();
                        m mVarA14 = mVarO54.a(mVar.j(mVar44));
                        m mVarB11 = mVar45.b();
                        m mVarL14 = mVarB11.j(mVarO55).a(mVarO54).l(mVarA14, mVarO53, mVarO55);
                        m mVarJ47 = mVar43.j(mVarO55);
                        m mVarO56 = mVarJ47.a(mVarA14).o();
                        boolean zI11 = mVarO56.i();
                        h hVar14 = this.f89751a;
                        boolean zI12 = mVarL14.i();
                        if (zI11) {
                            return zI12 ? qVar.w() : hVar14.l();
                        }
                        if (zI12) {
                            return new o(hVar14, mVarL14, hVar14.f89735c, 13);
                        }
                        m mVarJ48 = mVarL14.o().j(mVarJ47);
                        m mVarJ49 = mVarL14.j(mVarO56).j(mVarO55);
                        return new o(hVar14, mVarJ48, mVarL14.a(mVarO56).o().l(mVarA14, mVarB11, mVarJ49), new m[]{mVarJ49}, 13);
                    }
                }
                return qVar;
            case 14:
                if (!j()) {
                    if (qVar.j()) {
                        return w();
                    }
                    if (!mVar2.i()) {
                        m mVar46 = qVar.b;
                        m mVarH14 = qVar.h();
                        if (mVar46.i() || !mVarH14.h()) {
                            return w().a(qVar);
                        }
                        m mVar47 = mVarArr[0];
                        m mVar48 = qVar.f89752c;
                        m mVarO57 = mVar2.o();
                        m mVarO58 = mVar.o();
                        m mVarO59 = mVar47.o();
                        m mVarA15 = mVarO59.a(mVarO58).a(mVar.j(mVar47));
                        m mVarL15 = mVar48.j(mVarO59).a(mVarO58).l(mVarA15, mVarO57, mVarO59);
                        m mVarJ50 = mVar46.j(mVarO59);
                        m mVarO60 = mVarJ50.a(mVarA15).o();
                        boolean zI13 = mVarO60.i();
                        h hVar15 = this.f89751a;
                        boolean zI14 = mVarL15.i();
                        if (zI13) {
                            return zI14 ? qVar.w() : hVar15.l();
                        }
                        if (zI14) {
                            return new o(hVar15, mVarL15, hVar15.f89735c.n(), 14);
                        }
                        m mVarJ51 = mVarL15.o().j(mVarJ50);
                        m mVarJ52 = mVarL15.j(mVarO60).j(mVarO59);
                        return new o(hVar15, mVarJ51, mVarL15.a(mVarO60).o().l(mVarA15, mVar48.b(), mVarJ52), new m[]{mVarJ52}, 14);
                    }
                }
                return qVar;
            case 15:
                if (!j()) {
                    if (qVar.j()) {
                        return w();
                    }
                    if (!mVar2.i()) {
                        m mVar49 = qVar.b;
                        m mVarH15 = qVar.h();
                        if (mVar49.i() || !mVarH15.h()) {
                            return w().a(qVar);
                        }
                        m mVar50 = mVarArr[0];
                        m mVar51 = qVar.f89752c;
                        m mVarO61 = mVar2.o();
                        m mVarO62 = mVar.o();
                        m mVarO63 = mVar50.o();
                        m mVarA16 = mVarO62.a(mVar.j(mVar50));
                        m mVarB12 = mVar51.b();
                        m mVarL16 = mVarB12.j(mVarO63).a(mVarO62).l(mVarA16, mVarO61, mVarO63);
                        m mVarJ53 = mVar49.j(mVarO63);
                        m mVarO64 = mVarJ53.a(mVarA16).o();
                        boolean zI15 = mVarO64.i();
                        h hVar16 = this.f89751a;
                        boolean zI16 = mVarL16.i();
                        if (zI15) {
                            return zI16 ? qVar.w() : hVar16.l();
                        }
                        if (zI16) {
                            return new o(hVar16, mVarL16, hVar16.f89735c, 15);
                        }
                        m mVarJ54 = mVarL16.o().j(mVarJ53);
                        m mVarJ55 = mVarL16.j(mVarO64).j(mVarO63);
                        return new o(hVar16, mVarJ54, mVarL16.a(mVarO64).o().l(mVarA16, mVarB12, mVarJ55), new m[]{mVarJ55}, 15);
                    }
                }
                return qVar;
            case 16:
                if (!j()) {
                    if (qVar.j()) {
                        return w();
                    }
                    if (!mVar2.i()) {
                        m mVar52 = qVar.b;
                        m mVarH16 = qVar.h();
                        if (mVar52.i() || !mVarH16.h()) {
                            return w().a(qVar);
                        }
                        m mVar53 = mVarArr[0];
                        m mVar54 = qVar.f89752c;
                        m mVarO65 = mVar2.o();
                        m mVarO66 = mVar.o();
                        m mVarO67 = mVar53.o();
                        m mVarA17 = mVarO67.a(mVarO66).a(mVar.j(mVar53));
                        m mVarL17 = mVar54.j(mVarO67).a(mVarO66).l(mVarA17, mVarO65, mVarO67);
                        m mVarJ56 = mVar52.j(mVarO67);
                        m mVarO68 = mVarJ56.a(mVarA17).o();
                        boolean zI17 = mVarO68.i();
                        h hVar17 = this.f89751a;
                        boolean zI18 = mVarL17.i();
                        if (zI17) {
                            return zI18 ? qVar.w() : hVar17.l();
                        }
                        if (zI18) {
                            return new o(hVar17, mVarL17, hVar17.f89735c.n(), 16);
                        }
                        m mVarJ57 = mVarL17.o().j(mVarJ56);
                        m mVarJ58 = mVarL17.j(mVarO68).j(mVarO67);
                        return new o(hVar17, mVarJ57, mVarL17.a(mVarO68).o().l(mVarA17, mVar54.b(), mVarJ58), new m[]{mVarJ58}, 16);
                    }
                }
                return qVar;
            case 17:
                if (!j()) {
                    if (qVar.j()) {
                        return w();
                    }
                    if (!mVar2.i()) {
                        m mVar55 = qVar.b;
                        m mVarH17 = qVar.h();
                        if (mVar55.i() || !mVarH17.h()) {
                            return w().a(qVar);
                        }
                        m mVar56 = mVarArr[0];
                        m mVar57 = qVar.f89752c;
                        m mVarO69 = mVar2.o();
                        m mVarO70 = mVar.o();
                        m mVarO71 = mVar56.o();
                        m mVarA18 = mVarO70.a(mVar.j(mVar56));
                        m mVarB13 = mVar57.b();
                        m mVarL18 = mVarB13.j(mVarO71).a(mVarO70).l(mVarA18, mVarO69, mVarO71);
                        m mVarJ59 = mVar55.j(mVarO71);
                        m mVarO72 = mVarJ59.a(mVarA18).o();
                        boolean zI19 = mVarO72.i();
                        h hVar18 = this.f89751a;
                        boolean zI20 = mVarL18.i();
                        if (zI19) {
                            return zI20 ? qVar.w() : hVar18.l();
                        }
                        if (zI20) {
                            return new o(hVar18, mVarL18, hVar18.f89735c, 17);
                        }
                        m mVarJ60 = mVarL18.o().j(mVarJ59);
                        m mVarJ61 = mVarL18.j(mVarO72).j(mVarO71);
                        return new o(hVar18, mVarJ60, mVarL18.a(mVarO72).o().l(mVarA18, mVarB13, mVarJ61), new m[]{mVarJ61}, 17);
                    }
                }
                return qVar;
            default:
                if (!j()) {
                    if (qVar.j()) {
                        return w();
                    }
                    x0 x0Var = (x0) mVar2;
                    if (!in.swiggy.android.widget.grid.meals.view.di.a.s(x0Var.f89708g)) {
                        x0 x0Var2 = (x0) qVar.b;
                        x0 x0Var3 = (x0) qVar.h();
                        if (in.swiggy.android.widget.grid.meals.view.di.a.s(x0Var2.f89708g) || !x0Var3.h()) {
                            return w().a(qVar);
                        }
                        x0 x0Var4 = (x0) mVar;
                        x0 x0Var5 = (x0) mVarArr[0];
                        x0 x0Var6 = (x0) qVar.f89752c;
                        long[] jArr = new long[9];
                        long[] jArr2 = new long[9];
                        long[] jArr3 = new long[9];
                        long[] jArr4 = new long[9];
                        org.bouncycastle.math.ec.custom.sec.f.d0(x0Var.f89708g, jArr);
                        org.bouncycastle.math.ec.custom.sec.f.d0(x0Var4.f89708g, jArr2);
                        org.bouncycastle.math.ec.custom.sec.f.d0(x0Var5.f89708g, jArr3);
                        org.bouncycastle.math.ec.custom.sec.f.D(x0Var4.f89708g, x0Var5.f89708g, jArr4);
                        org.bouncycastle.math.ec.custom.sec.f.c(jArr3, jArr2, jArr4);
                        long[] jArrK = org.bouncycastle.math.ec.custom.sec.f.K(jArr3);
                        org.bouncycastle.math.ec.custom.sec.f.J(x0Var6.f89708g, jArrK, jArr3);
                        org.bouncycastle.math.ec.custom.sec.f.a(jArr3, jArr2, jArr3);
                        int i7 = 18;
                        long[] jArr5 = new long[18];
                        org.bouncycastle.math.ec.custom.sec.f.I(jArr3, jArr4, jArr5);
                        long[] jArr6 = new long[18];
                        org.bouncycastle.math.ec.custom.sec.f.q(jArr, jArrK, jArr6);
                        org.bouncycastle.math.ec.custom.sec.f.f(jArr5, jArr6, jArr5);
                        org.bouncycastle.math.ec.custom.sec.f.Q(jArr5, jArr3);
                        org.bouncycastle.math.ec.custom.sec.f.J(x0Var2.f89708g, jArrK, jArr);
                        org.bouncycastle.math.ec.custom.sec.f.a(jArr, jArr4, jArr2);
                        org.bouncycastle.math.ec.custom.sec.f.d0(jArr2, jArr2);
                        boolean zS = in.swiggy.android.widget.grid.meals.view.di.a.s(jArr2);
                        h hVar19 = this.f89751a;
                        boolean zS2 = in.swiggy.android.widget.grid.meals.view.di.a.s(jArr3);
                        if (zS) {
                            return zS2 ? qVar.w() : hVar19.l();
                        }
                        if (zS2) {
                            return new o(hVar19, new x0(jArr3), a1.f89591m, i7);
                        }
                        x0 x0Var7 = new x0();
                        long[] jArr7 = new long[9];
                        x0Var7.f89708g = jArr7;
                        org.bouncycastle.math.ec.custom.sec.f.d0(jArr3, jArr7);
                        org.bouncycastle.math.ec.custom.sec.f.D(jArr7, jArr, jArr7);
                        x0 x0Var8 = new x0(jArr);
                        org.bouncycastle.math.ec.custom.sec.f.D(jArr3, jArr2, jArr);
                        org.bouncycastle.math.ec.custom.sec.f.J(jArr, jArrK, jArr);
                        x0 x0Var9 = new x0(jArr2);
                        org.bouncycastle.math.ec.custom.sec.f.a(jArr3, jArr2, jArr2);
                        org.bouncycastle.math.ec.custom.sec.f.d0(jArr2, jArr2);
                        for (int i8 = 0; i8 < 18; i8++) {
                            jArr5[i8] = 0;
                        }
                        org.bouncycastle.math.ec.custom.sec.f.I(x0Var9.f89708g, jArr4, jArr5);
                        long[] jArr8 = x0Var6.f89708g;
                        jArr4[0] = jArr8[0] ^ 1;
                        for (int i9 = 1; i9 < 9; i9++) {
                            jArr4[i9] = jArr8[i9];
                        }
                        org.bouncycastle.math.ec.custom.sec.f.I(jArr4, x0Var8.f89708g, jArr5);
                        org.bouncycastle.math.ec.custom.sec.f.Q(jArr5, x0Var9.f89708g);
                        return new o(hVar19, x0Var7, x0Var9, new m[]{x0Var8}, 18);
                    }
                }
                return qVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(h hVar, m mVar, m mVar2, m[] mVarArr, int i2) {
        super(hVar, mVar, mVar2, mVarArr);
        this.f89748g = i2;
    }
}
