package org.bouncycastle.math.ec;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes8.dex */
public abstract class d extends h {
    /* JADX WARN: Code duplicated, block: B:14:0x0021  */
    /* JADX WARN: Illegal instructions before constructor call */
    public d(BigInteger bigInteger) {
        org.bouncycastle.math.field.e eVar;
        org.bouncycastle.math.field.e eVar2 = org.bouncycastle.math.field.b.f89787a;
        int iBitLength = bigInteger.bitLength();
        if (bigInteger.signum() <= 0 || iBitLength < 2) {
            com.google.gson.internal.c.t("'characteristic' must be >= 2");
            throw null;
        }
        if (iBitLength >= 3) {
            eVar = new org.bouncycastle.math.field.e(bigInteger);
        } else {
            int iIntValue = bigInteger.intValue();
            if (iIntValue == 2) {
                eVar = org.bouncycastle.math.field.b.f89787a;
            } else if (iIntValue != 3) {
                eVar = new org.bouncycastle.math.field.e(bigInteger);
            } else {
                eVar = org.bouncycastle.math.field.b.b;
            }
        }
        super(eVar);
    }

    @Override // org.bouncycastle.math.ec.h
    public final q h(BigInteger bigInteger, int i2) {
        m mVarJ = j(bigInteger);
        m mVarN = mVarJ.o().a(this.b).j(mVarJ).a(this.f89735c).n();
        if (mVarN == null) {
            com.google.gson.internal.c.t("Invalid point compression");
            return null;
        }
        if (mVarN.s() != (i2 == 1)) {
            mVarN = mVarN.m();
        }
        return e(mVarJ, mVarN);
    }

    @Override // org.bouncycastle.math.ec.h
    public final boolean n(BigInteger bigInteger) {
        return bigInteger != null && bigInteger.signum() >= 0 && bigInteger.compareTo(this.f89734a.b()) < 0;
    }

    @Override // org.bouncycastle.math.ec.h
    public m q(SecureRandom secureRandom) {
        BigInteger bigIntegerE;
        BigInteger bigIntegerB = this.f89734a.b();
        while (true) {
            bigIntegerE = org.bouncycastle.util.b.e(secureRandom, bigIntegerB.bitLength());
            if (bigIntegerE.signum() > 0 && bigIntegerE.compareTo(bigIntegerB) < 0) {
                break;
            }
        }
        m mVarJ = j(bigIntegerE);
        while (true) {
            BigInteger bigIntegerE2 = org.bouncycastle.util.b.e(secureRandom, bigIntegerB.bitLength());
            if (bigIntegerE2.signum() > 0 && bigIntegerE2.compareTo(bigIntegerB) < 0) {
                return mVarJ.j(j(bigIntegerE2));
            }
        }
    }
}
