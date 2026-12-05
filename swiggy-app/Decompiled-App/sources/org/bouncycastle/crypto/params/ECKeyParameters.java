package org.bouncycastle.crypto.params;

import com.google.gson.internal.c;

/* JADX INFO: loaded from: classes8.dex */
public class ECKeyParameters extends AsymmetricKeyParameter {
    private final ECDomainParameters parameters;

    public ECKeyParameters(boolean z, ECDomainParameters eCDomainParameters) {
        super(z);
        if (eCDomainParameters != null) {
            this.parameters = eCDomainParameters;
        } else {
            c.s("'parameters' cannot be null");
            throw null;
        }
    }

    public ECDomainParameters getParameters() {
        return this.parameters;
    }
}
