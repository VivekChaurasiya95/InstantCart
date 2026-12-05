package org.jose4j.keys;

import in.juspay.hypersdk.core.Constants;
import java.security.interfaces.RSAPrivateKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.RSAPrivateKeySpec;
import org.jose4j.lang.JoseException;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends androidx.camera.core.c {
    public final /* synthetic */ int b;

    public /* synthetic */ b(int i2) {
        this.b = i2;
    }

    public RSAPrivateKey I(RSAPrivateKeySpec rSAPrivateKeySpec) throws JoseException {
        try {
            return (RSAPrivateKey) q().generatePrivate(rSAPrivateKeySpec);
        } catch (InvalidKeySpecException e2) {
            org.apache.commons.io.file.d.u("Invalid key spec: ", e2);
            return null;
        }
    }

    @Override // androidx.camera.core.c
    public final String m() {
        switch (this.b) {
            case 0:
                return "EC";
            default:
                return Constants.ALG_RSA;
        }
    }
}
