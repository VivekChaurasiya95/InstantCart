package com.nimbusds.jose.crypto;

import androidx.camera.core.imagecapture.k;
import com.google.gson.internal.c;
import com.nimbusds.jose.EncryptionMethod;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWEAlgorithm;
import com.nimbusds.jose.JWEHeader;
import com.nimbusds.jose.crypto.impl.d;
import com.nimbusds.jose.util.Base64URL;
import java.security.AlgorithmParameters;
import java.security.SecureRandom;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.MGF1ParameterSpec;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import javax.crypto.spec.SecretKeySpec;
import org.npci.upi.security.pinactivitycomponent.CLConstants;
import org.slf4j.helpers.g;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends d implements com.nimbusds.jose.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RSAPublicKey f24988e;

    public b(RSAPublicKey rSAPublicKey) {
        super(d.f24995d, com.nimbusds.jose.crypto.impl.a.f24989a);
        if (rSAPublicKey != null) {
            this.f24988e = rSAPublicKey;
        } else {
            c.t("The public RSA key must not be null");
            throw null;
        }
    }

    @Override // com.nimbusds.jose.a
    public final k a(JWEHeader jWEHeader, byte[] bArr) throws JOSEException {
        Base64URL base64URLC;
        com.nimbusds.jose.jca.a aVar = (com.nimbusds.jose.jca.a) this.f24754c;
        JWEAlgorithm jWEAlgorithm = (JWEAlgorithm) jWEHeader.f24952a;
        EncryptionMethod encryptionMethod = jWEHeader.o;
        SecureRandom secureRandom = new SecureRandom();
        Set set = com.nimbusds.jose.crypto.impl.a.f24989a;
        if (!set.contains(encryptionMethod)) {
            StringBuilder sb = new StringBuilder("Unsupported JWE encryption method ");
            sb.append(encryptionMethod);
            String strH = g.H(set);
            sb.append(", must be ");
            sb.append(strH);
            throw new JOSEException(sb.toString());
        }
        byte[] bArr2 = new byte[encryptionMethod.f24950c / 8];
        secureRandom.nextBytes(bArr2);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, CLConstants.AES_KEY_VAULT_KEY);
        boolean zEquals = jWEAlgorithm.equals(JWEAlgorithm.f24959c);
        RSAPublicKey rSAPublicKey = this.f24988e;
        if (zEquals) {
            try {
                Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
                cipher.init(1, rSAPublicKey);
                base64URLC = Base64URL.c(cipher.doFinal(secretKeySpec.getEncoded()));
            } catch (IllegalBlockSizeException e2) {
                throw new JOSEException("RSA block size exception: The RSA key is too short, try a longer one", e2);
            } catch (Exception e3) {
                throw new JOSEException("Couldn't encrypt Content Encryption Key (CEK): " + e3.getMessage(), e3);
            }
        } else if (jWEAlgorithm.equals(JWEAlgorithm.f24960d)) {
            try {
                Cipher cipher2 = Cipher.getInstance("RSA/ECB/OAEPWithSHA-1AndMGF1Padding");
                cipher2.init(1, rSAPublicKey, new SecureRandom());
                base64URLC = Base64URL.c(cipher2.doFinal(secretKeySpec.getEncoded()));
            } catch (IllegalBlockSizeException e4) {
                throw new JOSEException("RSA block size exception: The RSA key is too short, try a longer one", e4);
            } catch (Exception e5) {
                throw new JOSEException(e5.getMessage(), e5);
            }
        } else {
            if (!jWEAlgorithm.equals(JWEAlgorithm.f24961e)) {
                StringBuilder sb2 = new StringBuilder("Unsupported JWE algorithm ");
                sb2.append(jWEAlgorithm);
                String strH2 = g.H(d.f24995d);
                sb2.append(", must be ");
                sb2.append(strH2);
                throw new JOSEException(sb2.toString());
            }
            try {
                AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance("OAEP");
                algorithmParameters.init(new OAEPParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, PSource.PSpecified.DEFAULT));
                Cipher cipher3 = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");
                cipher3.init(1, rSAPublicKey, algorithmParameters);
                base64URLC = Base64URL.c(cipher3.doFinal(secretKeySpec.getEncoded()));
            } catch (IllegalBlockSizeException e6) {
                throw new JOSEException("RSA block size exception: The RSA key is too short, try a longer one", e6);
            } catch (Exception e7) {
                throw new JOSEException(e7.getMessage(), e7);
            }
        }
        return com.nimbusds.jose.crypto.impl.a.a(jWEHeader, bArr, secretKeySpec, base64URLC, aVar);
    }
}
