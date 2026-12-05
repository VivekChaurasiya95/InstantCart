package org.jose4j.jws;

import java.security.PublicKey;
import java.security.Security;
import org.jose4j.lang.InvalidKeyException;

/* JADX INFO: loaded from: classes8.dex */
public final class i extends a {
    public static String q(String str) {
        return (!Security.getAlgorithms("Signature").contains("RSASSA-PSS") || Boolean.getBoolean("org.jose4j.jws.use-legacy-rsapss-alg-names")) ? str : "RSASSA-PSS";
    }

    @Override // org.jose4j.jws.a
    public final void p(PublicKey publicKey) throws InvalidKeyException {
        _COROUTINE.a.l(publicKey);
    }
}
