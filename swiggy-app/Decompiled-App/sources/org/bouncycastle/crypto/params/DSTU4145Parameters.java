package org.bouncycastle.crypto.params;

import in.swiggy.android.widget.multisizemxn.item.n;

/* JADX INFO: loaded from: classes8.dex */
public class DSTU4145Parameters extends ECDomainParameters {
    private final byte[] dke;

    public DSTU4145Parameters(ECDomainParameters eCDomainParameters, byte[] bArr) {
        super(eCDomainParameters.getCurve(), eCDomainParameters.getG(), eCDomainParameters.getN(), eCDomainParameters.getH(), eCDomainParameters.getSeed());
        this.dke = n.g(bArr);
    }

    public byte[] getDKE() {
        return n.g(this.dke);
    }
}
