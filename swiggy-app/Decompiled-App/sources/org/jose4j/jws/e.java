package org.jose4j.jws;

import java.security.PublicKey;
import java.security.interfaces.EdECPublicKey;
import org.jose4j.lang.InvalidKeyException;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends a {
    @Override // org.jose4j.jws.a
    public final void p(PublicKey publicKey) throws InvalidKeyException {
        _COROUTINE.a.i(publicKey, EdECPublicKey.class);
    }
}
