package org.jose4j.jwk;

import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.juspay.hypersdk.core.Constants;
import java.math.BigInteger;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.RSAPrivateCrtKeySpec;
import java.security.spec.RSAPrivateKeySpec;
import java.security.spec.RSAPublicKeySpec;
import java.util.LinkedHashMap;
import java.util.Map;
import org.apache.commons.io.file.d;
import org.jose4j.keys.b;
import org.jose4j.lang.JoseException;

/* JADX INFO: loaded from: classes8.dex */
public class RsaJsonWebKey extends PublicJsonWebKey {
    public RsaJsonWebKey(Map map) throws JoseException {
        super(map);
        BigInteger bigIntegerK = PublicJsonWebKey.k("n", map, true);
        BigInteger bigIntegerK2 = PublicJsonWebKey.k("e", map, true);
        b bVar = new b(1);
        try {
            this.f90228f = (RSAPublicKey) bVar.q().generatePublic(new RSAPublicKeySpec(bigIntegerK, bigIntegerK2));
            h();
            if (map.containsKey(PayUAnalyticsConstant.PA_CT_DATA_PARAM)) {
                BigInteger bigIntegerK3 = PublicJsonWebKey.k(PayUAnalyticsConstant.PA_CT_DATA_PARAM, map, false);
                if (map.containsKey("p")) {
                    this.f90232g = bVar.I(new RSAPrivateCrtKeySpec(bigIntegerK, bigIntegerK2, bigIntegerK3, PublicJsonWebKey.k("p", map, false), PublicJsonWebKey.k("q", map, false), PublicJsonWebKey.k("dp", map, false), PublicJsonWebKey.k("dq", map, false), PublicJsonWebKey.k("qi", map, false)));
                } else {
                    this.f90232g = bVar.I(new RSAPrivateKeySpec(bigIntegerK, bigIntegerK3));
                }
            }
            f("n", "e", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "p", "q", "dp", "dq", "qi");
        } catch (InvalidKeySpecException e2) {
            d.u("Invalid key spec: ", e2);
            throw null;
        }
    }

    @Override // org.jose4j.jwk.JsonWebKey
    public final String b() {
        return Constants.ALG_RSA;
    }

    @Override // org.jose4j.jwk.PublicJsonWebKey
    public final void i(LinkedHashMap linkedHashMap) {
        RSAPrivateKey rSAPrivateKey = (RSAPrivateKey) this.f90232g;
        if (rSAPrivateKey != null) {
            PublicJsonWebKey.l(linkedHashMap, PayUAnalyticsConstant.PA_CT_DATA_PARAM, rSAPrivateKey.getPrivateExponent());
            if (rSAPrivateKey instanceof RSAPrivateCrtKey) {
                RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) rSAPrivateKey;
                PublicJsonWebKey.l(linkedHashMap, "p", rSAPrivateCrtKey.getPrimeP());
                PublicJsonWebKey.l(linkedHashMap, "q", rSAPrivateCrtKey.getPrimeQ());
                PublicJsonWebKey.l(linkedHashMap, "dp", rSAPrivateCrtKey.getPrimeExponentP());
                PublicJsonWebKey.l(linkedHashMap, "dq", rSAPrivateCrtKey.getPrimeExponentQ());
                PublicJsonWebKey.l(linkedHashMap, "qi", rSAPrivateCrtKey.getCrtCoefficient());
            }
        }
    }

    @Override // org.jose4j.jwk.PublicJsonWebKey
    public final void j(LinkedHashMap linkedHashMap) {
        RSAPublicKey rSAPublicKey = (RSAPublicKey) this.f90228f;
        PublicJsonWebKey.l(linkedHashMap, "n", rSAPublicKey.getModulus());
        PublicJsonWebKey.l(linkedHashMap, "e", rSAPublicKey.getPublicExponent());
    }
}
