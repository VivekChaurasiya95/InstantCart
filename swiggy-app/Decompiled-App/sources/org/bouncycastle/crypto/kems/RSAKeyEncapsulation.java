package org.bouncycastle.crypto.kems;

import com.google.gson.internal.c;
import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DerivationFunction;
import org.bouncycastle.crypto.KeyEncapsulation;
import org.bouncycastle.crypto.params.KDFParameters;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.RSAKeyParameters;
import org.bouncycastle.util.b;

/* JADX INFO: loaded from: classes8.dex */
public class RSAKeyEncapsulation implements KeyEncapsulation {
    private DerivationFunction kdf;
    private RSAKeyParameters key;
    private SecureRandom rnd;
    private static final BigInteger ZERO = BigInteger.valueOf(0);
    private static final BigInteger ONE = BigInteger.valueOf(1);

    public RSAKeyEncapsulation(DerivationFunction derivationFunction, SecureRandom secureRandom) {
        this.kdf = derivationFunction;
        this.rnd = secureRandom;
    }

    @Override // org.bouncycastle.crypto.KeyEncapsulation
    public CipherParameters decrypt(byte[] bArr, int i2, int i3, int i4) throws IllegalArgumentException {
        if (!this.key.isPrivate()) {
            c.t("Private key required for decryption");
            return null;
        }
        BigInteger modulus = this.key.getModulus();
        BigInteger exponent = this.key.getExponent();
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, i2, bArr2, 0, i3);
        return generateKey(modulus, new BigInteger(1, bArr2).modPow(exponent, modulus), i4);
    }

    @Override // org.bouncycastle.crypto.KeyEncapsulation
    public CipherParameters encrypt(byte[] bArr, int i2, int i3) throws IllegalArgumentException {
        if (this.key.isPrivate()) {
            c.t("Public key required for encryption");
            return null;
        }
        BigInteger modulus = this.key.getModulus();
        BigInteger exponent = this.key.getExponent();
        BigInteger bigIntegerF = b.f(ZERO, modulus.subtract(ONE), this.rnd);
        byte[] bArrC = b.c(bigIntegerF.modPow(exponent, modulus), (modulus.bitLength() + 7) / 8);
        System.arraycopy(bArrC, 0, bArr, i2, bArrC.length);
        return generateKey(modulus, bigIntegerF, i3);
    }

    public KeyParameter generateKey(BigInteger bigInteger, BigInteger bigInteger2, int i2) {
        this.kdf.init(new KDFParameters(b.c(bigInteger2, (bigInteger.bitLength() + 7) / 8), null));
        byte[] bArr = new byte[i2];
        this.kdf.generateBytes(bArr, 0, i2);
        return new KeyParameter(bArr);
    }

    @Override // org.bouncycastle.crypto.KeyEncapsulation
    public void init(CipherParameters cipherParameters) throws IllegalArgumentException {
        if (cipherParameters instanceof RSAKeyParameters) {
            this.key = (RSAKeyParameters) cipherParameters;
        } else {
            c.t("RSA key required");
        }
    }

    public CipherParameters decrypt(byte[] bArr, int i2) {
        return decrypt(bArr, 0, bArr.length, i2);
    }

    public CipherParameters encrypt(byte[] bArr, int i2) {
        return encrypt(bArr, 0, i2);
    }
}
