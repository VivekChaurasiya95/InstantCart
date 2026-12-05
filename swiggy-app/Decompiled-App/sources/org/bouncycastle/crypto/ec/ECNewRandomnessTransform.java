package org.bouncycastle.crypto.ec;

import com.google.gson.internal.c;
import defpackage.e;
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
public class ECNewRandomnessTransform implements ECPairFactorTransform {
    private ECPublicKeyParameters key;
    private BigInteger lastK;
    private SecureRandom random;

    public n createBasePointMultiplier() {
        return new r(0);
    }

    @Override // org.bouncycastle.crypto.ec.ECPairFactorTransform
    public BigInteger getTransformValue() {
        return this.lastK;
    }

    @Override // org.bouncycastle.crypto.ec.ECPairTransform
    public void init(CipherParameters cipherParameters) {
        SecureRandom secureRandom;
        if (cipherParameters instanceof ParametersWithRandom) {
            ParametersWithRandom parametersWithRandom = (ParametersWithRandom) cipherParameters;
            if (!(parametersWithRandom.getParameters() instanceof ECPublicKeyParameters)) {
                c.t("ECPublicKeyParameters are required for new randomness transform.");
                return;
            } else {
                this.key = (ECPublicKeyParameters) parametersWithRandom.getParameters();
                secureRandom = parametersWithRandom.getRandom();
            }
        } else if (!(cipherParameters instanceof ECPublicKeyParameters)) {
            c.t("ECPublicKeyParameters are required for new randomness transform.");
            return;
        } else {
            this.key = (ECPublicKeyParameters) cipherParameters;
            secureRandom = CryptoServicesRegistrar.getSecureRandom();
        }
        this.random = secureRandom;
    }

    @Override // org.bouncycastle.crypto.ec.ECPairTransform
    public ECPair transform(ECPair eCPair) {
        ECPublicKeyParameters eCPublicKeyParameters = this.key;
        if (eCPublicKeyParameters == null) {
            e.f("ECNewRandomnessTransform not initialised");
            return null;
        }
        ECDomainParameters parameters = eCPublicKeyParameters.getParameters();
        BigInteger n = parameters.getN();
        n nVarCreateBasePointMultiplier = createBasePointMultiplier();
        BigInteger bigIntegerGenerateK = ECUtil.generateK(n, this.random);
        q[] qVarArr = {((in.swiggy.android.foodcartcommons.services.c) nVarCreateBasePointMultiplier).K(parameters.getG(), bigIntegerGenerateK).a(b0.a(parameters.getCurve(), eCPair.getX())), this.key.getQ().l(bigIntegerGenerateK).a(b0.a(parameters.getCurve(), eCPair.getY()))};
        h curve = parameters.getCurve();
        curve.getClass();
        curve.o(qVarArr, 0, 2, null);
        this.lastK = bigIntegerGenerateK;
        return new ECPair(qVarArr[0], qVarArr[1]);
    }
}
