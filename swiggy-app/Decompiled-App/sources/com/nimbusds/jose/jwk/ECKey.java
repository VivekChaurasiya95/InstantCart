package com.nimbusds.jose.jwk;

import androidx.camera.core.impl.utils.executor.i;
import com.facebook.appevents.h;
import com.google.gson.internal.c;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.nimbusds.jose.Algorithm;
import com.nimbusds.jose.util.Base64URL;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import java.math.BigInteger;
import java.net.URI;
import java.security.cert.X509Certificate;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECFieldFp;
import java.security.spec.EllipticCurve;
import java.text.ParseException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class ECKey extends JWK {
    public static final Set o = Collections.unmodifiableSet(new HashSet(Arrays.asList(Curve.b, Curve.f24996c, Curve.f24998e, Curve.f24999f)));
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Curve f25005k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Base64URL f25006l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Base64URL f25007m;
    public final Base64URL n;

    public ECKey(Curve curve, Base64URL base64URL, Base64URL base64URL2, Base64URL base64URL3, KeyUse keyUse, Set set, Algorithm algorithm, String str, URI uri, Base64URL base64URL4, Base64URL base64URL5, LinkedList linkedList) {
        super(KeyType.b, keyUse, set, algorithm, str, uri, base64URL4, base64URL5, linkedList);
        if (curve == null) {
            c.t("The curve must not be null");
            throw null;
        }
        this.f25005k = curve;
        if (base64URL == null) {
            c.t("The 'x' coordinate must not be null");
            throw null;
        }
        this.f25006l = base64URL;
        if (base64URL2 == null) {
            c.t("The 'y' coordinate must not be null");
            throw null;
        }
        this.f25007m = base64URL2;
        g(curve, base64URL, base64URL2);
        f(a());
        this.n = base64URL3;
    }

    public static Base64URL e(BigInteger bigInteger, int i2) {
        int iBitLength = ((bigInteger.bitLength() + 7) >> 3) << 3;
        byte[] byteArray = bigInteger.toByteArray();
        int i3 = 1;
        if (bigInteger.bitLength() % 8 == 0 || (bigInteger.bitLength() / 8) + 1 != iBitLength / 8) {
            int length = byteArray.length;
            if (bigInteger.bitLength() % 8 == 0) {
                length--;
            } else {
                i3 = 0;
            }
            int i4 = iBitLength / 8;
            int i5 = i4 - length;
            byte[] bArr = new byte[i4];
            System.arraycopy(byteArray, i3, bArr, i5, length);
            byteArray = bArr;
        }
        int i6 = (i2 + 7) / 8;
        if (byteArray.length >= i6) {
            return Base64URL.c(byteArray);
        }
        byte[] bArr2 = new byte[i6];
        System.arraycopy(byteArray, 0, bArr2, i6 - byteArray.length, byteArray.length);
        return Base64URL.c(bArr2);
    }

    public static void g(Curve curve, Base64URL base64URL, Base64URL base64URL2) {
        if (!o.contains(curve)) {
            h.g(curve, "Unknown / unsupported curve: ");
            return;
        }
        BigInteger bigIntegerB = base64URL.b();
        BigInteger bigIntegerB2 = base64URL2.b();
        EllipticCurve curve2 = curve.b().getCurve();
        BigInteger a2 = curve2.getA();
        BigInteger b = curve2.getB();
        BigInteger p = ((ECFieldFp) curve2.getField()).getP();
        if (bigIntegerB2.pow(2).mod(p).equals(bigIntegerB.pow(3).add(a2.multiply(bigIntegerB)).add(b).mod(p))) {
            return;
        }
        kotlinx.io.a.h(curve, "Invalid EC JWK: The 'x' and 'y' public coordinates are not on the ", " curve");
    }

    public static ECKey h(Map map) throws ParseException {
        if (!KeyType.b.equals(i.L(map))) {
            throw new ParseException("The key type \"kty\" must be EC", 0);
        }
        try {
            Curve curveA = Curve.a((String) androidx.transition.h.B(map, "crv", String.class));
            Base64URL base64URLZ = androidx.transition.h.z(ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, map);
            Base64URL base64URLZ2 = androidx.transition.h.z("y", map);
            Base64URL base64URLZ3 = androidx.transition.h.z(PayUAnalyticsConstant.PA_CT_DATA_PARAM, map);
            try {
                return base64URLZ3 == null ? new ECKey(curveA, base64URLZ, base64URLZ2, i.M(map), KeyOperation.parse(androidx.transition.h.G("key_ops", map)), i.K(map), (String) androidx.transition.h.B(map, "kid", String.class), androidx.transition.h.H("x5u", map), androidx.transition.h.z("x5t", map), androidx.transition.h.z("x5t#S256", map), i.N(map)) : new ECKey(curveA, base64URLZ, base64URLZ2, base64URLZ3, i.M(map), KeyOperation.parse(androidx.transition.h.G("key_ops", map)), i.K(map), (String) androidx.transition.h.B(map, "kid", String.class), androidx.transition.h.H("x5u", map), androidx.transition.h.z("x5t", map), androidx.transition.h.z("x5t#S256", map), i.N(map));
            } catch (IllegalArgumentException e2) {
                throw new ParseException(e2.getMessage(), 0);
            }
        } catch (IllegalArgumentException e3) {
            throw new ParseException(e3.getMessage(), 0);
        }
    }

    @Override // com.nimbusds.jose.jwk.JWK
    public final boolean b() {
        return this.n != null;
    }

    @Override // com.nimbusds.jose.jwk.JWK
    public final HashMap d() {
        HashMap mapD = super.d();
        mapD.put("crv", this.f25005k.f25004a);
        mapD.put(ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, this.f25006l.f25070a);
        mapD.put("y", this.f25007m.f25070a);
        Base64URL base64URL = this.n;
        if (base64URL != null) {
            mapD.put(PayUAnalyticsConstant.PA_CT_DATA_PARAM, base64URL.f25070a);
        }
        return mapD;
    }

    @Override // com.nimbusds.jose.jwk.JWK
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECKey) || !super.equals(obj)) {
            return false;
        }
        ECKey eCKey = (ECKey) obj;
        return Objects.equals(this.f25005k, eCKey.f25005k) && Objects.equals(this.f25006l, eCKey.f25006l) && Objects.equals(this.f25007m, eCKey.f25007m) && Objects.equals(this.n, eCKey.n);
    }

    public final void f(List list) {
        if (list == null) {
            return;
        }
        boolean zEquals = false;
        try {
            ECPublicKey eCPublicKey = (ECPublicKey) ((X509Certificate) a().get(0)).getPublicKey();
            if (this.f25006l.b().equals(eCPublicKey.getW().getAffineX())) {
                zEquals = this.f25007m.b().equals(eCPublicKey.getW().getAffineY());
            }
        } catch (ClassCastException unused) {
        }
        if (zEquals) {
            return;
        }
        c.t("The public subject key info of the first X.509 certificate in the chain must match the JWK type and public parameters");
    }

    @Override // com.nimbusds.jose.jwk.JWK
    public final int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), this.f25005k, this.f25006l, this.f25007m, this.n, null);
    }

    public ECKey(Curve curve, Base64URL base64URL, Base64URL base64URL2, KeyUse keyUse, Set set, Algorithm algorithm, String str, URI uri, Base64URL base64URL3, Base64URL base64URL4, LinkedList linkedList) {
        super(KeyType.b, keyUse, set, algorithm, str, uri, base64URL3, base64URL4, linkedList);
        if (curve != null) {
            this.f25005k = curve;
            if (base64URL != null) {
                this.f25006l = base64URL;
                if (base64URL2 != null) {
                    this.f25007m = base64URL2;
                    g(curve, base64URL, base64URL2);
                    f(a());
                    this.n = null;
                    return;
                }
                c.t("The 'y' coordinate must not be null");
                throw null;
            }
            c.t("The 'x' coordinate must not be null");
            throw null;
        }
        c.t("The curve must not be null");
        throw null;
    }
}
