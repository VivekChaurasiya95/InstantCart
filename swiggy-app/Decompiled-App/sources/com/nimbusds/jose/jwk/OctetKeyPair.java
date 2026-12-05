package com.nimbusds.jose.jwk;

import com.facebook.appevents.h;
import com.google.gson.internal.c;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.nimbusds.jose.Algorithm;
import com.nimbusds.jose.util.Base64URL;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import java.net.URI;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class OctetKeyPair extends JWK {
    public static final Set p = Collections.unmodifiableSet(new HashSet(Arrays.asList(Curve.f25000g, Curve.f25001h, Curve.f25002i, Curve.f25003j)));
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Curve f25023k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Base64URL f25024l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final byte[] f25025m;
    public final Base64URL n;
    public final byte[] o;

    public OctetKeyPair(Curve curve, Base64URL base64URL, Base64URL base64URL2, KeyUse keyUse, Set set, Algorithm algorithm, String str, URI uri, Base64URL base64URL3, Base64URL base64URL4, LinkedList linkedList) {
        super(KeyType.f25019e, keyUse, set, algorithm, str, uri, base64URL3, base64URL4, linkedList);
        if (curve == null) {
            c.t("The curve must not be null");
            throw null;
        }
        if (!p.contains(curve)) {
            h.g(curve, "Unknown / unsupported curve: ");
            throw null;
        }
        this.f25023k = curve;
        if (base64URL == null) {
            c.t("The 'x' parameter must not be null");
            throw null;
        }
        this.f25024l = base64URL;
        this.f25025m = base64URL.a();
        this.n = base64URL2;
        this.o = base64URL2.a();
    }

    @Override // com.nimbusds.jose.jwk.JWK
    public final boolean b() {
        return this.n != null;
    }

    @Override // com.nimbusds.jose.jwk.JWK
    public final HashMap d() {
        HashMap mapD = super.d();
        mapD.put("crv", this.f25023k.f25004a);
        mapD.put(ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, this.f25024l.f25070a);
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
        if (!(obj instanceof OctetKeyPair) || !super.equals(obj)) {
            return false;
        }
        OctetKeyPair octetKeyPair = (OctetKeyPair) obj;
        return Objects.equals(this.f25023k, octetKeyPair.f25023k) && Objects.equals(this.f25024l, octetKeyPair.f25024l) && Arrays.equals(this.f25025m, octetKeyPair.f25025m) && Objects.equals(this.n, octetKeyPair.n) && Arrays.equals(this.o, octetKeyPair.o);
    }

    @Override // com.nimbusds.jose.jwk.JWK
    public final int hashCode() {
        return Arrays.hashCode(this.o) + ((Arrays.hashCode(this.f25025m) + (Objects.hash(Integer.valueOf(super.hashCode()), this.f25023k, this.f25024l, this.n) * 31)) * 31);
    }

    public OctetKeyPair(Curve curve, Base64URL base64URL, KeyUse keyUse, Set set, Algorithm algorithm, String str, URI uri, Base64URL base64URL2, Base64URL base64URL3, LinkedList linkedList) {
        super(KeyType.f25019e, keyUse, set, algorithm, str, uri, base64URL2, base64URL3, linkedList);
        if (curve != null) {
            if (p.contains(curve)) {
                this.f25023k = curve;
                if (base64URL != null) {
                    this.f25024l = base64URL;
                    this.f25025m = base64URL.a();
                    this.n = null;
                    this.o = null;
                    return;
                }
                c.t("The 'x' parameter must not be null");
                throw null;
            }
            h.g(curve, "Unknown / unsupported curve: ");
            throw null;
        }
        c.t("The curve must not be null");
        throw null;
    }
}
