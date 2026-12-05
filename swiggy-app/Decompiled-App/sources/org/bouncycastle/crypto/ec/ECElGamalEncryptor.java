package org.bouncycastle.crypto.ec;

import defpackage.e;
import in.swiggy.android.foodcartcommons.services.c;
import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.CryptoServicesRegistrar;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.math.ec.b0;
import org.bouncycastle.math.ec.h;
import org.bouncycastle.math.ec.n;
import org.bouncycastle.math.ec.q;
import org.bouncycastle.math.ec.r;

/* JADX INFO: loaded from: classes8.dex */
public class ECElGamalEncryptor implements ECEncryptor {
    private ECPublicKeyParameters key;
    private SecureRandom random;

    public n createBasePointMultiplier() {
        return new r(0);
    }

    @Override // org.bouncycastle.crypto.ec.ECEncryptor
    public ECPair encrypt(q qVar) {
        ECPublicKeyParameters eCPublicKeyParameters = this.key;
        if (eCPublicKeyParameters == null) {
            e.f("ECElGamalEncryptor not initialised");
            return null;
        }
        ECDomainParameters parameters = eCPublicKeyParameters.getParameters();
        BigInteger bigIntegerGenerateK = ECUtil.generateK(parameters.getN(), this.random);
        q[] qVarArr = {((c) createBasePointMultiplier()).K(parameters.getG(), bigIntegerGenerateK), this.key.getQ().l(bigIntegerGenerateK).a(b0.a(parameters.getCurve(), qVar))};
        h curve = parameters.getCurve();
        curve.getClass();
        curve.o(qVarArr, 0, 2, null);
        return new ECPair(qVarArr[0], qVarArr[1]);
    }

    @Override // org.bouncycastle.crypto.ec.ECEncryptor
    public void init(CipherParameters cipherParameters) {
        SecureRandom secureRandom;
        if (cipherParameters instanceof ParametersWithRandom) {
            ParametersWithRandom parametersWithRandom = (ParametersWithRandom) cipherParameters;
            if (!(parametersWithRandom.getParameters() instanceof ECPublicKeyParameters)) {
                com.google.gson.internal.c.t("ECPublicKeyParameters are required for encryption.");
                return;
            } else {
                this.key = (ECPublicKeyParameters) parametersWithRandom.getParameters();
                secureRandom = parametersWithRandom.getRandom();
            }
        } else if (!(cipherParameters instanceof ECPublicKeyParameters)) {
            com.google.gson.internal.c.t("ECPublicKeyParameters are required for encryption.");
            return;
        } else {
            this.key = (ECPublicKeyParameters) cipherParameters;
            secureRandom = CryptoServicesRegistrar.getSecureRandom();
        }
        this.random = secureRandom;
    }
}
