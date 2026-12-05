package com.nimbusds.jose.crypto.impl;

import com.nimbusds.jose.JOSEException;
import java.security.Provider;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f24992a = {0, 0, 0, 1};
    public static final byte[] b = {0, 0, 0, 0};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f24993c = {69, 110, 99, 114, 121, 112, 116, 105, 111, 110};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f24994d = {73, 110, 116, 101, 103, 114, 105, 116, 121};

    public static byte[] a(SecretKeySpec secretKeySpec, byte[] bArr, byte[] bArr2, Provider provider) throws JOSEException {
        try {
            Cipher cipher = provider == null ? Cipher.getInstance("AES/CBC/PKCS5Padding") : Cipher.getInstance("AES/CBC/PKCS5Padding", provider);
            cipher.init(1, new SecretKeySpec(secretKeySpec.getEncoded(), CLConstants.AES_KEY_VAULT_KEY), new IvParameterSpec(bArr));
            try {
                return cipher.doFinal(bArr2);
            } catch (Exception e2) {
                throw new JOSEException(e2.getMessage(), e2);
            }
        } catch (Exception e3) {
            throw new JOSEException(e3.getMessage(), e3);
        }
    }
}
