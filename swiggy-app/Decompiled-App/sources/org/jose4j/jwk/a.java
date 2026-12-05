package org.jose4j.jwk;

import defpackage.w;
import java.util.Map;
import javax.crypto.spec.SecretKeySpec;
import kotlin.collections.l;
import org.jose4j.json.b;
import org.jose4j.lang.JoseException;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {
    public static boolean a(l lVar, Map.Entry entry) {
        entry.getClass();
        V v = lVar.get(entry.getKey());
        if (v != 0) {
            return v.equals(entry.getValue());
        }
        return entry.getValue() == null && lVar.containsKey(entry.getKey());
    }

    public static JsonWebKey b() throws JoseException {
        Map mapA = b.a("{\"kty\":\"RSA\",\"n\":\"sXchDaQebHnPiGvyDOAT4saGEUetSyo9MKLOoWFsueri23bOdgWp4Dy1WlUzewbgBHod5pcM9H95GQRV3JDXboIRROSBigeC5yjU1hGzHHyXss8UDprecbAYxknTcQkhslANGRUZmdTOQ5qTRsLAt6BTYuyvVRdhS8exSZEy_c4gs_7svlJJQ4H9_NxsiIoLwAEk7-Q3UXERGYw_75IDrGA84-lA_-Ct4eTlXHBIY2EaV7t7LjJaynVJCpkv4LKjTTAumiGUIuQhrNhZLuF_RJLqHpM2kgWFLU7-VTdL1VbC2tejvcI2BlMkEpk1BzBZI0KQB0GaDWFLN-aEAw3vRw\",\"e\":\"AQAB\"}");
        String strD = JsonWebKey.d("kty", mapA, true);
        strD.getClass();
        switch (strD) {
            case "EC":
                return new EllipticCurveJsonWebKey(mapA);
            case "OKP":
                return new OctetKeyPairJsonWebKey(mapA);
            case "RSA":
                return new RsaJsonWebKey(mapA);
            case "oct":
                OctetSequenceJsonWebKey octetSequenceJsonWebKey = new OctetSequenceJsonWebKey(mapA);
                byte[] bArrB = new org.jose4j.base64url.internal.apache.commons.codec.binary.a(-1, true, null).b(JsonWebKey.d("k", mapA, true));
                octetSequenceJsonWebKey.f90231g = bArrB;
                octetSequenceJsonWebKey.f90228f = new SecretKeySpec(bArrB, CLConstants.AES_KEY_VAULT_KEY);
                octetSequenceJsonWebKey.f("k");
                return octetSequenceJsonWebKey;
            default:
                throw new JoseException(w.D("Unknown key type algorithm: '", strD, "'"));
        }
    }
}
