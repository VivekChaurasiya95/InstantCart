package org.bouncycastle.crypto.params;

import com.google.gson.internal.c;
import in.swiggy.android.orderdetails.utils.b;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class DHPublicKeyParameters extends DHKeyParameters {
    private static final BigInteger ONE = BigInteger.valueOf(1);
    private static final BigInteger TWO = BigInteger.valueOf(2);
    private BigInteger y;

    public DHPublicKeyParameters(BigInteger bigInteger, DHParameters dHParameters) {
        super(false, dHParameters);
        this.y = validate(bigInteger, dHParameters);
    }

    private static int legendre(BigInteger bigInteger, BigInteger bigInteger2) {
        int iBitLength = bigInteger2.bitLength();
        int[] iArrR = b.r(bigInteger, iBitLength);
        int[] iArrR2 = b.r(bigInteger2, iBitLength);
        int length = iArrR2.length;
        int i2 = 0;
        while (true) {
            int i3 = iArrR[0];
            byte b = -1;
            if (i3 == 0) {
                int i4 = length;
                int i5 = 0;
                while (true) {
                    i4--;
                    if (i4 >= 0) {
                        int i6 = iArrR[i4];
                        iArrR[i4] = i5;
                        i5 = i6;
                    }
                }
            } else {
                int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(i3);
                if (iNumberOfTrailingZeros > 0) {
                    int i7 = length;
                    int i8 = 0;
                    while (true) {
                        i7--;
                        if (i7 < 0) {
                            break;
                        }
                        int i9 = iArrR[i7];
                        iArrR[i7] = (i8 << (-iNumberOfTrailingZeros)) | (i9 >>> iNumberOfTrailingZeros);
                        i8 = i9;
                    }
                    int i10 = iArrR2[0];
                    i2 ^= (iNumberOfTrailingZeros << 1) & (i10 ^ (i10 >>> 1));
                }
                int i11 = length - 1;
                while (true) {
                    if (i11 < 0) {
                        b = 0;
                        break;
                    }
                    int i12 = iArrR[i11] ^ Integer.MIN_VALUE;
                    int i13 = Integer.MIN_VALUE ^ iArrR2[i11];
                    if (i12 < i13) {
                        break;
                    }
                    if (i12 > i13) {
                        b = 1;
                        break;
                    }
                    i11--;
                }
                if (b == 0) {
                    break;
                }
                if (b < 0) {
                    i2 ^= iArrR[0] & iArrR2[0];
                    int[] iArr = iArrR2;
                    iArrR2 = iArrR;
                    iArrR = iArr;
                }
                while (true) {
                    int i14 = length - 1;
                    if (iArrR[i14] != 0) {
                        break;
                    }
                    length = i14;
                }
                b.d0(iArrR, iArrR2, length, iArrR);
            }
        }
        if (b.J(length, iArrR2)) {
            return 1 - (i2 & 2);
        }
        return 0;
    }

    private BigInteger validate(BigInteger bigInteger, DHParameters dHParameters) {
        if (bigInteger == null) {
            c.s("y value cannot be null");
            return null;
        }
        BigInteger p = dHParameters.getP();
        BigInteger bigInteger2 = TWO;
        if (bigInteger.compareTo(bigInteger2) < 0 || bigInteger.compareTo(p.subtract(bigInteger2)) > 0) {
            c.t("invalid DH public key");
            return null;
        }
        BigInteger q = dHParameters.getQ();
        if (q == null || (!(p.testBit(0) && p.bitLength() - 1 == q.bitLength() && p.shiftRight(1).equals(q)) ? !ONE.equals(bigInteger.modPow(q, p)) : 1 != legendre(bigInteger, p))) {
            return bigInteger;
        }
        c.t("Y value does not appear to be in correct group");
        return null;
    }

    @Override // org.bouncycastle.crypto.params.DHKeyParameters
    public boolean equals(Object obj) {
        return (obj instanceof DHPublicKeyParameters) && ((DHPublicKeyParameters) obj).getY().equals(this.y) && super.equals(obj);
    }

    public BigInteger getY() {
        return this.y;
    }

    @Override // org.bouncycastle.crypto.params.DHKeyParameters
    public int hashCode() {
        return super.hashCode() ^ this.y.hashCode();
    }
}
