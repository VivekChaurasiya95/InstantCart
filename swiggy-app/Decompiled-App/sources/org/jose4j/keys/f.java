package org.jose4j.keys;

import androidx.camera.camera2.internal.l;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.NamedParameterSpec;
import org.jose4j.lang.JoseException;

/* JADX INFO: loaded from: classes8.dex */
public abstract class f extends androidx.camera.core.c {
    public static NamedParameterSpec I(String str) throws JoseException {
        try {
            androidx.compose.ui.text.android.b.b();
            return e.a(str);
        } catch (NoClassDefFoundError e2) {
            StringBuilder sbZ = l.z(str, " NamedParameterSpec not available. ");
            sbZ.append(org.jose4j.lang.b.b(e2));
            throw new JoseException(sbZ.toString());
        }
    }

    public static f J(String str) {
        if (str.equals("Ed25519") || str.equals("Ed448")) {
            return new c();
        }
        if (str.equals("X25519") || str.equals("X448")) {
            return new g();
        }
        return null;
    }

    public abstract PrivateKey K(String str, byte[] bArr);

    public abstract PublicKey L(String str, byte[] bArr);

    public abstract byte[] M(PrivateKey privateKey);

    public abstract byte[] N(Key key);
}
