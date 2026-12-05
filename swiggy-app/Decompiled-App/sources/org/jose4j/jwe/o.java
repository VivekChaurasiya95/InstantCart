package org.jose4j.jwe;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.jose4j.jca.ProviderContext$KeyDecipherMode;
import org.jose4j.lang.IntegrityException;
import org.jose4j.lang.JoseException;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public abstract class o extends org.jose4j.jwa.g implements l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public OAEPParameterSpec f90221e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final org.slf4j.b f90220d = org.slf4j.d.b(getClass());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f90222f = true;

    public o(String str, String str2) {
        this.f90193c = str;
        this.b = str2;
    }

    public Key e(in.swiggy.klytics.transformer.c cVar, byte[] bArr, com.airbnb.lottie.parser.l lVar, org.jose4j.jwx.b bVar, in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar) throws IntegrityException {
        try {
            if (this.f90222f) {
                Object obj = aVar.b;
            } else {
                Object obj2 = aVar.f73123c;
            }
            Cipher cipher = (Cipher) cVar.b;
            lVar.getClass();
            return ProviderContext$KeyDecipherMode.DECRYPT == null ? new SecretKeySpec(cipher.doFinal(bArr), CLConstants.AES_KEY_VAULT_KEY) : cipher.unwrap(bArr, CLConstants.AES_KEY_VAULT_KEY, 3);
        } catch (Exception e2) {
            throw new IntegrityException(androidx.camera.camera2.internal.l.v(new StringBuilder(), this.b, " key unwrap/decrypt failed."), e2);
        }
    }

    @Override // org.jose4j.jwe.l
    public final in.swiggy.klytics.transformer.c g(Key key, org.jose4j.jwx.b bVar, in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar) throws JoseException {
        if (this.f90222f) {
            Object obj = aVar.b;
        } else {
            Object obj2 = aVar.f73123c;
        }
        Cipher cipherN = in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.n(this.f90193c);
        int i2 = ProviderContext$KeyDecipherMode.DECRYPT == null ? 2 : 4;
        try {
            OAEPParameterSpec oAEPParameterSpec = this.f90221e;
            if (oAEPParameterSpec == null) {
                cipherN.init(i2, key);
            } else {
                cipherN.init(i2, key, oAEPParameterSpec);
            }
            return new in.swiggy.klytics.transformer.c(null, cipherN, null, null);
        } catch (InvalidAlgorithmParameterException e2) {
            throw new JoseException("Unable to initialize cipher (" + cipherN.getAlgorithm() + ") for key unwrap/decrypt - " + e2, e2);
        } catch (InvalidKeyException e3) {
            throw new org.jose4j.lang.InvalidKeyException("Unable to initialize cipher (" + cipherN.getAlgorithm() + ") for key unwrap/decrypt - " + e3, e3);
        }
    }

    @Override // org.jose4j.jwe.l
    public final in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a j(Key key, com.airbnb.lottie.parser.l lVar, org.jose4j.jwx.b bVar, byte[] bArr, in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar) throws JoseException {
        if (bArr == null) {
            bArr = org.jose4j.lang.a.f(lVar.b);
        }
        if (this.f90222f) {
            Object obj = aVar.b;
        } else {
            Object obj2 = aVar.f73123c;
        }
        Cipher cipherN = in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.n(this.f90193c);
        try {
            OAEPParameterSpec oAEPParameterSpec = this.f90221e;
            if (oAEPParameterSpec == null) {
                cipherN.init(3, key);
            } else {
                cipherN.init(3, key, oAEPParameterSpec);
            }
            lVar.getClass();
            return new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a(bArr, cipherN.wrap(new SecretKeySpec(bArr, CLConstants.AES_KEY_VAULT_KEY)));
        } catch (InvalidAlgorithmParameterException e2) {
            e = e2;
            throw new JoseException("Unable to encrypt (" + cipherN.getAlgorithm() + ") the Content Encryption Key: " + e, e);
        } catch (InvalidKeyException e3) {
            throw new org.jose4j.lang.InvalidKeyException("Unable to encrypt (" + cipherN.getAlgorithm() + ") the Content Encryption Key: " + e3, e3);
        } catch (IllegalBlockSizeException e4) {
            e = e4;
            throw new JoseException("Unable to encrypt (" + cipherN.getAlgorithm() + ") the Content Encryption Key: " + e, e);
        }
    }
}
