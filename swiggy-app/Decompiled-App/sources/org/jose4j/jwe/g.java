package org.jose4j.jwe;

import defpackage.w;
import java.security.Key;
import org.jose4j.lang.InvalidKeyException;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends org.jose4j.jwa.g implements l {
    @Override // org.jose4j.jwe.l
    public final void a(Key key, f fVar) throws InvalidKeyException {
        m(key, fVar);
    }

    @Override // org.jose4j.jwe.l
    public final void b(Key key, f fVar) throws InvalidKeyException {
        m(key, fVar);
    }

    @Override // org.jose4j.jwe.l
    public final Key e(in.swiggy.klytics.transformer.c cVar, byte[] bArr, com.airbnb.lottie.parser.l lVar, org.jose4j.jwx.b bVar, in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar) throws InvalidKeyException {
        Key key = (Key) cVar.f84682c;
        if (bArr.length == 0) {
            return key;
        }
        throw new InvalidKeyException(androidx.camera.camera2.internal.l.r(new StringBuilder("An empty octet sequence is to be used as the JWE Encrypted Key value when utilizing direct encryption but this JWE has "), bArr.length, " octets in the encrypted key part."));
    }

    @Override // org.jose4j.jwe.l
    public final in.swiggy.klytics.transformer.c g(Key key, org.jose4j.jwx.b bVar, in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar) {
        return new in.swiggy.klytics.transformer.c(null, null, key, null);
    }

    @Override // org.jose4j.jwe.l
    public final in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a j(Key key, com.airbnb.lottie.parser.l lVar, org.jose4j.jwx.b bVar, byte[] bArr, in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar) throws InvalidKeyException {
        String str = this.b;
        if (bArr == null) {
            return new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a(key.getEncoded(), org.jose4j.lang.a.f90260a);
        }
        throw new InvalidKeyException(w.k("An explicit content encryption key cannot be used with ", str));
    }

    @Override // org.jose4j.jwa.a
    public final boolean l() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m(Key key, f fVar) throws InvalidKeyException {
        int length;
        int i2;
        _COROUTINE.a.z(key);
        if (key.getEncoded() == null || (i2 = fVar.d().b) == (length = key.getEncoded().length)) {
            return;
        }
        throw new InvalidKeyException("Invalid key for " + this.b + " with " + ((org.jose4j.jwa.g) fVar).b + ", expected a " + org.jose4j.lang.a.a(i2) + " bit key but a " + org.jose4j.lang.a.a(length) + " bit key was provided.");
    }
}
