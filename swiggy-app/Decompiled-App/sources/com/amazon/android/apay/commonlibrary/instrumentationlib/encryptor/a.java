package com.amazon.android.apay.commonlibrary.instrumentationlib.encryptor;

import android.util.Base64;
import com.amazon.android.apay.commonlibrary.instrumentationlib.constants.Constants;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.X509EncodedKeySpec;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.text.Charsets;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14652a;

    public /* synthetic */ a(String str) {
        this.f14652a = str;
    }

    public static a c(com.bumptech.glide.util.a aVar) {
        String str;
        aVar.B(2);
        int iQ = aVar.q();
        int i2 = iQ >> 1;
        int iQ2 = ((aVar.q() >> 3) & 31) | ((iQ & 1) << 5);
        if (i2 == 4 || i2 == 5 || i2 == 7) {
            str = "dvhe";
        } else if (i2 == 8) {
            str = "hev1";
        } else {
            if (i2 != 9) {
                return null;
            }
            str = "avc3";
        }
        String str2 = iQ2 < 10 ? ".0" : CLConstants.DOT_SALT_DELIMETER;
        StringBuilder sb = new StringBuilder(str2.length() + str.length() + 24);
        sb.append(str);
        sb.append(".0");
        sb.append(i2);
        sb.append(str2);
        sb.append(iQ2);
        return new a(sb.toString());
    }

    public Map a(String str) throws Exception {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance(CLConstants.AES_KEY_VAULT_KEY);
            keyGenerator.init(256);
            SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
            secretKeyGenerateKey.getClass();
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            SecretKeySpec secretKeySpec = new SecretKeySpec(secretKeyGenerateKey.getEncoded(), CLConstants.AES_KEY_VAULT_KEY);
            byte[] bArr = new byte[cipher.getBlockSize()];
            new SecureRandom().nextBytes(bArr);
            cipher.init(1, secretKeySpec, new IvParameterSpec(bArr));
            Charset charset = StandardCharsets.UTF_8;
            charset.getClass();
            byte[] bytes = str.getBytes(charset);
            bytes.getClass();
            byte[] bArrDoFinal = cipher.doFinal(bytes);
            byte[] encoded = secretKeyGenerateKey.getEncoded();
            encoded.getClass();
            Object obj = Constants.f14651a.get(this.f14652a);
            obj.getClass();
            byte[] bytes2 = ((String) obj).getBytes(charset);
            bytes2.getClass();
            byte[] bArrDecode = Base64.decode(bytes2, 2);
            bArrDecode.getClass();
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(in.juspay.hypersdk.core.Constants.ALG_RSA).generatePublic(new X509EncodedKeySpec(bArrDecode));
            publicKeyGeneratePublic.getClass();
            try {
                Cipher cipher2 = Cipher.getInstance("RSA/ECB/OAEPWithSHA-1AndMGF1Padding");
                cipher2.init(1, publicKeyGeneratePublic);
                byte[] bArrDoFinal2 = cipher2.doFinal(encoded);
                bArrDoFinal2.getClass();
                bArrDoFinal.getClass();
                return b(bArrDoFinal2, bArrDoFinal, bArr);
            } catch (Exception e2) {
                throw new Exception("Exception occured while encrypting session key using RSA encryption algorithm.", e2);
            }
        } catch (Exception e3) {
            throw new Exception("Exception occurred while encrypting data using AES encryption algorithm.", e3);
        }
    }

    public Map b(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        byte[] bArrEncode = Base64.encode(bArr2, 11);
        bArrEncode.getClass();
        Charset charset = Charsets.UTF_8;
        String str = new String(bArrEncode, charset);
        byte[] bArrEncode2 = Base64.encode(bArr3, 11);
        bArrEncode2.getClass();
        String str2 = new String(bArrEncode2, charset);
        byte[] bArrEncode3 = Base64.encode(bArr, 11);
        bArrEncode3.getClass();
        return p0.g(new Pair("encryptedData", str), new Pair("iv", str2), new Pair("encryptedSessionKey", new String(bArrEncode3, charset)), new Pair("clientId", this.f14652a));
    }
}
