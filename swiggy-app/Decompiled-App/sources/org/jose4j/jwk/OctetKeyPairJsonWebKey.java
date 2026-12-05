package org.jose4j.jwk;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import java.math.BigInteger;
import java.security.PublicKey;
import java.security.interfaces.EdECKey;
import java.security.interfaces.EdECPublicKey;
import java.security.interfaces.XECKey;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jose4j.jwe.h;
import org.jose4j.keys.f;
import org.jose4j.keys.g;
import org.jose4j.lang.InvalidKeyException;
import org.jose4j.lang.JoseException;
import org.jose4j.lang.UncheckedJoseException;
import org.jose4j.lang.b;

/* JADX INFO: loaded from: classes8.dex */
public class OctetKeyPairJsonWebKey extends PublicJsonWebKey {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final HashSet f90229m = new HashSet(Arrays.asList("Ed448", "Ed25519", "EdDSA", "X25519", "X448", "XDH"));

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f90230l;

    public OctetKeyPairJsonWebKey(Map map) throws JoseException {
        super(map);
        String strD = JsonWebKey.d("crv", map, true);
        this.f90230l = strD;
        try {
            f fVarJ = f.J(strD);
            if (fVarJ == null) {
                throw new InvalidKeyException("\"" + strD + "\" is an unknown or unsupported subtype value for the \"crv\" parameter.");
            }
            this.f90228f = fVarJ.L(strD, new org.jose4j.base64url.internal.apache.commons.codec.binary.a(-1, true, null).b(JsonWebKey.d(ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, map, true)));
            h();
            if (map.containsKey(PayUAnalyticsConstant.PA_CT_DATA_PARAM)) {
                this.f90232g = fVarJ.K(strD, new org.jose4j.base64url.internal.apache.commons.codec.binary.a(-1, true, null).b(JsonWebKey.d(PayUAnalyticsConstant.PA_CT_DATA_PARAM, map, false)));
            }
            f("crv", ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, PayUAnalyticsConstant.PA_CT_DATA_PARAM);
        } catch (NoClassDefFoundError e2) {
            throw new JoseException("Unable to instantiate key for OKP JWK with " + this.f90230l + ". " + b.b(e2));
        }
    }

    @Override // org.jose4j.jwk.JsonWebKey
    public final String b() {
        return "OKP";
    }

    @Override // org.jose4j.jwk.PublicJsonWebKey
    public final void i(LinkedHashMap linkedHashMap) {
        if (this.f90232g != null) {
            linkedHashMap.put(PayUAnalyticsConstant.PA_CT_DATA_PARAM, new org.jose4j.base64url.internal.apache.commons.codec.binary.a(-1, true, null).d(f.J(this.f90230l).M(this.f90232g)));
        }
    }

    @Override // org.jose4j.jwk.PublicJsonWebKey
    public final void j(LinkedHashMap linkedHashMap) {
        String str = this.f90230l;
        byte[] bArrN = f.J(str).N(this.f90228f);
        linkedHashMap.put("crv", str);
        linkedHashMap.put(ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, new org.jose4j.base64url.internal.apache.commons.codec.binary.a(-1, true, null).d(bArrN));
    }

    public OctetKeyPairJsonWebKey(PublicKey publicKey) {
        boolean zL;
        super(publicKey);
        BigInteger bigInteger = g.b;
        boolean z = false;
        try {
            zL = h.l(publicKey);
        } catch (NoClassDefFoundError unused) {
            zL = false;
        }
        if (zL) {
            this.f90230l = h.f(((XECKey) publicKey).getParams()).getName();
            return;
        }
        try {
            z = publicKey instanceof EdECPublicKey;
        } catch (NoClassDefFoundError unused2) {
        }
        if (z) {
            this.f90230l = ((EdECKey) publicKey).getParams().getName();
        } else {
            throw new UncheckedJoseException("Unable to determine OKP subtype from " + publicKey);
        }
    }
}
