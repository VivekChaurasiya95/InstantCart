package org.bouncycastle.crypto.signers;

import in.swiggy.android.foodcartcommons.services.c;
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
import org.bouncycastle.math.ec.a;
import org.bouncycastle.math.ec.b0;
import org.bouncycastle.math.ec.h;
import org.bouncycastle.math.ec.m;
import org.bouncycastle.math.ec.n;
import org.bouncycastle.math.ec.q;
import org.bouncycastle.math.ec.r;
import org.bouncycastle.util.b;

/* JADX INFO: loaded from: classes8.dex */
public class ECDSASigner implements a, DSAExt {
    private final DSAKCalculator kCalculator;
    private ECKeyParameters key;
    private SecureRandom random;

    public ECDSASigner() {
        this.kCalculator = new RandomDSAKCalculator();
    }

    public BigInteger calculateE(BigInteger bigInteger, byte[] bArr) {
        int iBitLength = bigInteger.bitLength();
        int length = bArr.length * 8;
        BigInteger bigInteger2 = new BigInteger(1, bArr);
        return iBitLength < length ? bigInteger2.shiftRight(length - iBitLength) : bigInteger2;
    }

    public n createBasePointMultiplier() {
        return new r(0);
    }

    @Override // org.bouncycastle.crypto.DSA
    public BigInteger[] generateSignature(byte[] bArr) {
        ECDomainParameters parameters = this.key.getParameters();
        BigInteger n = parameters.getN();
        BigInteger bigIntegerCalculateE = calculateE(n, bArr);
        BigInteger d2 = ((ECPrivateKeyParameters) this.key).getD();
        boolean zIsDeterministic = this.kCalculator.isDeterministic();
        DSAKCalculator dSAKCalculator = this.kCalculator;
        if (zIsDeterministic) {
            dSAKCalculator.init(n, d2, bArr);
        } else {
            dSAKCalculator.init(n, this.random);
        }
        n nVarCreateBasePointMultiplier = createBasePointMultiplier();
        while (true) {
            BigInteger bigIntegerNextK = this.kCalculator.nextK();
            q qVarN = ((c) nVarCreateBasePointMultiplier).K(parameters.getG(), bigIntegerNextK).n();
            qVarN.b();
            BigInteger bigIntegerMod = qVarN.b.t().mod(n);
            BigInteger bigInteger = a.f89546a;
            if (!bigIntegerMod.equals(bigInteger)) {
                BigInteger bigIntegerMod2 = b.j(n, bigIntegerNextK).multiply(bigIntegerCalculateE.add(d2.multiply(bigIntegerMod))).mod(n);
                if (!bigIntegerMod2.equals(bigInteger)) {
                    return new BigInteger[]{bigIntegerMod, bigIntegerMod2};
                }
            }
        }
    }

    public m getDenominator(int i2, q qVar) {
        if (i2 != 1) {
            if (i2 == 2 || i2 == 3 || i2 == 4) {
                return qVar.h().o();
            }
            if (i2 != 6 && i2 != 7) {
                return null;
            }
        }
        return qVar.h();
    }

    @Override // org.bouncycastle.crypto.DSAExt
    public BigInteger getOrder() {
        return this.key.getParameters().getN();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002a  */
    @Override // org.bouncycastle.crypto.DSA
    public void init(boolean z, CipherParameters cipherParameters) {
        ECKeyParameters eCKeyParameters;
        SecureRandom random;
        boolean z2;
        if (z) {
            if (cipherParameters instanceof ParametersWithRandom) {
                ParametersWithRandom parametersWithRandom = (ParametersWithRandom) cipherParameters;
                this.key = (ECPrivateKeyParameters) parametersWithRandom.getParameters();
                random = parametersWithRandom.getRandom();
            } else {
                eCKeyParameters = (ECPrivateKeyParameters) cipherParameters;
            }
            if (z || this.kCalculator.isDeterministic()) {
                z2 = false;
            } else {
                z2 = true;
            }
            this.random = initSecureRandom(z2, random);
        }
        eCKeyParameters = (ECPublicKeyParameters) cipherParameters;
        this.key = eCKeyParameters;
        random = null;
        if (z) {
            z2 = false;
        } else {
            z2 = false;
        }
        this.random = initSecureRandom(z2, random);
    }

    public SecureRandom initSecureRandom(boolean z, SecureRandom secureRandom) {
        if (z) {
            return CryptoServicesRegistrar.getSecureRandom(secureRandom);
        }
        return null;
    }

    @Override // org.bouncycastle.crypto.DSA
    public boolean verifySignature(byte[] bArr, BigInteger bigInteger, BigInteger bigInteger2) {
        BigInteger bigInteger3;
        m denominator;
        ECDomainParameters parameters = this.key.getParameters();
        BigInteger n = parameters.getN();
        BigInteger bigIntegerCalculateE = calculateE(n, bArr);
        BigInteger bigInteger4 = a.b;
        if (bigInteger.compareTo(bigInteger4) < 0 || bigInteger.compareTo(n) >= 0 || bigInteger2.compareTo(bigInteger4) < 0 || bigInteger2.compareTo(n) >= 0) {
            return false;
        }
        BigInteger bigIntegerK = b.k(n, bigInteger2);
        q qVarM = b0.m(parameters.getG(), bigIntegerCalculateE.multiply(bigIntegerK).mod(n), ((ECPublicKeyParameters) this.key).getQ(), bigInteger.multiply(bigIntegerK).mod(n));
        if (qVarM.j()) {
            return false;
        }
        h hVar = qVarM.f89751a;
        if (hVar == null || (bigInteger3 = hVar.f89737e) == null || bigInteger3.compareTo(a.f89550f) > 0 || (denominator = getDenominator(hVar.f89738f, qVarM)) == null || denominator.i()) {
            q qVarN = qVarM.n();
            qVarN.b();
            return qVarN.b.t().mod(n).equals(bigInteger);
        }
        m mVar = qVarM.b;
        while (hVar.n(bigInteger)) {
            if (hVar.j(bigInteger).j(denominator).equals(mVar)) {
                return true;
            }
            bigInteger = bigInteger.add(n);
        }
        return false;
    }

    public ECDSASigner(DSAKCalculator dSAKCalculator) {
        this.kCalculator = dSAKCalculator;
    }
}
