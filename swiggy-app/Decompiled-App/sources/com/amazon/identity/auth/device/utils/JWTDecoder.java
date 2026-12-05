package com.amazon.identity.auth.device.utils;

import android.util.Base64;
import com.google.gson.internal.c;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public class JWTDecoder {
    public static String a(String str) {
        return new String(Base64.decode(str.trim().getBytes("UTF-8"), 0), "UTF-8");
    }

    public static void b(String[] strArr) throws NoSuchAlgorithmException, SignatureException, IOException, InvalidKeyException, CertificateException {
        byte[] bytes = (strArr[0].trim() + CLConstants.DOT_SALT_DELIMETER + strArr[1].trim()).getBytes("UTF-8");
        byte[] bArrDecode = Base64.decode(strArr[2].trim().getBytes("UTF-8"), 0);
        Certificate amazonPublicCertificate = SignatureUtil.getAmazonPublicCertificate();
        Signature signature = Signature.getInstance("SHA256withRSA");
        signature.initVerify(amazonPublicCertificate);
        signature.update(bytes);
        if (!signature.verify(bArrDecode)) {
            throw new SecurityException("Decoding fails: signature mismatch!");
        }
    }

    public static String[] c(String str) {
        String[] strArrSplit = str.split("[.]");
        if (strArrSplit.length == 3) {
            return strArrSplit;
        }
        c.t("Invalid JWT format");
        return null;
    }
}
