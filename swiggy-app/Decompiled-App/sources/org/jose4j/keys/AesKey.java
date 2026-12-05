package org.jose4j.keys;

import javax.crypto.spec.SecretKeySpec;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public class AesKey extends SecretKeySpec {
    public AesKey(byte[] bArr) {
        super(bArr, CLConstants.AES_KEY_VAULT_KEY);
    }

    public final String toString() {
        return org.jose4j.lang.a.a(getEncoded().length) + " bit AES key";
    }
}
