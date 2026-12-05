package org.bouncycastle.crypto.signers;

import in.swiggy.android.foodcartcommons.services.c;
import in.swiggy.android.widget.multisizemxn.item.n;
import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.CryptoServicesRegistrar;
import org.bouncycastle.crypto.DSAExt;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECKeyParameters;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.math.ec.b0;
import org.bouncycastle.math.ec.h;
import org.bouncycastle.math.ec.m;
import org.bouncycastle.math.ec.q;
import org.bouncycastle.math.ec.r;
import org.bouncycastle.util.b;

/* JADX INFO: loaded from: classes8.dex */
public class DSTU4145Signer implements DSAExt {
    private static final BigInteger ONE = BigInteger.valueOf(1);
    private ECKeyParameters key;
    private SecureRandom random;

    private static BigInteger fieldElement2Integer(BigInteger bigInteger, m mVar) {
        return truncate(mVar.t(), bigInteger.bitLength() - 1);
    }

    private static BigInteger generateRandomInteger(BigInteger bigInteger, SecureRandom secureRandom) {
        return b.e(secureRandom, bigInteger.bitLength() - 1);
    }

    private static m hash2FieldElement(h hVar, byte[] bArr) {
        return hVar.j(truncate(new BigInteger(1, n.E(bArr)), hVar.k()));
    }

    private static BigInteger truncate(BigInteger bigInteger, int i2) {
        return bigInteger.bitLength() > i2 ? bigInteger.mod(ONE.shiftLeft(i2)) : bigInteger;
    }

    public org.bouncycastle.math.ec.n createBasePointMultiplier() {
        return new r(0);
    }

    @Override // org.bouncycastle.crypto.DSA
    public BigInteger[] generateSignature(byte[] bArr) {
        ECDomainParameters parameters = this.key.getParameters();
        h curve = parameters.getCurve();
        m mVarHash2FieldElement = hash2FieldElement(curve, bArr);
        if (mVarHash2FieldElement.i()) {
            mVarHash2FieldElement = curve.j(ONE);
        }
        BigInteger n = parameters.getN();
        BigInteger d2 = ((ECPrivateKeyParameters) this.key).getD();
        org.bouncycastle.math.ec.n nVarCreateBasePointMultiplier = createBasePointMultiplier();
        while (true) {
            BigInteger bigIntegerGenerateRandomInteger = generateRandomInteger(n, this.random);
            q qVarN = ((c) nVarCreateBasePointMultiplier).K(parameters.getG(), bigIntegerGenerateRandomInteger).n();
            qVarN.b();
            m mVar = qVarN.b;
            if (!mVar.i()) {
                BigInteger bigIntegerFieldElement2Integer = fieldElement2Integer(n, mVarHash2FieldElement.j(mVar));
                if (bigIntegerFieldElement2Integer.signum() != 0) {
                    BigInteger bigIntegerMod = bigIntegerFieldElement2Integer.multiply(d2).add(bigIntegerGenerateRandomInteger).mod(n);
                    if (bigIntegerMod.signum() != 0) {
                        return new BigInteger[]{bigIntegerFieldElement2Integer, bigIntegerMod};
                    }
                } else {
                    continue;
                }
            }
        }
    }

    @Override // org.bouncycastle.crypto.DSAExt
    public BigInteger getOrder() {
        return this.key.getParameters().getN();
    }

    @Override // org.bouncycastle.crypto.DSA
    public void init(boolean z, CipherParameters cipherParameters) {
        ECKeyParameters eCKeyParameters;
        if (z) {
            if (cipherParameters instanceof ParametersWithRandom) {
                ParametersWithRandom parametersWithRandom = (ParametersWithRandom) cipherParameters;
                this.random = parametersWithRandom.getRandom();
                cipherParameters = parametersWithRandom.getParameters();
            } else {
                this.random = CryptoServicesRegistrar.getSecureRandom();
            }
            eCKeyParameters = (ECPrivateKeyParameters) cipherParameters;
        } else {
            eCKeyParameters = (ECPublicKeyParameters) cipherParameters;
        }
        this.key = eCKeyParameters;
    }

    @Override // org.bouncycastle.crypto.DSA
    public boolean verifySignature(byte[] bArr, BigInteger bigInteger, BigInteger bigInteger2) {
        if (bigInteger.signum() <= 0 || bigInteger2.signum() <= 0) {
            return false;
        }
        ECDomainParameters parameters = this.key.getParameters();
        BigInteger n = parameters.getN();
        if (bigInteger.compareTo(n) >= 0 || bigInteger2.compareTo(n) >= 0) {
            return false;
        }
        h curve = parameters.getCurve();
        m mVarHash2FieldElement = hash2FieldElement(curve, bArr);
        if (mVarHash2FieldElement.i()) {
            mVarHash2FieldElement = curve.j(ONE);
        }
        q qVarN = b0.m(parameters.getG(), bigInteger2, ((ECPublicKeyParameters) this.key).getQ(), bigInteger).n();
        if (qVarN.j()) {
            return false;
        }
        qVarN.b();
        return fieldElement2Integer(n, mVarHash2FieldElement.j(qVarN.b)).compareTo(bigInteger) == 0;
    }
}
