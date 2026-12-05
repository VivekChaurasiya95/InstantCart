package org.bouncycastle.math.ec;

import java.math.BigInteger;
import java.util.Hashtable;
import org.bouncycastle.crypto.CryptoServicesRegistrar;

/* JADX INFO: loaded from: classes8.dex */
public abstract class q {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final m[] f89750f = new m[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f89751a;
    public final m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f89752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m[] f89753d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Hashtable f89754e;

    /* JADX WARN: Illegal instructions before constructor call */
    public q(h hVar, m mVar, m mVar2) {
        m[] mVarArr;
        int i2 = hVar == null ? 0 : hVar.f89738f;
        if (i2 == 0 || i2 == 5) {
            mVarArr = f89750f;
        } else {
            m mVarJ = hVar.j(a.b);
            if (i2 == 1 || i2 == 2) {
                mVarArr = new m[]{mVarJ};
            } else if (i2 == 3) {
                mVarArr = new m[]{mVarJ, mVarJ, mVarJ};
            } else if (i2 != 4) {
                if (i2 != 6) {
                    com.google.gson.internal.c.t("unknown coordinate system");
                    throw null;
                }
                mVarArr = new m[]{mVarJ};
            } else {
                mVarArr = new m[]{mVarJ, hVar.b};
            }
        }
        this(hVar, mVar, mVar2, mVarArr);
    }

    public abstract q a(q qVar);

    public final void b() {
        if (k()) {
            return;
        }
        defpackage.e.f("point not in normal form");
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0076 A[RETURN] */
    public final boolean c(q qVar) {
        if (qVar != null) {
            h hVar = qVar.f89751a;
            h hVar2 = this.f89751a;
            boolean z = hVar2 == null;
            boolean z2 = hVar == null;
            boolean zJ = j();
            boolean zJ2 = qVar.j();
            if (zJ || zJ2) {
                if (zJ && zJ2 && (z || z2 || hVar2.i(hVar))) {
                    return true;
                }
            } else if (!z || !z2) {
                if (z) {
                    qVar = qVar.n();
                } else if (z2) {
                    this = n();
                } else if (hVar2.i(hVar)) {
                    q[] qVarArr = {this, hVar2.m(qVar)};
                    hVar2.o(qVarArr, 0, 2, null);
                    q qVar2 = qVarArr[0];
                    qVar = qVarArr[1];
                    this = qVar2;
                }
                if (!this.b.equals(qVar.b) && this.g().equals(qVar.g())) {
                    return true;
                }
            } else if (!this.b.equals(qVar.b)) {
            }
        }
        return false;
    }

    public final m d() {
        b();
        return g();
    }

    public final int e() {
        h hVar = this.f89751a;
        if (hVar == null) {
            return 0;
        }
        return hVar.f89738f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q) {
            return c((q) obj);
        }
        return false;
    }

    public final byte[] f() {
        if (j()) {
            return new byte[1];
        }
        q qVarN = n();
        byte[] bArrE = qVarN.b.e();
        byte[] bArrE2 = qVarN.g().e();
        byte[] bArr = new byte[bArrE.length + bArrE2.length + 1];
        bArr[0] = 4;
        System.arraycopy(bArrE, 0, bArr, 1, bArrE.length);
        System.arraycopy(bArrE2, 0, bArr, bArrE.length + 1, bArrE2.length);
        return bArr;
    }

    public m g() {
        return this.f89752c;
    }

    public m h() {
        m[] mVarArr = this.f89753d;
        if (mVarArr.length <= 0) {
            return null;
        }
        return mVarArr[0];
    }

    public final int hashCode() {
        h hVar = this.f89751a;
        int i2 = hVar == null ? 0 : ~hVar.hashCode();
        if (j()) {
            return i2;
        }
        q qVarN = n();
        return (qVarN.g().hashCode() * 257) ^ (i2 ^ (qVarN.b.hashCode() * 17));
    }

    public final boolean i(boolean z, boolean z2) {
        if (j()) {
            return true;
        }
        return !((z) this.f89751a.p(this, "bc_validity", new com.bumptech.glide.manager.a(this, z, z2))).f89785a;
    }

    public final boolean j() {
        if (this.b == null || this.f89752c == null) {
            return true;
        }
        m[] mVarArr = this.f89753d;
        return mVarArr.length > 0 && mVarArr[0].i();
    }

    public final boolean k() {
        int iE = e();
        return iE == 0 || iE == 5 || j() || this.f89753d[0].h();
    }

    public final q l(BigInteger bigInteger) {
        h hVar = this.f89751a;
        if (hVar.f89740h == null) {
            hVar.f89740h = hVar.c();
        }
        return ((in.swiggy.android.foodcartcommons.services.c) hVar.f89740h).K(this, bigInteger);
    }

    public abstract q m();

    public final q n() {
        int iE;
        if (j() || (iE = e()) == 0 || iE == 5) {
            return this;
        }
        m mVarH = h();
        if (mVarH.h()) {
            return this;
        }
        h hVar = this.f89751a;
        if (hVar != null) {
            m mVarQ = hVar.q(CryptoServicesRegistrar.getSecureRandom());
            return o(mVarH.j(mVarQ).g().j(mVarQ));
        }
        defpackage.e.f("Detached points must be in affine coordinates");
        return null;
    }

    public final q o(m mVar) {
        int iE = e();
        m mVar2 = this.f89752c;
        m mVar3 = this.b;
        h hVar = this.f89751a;
        if (iE != 1) {
            if (iE == 2 || iE == 3 || iE == 4) {
                m mVarO = mVar.o();
                return hVar.e(mVar3.j(mVarO), mVar2.j(mVarO.j(mVar)));
            }
            if (iE != 6) {
                defpackage.e.f("not a projective coordinate system");
                return null;
            }
        }
        return hVar.e(mVar3.j(mVar), mVar2.j(mVar));
    }

    public abstract boolean p();

    public boolean q() {
        BigInteger bigInteger;
        BigInteger bigInteger2 = a.b;
        h hVar = this.f89751a;
        return bigInteger2.equals(hVar.f89737e) || (bigInteger = hVar.f89736d) == null || b0.l(this, bigInteger).j();
    }

    public q r(m mVar) {
        if (j()) {
            return this;
        }
        return this.f89751a.f(this.b.j(mVar), this.f89752c, this.f89753d);
    }

    public q s(m mVar) {
        if (j()) {
            return this;
        }
        return this.f89751a.f(this.b, this.f89752c.j(mVar), this.f89753d);
    }

    public abstract q t(q qVar);

    public final String toString() {
        if (j()) {
            return "INF";
        }
        StringBuffer stringBuffer = new StringBuffer("(");
        stringBuffer.append(this.b);
        stringBuffer.append(',');
        stringBuffer.append(this.f89752c);
        int i2 = 0;
        while (true) {
            m[] mVarArr = this.f89753d;
            if (i2 >= mVarArr.length) {
                stringBuffer.append(')');
                return stringBuffer.toString();
            }
            stringBuffer.append(',');
            stringBuffer.append(mVarArr[i2]);
            i2++;
        }
    }

    public q u() {
        return x(this);
    }

    public q v(int i2) {
        if (i2 < 0) {
            com.google.gson.internal.c.t("'e' cannot be negative");
            return null;
        }
        while (true) {
            i2--;
            if (i2 < 0) {
                return this;
            }
            this = this.w();
        }
    }

    public abstract q w();

    public abstract q x(q qVar);

    public q(h hVar, m mVar, m mVar2, m[] mVarArr) {
        this.f89754e = null;
        this.f89751a = hVar;
        this.b = mVar;
        this.f89752c = mVar2;
        this.f89753d = mVarArr;
    }
}
