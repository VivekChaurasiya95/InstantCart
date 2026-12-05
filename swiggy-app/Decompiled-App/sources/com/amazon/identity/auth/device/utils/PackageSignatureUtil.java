package com.amazon.identity.auth.device.utils;

import android.annotation.SuppressLint;
import android.content.pm.Signature;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"PackageManagerGetSignatures"})
public class PackageSignatureUtil {
    public static String a(Signature signature, int i2) throws IOException, CertificateException {
        String str;
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(signature.toByteArray());
        Certificate certificateGenerateCertificate = CertificateFactory.getInstance("X.509").generateCertificate(byteArrayInputStream);
        byteArrayInputStream.close();
        byte[] encoded = certificateGenerateCertificate.getEncoded();
        if (i2 == 1) {
            str = "MD5";
        } else {
            if (i2 != 2) {
                throw null;
            }
            str = "SHA-256";
        }
        byte[] bArrDigest = MessageDigest.getInstance(str).digest(encoded);
        if (bArrDigest == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b : bArrDigest) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() == 1) {
                stringBuffer.append("0");
            }
            stringBuffer.append(hexString);
        }
        return stringBuffer.toString();
    }
}
