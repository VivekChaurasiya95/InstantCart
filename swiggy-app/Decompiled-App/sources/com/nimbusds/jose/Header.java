package com.nimbusds.jose;

import androidx.transition.h;
import com.google.gson.internal.c;
import com.nimbusds.jose.shaded.json.JSONObject;
import com.nimbusds.jose.shaded.json.f;
import com.nimbusds.jose.util.Base64URL;
import java.io.Serializable;
import java.text.ParseException;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public abstract class Header implements Serializable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Map f24951g = Collections.unmodifiableMap(new HashMap());
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Algorithm f24952a;
    public final JOSEObjectType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f24953c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f24954d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f24955e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Base64URL f24956f;

    public Header(Algorithm algorithm, JOSEObjectType jOSEObjectType, String str, Set set, Map map, Base64URL base64URL) {
        if (algorithm == null) {
            c.t("The algorithm \"alg\" header parameter must not be null");
            throw null;
        }
        this.f24952a = algorithm;
        this.b = jOSEObjectType;
        this.f24953c = str;
        if (set != null) {
            this.f24954d = Collections.unmodifiableSet(new HashSet(set));
        } else {
            this.f24954d = null;
        }
        if (map != null) {
            this.f24955e = Collections.unmodifiableMap(new HashMap(map));
        } else {
            this.f24955e = f24951g;
        }
        this.f24956f = base64URL;
    }

    public static Algorithm a(JSONObject jSONObject) throws ParseException {
        String str = (String) h.B(jSONObject, "alg", String.class);
        if (str == null) {
            throw new ParseException("Missing \"alg\" in header JSON object", 0);
        }
        Algorithm algorithm = Algorithm.b;
        if (str.equals(algorithm.f24934a)) {
            return algorithm;
        }
        if (!jSONObject.containsKey("enc")) {
            JWSAlgorithm jWSAlgorithm = JWSAlgorithm.f24975c;
            if (str.equals(jWSAlgorithm.f24934a)) {
                return jWSAlgorithm;
            }
            JWSAlgorithm jWSAlgorithm2 = JWSAlgorithm.f24976d;
            if (str.equals(jWSAlgorithm2.f24934a)) {
                return jWSAlgorithm2;
            }
            JWSAlgorithm jWSAlgorithm3 = JWSAlgorithm.f24977e;
            if (str.equals(jWSAlgorithm3.f24934a)) {
                return jWSAlgorithm3;
            }
            JWSAlgorithm jWSAlgorithm4 = JWSAlgorithm.f24978f;
            if (str.equals(jWSAlgorithm4.f24934a)) {
                return jWSAlgorithm4;
            }
            JWSAlgorithm jWSAlgorithm5 = JWSAlgorithm.f24979g;
            if (str.equals(jWSAlgorithm5.f24934a)) {
                return jWSAlgorithm5;
            }
            JWSAlgorithm jWSAlgorithm6 = JWSAlgorithm.f24980h;
            if (str.equals(jWSAlgorithm6.f24934a)) {
                return jWSAlgorithm6;
            }
            JWSAlgorithm jWSAlgorithm7 = JWSAlgorithm.f24981i;
            if (str.equals(jWSAlgorithm7.f24934a)) {
                return jWSAlgorithm7;
            }
            JWSAlgorithm jWSAlgorithm8 = JWSAlgorithm.f24982j;
            if (str.equals(jWSAlgorithm8.f24934a)) {
                return jWSAlgorithm8;
            }
            JWSAlgorithm jWSAlgorithm9 = JWSAlgorithm.f24983k;
            if (str.equals(jWSAlgorithm9.f24934a)) {
                return jWSAlgorithm9;
            }
            JWSAlgorithm jWSAlgorithm10 = JWSAlgorithm.f24984l;
            if (str.equals(jWSAlgorithm10.f24934a)) {
                return jWSAlgorithm10;
            }
            JWSAlgorithm jWSAlgorithm11 = JWSAlgorithm.f24985m;
            if (str.equals(jWSAlgorithm11.f24934a)) {
                return jWSAlgorithm11;
            }
            JWSAlgorithm jWSAlgorithm12 = JWSAlgorithm.n;
            if (str.equals(jWSAlgorithm12.f24934a)) {
                return jWSAlgorithm12;
            }
            JWSAlgorithm jWSAlgorithm13 = JWSAlgorithm.o;
            if (str.equals(jWSAlgorithm13.f24934a)) {
                return jWSAlgorithm13;
            }
            JWSAlgorithm jWSAlgorithm14 = JWSAlgorithm.p;
            return str.equals(jWSAlgorithm14.f24934a) ? jWSAlgorithm14 : new JWSAlgorithm(str);
        }
        JWEAlgorithm jWEAlgorithm = JWEAlgorithm.f24959c;
        if (str.equals(jWEAlgorithm.f24934a)) {
            return jWEAlgorithm;
        }
        JWEAlgorithm jWEAlgorithm2 = JWEAlgorithm.f24960d;
        if (str.equals(jWEAlgorithm2.f24934a)) {
            return jWEAlgorithm2;
        }
        JWEAlgorithm jWEAlgorithm3 = JWEAlgorithm.f24961e;
        if (str.equals(jWEAlgorithm3.f24934a)) {
            return jWEAlgorithm3;
        }
        JWEAlgorithm jWEAlgorithm4 = JWEAlgorithm.f24962f;
        if (str.equals(jWEAlgorithm4.f24934a)) {
            return jWEAlgorithm4;
        }
        JWEAlgorithm jWEAlgorithm5 = JWEAlgorithm.f24963g;
        if (str.equals(jWEAlgorithm5.f24934a)) {
            return jWEAlgorithm5;
        }
        JWEAlgorithm jWEAlgorithm6 = JWEAlgorithm.f24964h;
        if (str.equals(jWEAlgorithm6.f24934a)) {
            return jWEAlgorithm6;
        }
        JWEAlgorithm jWEAlgorithm7 = JWEAlgorithm.f24965i;
        if (str.equals(jWEAlgorithm7.f24934a)) {
            return jWEAlgorithm7;
        }
        JWEAlgorithm jWEAlgorithm8 = JWEAlgorithm.f24966j;
        if (str.equals(jWEAlgorithm8.f24934a)) {
            return jWEAlgorithm8;
        }
        JWEAlgorithm jWEAlgorithm9 = JWEAlgorithm.f24967k;
        if (str.equals(jWEAlgorithm9.f24934a)) {
            return jWEAlgorithm9;
        }
        JWEAlgorithm jWEAlgorithm10 = JWEAlgorithm.f24968l;
        if (str.equals(jWEAlgorithm10.f24934a)) {
            return jWEAlgorithm10;
        }
        JWEAlgorithm jWEAlgorithm11 = JWEAlgorithm.f24969m;
        if (str.equals(jWEAlgorithm11.f24934a)) {
            return jWEAlgorithm11;
        }
        JWEAlgorithm jWEAlgorithm12 = JWEAlgorithm.n;
        if (str.equals(jWEAlgorithm12.f24934a)) {
            return jWEAlgorithm12;
        }
        JWEAlgorithm jWEAlgorithm13 = JWEAlgorithm.o;
        if (str.equals(jWEAlgorithm13.f24934a)) {
            return jWEAlgorithm13;
        }
        JWEAlgorithm jWEAlgorithm14 = JWEAlgorithm.p;
        if (str.equals(jWEAlgorithm14.f24934a)) {
            return jWEAlgorithm14;
        }
        JWEAlgorithm jWEAlgorithm15 = JWEAlgorithm.q;
        if (str.equals(jWEAlgorithm15.f24934a)) {
            return jWEAlgorithm15;
        }
        JWEAlgorithm jWEAlgorithm16 = JWEAlgorithm.r;
        if (str.equals(jWEAlgorithm16.f24934a)) {
            return jWEAlgorithm16;
        }
        JWEAlgorithm jWEAlgorithm17 = JWEAlgorithm.s;
        return str.equals(jWEAlgorithm17.f24934a) ? jWEAlgorithm17 : new JWEAlgorithm(str);
    }

    public final Base64URL b() {
        Base64URL base64URL = this.f24956f;
        return base64URL == null ? Base64URL.c(toString().getBytes(com.nimbusds.jose.util.a.f25071a)) : base64URL;
    }

    public abstract HashMap c();

    public final String toString() {
        HashMap mapC = c();
        int i2 = JSONObject.f25036a;
        return JSONObject.e(mapC, f.f25041a);
    }
}
