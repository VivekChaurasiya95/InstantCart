package org.jose4j.keys;

import java.math.BigInteger;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.EdECPublicKey;
import java.security.spec.EdECPoint;
import java.security.spec.EdECPrivateKeySpec;
import java.security.spec.EdECPublicKeySpec;
import java.security.spec.InvalidKeySpecException;
import java.util.Arrays;
import org.jose4j.jwe.h;
import org.jose4j.lang.JoseException;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends f {
    @Override // org.jose4j.keys.f
    public final PrivateKey K(String str, byte[] bArr) throws JoseException {
        try {
            return h.b(q().generatePrivate(new EdECPrivateKeySpec(f.I(str), bArr)));
        } catch (InvalidKeySpecException e2) {
            org.apache.commons.io.file.d.u("Invalid key spec: ", e2);
            return null;
        }
    }

    @Override // org.jose4j.keys.f
    public final PublicKey L(String str, byte[] bArr) throws JoseException {
        byte[] bArr2 = (byte[]) bArr.clone();
        byte b = bArr2[bArr2.length - 1];
        int length = bArr2.length - 1;
        bArr2[length] = (byte) (bArr2[length] & 127);
        try {
            return h.c(q().generatePublic(new EdECPublicKeySpec(f.I(str), new EdECPoint((b & (-128)) != 0, new BigInteger(1, org.jose4j.lang.a.g(bArr2))))));
        } catch (InvalidKeySpecException e2) {
            org.apache.commons.io.file.d.u("Invalid key spec: ", e2);
            return null;
        }
    }

    @Override // org.jose4j.keys.f
    public final byte[] M(PrivateKey privateKey) {
        return h.b(privateKey).getBytes().orElse(org.jose4j.lang.a.f90260a);
    }

    @Override // org.jose4j.keys.f
    public final byte[] N(Key key) {
        EdECPublicKey edECPublicKeyC = h.c(key);
        EdECPoint point = edECPublicKeyC.getPoint();
        byte[] bArrG = org.jose4j.lang.a.g(point.getY().toByteArray());
        int i2 = edECPublicKeyC.getParams().getName().equals("Ed25519") ? 32 : 57;
        if (bArrG.length != i2) {
            bArrG = Arrays.copyOf(bArrG, i2);
        }
        byte b = point.isXOdd() ? (byte) -128 : (byte) 0;
        int length = bArrG.length - 1;
        bArrG[length] = (byte) (b | bArrG[length]);
        return bArrG;
    }

    @Override // androidx.camera.core.c
    public final String m() {
        return "EDDSA";
    }
}
