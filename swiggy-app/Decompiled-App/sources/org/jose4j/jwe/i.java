package org.jose4j.jwe;

import defpackage.w;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Security;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECFieldFp;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.crypto.KeyAgreement;
import javax.crypto.spec.SecretKeySpec;
import org.jose4j.jwk.EllipticCurveJsonWebKey;
import org.jose4j.jwk.JsonWebKey;
import org.jose4j.jwk.OctetKeyPairJsonWebKey;
import org.jose4j.jwk.PublicJsonWebKey;
import org.jose4j.keys.KeyPersuasion;
import org.jose4j.lang.InvalidKeyException;
import org.jose4j.lang.JoseException;
import org.jose4j.lang.UncheckedJoseException;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public final class i extends org.jose4j.jwa.g implements l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f90203d = "enc";

    public i() {
        this.b = "ECDH-ES";
        this.f90193c = "ECDH";
        KeyPersuasion keyPersuasion = KeyPersuasion.NONE;
    }

    @Override // org.jose4j.jwe.l
    public final void a(Key key, f fVar) throws InvalidKeyException {
        if ((key instanceof ECPublicKey) || org.jose4j.keys.g.P(key)) {
            return;
        }
        h.g(key, "Encrypting with ECDH expects ECPublicKey or XECPublicKey but was given ");
    }

    @Override // org.jose4j.jwe.l
    public final void b(Key key, f fVar) throws InvalidKeyException {
        if ((key instanceof ECPrivateKey) || org.jose4j.keys.g.O(key)) {
            return;
        }
        h.g(key, "Decrypting with ECDH expects ECPrivateKey or XECPrivateKey but was given ");
    }

    @Override // org.jose4j.jwe.l
    public final Key e(in.swiggy.klytics.transformer.c cVar, byte[] bArr, com.airbnb.lottie.parser.l lVar, org.jose4j.jwx.b bVar, in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar) {
        return new SecretKeySpec(n(lVar, bVar, ((KeyAgreement) cVar.f84683d).generateSecret(), aVar), CLConstants.AES_KEY_VAULT_KEY);
    }

    @Override // org.jose4j.jwe.l
    public final in.swiggy.klytics.transformer.c g(Key key, org.jose4j.jwx.b bVar, in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar) throws JoseException {
        PublicJsonWebKey publicJsonWebKeyF;
        Object obj = aVar.f73123c;
        Map map = (Map) bVar.b.get("epk");
        if (map != null) {
            publicJsonWebKeyF = k.a.F(map);
            if (publicJsonWebKeyF.f90232g != null) {
                throw new JoseException("epk header contains a private key, which it most definitely should not.");
            }
        } else {
            publicJsonWebKeyF = null;
        }
        PublicKey publicKey = (PublicKey) publicJsonWebKeyF.f90228f;
        PrivateKey privateKey = (PrivateKey) key;
        if (publicKey instanceof ECPublicKey) {
            ECPublicKey eCPublicKey = (ECPublicKey) publicKey;
            ECPrivateKey eCPrivateKey = (ECPrivateKey) key;
            EllipticCurve curve = eCPrivateKey.getParams().getCurve();
            HashMap map2 = org.jose4j.keys.d.b;
            if ("secp256k1".equals((String) map2.get(curve))) {
                throw new InvalidKeyException("Use of the secp256k1 curve is not defined for ECDH-ES key agreement with JOSE.");
            }
            EllipticCurve curve2 = eCPrivateKey.getParams().getCurve();
            ECPoint w = eCPublicKey.getW();
            BigInteger affineX = w.getAffineX();
            BigInteger affineY = w.getAffineY();
            BigInteger a2 = curve2.getA();
            BigInteger b = curve2.getB();
            BigInteger p = ((ECFieldFp) curve2.getField()).getP();
            if (!affineY.pow(2).mod(p).equals(affineX.pow(3).add(a2.multiply(affineX)).add(b).mod(p))) {
                throw new InvalidKeyException("epk is invalid for " + ((String) map2.get(curve2)));
            }
        }
        return new in.swiggy.klytics.transformer.c(null, null, null, m(privateKey, publicKey, aVar));
    }

    @Override // org.jose4j.jwe.l
    public final in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a j(Key key, com.airbnb.lottie.parser.l lVar, org.jose4j.jwx.b bVar, byte[] bArr, in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar) throws JoseException {
        boolean zL;
        KeyPairGenerator keyPairGenerator;
        PublicJsonWebKey publicJsonWebKey;
        String str = this.b;
        if (bArr != null) {
            throw new InvalidKeyException(w.k("An explicit content encryption key cannot be used with ", str));
        }
        Object obj = aVar.f73123c;
        if (key instanceof ECPublicKey) {
            ECPublicKey eCPublicKey = (ECPublicKey) key;
            if ("secp256k1".equals((String) org.jose4j.keys.d.b.get(eCPublicKey.getParams().getCurve()))) {
                throw new InvalidKeyException("Use of the secp256k1 curve is not defined for ECDH-ES key agreement with JOSE.");
            }
            ECParameterSpec params = eCPublicKey.getParams();
            try {
                KeyPairGenerator keyPairGenerator2 = KeyPairGenerator.getInstance("EC");
                try {
                    keyPairGenerator2.initialize(params);
                    KeyPair keyPairGenerateKeyPair = keyPairGenerator2.generateKeyPair();
                    publicJsonWebKey = (EllipticCurveJsonWebKey) k.a.E(keyPairGenerateKeyPair.getPublic());
                    publicJsonWebKey.f90232g = keyPairGenerateKeyPair.getPrivate();
                } catch (InvalidAlgorithmParameterException e2) {
                    throw new JoseException("Unable to create EC key pair. " + e2.getMessage(), e2);
                }
            } catch (NoSuchAlgorithmException e3) {
                h.j("Couldn't find ", "EC", " KeyPairGenerator! ", e3);
                return null;
            } catch (NoSuchProviderException e4) {
                throw new JoseException("Cannot get KeyPairGenerator instance with provider null", e4);
            }
        } else {
            BigInteger bigInteger = org.jose4j.keys.g.b;
            try {
                zL = h.l(key);
            } catch (NoClassDefFoundError unused) {
                zL = false;
            }
            if (!zL) {
                h.g(key, "Inappropriate key for ECDH: ");
                return null;
            }
            String name = h.f(h.e(key).getParams()).getName();
            org.jose4j.keys.f fVarJ = org.jose4j.keys.f.J(name);
            if (fVarJ == null) {
                com.google.gson.internal.c.t(w.D("Cannot create OKP JWK. The subtype/crv \"", name, "\" is unknown or unsupported."));
                return null;
            }
            String strM = fVarJ.m();
            try {
                keyPairGenerator = KeyPairGenerator.getInstance(strM);
            } catch (NoSuchAlgorithmException e5) {
                h.j("Couldn't find ", strM, " KeyPairGenerator! ", e5);
                keyPairGenerator = null;
            } catch (NoSuchProviderException e6) {
                throw new JoseException("Cannot get KeyPairGenerator instance with provider null", e6);
            }
            try {
                keyPairGenerator.initialize(org.jose4j.keys.f.I(name));
                KeyPair keyPairGenerateKeyPair2 = keyPairGenerator.generateKeyPair();
                publicJsonWebKey = (OctetKeyPairJsonWebKey) k.a.E(keyPairGenerateKeyPair2.getPublic());
                publicJsonWebKey.f90232g = keyPairGenerateKeyPair2.getPrivate();
            } catch (InvalidAlgorithmParameterException e7) {
                org.apache.commons.io.file.d.u("Unable to create EdDSA key pair: ", e7);
                return null;
            }
        }
        bVar.getClass();
        bVar.c("epk", publicJsonWebKey.g(JsonWebKey.OutputControlLevel.PUBLIC_ONLY));
        return new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a(n(lVar, bVar, m(publicJsonWebKey.f90232g, (PublicKey) key, aVar).generateSecret(), aVar), (byte[]) null);
    }

    @Override // org.jose4j.jwa.a
    public final boolean l() {
        Set<String> algorithms = Security.getAlgorithms("KeyFactory");
        if (!Security.getAlgorithms("KeyPairGenerator").contains("EC") || !algorithms.contains("EC")) {
            return false;
        }
        String str = this.f90193c;
        org.slf4j.b bVar = org.jose4j.jwa.b.f90180a;
        Set<String> algorithms2 = Security.getAlgorithms("KeyAgreement");
        Iterator<String> it = algorithms2.iterator();
        while (it.hasNext()) {
            if (it.next().equalsIgnoreCase(str)) {
                return true;
            }
        }
        org.jose4j.jwa.b.f90180a.b("{} is NOT available for {}. Algorithms available from underlying JCE: {}", str, "KeyAgreement", algorithms2);
        return false;
    }

    public final KeyAgreement m(PrivateKey privateKey, PublicKey publicKey, in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar) throws JoseException {
        Object obj = aVar.b;
        String str = privateKey instanceof ECPrivateKey ? this.f90193c : "XDH";
        try {
            KeyAgreement keyAgreement = KeyAgreement.getInstance(str);
            try {
                keyAgreement.init(privateKey);
                keyAgreement.doPhase(publicKey, true);
                return keyAgreement;
            } catch (java.security.InvalidKeyException e2) {
                throw new InvalidKeyException("Invalid Key for " + this.f90193c + " key agreement - " + e2, e2);
            }
        } catch (NoSuchAlgorithmException e3) {
            throw new UncheckedJoseException(w.D("No ", str, " KeyAgreement available."), e3);
        } catch (NoSuchProviderException e4) {
            throw new JoseException(w.D("Cannot get ", str, " KeyAgreement with provider null"), e4);
        }
    }

    public final byte[] n(com.airbnb.lottie.parser.l lVar, org.jose4j.jwx.b bVar, byte[] bArr, in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar) {
        org.jose4j.jwe.kdf.a aVar2;
        Object obj = aVar.f73123c;
        org.jose4j.base64url.internal.apache.commons.codec.binary.a aVar3 = new org.jose4j.base64url.internal.apache.commons.codec.binary.a(-1, true, null);
        Class cls = org.jose4j.jwe.kdf.b.b;
        if (cls != null) {
            try {
                aVar2 = (org.jose4j.jwe.kdf.a) cls.newInstance();
            } catch (Exception e2) {
                org.jose4j.jwe.kdf.b.f90211a.d("Unable to create new instance of " + cls, e2);
                aVar2 = new org.jose4j.jwe.kdf.a();
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                    aVar2.b = messageDigest;
                    aVar2.f90210a = org.jose4j.lang.a.a(messageDigest.getDigestLength());
                } catch (NoSuchAlgorithmException unused) {
                    throw new UncheckedJoseException("Unable to get MessageDigest instance with SHA-256");
                } catch (NoSuchProviderException e3) {
                    throw new UncheckedJoseException("Unable to get a MessageDigest implementation of algorithm name: SHA-256 using provider null", e3);
                }
            }
        } else {
            aVar2 = new org.jose4j.jwe.kdf.a();
            MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-256");
            aVar2.b = messageDigest2;
            aVar2.f90210a = org.jose4j.lang.a.a(messageDigest2.getDigestLength());
        }
        int iA = org.jose4j.lang.a.a(lVar.b);
        String strB = bVar.b(this.f90203d);
        String strB2 = bVar.b("apu");
        String strB3 = bVar.b("apv");
        byte[] bArrD = org.jose4j.lang.a.d(strB, "UTF-8");
        byte[] bArr2 = org.jose4j.lang.a.f90260a;
        if (bArrD == null) {
            bArrD = bArr2;
        }
        byte[] bArrB = org.jose4j.lang.a.b(org.jose4j.lang.a.c(bArrD.length), bArrD);
        byte[] bArrB2 = aVar3.b(strB2);
        if (bArrB2 == null) {
            bArrB2 = bArr2;
        }
        byte[] bArrB3 = org.jose4j.lang.a.b(org.jose4j.lang.a.c(bArrB2.length), bArrB2);
        byte[] bArrB4 = aVar3.b(strB3);
        if (bArrB4 == null) {
            bArrB4 = bArr2;
        }
        return aVar2.a(iA, bArr, org.jose4j.lang.a.b(bArrB, bArrB3, org.jose4j.lang.a.b(org.jose4j.lang.a.c(bArrB4.length), bArrB4), org.jose4j.lang.a.c(iA), bArr2));
    }
}
