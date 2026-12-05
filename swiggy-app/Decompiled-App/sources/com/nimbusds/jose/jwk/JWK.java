package com.nimbusds.jose.jwk;

import androidx.camera.core.impl.utils.executor.i;
import androidx.transition.h;
import com.google.android.play.core.splitinstall.l;
import com.google.gson.internal.c;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.nimbusds.jose.Algorithm;
import com.nimbusds.jose.shaded.json.JSONObject;
import com.nimbusds.jose.shaded.json.f;
import com.nimbusds.jose.util.Base64;
import com.nimbusds.jose.util.Base64URL;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import java.io.Serializable;
import java.net.URI;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public abstract class JWK implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final KeyType f25008a;
    public final KeyUse b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f25009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Algorithm f25010d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f25011e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final URI f25012f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Base64URL f25013g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Base64URL f25014h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f25015i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinkedList f25016j;

    public JWK(KeyType keyType, KeyUse keyUse, Set set, Algorithm algorithm, String str, URI uri, Base64URL base64URL, Base64URL base64URL2, List list) {
        X509Certificate x509CertificateA0;
        LinkedList linkedList = null;
        if (keyType == null) {
            c.t("The key type \"kty\" parameter must not be null");
            throw null;
        }
        this.f25008a = keyType;
        Map map = b.f25035a;
        if (!((keyUse == null || set == null) ? true : ((Set) b.f25035a.get(keyUse)).containsAll(set))) {
            c.t("The key use \"use\" and key options \"key_opts\" parameters are not consistent, see RFC 7517, section 4.3");
            throw null;
        }
        this.b = keyUse;
        this.f25009c = set;
        this.f25010d = algorithm;
        this.f25011e = str;
        this.f25012f = uri;
        this.f25013g = base64URL;
        this.f25014h = base64URL2;
        if (list != null && list.isEmpty()) {
            c.t("The X.509 certificate chain \"x5c\" must not be empty");
            throw null;
        }
        this.f25015i = list;
        if (list != null) {
            try {
                LinkedList linkedList2 = new LinkedList();
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (list.get(i2) != null) {
                        try {
                            x509CertificateA0 = l.a0(((Base64) list.get(i2)).a());
                        } catch (CertificateException unused) {
                            x509CertificateA0 = null;
                        }
                        if (x509CertificateA0 == null) {
                            throw new ParseException(androidx.camera.camera2.internal.l.i(i2, "Invalid X.509 certificate at position "), 0);
                        }
                        linkedList2.add(x509CertificateA0);
                    }
                }
                linkedList = linkedList2;
            } catch (ParseException e2) {
                throw new IllegalArgumentException("Invalid X.509 certificate chain \"x5c\": " + e2.getMessage(), e2);
            }
        }
        this.f25016j = linkedList;
    }

    public static JWK c(Map map) {
        ArrayList arrayList;
        List list;
        String strF = h.F("kty", map);
        if (strF == null) {
            throw new ParseException("Missing key type \"kty\" parameter", 0);
        }
        KeyType keyTypeA = KeyType.a(strF);
        if (keyTypeA == KeyType.b) {
            return ECKey.h(map);
        }
        KeyType keyType = KeyType.f25017c;
        if (keyTypeA != keyType) {
            KeyType keyType2 = KeyType.f25018d;
            if (keyTypeA == keyType2) {
                if (!keyType2.equals(i.L(map))) {
                    throw new ParseException("The key type \"kty\" must be oct", 0);
                }
                try {
                    return new OctetSequenceKey(h.z("k", map), i.M(map), KeyOperation.parse(h.G("key_ops", map)), i.K(map), (String) h.B(map, "kid", String.class), h.H("x5u", map), h.z("x5t", map), h.z("x5t#S256", map), i.N(map));
                } catch (IllegalArgumentException e2) {
                    throw new ParseException(e2.getMessage(), 0);
                }
            }
            KeyType keyType3 = KeyType.f25019e;
            if (keyTypeA != keyType3) {
                throw new ParseException("Unsupported key type \"kty\" parameter: " + keyTypeA, 0);
            }
            Set set = OctetKeyPair.p;
            if (!keyType3.equals(i.L(map))) {
                throw new ParseException("The key type \"kty\" must be OKP", 0);
            }
            try {
                Curve curveA = Curve.a((String) h.B(map, "crv", String.class));
                Base64URL base64URLZ = h.z(ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, map);
                Base64URL base64URLZ2 = h.z(PayUAnalyticsConstant.PA_CT_DATA_PARAM, map);
                try {
                    return base64URLZ2 == null ? new OctetKeyPair(curveA, base64URLZ, i.M(map), KeyOperation.parse(h.G("key_ops", map)), i.K(map), (String) h.B(map, "kid", String.class), h.H("x5u", map), h.z("x5t", map), h.z("x5t#S256", map), i.N(map)) : new OctetKeyPair(curveA, base64URLZ, base64URLZ2, i.M(map), KeyOperation.parse(h.G("key_ops", map)), i.K(map), (String) h.B(map, "kid", String.class), h.H("x5u", map), h.z("x5t", map), h.z("x5t#S256", map), i.N(map));
                } catch (IllegalArgumentException e3) {
                    throw new ParseException(e3.getMessage(), 0);
                }
            } catch (IllegalArgumentException e4) {
                throw new ParseException(e4.getMessage(), 0);
            }
        }
        if (!keyType.equals(i.L(map))) {
            throw new ParseException("The key type \"kty\" must be RSA", 0);
        }
        Base64URL base64URLZ3 = h.z("n", map);
        Base64URL base64URLZ4 = h.z("e", map);
        Base64URL base64URLZ5 = h.z(PayUAnalyticsConstant.PA_CT_DATA_PARAM, map);
        Base64URL base64URLZ6 = h.z("p", map);
        Base64URL base64URLZ7 = h.z("q", map);
        Base64URL base64URLZ8 = h.z("dp", map);
        String str = "dq";
        Base64URL base64URLZ9 = h.z("dq", map);
        Base64URL base64URLZ10 = h.z("qi", map);
        if (!map.containsKey("oth") || (list = (List) h.B(map, "oth", List.class)) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof Map) {
                    Map map2 = (Map) next;
                    try {
                        arrayList.add(new RSAKey.OtherPrimesInfo(h.z("r", map2), h.z(str, map2), h.z("t", map2)));
                    } catch (IllegalArgumentException e5) {
                        throw new ParseException(e5.getMessage(), 0);
                    }
                }
                it = it;
                str = str;
            }
        }
        try {
            return new RSAKey(base64URLZ3, base64URLZ4, base64URLZ5, base64URLZ6, base64URLZ7, base64URLZ8, base64URLZ9, base64URLZ10, arrayList, i.M(map), KeyOperation.parse(h.G("key_ops", map)), i.K(map), (String) h.B(map, "kid", String.class), h.H("x5u", map), h.z("x5t", map), h.z("x5t#S256", map), i.N(map));
        } catch (IllegalArgumentException e6) {
            throw new ParseException(e6.getMessage(), 0);
        }
    }

    public final List a() {
        LinkedList linkedList = this.f25016j;
        if (linkedList == null) {
            return null;
        }
        return Collections.unmodifiableList(linkedList);
    }

    public abstract boolean b();

    public HashMap d() {
        HashMap map = new HashMap();
        map.put("kty", this.f25008a.f25020a);
        KeyUse keyUse = this.b;
        if (keyUse != null) {
            map.put("use", keyUse.f25022a);
        }
        Set set = this.f25009c;
        if (set != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = set.iterator();
            while (it.hasNext()) {
                arrayList.add(((KeyOperation) it.next()).identifier());
            }
            map.put("key_ops", arrayList);
        }
        Algorithm algorithm = this.f25010d;
        if (algorithm != null) {
            map.put("alg", algorithm.f24934a);
        }
        String str = this.f25011e;
        if (str != null) {
            map.put("kid", str);
        }
        URI uri = this.f25012f;
        if (uri != null) {
            map.put("x5u", uri.toString());
        }
        Base64URL base64URL = this.f25013g;
        if (base64URL != null) {
            map.put("x5t", base64URL.f25070a);
        }
        Base64URL base64URL2 = this.f25014h;
        if (base64URL2 != null) {
            map.put("x5t#S256", base64URL2.f25070a);
        }
        List list = this.f25015i;
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((Base64) it2.next()).f25070a);
            }
            map.put("x5c", arrayList2);
        }
        return map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JWK)) {
            return false;
        }
        JWK jwk = (JWK) obj;
        return Objects.equals(this.f25008a, jwk.f25008a) && Objects.equals(this.b, jwk.b) && Objects.equals(this.f25009c, jwk.f25009c) && Objects.equals(this.f25010d, jwk.f25010d) && Objects.equals(this.f25011e, jwk.f25011e) && Objects.equals(this.f25012f, jwk.f25012f) && Objects.equals(this.f25013g, jwk.f25013g) && Objects.equals(this.f25014h, jwk.f25014h) && Objects.equals(this.f25015i, jwk.f25015i);
    }

    public int hashCode() {
        return Objects.hash(this.f25008a, this.b, this.f25009c, this.f25010d, this.f25011e, this.f25012f, this.f25013g, this.f25014h, this.f25015i, null);
    }

    public final String toString() {
        HashMap mapD = d();
        int i2 = JSONObject.f25036a;
        return JSONObject.e(mapD, f.f25041a);
    }
}
