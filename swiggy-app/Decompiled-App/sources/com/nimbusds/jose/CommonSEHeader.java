package com.nimbusds.jose;

import com.nimbusds.jose.jwk.JWK;
import com.nimbusds.jose.util.Base64;
import com.nimbusds.jose.util.Base64URL;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
abstract class CommonSEHeader extends Header {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final URI f24935h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final JWK f24936i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final URI f24937j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Base64URL f24938k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Base64URL f24939l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final List f24940m;
    public final String n;

    public CommonSEHeader(Algorithm algorithm, JOSEObjectType jOSEObjectType, String str, Set set, URI uri, JWK jwk, URI uri2, Base64URL base64URL, Base64URL base64URL2, List list, String str2, Map map, Base64URL base64URL3) {
        super(algorithm, jOSEObjectType, str, set, map, base64URL3);
        this.f24935h = uri;
        this.f24936i = jwk;
        this.f24937j = uri2;
        this.f24938k = base64URL;
        this.f24939l = base64URL2;
        if (list != null) {
            this.f24940m = Collections.unmodifiableList(new ArrayList(list));
        } else {
            this.f24940m = null;
        }
        this.n = str2;
    }

    @Override // com.nimbusds.jose.Header
    public HashMap c() {
        HashMap map = new HashMap();
        map.putAll(this.f24955e);
        map.put("alg", this.f24952a.f24934a);
        JOSEObjectType jOSEObjectType = this.b;
        if (jOSEObjectType != null) {
            map.put("typ", jOSEObjectType.f24958a);
        }
        String str = this.f24953c;
        if (str != null) {
            map.put("cty", str);
        }
        Set set = this.f24954d;
        if (set != null && !set.isEmpty()) {
            map.put("crit", new ArrayList(set));
        }
        URI uri = this.f24935h;
        if (uri != null) {
            map.put("jku", uri.toString());
        }
        JWK jwk = this.f24936i;
        if (jwk != null) {
            map.put("jwk", jwk.d());
        }
        URI uri2 = this.f24937j;
        if (uri2 != null) {
            map.put("x5u", uri2.toString());
        }
        Base64URL base64URL = this.f24938k;
        if (base64URL != null) {
            map.put("x5t", base64URL.f25070a);
        }
        Base64URL base64URL2 = this.f24939l;
        if (base64URL2 != null) {
            map.put("x5t#S256", base64URL2.f25070a);
        }
        List list = this.f24940m;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((Base64) it.next()).f25070a);
            }
            map.put("x5c", arrayList);
        }
        String str2 = this.n;
        if (str2 != null) {
            map.put("kid", str2);
        }
        return map;
    }
}
