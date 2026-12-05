package org.bouncycastle.crypto.engines;

import defpackage.e;
import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.AsymmetricBlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.CryptoServicesRegistrar;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.crypto.params.RSAKeyParameters;
import org.bouncycastle.crypto.params.RSAPrivateCrtKeyParameters;
import org.bouncycastle.util.b;

/* JADX INFO: loaded from: classes8.dex */
public class RSABlindedEngine implements AsymmetricBlockCipher {
    private static final BigInteger ONE = BigInteger.valueOf(1);
    private RSACoreEngine core = new RSACoreEngine();
    private RSAKeyParameters key;
    private SecureRandom random;

    @Override // org.bouncycastle.crypto.AsymmetricBlockCipher
    public int getInputBlockSize() {
        return this.core.getInputBlockSize();
    }

    @Override // org.bouncycastle.crypto.AsymmetricBlockCipher
    public int getOutputBlockSize() {
        return this.core.getOutputBlockSize();
    }

    @Override // org.bouncycastle.crypto.AsymmetricBlockCipher
    public void init(boolean z, CipherParameters cipherParameters) {
        SecureRandom secureRandom;
        this.core.init(z, cipherParameters);
        if (cipherParameters instanceof ParametersWithRandom) {
            ParametersWithRandom parametersWithRandom = (ParametersWithRandom) cipherParameters;
            RSAKeyParameters rSAKeyParameters = (RSAKeyParameters) parametersWithRandom.getParameters();
            this.key = rSAKeyParameters;
            if (!(rSAKeyParameters instanceof RSAPrivateCrtKeyParameters)) {
                this.random = null;
                return;
            }
            secureRandom = parametersWithRandom.getRandom();
        } else {
            RSAKeyParameters rSAKeyParameters2 = (RSAKeyParameters) cipherParameters;
            this.key = rSAKeyParameters2;
            if (!(rSAKeyParameters2 instanceof RSAPrivateCrtKeyParameters)) {
                this.random = null;
                return;
            }
            secureRandom = CryptoServicesRegistrar.getSecureRandom();
        }
        this.random = secureRandom;
    }

    @Override // org.bouncycastle.crypto.AsymmetricBlockCipher
    public byte[] processBlock(byte[] bArr, int i2, int i3) {
        String str;
        BigInteger bigIntegerProcessBlock;
        RSAPrivateCrtKeyParameters rSAPrivateCrtKeyParameters;
        BigInteger publicExponent;
        if (this.key != null) {
            BigInteger bigIntegerConvertInput = this.core.convertInput(bArr, i2, i3);
            RSAKeyParameters rSAKeyParameters = this.key;
            if (!(rSAKeyParameters instanceof RSAPrivateCrtKeyParameters) || (publicExponent = (rSAPrivateCrtKeyParameters = (RSAPrivateCrtKeyParameters) rSAKeyParameters).getPublicExponent()) == null) {
                bigIntegerProcessBlock = this.core.processBlock(bigIntegerConvertInput);
            } else {
                BigInteger modulus = rSAPrivateCrtKeyParameters.getModulus();
                BigInteger bigInteger = ONE;
                BigInteger bigIntegerF = b.f(bigInteger, modulus.subtract(bigInteger), this.random);
                bigIntegerProcessBlock = this.core.processBlock(bigIntegerF.modPow(publicExponent, modulus).multiply(bigIntegerConvertInput).mod(modulus)).multiply(b.j(modulus, bigIntegerF)).mod(modulus);
                str = bigIntegerConvertInput.equals(bigIntegerProcessBlock.modPow(publicExponent, modulus)) ? "RSA engine not initialised" : "RSA engine faulty decryption/signing detected";
            }
            return this.core.convertOutput(bigIntegerProcessBlock);
        }
        e.f(str);
        return null;
    }
}
