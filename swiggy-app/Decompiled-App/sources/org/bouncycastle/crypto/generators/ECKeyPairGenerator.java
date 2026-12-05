package org.bouncycastle.crypto.generators;

import in.swiggy.android.foodcartcommons.services.c;
import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.AsymmetricCipherKeyPair;
import org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator;
import org.bouncycastle.crypto.KeyGenerationParameters;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECKeyGenerationParameters;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.math.ec.a;
import org.bouncycastle.math.ec.b0;
import org.bouncycastle.math.ec.n;
import org.bouncycastle.math.ec.r;
import org.bouncycastle.util.b;

/* JADX INFO: loaded from: classes8.dex */
public class ECKeyPairGenerator implements AsymmetricCipherKeyPairGenerator, a {
    ECDomainParameters params;
    SecureRandom random;

    public n createBasePointMultiplier() {
        return new r(0);
    }

    @Override // org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator
    public AsymmetricCipherKeyPair generateKeyPair() {
        BigInteger n = this.params.getN();
        int iBitLength = n.bitLength();
        int i2 = iBitLength >>> 2;
        while (true) {
            BigInteger bigIntegerE = b.e(this.random, iBitLength);
            if (bigIntegerE.compareTo(a.b) >= 0 && bigIntegerE.compareTo(n) < 0 && b0.d(bigIntegerE) >= i2) {
                return new AsymmetricCipherKeyPair((AsymmetricKeyParameter) new ECPublicKeyParameters(((c) createBasePointMultiplier()).K(this.params.getG(), bigIntegerE), this.params), (AsymmetricKeyParameter) new ECPrivateKeyParameters(bigIntegerE, this.params));
            }
        }
    }

    @Override // org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator
    public void init(KeyGenerationParameters keyGenerationParameters) {
        ECKeyGenerationParameters eCKeyGenerationParameters = (ECKeyGenerationParameters) keyGenerationParameters;
        this.random = eCKeyGenerationParameters.getRandom();
        this.params = eCKeyGenerationParameters.getDomainParameters();
    }
}
