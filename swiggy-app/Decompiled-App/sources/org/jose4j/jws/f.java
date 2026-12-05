package org.jose4j.jws;

import defpackage.w;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import org.jose4j.keys.KeyPersuasion;
import org.jose4j.lang.InvalidKeyException;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends org.jose4j.jwa.g implements h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f90242d;

    public f(String str, String str2, int i2) {
        this.b = str;
        this.f90193c = str2;
        KeyPersuasion keyPersuasion = KeyPersuasion.NONE;
        this.f90242d = i2;
    }

    @Override // org.jose4j.jws.h
    public final void c(Key key) throws InvalidKeyException {
        int iA;
        int i2;
        if (key == null) {
            throw new InvalidKeyException("key is null");
        }
        if (key.getEncoded() == null || (iA = org.jose4j.lang.a.a(key.getEncoded().length)) >= (i2 = this.f90242d)) {
            return;
        }
        StringBuilder sbR = w.r(i2, "A key of the same size as the hash output (i.e. ", " bits for ");
        sbR.append(this.b);
        sbR.append(") or larger MUST be used with the HMAC SHA algorithms but this key is only ");
        sbR.append(iA);
        sbR.append(" bits");
        throw new InvalidKeyException(sbR.toString());
    }

    @Override // org.jose4j.jws.h
    public final boolean i(byte[] bArr, Key key, byte[] bArr2, in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar) throws InvalidKeyException {
        if (key instanceof SecretKey) {
            Object obj = aVar.b;
            return org.jose4j.lang.a.h(bArr, org.jose4j.mac.a.d(this.f90193c, key).doFinal(bArr2));
        }
        throw new InvalidKeyException(key.getClass() + " cannot be used for HMAC verification.");
    }

    @Override // org.jose4j.jwa.a
    public final boolean l() {
        try {
            Mac.getInstance(this.f90193c);
            return true;
        } catch (NoSuchAlgorithmException unused) {
            return false;
        }
    }
}
