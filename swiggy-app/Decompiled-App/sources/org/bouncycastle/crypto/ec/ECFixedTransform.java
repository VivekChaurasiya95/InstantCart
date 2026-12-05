package org.bouncycastle.crypto.ec;

import com.google.gson.internal.c;
import defpackage.e;
import java.math.BigInteger;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.math.ec.b0;
import org.bouncycastle.math.ec.h;
import org.bouncycastle.math.ec.n;
import org.bouncycastle.math.ec.q;
import org.bouncycastle.math.ec.r;

/* JADX INFO: loaded from: classes8.dex */
public class ECFixedTransform implements ECPairFactorTransform {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private BigInteger f89495k;
    private ECPublicKeyParameters key;

    public ECFixedTransform(BigInteger bigInteger) {
        this.f89495k = bigInteger;
    }

    public n createBasePointMultiplier() {
        return new r(0);
    }

    @Override // org.bouncycastle.crypto.ec.ECPairFactorTransform
    public BigInteger getTransformValue() {
        return this.f89495k;
    }

    @Override // org.bouncycastle.crypto.ec.ECPairTransform
    public void init(CipherParameters cipherParameters) {
        if (cipherParameters instanceof ECPublicKeyParameters) {
            this.key = (ECPublicKeyParameters) cipherParameters;
        } else {
            c.t("ECPublicKeyParameters are required for fixed transform.");
        }
    }

    @Override // org.bouncycastle.crypto.ec.ECPairTransform
    public ECPair transform(ECPair eCPair) {
        ECPublicKeyParameters eCPublicKeyParameters = this.key;
        if (eCPublicKeyParameters == null) {
            e.f("ECFixedTransform not initialised");
            return null;
        }
        ECDomainParameters parameters = eCPublicKeyParameters.getParameters();
        BigInteger n = parameters.getN();
        n nVarCreateBasePointMultiplier = createBasePointMultiplier();
        BigInteger bigIntegerMod = this.f89495k.mod(n);
        q[] qVarArr = {((in.swiggy.android.foodcartcommons.services.c) nVarCreateBasePointMultiplier).K(parameters.getG(), bigIntegerMod).a(b0.a(parameters.getCurve(), eCPair.getX())), this.key.getQ().l(bigIntegerMod).a(b0.a(parameters.getCurve(), eCPair.getY()))};
        h curve = parameters.getCurve();
        curve.getClass();
        curve.o(qVarArr, 0, 2, null);
        return new ECPair(qVarArr[0], qVarArr[1]);
    }
}
