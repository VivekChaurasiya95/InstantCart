package org.bouncycastle.crypto.agreement;

import defpackage.e;
import java.math.BigInteger;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.StagedAgreement;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.math.ec.b0;
import org.bouncycastle.math.ec.q;

/* JADX INFO: loaded from: classes8.dex */
public class ECDHCStagedAgreement implements StagedAgreement {
    ECPrivateKeyParameters key;

    private q calculateNextPoint(ECPublicKeyParameters eCPublicKeyParameters) {
        String str;
        ECDomainParameters parameters = this.key.getParameters();
        if (parameters.equals(eCPublicKeyParameters.getParameters())) {
            BigInteger bigIntegerMod = parameters.getH().multiply(this.key.getD()).mod(parameters.getN());
            q qVarA = b0.a(parameters.getCurve(), eCPublicKeyParameters.getQ());
            if (qVarA.j()) {
                str = "Infinity is not a valid public key for ECDHC";
            } else {
                q qVarN = qVarA.l(bigIntegerMod).n();
                if (!qVarN.j()) {
                    return qVarN;
                }
                str = "Infinity is not a valid agreement value for ECDHC";
            }
        } else {
            str = "ECDHC public key has wrong domain parameters";
        }
        e.f(str);
        return null;
    }

    @Override // org.bouncycastle.crypto.BasicAgreement
    public BigInteger calculateAgreement(CipherParameters cipherParameters) {
        q qVarCalculateNextPoint = calculateNextPoint((ECPublicKeyParameters) cipherParameters);
        qVarCalculateNextPoint.b();
        return qVarCalculateNextPoint.b.t();
    }

    @Override // org.bouncycastle.crypto.StagedAgreement
    public AsymmetricKeyParameter calculateStage(CipherParameters cipherParameters) {
        return new ECPublicKeyParameters(calculateNextPoint((ECPublicKeyParameters) cipherParameters), this.key.getParameters());
    }

    @Override // org.bouncycastle.crypto.BasicAgreement
    public int getFieldSize() {
        return (this.key.getParameters().getCurve().k() + 7) / 8;
    }

    @Override // org.bouncycastle.crypto.BasicAgreement
    public void init(CipherParameters cipherParameters) {
        this.key = (ECPrivateKeyParameters) cipherParameters;
    }
}
