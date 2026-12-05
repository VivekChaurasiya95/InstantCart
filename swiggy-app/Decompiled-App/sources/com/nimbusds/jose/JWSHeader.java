package com.nimbusds.jose;

import androidx.transition.h;
import com.google.gson.internal.c;
import com.nimbusds.jose.jwk.JWK;
import com.nimbusds.jose.shaded.json.JSONObject;
import com.nimbusds.jose.util.Base64URL;
import defpackage.w;
import java.net.URI;
import java.text.ParseException;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class JWSHeader extends CommonSEHeader {
    public static final Set p;
    private static final long serialVersionUID = 1;
    public final boolean o;

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("alg");
        hashSet.add("jku");
        hashSet.add("jwk");
        hashSet.add("x5u");
        hashSet.add("x5t");
        hashSet.add("x5t#S256");
        hashSet.add("x5c");
        hashSet.add("kid");
        hashSet.add("typ");
        hashSet.add("cty");
        hashSet.add("crit");
        hashSet.add("b64");
        p = Collections.unmodifiableSet(hashSet);
    }

    public JWSHeader(JWSAlgorithm jWSAlgorithm, JOSEObjectType jOSEObjectType, String str, HashSet hashSet, URI uri, JWK jwk, URI uri2, Base64URL base64URL, Base64URL base64URL2, List list, String str2, boolean z, HashMap map, Base64URL base64URL3) {
        super(jWSAlgorithm, jOSEObjectType, str, hashSet, uri, jwk, uri2, base64URL, base64URL2, list, str2, map, base64URL3);
        if (jWSAlgorithm.f24934a.equals(Algorithm.b.f24934a)) {
            c.t("The JWS algorithm \"alg\" cannot be \"none\"");
            throw null;
        }
        this.o = z;
    }

    public static JWSHeader e(Base64URL base64URL) throws ParseException {
        JSONObject jSONObjectO = h.O(new String(base64URL.a(), com.nimbusds.jose.util.a.f25071a));
        Algorithm algorithmA = Header.a(jSONObjectO);
        if (!(algorithmA instanceof JWSAlgorithm)) {
            throw new ParseException("Not a JWS header", 0);
        }
        JWSAlgorithm jWSAlgorithm = (JWSAlgorithm) algorithmA;
        if (jWSAlgorithm.f24934a.equals(Algorithm.b.f24934a)) {
            c.t("The JWS algorithm \"alg\" cannot be \"none\"");
            return null;
        }
        boolean zBooleanValue = true;
        JOSEObjectType jOSEObjectType = null;
        String str = null;
        HashSet hashSet = null;
        URI uriH = null;
        JWK jwkC = null;
        URI uriH2 = null;
        Base64URL base64URLD = null;
        Base64URL base64URLD2 = null;
        LinkedList linkedListF = null;
        String str2 = null;
        HashMap map = null;
        for (String str3 : jSONObjectO.keySet()) {
            if (!"alg".equals(str3)) {
                if ("typ".equals(str3)) {
                    String str4 = (String) h.B(jSONObjectO, str3, String.class);
                    if (str4 != null) {
                        jOSEObjectType = new JOSEObjectType(str4);
                    }
                } else if ("cty".equals(str3)) {
                    str = (String) h.B(jSONObjectO, str3, String.class);
                } else if ("crit".equals(str3)) {
                    List listG = h.G(str3, jSONObjectO);
                    if (listG != null) {
                        hashSet = new HashSet(listG);
                    }
                } else if ("jku".equals(str3)) {
                    uriH = h.H(str3, jSONObjectO);
                } else if ("jwk".equals(str3)) {
                    Map map2 = (Map) h.B(jSONObjectO, str3, JSONObject.class);
                    if (map2 != null) {
                        jwkC = JWK.c(map2);
                    }
                } else if ("x5u".equals(str3)) {
                    uriH2 = h.H(str3, jSONObjectO);
                } else if ("x5t".equals(str3)) {
                    base64URLD = Base64URL.d((String) h.B(jSONObjectO, str3, String.class));
                } else if ("x5t#S256".equals(str3)) {
                    base64URLD2 = Base64URL.d((String) h.B(jSONObjectO, str3, String.class));
                } else if ("x5c".equals(str3)) {
                    linkedListF = com.google.common.util.concurrent.c.F((List) h.B(jSONObjectO, str3, List.class));
                } else if ("kid".equals(str3)) {
                    str2 = (String) h.B(jSONObjectO, str3, String.class);
                } else if ("b64".equals(str3)) {
                    Boolean bool = (Boolean) h.B(jSONObjectO, str3, Boolean.class);
                    if (bool == null) {
                        throw new ParseException(w.D("JSON object member with key \"", str3, "\" is missing or null"), 0);
                    }
                    zBooleanValue = bool.booleanValue();
                } else {
                    Object obj = jSONObjectO.get(str3);
                    if (p.contains(str3)) {
                        c.t(w.D("The parameter name \"", str3, "\" matches a registered name"));
                        return null;
                    }
                    HashMap map3 = map == null ? new HashMap() : map;
                    map3.put(str3, obj);
                    map = map3;
                }
            }
        }
        return new JWSHeader(jWSAlgorithm, jOSEObjectType, str, hashSet, uriH, jwkC, uriH2, base64URLD, base64URLD2, linkedListF, str2, zBooleanValue, map, base64URL);
    }

    @Override // com.nimbusds.jose.CommonSEHeader, com.nimbusds.jose.Header
    public final HashMap c() {
        HashMap mapC = super.c();
        if (!this.o) {
            mapC.put("b64", Boolean.FALSE);
        }
        return mapC;
    }

    public final List d() {
        return this.f24940m;
    }
}
