package org.bouncycastle.crypto.params;

import com.google.gson.internal.c;
import org.bouncycastle.asn1.k;

/* JADX INFO: loaded from: classes8.dex */
public class ECGOST3410Parameters extends ECNamedDomainParameters {
    private final k digestParamSet;
    private final k encryptionParamSet;
    private final k publicKeyParamSet;

    public ECGOST3410Parameters(ECDomainParameters eCDomainParameters, k kVar, k kVar2, k kVar3) {
        super(kVar, eCDomainParameters);
        if ((eCDomainParameters instanceof ECNamedDomainParameters) && !kVar.k(((ECNamedDomainParameters) eCDomainParameters).getName())) {
            c.t("named parameters do not match publicKeyParamSet value");
            throw null;
        }
        this.publicKeyParamSet = kVar;
        this.digestParamSet = kVar2;
        this.encryptionParamSet = kVar3;
    }

    public k getDigestParamSet() {
        return this.digestParamSet;
    }

    public k getEncryptionParamSet() {
        return this.encryptionParamSet;
    }

    public k getPublicKeyParamSet() {
        return this.publicKeyParamSet;
    }

    public ECGOST3410Parameters(ECDomainParameters eCDomainParameters, k kVar, k kVar2) {
        this(eCDomainParameters, kVar, kVar2, null);
    }
}
