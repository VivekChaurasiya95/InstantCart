package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import org.bouncycastle.asn1.k;
import org.bouncycastle.asn1.x9.h;
import org.bouncycastle.math.ec.a;
import org.bouncycastle.math.ec.q;

/* JADX INFO: loaded from: classes8.dex */
public class ECNamedDomainParameters extends ECDomainParameters {
    private k name;

    public ECNamedDomainParameters(k kVar, ECDomainParameters eCDomainParameters) {
        super(eCDomainParameters.getCurve(), eCDomainParameters.getG(), eCDomainParameters.getN(), eCDomainParameters.getH(), eCDomainParameters.getSeed());
        this.name = kVar;
    }

    public k getName() {
        return this.name;
    }

    public ECNamedDomainParameters(k kVar, h hVar) {
        super(hVar);
        this.name = kVar;
    }

    public ECNamedDomainParameters(k kVar, org.bouncycastle.math.ec.h hVar, q qVar, BigInteger bigInteger) {
        this(kVar, hVar, qVar, bigInteger, a.b, null);
    }

    public ECNamedDomainParameters(k kVar, org.bouncycastle.math.ec.h hVar, q qVar, BigInteger bigInteger, BigInteger bigInteger2) {
        this(kVar, hVar, qVar, bigInteger, bigInteger2, null);
    }

    public ECNamedDomainParameters(k kVar, org.bouncycastle.math.ec.h hVar, q qVar, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        super(hVar, qVar, bigInteger, bigInteger2, bArr);
        this.name = kVar;
    }
}
