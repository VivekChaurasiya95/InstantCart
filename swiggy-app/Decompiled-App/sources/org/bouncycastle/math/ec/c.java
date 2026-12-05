package org.bouncycastle.math.ec;

import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Random;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c extends h {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public BigInteger[] f89563i;

    /* JADX WARN: Illegal instructions before constructor call */
    public c(int i2, int i3, int i4, int i5) {
        org.bouncycastle.math.field.d dVarA;
        if (i3 == 0) {
            com.google.gson.internal.c.t("k1 must be > 0");
            throw null;
        }
        if (i4 == 0) {
            if (i5 != 0) {
                com.google.gson.internal.c.t("k3 must be 0 if k2 == 0");
                throw null;
            }
            dVarA = org.bouncycastle.math.field.b.a(new int[]{0, i3, i2});
        } else {
            if (i4 <= i3) {
                com.google.gson.internal.c.t("k2 must be > k1");
                throw null;
            }
            if (i5 <= i4) {
                com.google.gson.internal.c.t("k3 must be > k2");
                throw null;
            }
            dVarA = org.bouncycastle.math.field.b.a(new int[]{0, i3, i4, i5, i2});
        }
        super(dVarA);
        this.f89563i = null;
    }

    @Override // org.bouncycastle.math.ec.h
    public final q d(BigInteger bigInteger, BigInteger bigInteger2) {
        m mVarJ = j(bigInteger);
        m mVarJ2 = j(bigInteger2);
        int i2 = this.f89738f;
        if (i2 == 5 || i2 == 6) {
            if (!mVarJ.i()) {
                mVarJ2 = mVarJ2.d(mVarJ).a(mVarJ);
            } else if (!mVarJ2.o().equals(this.f89735c)) {
                kotlinx.io.a.w();
                return null;
            }
        }
        return e(mVarJ, mVarJ2);
    }

    @Override // org.bouncycastle.math.ec.h
    public final q h(BigInteger bigInteger, int i2) {
        m mVarA;
        m mVarJ = j(bigInteger);
        if (mVarJ.i()) {
            mVarA = this.f89735c.n();
        } else {
            m mVarU = u(mVarJ.o().g().j(this.f89735c).a(this.b).a(mVarJ));
            if (mVarU != null) {
                if (mVarU.s() != (i2 == 1)) {
                    mVarU = mVarU.b();
                }
                int i3 = this.f89738f;
                mVarA = (i3 == 5 || i3 == 6) ? mVarU.a(mVarJ) : mVarU.j(mVarJ);
            } else {
                mVarA = null;
            }
        }
        if (mVarA != null) {
            return e(mVarJ, mVarA);
        }
        com.google.gson.internal.c.t("Invalid point compression");
        return null;
    }

    @Override // org.bouncycastle.math.ec.h
    public final boolean n(BigInteger bigInteger) {
        return bigInteger != null && bigInteger.signum() >= 0 && bigInteger.bitLength() <= k();
    }

    @Override // org.bouncycastle.math.ec.h
    public final m q(SecureRandom secureRandom) {
        BigInteger bigIntegerE;
        BigInteger bigIntegerE2;
        int iK = k();
        do {
            bigIntegerE = org.bouncycastle.util.b.e(secureRandom, iK);
        } while (bigIntegerE.signum() <= 0);
        m mVarJ = j(bigIntegerE);
        do {
            bigIntegerE2 = org.bouncycastle.util.b.e(secureRandom, iK);
        } while (bigIntegerE2.signum() <= 0);
        return mVarJ.j(j(bigIntegerE2));
    }

    public boolean t() {
        if (this.f89736d == null || this.f89737e == null || !this.f89735c.h()) {
            return false;
        }
        return this.b.i() || this.b.h();
    }

    public final m u(m mVar) {
        m mVarA;
        i iVar = (i) mVar;
        boolean zV = iVar.v();
        if (zV && iVar.w() != 0) {
            return null;
        }
        int iK = k();
        if ((iK & 1) != 0) {
            m mVarU = iVar.u();
            if (zV || mVarU.o().a(mVarU).a(mVar).i()) {
                return mVarU;
            }
            return null;
        }
        if (mVar.i()) {
            return mVar;
        }
        m mVarJ = j(a.f89546a);
        Random random = new Random();
        do {
            m mVarJ2 = j(new BigInteger(iK, random));
            m mVarA2 = mVar;
            mVarA = mVarJ;
            for (int i2 = 1; i2 < iK; i2++) {
                m mVarO = mVarA2.o();
                mVarA = mVarA.o().a(mVarO.j(mVarJ2));
                mVarA2 = mVarO.a(mVar);
            }
            if (!mVarA2.i()) {
                return null;
            }
        } while (mVarA.o().a(mVarA).i());
        return mVarA;
    }
}
