package org.bouncycastle.crypto.agreement;

import defpackage.e;
import java.math.BigInteger;
import java.security.AccessControlException;
import org.bouncycastle.crypto.BasicAgreement;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.crypto.params.MQVPrivateParameters;
import org.bouncycastle.crypto.params.MQVPublicParameters;
import org.bouncycastle.math.ec.a;
import org.bouncycastle.math.ec.b0;
import org.bouncycastle.math.ec.h;
import org.bouncycastle.math.ec.q;
import org.bouncycastle.util.f;

/* JADX INFO: loaded from: classes8.dex */
public class ECMQVBasicAgreement implements BasicAgreement {
    MQVPrivateParameters privParams;

    private q calculateMqvAgreement(ECDomainParameters eCDomainParameters, ECPrivateKeyParameters eCPrivateKeyParameters, ECPrivateKeyParameters eCPrivateKeyParameters2, ECPublicKeyParameters eCPublicKeyParameters, ECPublicKeyParameters eCPublicKeyParameters2, ECPublicKeyParameters eCPublicKeyParameters3) {
        BigInteger n = eCDomainParameters.getN();
        int iBitLength = (n.bitLength() + 1) / 2;
        BigInteger bigIntegerShiftLeft = a.b.shiftLeft(iBitLength);
        h curve = eCDomainParameters.getCurve();
        q qVarA = b0.a(curve, eCPublicKeyParameters.getQ());
        q qVarA2 = b0.a(curve, eCPublicKeyParameters2.getQ());
        q qVarA3 = b0.a(curve, eCPublicKeyParameters3.getQ());
        qVarA.b();
        BigInteger bigIntegerMod = eCPrivateKeyParameters.getD().multiply(qVarA.b.t().mod(bigIntegerShiftLeft).setBit(iBitLength)).add(eCPrivateKeyParameters2.getD()).mod(n);
        qVarA3.b();
        BigInteger bit = qVarA3.b.t().mod(bigIntegerShiftLeft).setBit(iBitLength);
        BigInteger bigIntegerMod2 = eCDomainParameters.getH().multiply(bigIntegerMod).mod(n);
        return b0.m(qVarA2, bit.multiply(bigIntegerMod2).mod(n), qVarA3, bigIntegerMod2);
    }

    @Override // org.bouncycastle.crypto.BasicAgreement
    public BigInteger calculateAgreement(CipherParameters cipherParameters) {
        boolean zC;
        String str;
        try {
            zC = f.c(f.a("org.bouncycastle.ec.disable_mqv"));
        } catch (AccessControlException unused) {
            zC = false;
        }
        if (zC) {
            str = "ECMQV explicitly disabled";
        } else {
            MQVPublicParameters mQVPublicParameters = (MQVPublicParameters) cipherParameters;
            ECPrivateKeyParameters staticPrivateKey = this.privParams.getStaticPrivateKey();
            ECDomainParameters parameters = staticPrivateKey.getParameters();
            if (parameters.equals(mQVPublicParameters.getStaticPublicKey().getParameters())) {
                q qVarN = calculateMqvAgreement(parameters, staticPrivateKey, this.privParams.getEphemeralPrivateKey(), this.privParams.getEphemeralPublicKey(), mQVPublicParameters.getStaticPublicKey(), mQVPublicParameters.getEphemeralPublicKey()).n();
                if (!qVarN.j()) {
                    qVarN.b();
                    return qVarN.b.t();
                }
                str = "Infinity is not a valid agreement value for MQV";
            } else {
                str = "ECMQV public key components have wrong domain parameters";
            }
        }
        e.f(str);
        return null;
    }

    @Override // org.bouncycastle.crypto.BasicAgreement
    public int getFieldSize() {
        return (this.privParams.getStaticPrivateKey().getParameters().getCurve().k() + 7) / 8;
    }

    @Override // org.bouncycastle.crypto.BasicAgreement
    public void init(CipherParameters cipherParameters) {
        this.privParams = (MQVPrivateParameters) cipherParameters;
    }
}
