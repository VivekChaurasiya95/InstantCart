package org.jose4j.jws;

import com.google.firebase.sessions.settings.RemoteSettings;
import defpackage.w;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.PSSParameterSpec;
import org.jose4j.keys.KeyPersuasion;
import org.jose4j.lang.InvalidKeyException;
import org.jose4j.lang.JoseException;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a extends org.jose4j.jwa.g implements h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final org.slf4j.b f90237d = org.slf4j.d.b(getClass());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public PSSParameterSpec f90238e;

    public a(String str, String str2) {
        this.b = str;
        this.f90193c = str2;
        KeyPersuasion keyPersuasion = KeyPersuasion.NONE;
    }

    public static String m(Key key) {
        String str;
        if (key == null) {
            str = "key is null";
        } else {
            str = "algorithm=" + key.getAlgorithm();
        }
        return w.D("The given key (", str, ") is not valid ");
    }

    @Override // org.jose4j.jws.h
    public final void c(Key key) throws InvalidKeyException {
        if (key == null) {
            throw new InvalidKeyException("Key cannot be null");
        }
        try {
            p((PublicKey) key);
        } catch (ClassCastException e2) {
            throw new InvalidKeyException(m(key) + "(not a public key or is the wrong type of key) for " + this.f90193c + RemoteSettings.FORWARD_SLASH_STRING + this.b + " " + e2);
        }
    }

    @Override // org.jose4j.jws.h
    public boolean i(byte[] bArr, Key key, byte[] bArr2, in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar) throws JoseException {
        Signature signatureN = n(aVar);
        try {
            signatureN.initVerify((PublicKey) key);
            try {
                signatureN.update(bArr2);
                return signatureN.verify(bArr);
            } catch (SignatureException e2) {
                org.slf4j.b bVar = this.f90237d;
                if (!bVar.isDebugEnabled()) {
                    return false;
                }
                bVar.debug("Problem verifying " + this.b + " signature: " + org.jose4j.lang.b.b(e2));
                return false;
            }
        } catch (java.security.InvalidKeyException e3) {
            throw new InvalidKeyException(m(key) + "for " + this.f90193c, e3);
        }
    }

    @Override // org.jose4j.jwa.a
    public boolean l() {
        try {
            return n(new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(27)) != null;
        } catch (Exception e2) {
            this.f90237d.debug(this.b + " via " + this.f90193c + " is NOT available from the underlying JCE (" + org.jose4j.lang.b.b(e2) + ").");
            return false;
        }
    }

    public final Signature n(in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar) throws JoseException {
        org.slf4j.b bVar = this.f90237d;
        Object obj = aVar.b;
        String str = this.f90193c;
        try {
            Signature signature = Signature.getInstance(str);
            PSSParameterSpec pSSParameterSpec = this.f90238e;
            if (pSSParameterSpec != null) {
                try {
                    signature.setParameter(pSSParameterSpec);
                    return signature;
                } catch (UnsupportedOperationException e2) {
                    if (bVar.isDebugEnabled()) {
                        bVar.d("Unable to set algorithm parameter spec on Signature (java algorithm name: " + str + ") so ignoring the UnsupportedOperationException and relying on the default parameters.", e2);
                    }
                }
            }
            return signature;
        } catch (InvalidAlgorithmParameterException e3) {
            throw new JoseException("Invalid algorithm parameter (" + this.f90238e + ") for: " + str, e3);
        } catch (NoSuchAlgorithmException e4) {
            throw new JoseException(w.k("Unable to get an implementation of algorithm name: ", str), e4);
        } catch (NoSuchProviderException e5) {
            throw new JoseException(w.D("Unable to get an implementation of ", str, " for provider null"), e5);
        }
    }

    public final in.swiggy.klytics.transformer.c o(PrivateKey privateKey, in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar) throws JoseException {
        Signature signatureN = n(aVar);
        try {
            signatureN.initSign(privateKey);
            Object obj = null;
            return new in.swiggy.klytics.transformer.c(signatureN, obj, obj, obj);
        } catch (java.security.InvalidKeyException e2) {
            throw new InvalidKeyException(m(privateKey) + "for " + this.f90193c, e2);
        }
    }

    public abstract void p(PublicKey publicKey);
}
