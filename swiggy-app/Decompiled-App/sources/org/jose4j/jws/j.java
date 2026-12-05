package org.jose4j.jws;

import java.security.Key;
import org.jose4j.lang.InvalidKeyException;

/* JADX INFO: loaded from: classes8.dex */
public final class j extends org.jose4j.jwa.g implements h {
    @Override // org.jose4j.jws.h
    public final void c(Key key) throws InvalidKeyException {
        if (key != null) {
            throw new InvalidKeyException("JWS Plaintext (alg=none) must not use a key.");
        }
    }

    @Override // org.jose4j.jws.h
    public final boolean i(byte[] bArr, Key key, byte[] bArr2, in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar) throws InvalidKeyException {
        if (key == null) {
            return bArr.length == 0;
        }
        throw new InvalidKeyException("JWS Plaintext (alg=none) must not use a key.");
    }

    @Override // org.jose4j.jwa.a
    public final boolean l() {
        return true;
    }
}
