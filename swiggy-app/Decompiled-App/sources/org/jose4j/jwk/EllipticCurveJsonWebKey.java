package org.jose4j.jwk;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import java.math.BigInteger;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPrivateKeySpec;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.InvalidKeySpecException;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jose4j.keys.b;
import org.jose4j.keys.d;
import org.jose4j.lang.InvalidKeyException;
import org.jose4j.lang.JoseException;

/* JADX INFO: loaded from: classes8.dex */
public class EllipticCurveJsonWebKey extends PublicJsonWebKey {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f90223l;

    public EllipticCurveJsonWebKey(Map map) throws JoseException {
        super(map);
        String strD = JsonWebKey.d("crv", map, true);
        this.f90223l = strD;
        ECParameterSpec eCParameterSpec = (ECParameterSpec) d.f90258a.get(strD);
        if (eCParameterSpec == null) {
            throw new InvalidKeyException(w.D("\"", strD, "\" is an unknown or unsupported value for the \"crv\" parameter."));
        }
        BigInteger bigIntegerK = PublicJsonWebKey.k(ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, map, true);
        BigInteger bigIntegerK2 = PublicJsonWebKey.k("y", map, true);
        b bVar = new b(0);
        try {
            this.f90228f = (ECPublicKey) bVar.q().generatePublic(new ECPublicKeySpec(new ECPoint(bigIntegerK, bigIntegerK2), eCParameterSpec));
            h();
            if (map.containsKey(PayUAnalyticsConstant.PA_CT_DATA_PARAM)) {
                try {
                    this.f90232g = (ECPrivateKey) bVar.q().generatePrivate(new ECPrivateKeySpec(PublicJsonWebKey.k(PayUAnalyticsConstant.PA_CT_DATA_PARAM, map, false), eCParameterSpec));
                } catch (InvalidKeySpecException e2) {
                    org.apache.commons.io.file.d.u("Invalid key spec: ", e2);
                    throw null;
                }
            }
            f("crv", ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, "y", PayUAnalyticsConstant.PA_CT_DATA_PARAM);
        } catch (InvalidKeySpecException e3) {
            org.apache.commons.io.file.d.u("Invalid key spec: ", e3);
            throw null;
        }
    }

    @Override // org.jose4j.jwk.JsonWebKey
    public final String b() {
        return "EC";
    }

    @Override // org.jose4j.jwk.PublicJsonWebKey
    public final void i(LinkedHashMap linkedHashMap) {
        ECPrivateKey eCPrivateKey = (ECPrivateKey) this.f90232g;
        if (eCPrivateKey != null) {
            PublicJsonWebKey.m(linkedHashMap, PayUAnalyticsConstant.PA_CT_DATA_PARAM, eCPrivateKey.getS(), (int) Math.ceil(((double) ((ECParameterSpec) d.f90258a.get(this.f90223l)).getCurve().getField().getFieldSize()) / 8.0d));
        }
    }

    @Override // org.jose4j.jwk.PublicJsonWebKey
    public final void j(LinkedHashMap linkedHashMap) {
        ECPoint w = ((ECPublicKey) this.f90228f).getW();
        String str = this.f90223l;
        int iCeil = (int) Math.ceil(((double) ((ECParameterSpec) d.f90258a.get(str)).getCurve().getField().getFieldSize()) / 8.0d);
        PublicJsonWebKey.m(linkedHashMap, ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, w.getAffineX(), iCeil);
        PublicJsonWebKey.m(linkedHashMap, "y", w.getAffineY(), iCeil);
        linkedHashMap.put("crv", str);
    }
}
