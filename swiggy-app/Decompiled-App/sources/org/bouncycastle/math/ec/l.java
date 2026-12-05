package org.bouncycastle.math.ec;

import java.math.BigInteger;
import java.util.Random;

/* JADX INFO: loaded from: classes8.dex */
public final class l extends j {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final BigInteger f89745g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final BigInteger f89746h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final BigInteger f89747i;

    public l(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        if (bigInteger3 == null || bigInteger3.signum() < 0 || bigInteger3.compareTo(bigInteger) >= 0) {
            com.google.gson.internal.c.t("x value invalid in Fp field element");
            throw null;
        }
        this.f89745g = bigInteger;
        this.f89746h = bigInteger2;
        this.f89747i = bigInteger3;
    }

    @Override // org.bouncycastle.math.ec.m
    public final m a(m mVar) {
        BigInteger bigIntegerAdd = this.f89747i.add(mVar.t());
        BigInteger bigInteger = this.f89745g;
        if (bigIntegerAdd.compareTo(bigInteger) >= 0) {
            bigIntegerAdd = bigIntegerAdd.subtract(bigInteger);
        }
        return new l(bigInteger, this.f89746h, bigIntegerAdd);
    }

    @Override // org.bouncycastle.math.ec.m
    public final m b() {
        BigInteger bigIntegerAdd = this.f89747i.add(a.b);
        BigInteger bigInteger = this.f89745g;
        if (bigIntegerAdd.compareTo(bigInteger) == 0) {
            bigIntegerAdd = a.f89546a;
        }
        return new l(bigInteger, this.f89746h, bigIntegerAdd);
    }

    @Override // org.bouncycastle.math.ec.m
    public final m d(m mVar) {
        BigInteger bigIntegerT = mVar.t();
        BigInteger bigInteger = this.f89745g;
        return new l(bigInteger, this.f89746h, u(this.f89747i, org.bouncycastle.util.b.j(bigInteger, bigIntegerT)));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f89745g.equals(lVar.f89745g) && this.f89747i.equals(lVar.f89747i);
    }

    @Override // org.bouncycastle.math.ec.m
    public final int f() {
        return this.f89745g.bitLength();
    }

    @Override // org.bouncycastle.math.ec.m
    public final m g() {
        BigInteger bigInteger = this.f89747i;
        BigInteger bigInteger2 = this.f89745g;
        return new l(bigInteger2, this.f89746h, org.bouncycastle.util.b.j(bigInteger2, bigInteger));
    }

    public final int hashCode() {
        return this.f89747i.hashCode() ^ this.f89745g.hashCode();
    }

    @Override // org.bouncycastle.math.ec.m
    public final m j(m mVar) {
        return new l(this.f89745g, this.f89746h, u(this.f89747i, mVar.t()));
    }

    @Override // org.bouncycastle.math.ec.m
    public final m k(m mVar, m mVar2, m mVar3) {
        return new l(this.f89745g, this.f89746h, v(this.f89747i.multiply(mVar.t()).subtract(mVar2.t().multiply(mVar3.t()))));
    }

    @Override // org.bouncycastle.math.ec.m
    public final m l(m mVar, m mVar2, m mVar3) {
        return new l(this.f89745g, this.f89746h, v(this.f89747i.multiply(mVar.t()).add(mVar2.t().multiply(mVar3.t()))));
    }

    @Override // org.bouncycastle.math.ec.m
    public final m m() {
        BigInteger bigInteger = this.f89747i;
        if (bigInteger.signum() == 0) {
            return this;
        }
        BigInteger bigInteger2 = this.f89746h;
        BigInteger bigInteger3 = this.f89745g;
        return new l(bigInteger3, bigInteger2, bigInteger3.subtract(bigInteger));
    }

    @Override // org.bouncycastle.math.ec.m
    public final m n() {
        m mVar;
        int i2;
        BigInteger bigInteger;
        if (i() || h()) {
            return this;
        }
        BigInteger bigInteger2 = this.f89745g;
        int i3 = 0;
        m mVar2 = null;
        if (!bigInteger2.testBit(0)) {
            kotlinx.io.a.s("not done yet");
            return null;
        }
        int i4 = 1;
        boolean zTestBit = bigInteger2.testBit(1);
        BigInteger bigInteger3 = this.f89746h;
        BigInteger bigInteger4 = this.f89747i;
        BigInteger bigInteger5 = a.b;
        if (zTestBit) {
            l lVar = new l(bigInteger2, bigInteger3, bigInteger4.modPow(bigInteger2.shiftRight(2).add(bigInteger5), bigInteger2));
            if (lVar.o().equals(this)) {
                return lVar;
            }
            return null;
        }
        boolean zTestBit2 = bigInteger2.testBit(2);
        BigInteger bigIntegerV = a.f89547c;
        if (zTestBit2) {
            BigInteger bigIntegerModPow = bigInteger4.modPow(bigInteger2.shiftRight(3), bigInteger2);
            BigInteger bigIntegerU = u(bigIntegerModPow, bigInteger4);
            if (u(bigIntegerU, bigIntegerModPow).equals(bigInteger5)) {
                l lVar2 = new l(bigInteger2, bigInteger3, bigIntegerU);
                if (lVar2.o().equals(this)) {
                    return lVar2;
                }
                return null;
            }
            l lVar3 = new l(bigInteger2, bigInteger3, v(bigIntegerU.multiply(bigIntegerV.modPow(bigInteger2.shiftRight(2), bigInteger2))));
            if (lVar3.o().equals(this)) {
                return lVar3;
            }
            return null;
        }
        BigInteger bigIntegerShiftRight = bigInteger2.shiftRight(1);
        if (!bigInteger4.modPow(bigIntegerShiftRight, bigInteger2).equals(bigInteger5)) {
            return null;
        }
        BigInteger bigIntegerShiftLeft = bigInteger4.shiftLeft(1);
        if (bigIntegerShiftLeft.compareTo(bigInteger2) >= 0) {
            bigIntegerShiftLeft = bigIntegerShiftLeft.subtract(bigInteger2);
        }
        BigInteger bigIntegerShiftLeft2 = bigIntegerShiftLeft.shiftLeft(1);
        if (bigIntegerShiftLeft2.compareTo(bigInteger2) >= 0) {
            bigIntegerShiftLeft2 = bigIntegerShiftLeft2.subtract(bigInteger2);
        }
        BigInteger bigIntegerAdd = bigIntegerShiftRight.add(bigInteger5);
        BigInteger bigIntegerSubtract = bigInteger2.subtract(bigInteger5);
        Random random = new Random();
        while (true) {
            BigInteger bigInteger6 = new BigInteger(bigInteger2.bitLength(), random);
            if (bigInteger6.compareTo(bigInteger2) >= 0 || !v(bigInteger6.multiply(bigInteger6).subtract(bigIntegerShiftLeft2)).modPow(bigIntegerShiftRight, bigInteger2).equals(bigIntegerSubtract)) {
                mVar = mVar2;
                i2 = i3;
                i3 = i2;
                mVar2 = mVar;
            } else {
                int iBitLength = bigIntegerAdd.bitLength();
                mVar = mVar2;
                int lowestSetBit = bigIntegerAdd.getLowestSetBit();
                int i5 = iBitLength - i4;
                int i6 = i3;
                BigInteger bigInteger7 = bigIntegerShiftRight;
                BigInteger bigIntegerU2 = bigInteger5;
                BigInteger bigIntegerU3 = bigIntegerU2;
                BigInteger bigInteger8 = bigIntegerU3;
                BigInteger bigInteger9 = bigIntegerV;
                Random random2 = random;
                BigInteger bigIntegerV2 = bigInteger6;
                while (true) {
                    bigInteger = bigIntegerSubtract;
                    int i7 = lowestSetBit + 1;
                    bigIntegerU2 = u(bigIntegerU2, bigIntegerU3);
                    if (i5 < i7) {
                        break;
                    }
                    if (bigIntegerAdd.testBit(i5)) {
                        bigIntegerU3 = u(bigIntegerU2, bigInteger4);
                        BigInteger bigIntegerU4 = u(bigInteger8, bigIntegerV2);
                        bigIntegerV = v(bigIntegerV2.multiply(bigIntegerV).subtract(bigInteger6.multiply(bigIntegerU2)));
                        bigIntegerV2 = v(bigIntegerV2.multiply(bigIntegerV2).subtract(bigIntegerU3.shiftLeft(1)));
                        bigInteger8 = bigIntegerU4;
                    } else {
                        BigInteger bigIntegerV3 = v(bigInteger8.multiply(bigIntegerV).subtract(bigIntegerU2));
                        BigInteger bigIntegerV4 = v(bigIntegerV2.multiply(bigIntegerV).subtract(bigInteger6.multiply(bigIntegerU2)));
                        bigIntegerV = v(bigIntegerV.multiply(bigIntegerV).subtract(bigIntegerU2.shiftLeft(1)));
                        bigIntegerV2 = bigIntegerV4;
                        bigInteger8 = bigIntegerV3;
                        bigIntegerU3 = bigIntegerU2;
                    }
                    i5--;
                    bigIntegerSubtract = bigInteger;
                }
                BigInteger bigIntegerU5 = u(bigIntegerU2, bigInteger4);
                BigInteger bigIntegerV5 = v(bigInteger8.multiply(bigIntegerV).subtract(bigIntegerU2));
                BigInteger bigIntegerV6 = v(bigIntegerV2.multiply(bigIntegerV).subtract(bigInteger6.multiply(bigIntegerU2)));
                BigInteger bigIntegerV7 = v(bigIntegerU2.multiply(bigIntegerU5));
                for (int i8 = 1; i8 <= lowestSetBit; i8++) {
                    bigIntegerV5 = u(bigIntegerV5, bigIntegerV6);
                    bigIntegerV6 = v(bigIntegerV6.multiply(bigIntegerV6).subtract(bigIntegerV7.shiftLeft(1)));
                    bigIntegerV7 = v(bigIntegerV7.multiply(bigIntegerV7));
                }
                BigInteger[] bigIntegerArr = {bigIntegerV5, bigIntegerV6};
                BigInteger bigInteger10 = bigIntegerArr[i6];
                BigInteger bigIntegerSubtract2 = bigIntegerArr[1];
                if (u(bigIntegerSubtract2, bigIntegerSubtract2).equals(bigIntegerShiftLeft2)) {
                    if (bigIntegerSubtract2.testBit(i6)) {
                        bigIntegerSubtract2 = bigInteger2.subtract(bigIntegerSubtract2);
                    }
                    return new l(bigInteger2, bigInteger3, bigIntegerSubtract2.shiftRight(1));
                }
                i2 = i6;
                if (bigInteger10.equals(bigInteger5)) {
                    i3 = i2;
                    i4 = 1;
                    mVar2 = mVar;
                    bigIntegerShiftRight = bigInteger7;
                    bigIntegerV = bigInteger9;
                    random = random2;
                    bigIntegerSubtract = bigInteger;
                } else {
                    if (!bigInteger10.equals(bigInteger)) {
                        return mVar;
                    }
                    i4 = 1;
                    bigIntegerShiftRight = bigInteger7;
                    bigIntegerV = bigInteger9;
                    random = random2;
                    bigIntegerSubtract = bigInteger;
                    i3 = i2;
                    mVar2 = mVar;
                }
            }
        }
    }

    @Override // org.bouncycastle.math.ec.m
    public final m o() {
        BigInteger bigInteger = this.f89747i;
        return new l(this.f89745g, this.f89746h, u(bigInteger, bigInteger));
    }

    @Override // org.bouncycastle.math.ec.m
    public final m p(m mVar, m mVar2) {
        BigInteger bigIntegerT = mVar.t();
        BigInteger bigIntegerT2 = mVar2.t();
        BigInteger bigInteger = this.f89747i;
        return new l(this.f89745g, this.f89746h, v(bigInteger.multiply(bigInteger).add(bigIntegerT.multiply(bigIntegerT2))));
    }

    @Override // org.bouncycastle.math.ec.m
    public final m r(m mVar) {
        BigInteger bigIntegerSubtract = this.f89747i.subtract(mVar.t());
        int iSignum = bigIntegerSubtract.signum();
        BigInteger bigInteger = this.f89745g;
        if (iSignum < 0) {
            bigIntegerSubtract = bigIntegerSubtract.add(bigInteger);
        }
        return new l(bigInteger, this.f89746h, bigIntegerSubtract);
    }

    @Override // org.bouncycastle.math.ec.m
    public final BigInteger t() {
        return this.f89747i;
    }

    public final BigInteger u(BigInteger bigInteger, BigInteger bigInteger2) {
        return v(bigInteger.multiply(bigInteger2));
    }

    public final BigInteger v(BigInteger bigInteger) {
        BigInteger bigInteger2 = this.f89745g;
        BigInteger bigInteger3 = this.f89746h;
        if (bigInteger3 == null) {
            return bigInteger.mod(bigInteger2);
        }
        boolean z = bigInteger.signum() < 0;
        if (z) {
            bigInteger = bigInteger.abs();
        }
        int iBitLength = bigInteger2.bitLength();
        boolean zEquals = bigInteger3.equals(a.b);
        while (bigInteger.bitLength() > iBitLength + 1) {
            BigInteger bigIntegerShiftRight = bigInteger.shiftRight(iBitLength);
            BigInteger bigIntegerSubtract = bigInteger.subtract(bigIntegerShiftRight.shiftLeft(iBitLength));
            if (!zEquals) {
                bigIntegerShiftRight = bigIntegerShiftRight.multiply(bigInteger3);
            }
            bigInteger = bigIntegerShiftRight.add(bigIntegerSubtract);
        }
        while (bigInteger.compareTo(bigInteger2) >= 0) {
            bigInteger = bigInteger.subtract(bigInteger2);
        }
        return (!z || bigInteger.signum() == 0) ? bigInteger : bigInteger2.subtract(bigInteger);
    }
}
