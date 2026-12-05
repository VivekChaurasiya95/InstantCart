package org.bouncycastle.crypto.params;

import org.bouncycastle.math.ec.q;

/* JADX INFO: loaded from: classes8.dex */
public class ECPublicKeyParameters extends ECKeyParameters {
    private final q q;

    public ECPublicKeyParameters(q qVar, ECDomainParameters eCDomainParameters) {
        super(false, eCDomainParameters);
        this.q = eCDomainParameters.validatePublicPoint(qVar);
    }

    public q getQ() {
        return this.q;
    }
}
