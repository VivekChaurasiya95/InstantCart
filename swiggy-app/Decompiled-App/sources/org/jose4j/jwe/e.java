package org.jose4j.jwe;

import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;

/* JADX INFO: loaded from: classes8.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final org.slf4j.b f90202a = org.slf4j.d.b(e.class);

    public static boolean a(int i2, String str) {
        org.slf4j.b bVar = f90202a;
        int iA = org.jose4j.lang.a.a(i2);
        try {
            int maxAllowedKeyLength = Cipher.getMaxAllowedKeyLength(str);
            boolean z = iA <= maxAllowedKeyLength;
            if (z) {
                return z;
            }
            bVar.c(str, "max allowed key length for {} is {}", Integer.valueOf(maxAllowedKeyLength));
            return z;
        } catch (NoSuchAlgorithmException e2) {
            bVar.c(str, "Unknown/unsupported algorithm, {} {}", e2);
            return false;
        }
    }
}
