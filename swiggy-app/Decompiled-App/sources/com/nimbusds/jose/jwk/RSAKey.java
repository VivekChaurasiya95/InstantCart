package com.nimbusds.jose.jwk;

import com.google.gson.internal.c;
import com.nimbusds.jose.Algorithm;
import com.nimbusds.jose.util.Base64URL;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import java.io.Serializable;
import java.net.URI;
import java.security.cert.X509Certificate;
import java.security.interfaces.RSAPublicKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class RSAKey extends JWK {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Base64URL f25027k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Base64URL f25028l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Base64URL f25029m;
    public final Base64URL n;
    public final Base64URL o;
    public final Base64URL p;
    public final Base64URL q;
    public final Base64URL r;
    public final List s;

    public static class OtherPrimesInfo implements Serializable {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Base64URL f25030a;
        public final Base64URL b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Base64URL f25031c;

        public OtherPrimesInfo(Base64URL base64URL, Base64URL base64URL2, Base64URL base64URL3) {
            if (base64URL == null) {
                c.t("The prime factor must not be null");
                throw null;
            }
            this.f25030a = base64URL;
            if (base64URL2 == null) {
                c.t("The factor CRT exponent must not be null");
                throw null;
            }
            this.b = base64URL2;
            if (base64URL3 != null) {
                this.f25031c = base64URL3;
            } else {
                c.t("The factor CRT coefficient must not be null");
                throw null;
            }
        }
    }

    public RSAKey(Base64URL base64URL, Base64URL base64URL2, Base64URL base64URL3, Base64URL base64URL4, Base64URL base64URL5, Base64URL base64URL6, Base64URL base64URL7, Base64URL base64URL8, ArrayList arrayList, KeyUse keyUse, Set set, Algorithm algorithm, String str, URI uri, Base64URL base64URL9, Base64URL base64URL10, LinkedList linkedList) {
        super(KeyType.f25017c, keyUse, set, algorithm, str, uri, base64URL9, base64URL10, linkedList);
        if (base64URL == null) {
            c.t("The modulus value must not be null");
            throw null;
        }
        this.f25027k = base64URL;
        if (base64URL2 == null) {
            c.t("The public exponent value must not be null");
            throw null;
        }
        this.f25028l = base64URL2;
        if (a() != null) {
            boolean zEquals = false;
            try {
                RSAPublicKey rSAPublicKey = (RSAPublicKey) ((X509Certificate) a().get(0)).getPublicKey();
                if (base64URL2.b().equals(rSAPublicKey.getPublicExponent())) {
                    zEquals = base64URL.b().equals(rSAPublicKey.getModulus());
                }
            } catch (ClassCastException unused) {
            }
            if (!zEquals) {
                c.t("The public subject key info of the first X.509 certificate in the chain must match the JWK type and public parameters");
                throw null;
            }
        }
        this.f25029m = base64URL3;
        if (base64URL4 != null && base64URL5 != null && base64URL6 != null && base64URL7 != null && base64URL8 != null) {
            this.n = base64URL4;
            this.o = base64URL5;
            this.p = base64URL6;
            this.q = base64URL7;
            this.r = base64URL8;
            if (arrayList != null) {
                this.s = Collections.unmodifiableList(arrayList);
                return;
            } else {
                this.s = Collections.EMPTY_LIST;
                return;
            }
        }
        if (base64URL4 == null && base64URL5 == null && base64URL6 == null && base64URL7 == null && base64URL8 == null && arrayList == null) {
            this.n = null;
            this.o = null;
            this.p = null;
            this.q = null;
            this.r = null;
            this.s = Collections.EMPTY_LIST;
            return;
        }
        if (base64URL4 == null && base64URL5 == null && base64URL6 == null && base64URL7 == null && base64URL8 == null) {
            this.n = null;
            this.o = null;
            this.p = null;
            this.q = null;
            this.r = null;
            this.s = Collections.EMPTY_LIST;
            return;
        }
        if (base64URL4 == null) {
            c.t("Incomplete second private (CRT) representation: The first prime factor must not be null");
            throw null;
        }
        if (base64URL5 == null) {
            c.t("Incomplete second private (CRT) representation: The second prime factor must not be null");
            throw null;
        }
        if (base64URL6 == null) {
            c.t("Incomplete second private (CRT) representation: The first factor CRT exponent must not be null");
            throw null;
        }
        if (base64URL7 == null) {
            c.t("Incomplete second private (CRT) representation: The second factor CRT exponent must not be null");
            throw null;
        }
        c.t("Incomplete second private (CRT) representation: The first CRT coefficient must not be null");
        throw null;
    }

    @Override // com.nimbusds.jose.jwk.JWK
    public final boolean b() {
        return (this.f25029m == null && this.n == null) ? false : true;
    }

    @Override // com.nimbusds.jose.jwk.JWK
    public final HashMap d() {
        HashMap mapD = super.d();
        mapD.put("n", this.f25027k.f25070a);
        mapD.put("e", this.f25028l.f25070a);
        Base64URL base64URL = this.f25029m;
        if (base64URL != null) {
            mapD.put(PayUAnalyticsConstant.PA_CT_DATA_PARAM, base64URL.f25070a);
        }
        Base64URL base64URL2 = this.n;
        if (base64URL2 != null) {
            mapD.put("p", base64URL2.f25070a);
        }
        Base64URL base64URL3 = this.o;
        if (base64URL3 != null) {
            mapD.put("q", base64URL3.f25070a);
        }
        Base64URL base64URL4 = this.p;
        if (base64URL4 != null) {
            mapD.put("dp", base64URL4.f25070a);
        }
        Base64URL base64URL5 = this.q;
        if (base64URL5 != null) {
            mapD.put("dq", base64URL5.f25070a);
        }
        Base64URL base64URL6 = this.r;
        if (base64URL6 != null) {
            mapD.put("qi", base64URL6.f25070a);
        }
        List<OtherPrimesInfo> list = this.s;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (OtherPrimesInfo otherPrimesInfo : list) {
                HashMap map = new HashMap();
                map.put("r", otherPrimesInfo.f25030a.f25070a);
                map.put(PayUAnalyticsConstant.PA_CT_DATA_PARAM, otherPrimesInfo.b.f25070a);
                map.put("t", otherPrimesInfo.f25031c.f25070a);
                arrayList.add(map);
            }
            mapD.put("oth", arrayList);
        }
        return mapD;
    }

    @Override // com.nimbusds.jose.jwk.JWK
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RSAKey) || !super.equals(obj)) {
            return false;
        }
        RSAKey rSAKey = (RSAKey) obj;
        return Objects.equals(this.f25027k, rSAKey.f25027k) && Objects.equals(this.f25028l, rSAKey.f25028l) && Objects.equals(this.f25029m, rSAKey.f25029m) && Objects.equals(this.n, rSAKey.n) && Objects.equals(this.o, rSAKey.o) && Objects.equals(this.p, rSAKey.p) && Objects.equals(this.q, rSAKey.q) && Objects.equals(this.r, rSAKey.r) && Objects.equals(this.s, rSAKey.s);
    }

    @Override // com.nimbusds.jose.jwk.JWK
    public final int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), this.f25027k, this.f25028l, this.f25029m, this.n, this.o, this.p, this.q, this.r, this.s, null);
    }
}
