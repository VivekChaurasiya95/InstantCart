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
import org.bouncycastle.math.ec.n;
import org.bouncycastle.math.ec.q;
import org.bouncycastle.math.ec.r;
import org.bouncycastle.util.b;

/* JADX INFO: loaded from: classes8.dex */
public class ECGOST3410_2012Signer implements DSAExt {
    ECKeyParameters key;
    SecureRandom random;

    public n createBasePointMultiplier() {
        return new r(0);
    }

    @Override // org.bouncycastle.crypto.DSA
    public BigInteger[] generateSignature(byte[] bArr) {
        BigInteger bigInteger = new BigInteger(1, in.swiggy.android.widget.multisizemxn.item.n.E(bArr));
        ECDomainParameters parameters = this.key.getParameters();
        BigInteger n = parameters.getN();
        BigInteger d2 = ((ECPrivateKeyParameters) this.key).getD();
        n nVarCreateBasePointMultiplier = createBasePointMultiplier();
        while (true) {
            BigInteger bigIntegerE = b.e(this.random, n.bitLength());
            BigInteger bigInteger2 = a.f89546a;
            if (!bigIntegerE.equals(bigInteger2)) {
                q qVarN = ((c) nVarCreateBasePointMultiplier).K(parameters.getG(), bigIntegerE).n();
                qVarN.b();
                BigInteger bigIntegerMod = qVarN.b.t().mod(n);
                if (bigIntegerMod.equals(bigInteger2)) {
                    continue;
                } else {
                    BigInteger bigIntegerMod2 = bigIntegerE.multiply(bigInteger).add(d2.multiply(bigIntegerMod)).mod(n);
                    if (!bigIntegerMod2.equals(bigInteger2)) {
                        return new BigInteger[]{bigIntegerMod, bigIntegerMod2};
                    }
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
        if (!z) {
            this.key = (ECPublicKeyParameters) cipherParameters;
            return;
        }
        if (!(cipherParameters instanceof ParametersWithRandom)) {
            this.random = CryptoServicesRegistrar.getSecureRandom();
            this.key = (ECPrivateKeyParameters) cipherParameters;
        } else {
            ParametersWithRandom parametersWithRandom = (ParametersWithRandom) cipherParameters;
            this.random = parametersWithRandom.getRandom();
            this.key = (ECPrivateKeyParameters) parametersWithRandom.getParameters();
        }
    }

    @Override // org.bouncycastle.crypto.DSA
    public boolean verifySignature(byte[] bArr, BigInteger bigInteger, BigInteger bigInteger2) {
        BigInteger bigInteger3 = new BigInteger(1, in.swiggy.android.widget.multisizemxn.item.n.E(bArr));
        BigInteger n = this.key.getParameters().getN();
        BigInteger bigInteger4 = a.b;
        if (bigInteger.compareTo(bigInteger4) < 0 || bigInteger.compareTo(n) >= 0 || bigInteger2.compareTo(bigInteger4) < 0 || bigInteger2.compareTo(n) >= 0) {
            return false;
        }
        BigInteger bigIntegerK = b.k(n, bigInteger3);
        q qVarN = b0.m(this.key.getParameters().getG(), bigInteger2.multiply(bigIntegerK).mod(n), ((ECPublicKeyParameters) this.key).getQ(), n.subtract(bigInteger).multiply(bigIntegerK).mod(n)).n();
        if (qVarN.j()) {
            return false;
        }
        qVarN.b();
        return qVarN.b.t().mod(n).equals(bigInteger);
    }
}
