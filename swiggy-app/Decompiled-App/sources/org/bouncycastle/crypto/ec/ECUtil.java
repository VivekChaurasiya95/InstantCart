package org.bouncycastle.crypto.ec;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.math.ec.a;
import org.bouncycastle.util.b;

/* JADX INFO: loaded from: classes8.dex */
class ECUtil {
    public static BigInteger generateK(BigInteger bigInteger, SecureRandom secureRandom) {
        int iBitLength = bigInteger.bitLength();
        while (true) {
            BigInteger bigIntegerE = b.e(secureRandom, iBitLength);
            if (!bigIntegerE.equals(a.f89546a) && bigIntegerE.compareTo(bigInteger) < 0) {
                return bigIntegerE;
            }
        }
    }
}
