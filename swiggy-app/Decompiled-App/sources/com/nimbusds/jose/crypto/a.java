package com.nimbusds.jose.crypto;

import androidx.camera.camera2.internal.l;
import androidx.camera.core.imagecapture.k;
import androidx.transition.o;
import com.nimbusds.jose.EncryptionMethod;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWEAlgorithm;
import com.nimbusds.jose.JWEHeader;
import com.nimbusds.jose.KeyLengthException;
import javax.crypto.spec.SecretKeySpec;
import org.slf4j.helpers.g;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends com.nimbusds.jose.crypto.impl.b implements com.nimbusds.jose.a {
    @Override // com.nimbusds.jose.a
    public final k a(JWEHeader jWEHeader, byte[] bArr) throws JOSEException {
        JWEAlgorithm jWEAlgorithm = (JWEAlgorithm) jWEHeader.f24952a;
        if (!jWEAlgorithm.equals(JWEAlgorithm.f24965i)) {
            StringBuilder sb = new StringBuilder("Unsupported JWE algorithm ");
            sb.append(jWEAlgorithm);
            String strH = g.H(com.nimbusds.jose.crypto.impl.b.f24990e);
            sb.append(", must be ");
            sb.append(strH);
            throw new JOSEException(sb.toString());
        }
        EncryptionMethod encryptionMethod = jWEHeader.o;
        int i2 = encryptionMethod.f24950c;
        SecretKeySpec secretKeySpec = this.f24991d;
        if (i2 == o.H(secretKeySpec.getEncoded())) {
            return com.nimbusds.jose.crypto.impl.a.a(jWEHeader, bArr, secretKeySpec, null, (com.nimbusds.jose.jca.a) this.f24754c);
        }
        int i3 = encryptionMethod.f24950c;
        throw new KeyLengthException((i3 > 0 ? l.j(i3, "The expected key length is ", " bits") : "Unexpected key length").concat(" (for " + encryptionMethod + " algorithm)"));
    }
}
