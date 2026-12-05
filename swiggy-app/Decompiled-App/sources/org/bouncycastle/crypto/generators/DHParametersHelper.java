package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.math.ec.b0;
import org.bouncycastle.util.b;

/* JADX INFO: loaded from: classes8.dex */
class DHParametersHelper {
    private static final BigInteger ONE = BigInteger.valueOf(1);
    private static final BigInteger TWO = BigInteger.valueOf(2);

    public static BigInteger[] generateSafePrimes(int i2, int i3, SecureRandom secureRandom) {
        int i4 = i2 - 1;
        int i5 = i2 >>> 2;
        while (true) {
            BigInteger bigIntegerG = b.g(i4, 2, secureRandom);
            BigInteger bigIntegerAdd = bigIntegerG.shiftLeft(1).add(ONE);
            if (bigIntegerAdd.isProbablePrime(i3) && (i3 <= 2 || bigIntegerG.isProbablePrime(i3 - 2))) {
                if (b0.d(bigIntegerAdd) >= i5) {
                    return new BigInteger[]{bigIntegerAdd, bigIntegerG};
                }
            }
        }
    }

    public static BigInteger selectGenerator(BigInteger bigInteger, BigInteger bigInteger2, SecureRandom secureRandom) {
        BigInteger bigIntegerModPow;
        BigInteger bigIntegerSubtract = bigInteger.subtract(TWO);
        do {
            BigInteger bigInteger3 = TWO;
            bigIntegerModPow = b.f(bigInteger3, bigIntegerSubtract, secureRandom).modPow(bigInteger3, bigInteger);
        } while (bigIntegerModPow.equals(ONE));
        return bigIntegerModPow;
    }
}
