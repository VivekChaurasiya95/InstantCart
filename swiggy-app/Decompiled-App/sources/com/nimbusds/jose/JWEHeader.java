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
public final class JWEHeader extends CommonSEHeader {
    private static final long serialVersionUID = 1;
    public static final Set x;
    public final EncryptionMethod o;
    public final JWK p;
    public final CompressionAlgorithm q;
    public final Base64URL r;
    public final Base64URL s;
    public final Base64URL t;
    public final int u;
    public final Base64URL v;
    public final Base64URL w;

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("alg");
        hashSet.add("enc");
        hashSet.add("epk");
        hashSet.add("zip");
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
        hashSet.add("apu");
        hashSet.add("apv");
        hashSet.add("p2s");
        hashSet.add("p2c");
        hashSet.add("iv");
        hashSet.add("authTag");
        x = Collections.unmodifiableSet(hashSet);
    }

    public JWEHeader(Algorithm algorithm, EncryptionMethod encryptionMethod, JOSEObjectType jOSEObjectType, String str, HashSet hashSet, URI uri, JWK jwk, URI uri2, Base64URL base64URL, Base64URL base64URL2, LinkedList linkedList, String str2, JWK jwk2, CompressionAlgorithm compressionAlgorithm, Base64URL base64URL3, Base64URL base64URL4, Base64URL base64URL5, int i2, Base64URL base64URL6, Base64URL base64URL7, HashMap map, Base64URL base64URL8) {
        super(algorithm, jOSEObjectType, str, hashSet, uri, jwk, uri2, base64URL, base64URL2, linkedList, str2, map, base64URL8);
        if (algorithm.f24934a.equals(Algorithm.b.f24934a)) {
            c.t("The JWE algorithm cannot be \"none\"");
            throw null;
        }
        if (encryptionMethod == null) {
            c.t("The encryption method \"enc\" parameter must not be null");
            throw null;
        }
        if (jwk2 != null && jwk2.b()) {
            c.t("Ephemeral public key should not be a private key");
            throw null;
        }
        this.o = encryptionMethod;
        this.p = jwk2;
        this.q = compressionAlgorithm;
        this.r = base64URL3;
        this.s = base64URL4;
        this.t = base64URL5;
        this.u = i2;
        this.v = base64URL6;
        this.w = base64URL7;
    }

    public static JWEHeader d(Base64URL base64URL) throws ParseException {
        JSONObject jSONObjectO = h.O(new String(base64URL.a(), com.nimbusds.jose.util.a.f25071a));
        Algorithm algorithmA = Header.a(jSONObjectO);
        if (!(algorithmA instanceof JWEAlgorithm)) {
            throw new ParseException("The algorithm \"alg\" header parameter must be for encryption", 0);
        }
        String str = (String) h.B(jSONObjectO, "enc", String.class);
        EncryptionMethod encryptionMethod = EncryptionMethod.f24942d;
        if (!str.equals(encryptionMethod.f24934a)) {
            encryptionMethod = EncryptionMethod.f24943e;
            if (!str.equals(encryptionMethod.f24934a)) {
                encryptionMethod = EncryptionMethod.f24944f;
                if (!str.equals(encryptionMethod.f24934a)) {
                    encryptionMethod = EncryptionMethod.f24947i;
                    if (!str.equals(encryptionMethod.f24934a)) {
                        encryptionMethod = EncryptionMethod.f24948j;
                        if (!str.equals(encryptionMethod.f24934a)) {
                            encryptionMethod = EncryptionMethod.f24949k;
                            if (!str.equals(encryptionMethod.f24934a)) {
                                encryptionMethod = EncryptionMethod.f24945g;
                                if (!str.equals(encryptionMethod.f24934a)) {
                                    encryptionMethod = EncryptionMethod.f24946h;
                                    if (!str.equals(encryptionMethod.f24934a)) {
                                        encryptionMethod = new EncryptionMethod(str, 0);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        EncryptionMethod encryptionMethod2 = encryptionMethod;
        JWEAlgorithm jWEAlgorithm = (JWEAlgorithm) algorithmA;
        if (jWEAlgorithm.f24934a.equals(Algorithm.b.f24934a)) {
            c.t("The JWE algorithm \"alg\" cannot be \"none\"");
            return null;
        }
        int iIntValue = 0;
        JOSEObjectType jOSEObjectType = null;
        String str2 = null;
        HashSet hashSet = null;
        URI uriH = null;
        JWK jwkC = null;
        URI uriH2 = null;
        Base64URL base64URLD = null;
        Base64URL base64URLD2 = null;
        LinkedList linkedListF = null;
        String str3 = null;
        JWK jwkC2 = null;
        CompressionAlgorithm compressionAlgorithm = null;
        Base64URL base64URLD3 = null;
        Base64URL base64URLD4 = null;
        Base64URL base64URLD5 = null;
        Base64URL base64URLD6 = null;
        Base64URL base64URLD7 = null;
        HashMap map = null;
        for (String str4 : jSONObjectO.keySet()) {
            if (!"alg".equals(str4) && !"enc".equals(str4)) {
                if ("typ".equals(str4)) {
                    String str5 = (String) h.B(jSONObjectO, str4, String.class);
                    if (str5 != null) {
                        jOSEObjectType = new JOSEObjectType(str5);
                    }
                } else if ("cty".equals(str4)) {
                    str2 = (String) h.B(jSONObjectO, str4, String.class);
                } else if ("crit".equals(str4)) {
                    List listG = h.G(str4, jSONObjectO);
                    if (listG != null) {
                        hashSet = new HashSet(listG);
                    }
                } else if ("jku".equals(str4)) {
                    uriH = h.H(str4, jSONObjectO);
                } else if ("jwk".equals(str4)) {
                    Map map2 = (Map) h.B(jSONObjectO, str4, JSONObject.class);
                    if (map2 != null) {
                        jwkC = JWK.c(map2);
                    }
                } else if ("x5u".equals(str4)) {
                    uriH2 = h.H(str4, jSONObjectO);
                } else if ("x5t".equals(str4)) {
                    base64URLD = Base64URL.d((String) h.B(jSONObjectO, str4, String.class));
                } else if ("x5t#S256".equals(str4)) {
                    base64URLD2 = Base64URL.d((String) h.B(jSONObjectO, str4, String.class));
                } else if ("x5c".equals(str4)) {
                    linkedListF = com.google.common.util.concurrent.c.F((List) h.B(jSONObjectO, str4, List.class));
                } else if ("kid".equals(str4)) {
                    str3 = (String) h.B(jSONObjectO, str4, String.class);
                } else if ("epk".equals(str4)) {
                    jwkC2 = JWK.c((Map) h.B(jSONObjectO, str4, JSONObject.class));
                } else if ("zip".equals(str4)) {
                    String str6 = (String) h.B(jSONObjectO, str4, String.class);
                    if (str6 != null) {
                        compressionAlgorithm = new CompressionAlgorithm(str6);
                    }
                } else if ("apu".equals(str4)) {
                    base64URLD3 = Base64URL.d((String) h.B(jSONObjectO, str4, String.class));
                } else if ("apv".equals(str4)) {
                    base64URLD4 = Base64URL.d((String) h.B(jSONObjectO, str4, String.class));
                } else if ("p2s".equals(str4)) {
                    base64URLD5 = Base64URL.d((String) h.B(jSONObjectO, str4, String.class));
                } else if ("p2c".equals(str4)) {
                    Number number = (Number) h.B(jSONObjectO, str4, Number.class);
                    if (number == null) {
                        throw new ParseException(w.D("JSON object member with key \"", str4, "\" is missing or null"), 0);
                    }
                    iIntValue = number.intValue();
                    if (iIntValue < 0) {
                        c.t("The PBES2 count parameter must not be negative");
                        return null;
                    }
                } else if ("iv".equals(str4)) {
                    base64URLD6 = Base64URL.d((String) h.B(jSONObjectO, str4, String.class));
                } else if ("tag".equals(str4)) {
                    base64URLD7 = Base64URL.d((String) h.B(jSONObjectO, str4, String.class));
                } else {
                    Object obj = jSONObjectO.get(str4);
                    if (x.contains(str4)) {
                        c.t(w.D("The parameter name \"", str4, "\" matches a registered name"));
                        return null;
                    }
                    HashMap map3 = map == null ? new HashMap() : map;
                    map3.put(str4, obj);
                    map = map3;
                }
            }
        }
        return new JWEHeader(jWEAlgorithm, encryptionMethod2, jOSEObjectType, str2, hashSet, uriH, jwkC, uriH2, base64URLD, base64URLD2, linkedListF, str3, jwkC2, compressionAlgorithm, base64URLD3, base64URLD4, base64URLD5, iIntValue, base64URLD6, base64URLD7, map, base64URL);
    }

    @Override // com.nimbusds.jose.CommonSEHeader, com.nimbusds.jose.Header
    public final HashMap c() {
        HashMap mapC = super.c();
        EncryptionMethod encryptionMethod = this.o;
        if (encryptionMethod != null) {
            mapC.put("enc", encryptionMethod.f24934a);
        }
        JWK jwk = this.p;
        if (jwk != null) {
            mapC.put("epk", jwk.d());
        }
        CompressionAlgorithm compressionAlgorithm = this.q;
        if (compressionAlgorithm != null) {
            mapC.put("zip", compressionAlgorithm.f24941a);
        }
        Base64URL base64URL = this.r;
        if (base64URL != null) {
            mapC.put("apu", base64URL.f25070a);
        }
        Base64URL base64URL2 = this.s;
        if (base64URL2 != null) {
            mapC.put("apv", base64URL2.f25070a);
        }
        Base64URL base64URL3 = this.t;
        if (base64URL3 != null) {
            mapC.put("p2s", base64URL3.f25070a);
        }
        int i2 = this.u;
        if (i2 > 0) {
            mapC.put("p2c", Integer.valueOf(i2));
        }
        Base64URL base64URL4 = this.v;
        if (base64URL4 != null) {
            mapC.put("iv", base64URL4.f25070a);
        }
        Base64URL base64URL5 = this.w;
        if (base64URL5 != null) {
            mapC.put("tag", base64URL5.f25070a);
        }
        return mapC;
    }
}
