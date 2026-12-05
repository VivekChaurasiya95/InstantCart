package org.jose4j.keys;

import java.math.BigInteger;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.XECPrivateKey;
import java.security.interfaces.XECPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.NamedParameterSpec;
import java.security.spec.XECPrivateKeySpec;
import java.security.spec.XECPublicKeySpec;
import java.util.Arrays;
import org.jose4j.jwe.h;
import org.jose4j.lang.JoseException;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends f {
    public static final BigInteger b = new BigInteger("57896044618658097711785492504343953926634992332820282019728792003956564819949");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final BigInteger f90259c = new BigInteger("726838724295606890549323807888004534353641360687318060281490199180612328166730772686396383698676545930088884461843637361053498018365439");

    public static boolean O(Key key) {
        try {
            return key instanceof XECPrivateKey;
        } catch (NoClassDefFoundError unused) {
            return false;
        }
    }

    public static boolean P(Key key) {
        try {
            return h.l(key);
        } catch (NoClassDefFoundError unused) {
            return false;
        }
    }

    @Override // org.jose4j.keys.f
    public final PrivateKey K(String str, byte[] bArr) throws JoseException {
        try {
            return h.d(q().generatePrivate(new XECPrivateKeySpec(f.I(str), bArr)));
        } catch (InvalidKeySpecException e2) {
            org.apache.commons.io.file.d.u("Invalid key spec: ", e2);
            return null;
        }
    }

    @Override // org.jose4j.keys.f
    public final PublicKey L(String str, byte[] bArr) throws JoseException {
        NamedParameterSpec namedParameterSpecI = f.I(str);
        byte[] bArrG = org.jose4j.lang.a.g(bArr);
        int i2 = ("X25519".equals(str) ? 255 : 448) % 8;
        if (i2 != 0) {
            bArrG[0] = (byte) (((1 << i2) - 1) & bArrG[0]);
        }
        try {
            return h.e(q().generatePublic(new XECPublicKeySpec(namedParameterSpecI, new BigInteger(1, bArrG))));
        } catch (InvalidKeySpecException e2) {
            org.apache.commons.io.file.d.u("Invalid key spec: ", e2);
            return null;
        }
    }

    @Override // org.jose4j.keys.f
    public final byte[] M(PrivateKey privateKey) {
        return h.d(privateKey).getScalar().orElse(org.jose4j.lang.a.f90260a);
    }

    @Override // org.jose4j.keys.f
    public final byte[] N(Key key) {
        XECPublicKey xECPublicKeyE = h.e(key);
        BigInteger u = xECPublicKeyE.getU();
        boolean zEquals = "X25519".equals(h.f(xECPublicKeyE.getParams()).getName());
        byte[] bArrG = org.jose4j.lang.a.g(u.mod(zEquals ? b : f90259c).toByteArray());
        int i2 = zEquals ? 32 : 57;
        return bArrG.length != i2 ? Arrays.copyOf(bArrG, i2) : bArrG;
    }

    @Override // androidx.camera.core.c
    public final String m() {
        return "XDH";
    }
}
