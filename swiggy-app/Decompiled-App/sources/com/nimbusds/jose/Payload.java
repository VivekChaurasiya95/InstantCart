package com.nimbusds.jose;

import com.google.gson.internal.c;
import com.nimbusds.jose.shaded.json.JSONObject;
import com.nimbusds.jose.shaded.json.f;
import com.nimbusds.jose.util.Base64URL;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class Payload implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f24986a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Base64URL f24987c;

    public enum Origin {
        JSON,
        STRING,
        BYTE_ARRAY,
        BASE64URL,
        JWS_OBJECT,
        SIGNED_JWT
    }

    public Payload(HashMap map) {
        HashMap map2 = new HashMap();
        this.f24986a = map2;
        map2.putAll(map);
        this.b = null;
        this.f24987c = null;
        Origin origin = Origin.JSON;
    }

    public final String toString() {
        String str = this.b;
        if (str != null) {
            return str;
        }
        HashMap map = this.f24986a;
        if (map != null) {
            int i2 = JSONObject.f25036a;
            return JSONObject.e(map, f.f25041a);
        }
        Base64URL base64URL = this.f24987c;
        if (base64URL != null) {
            return new String(base64URL.a(), com.nimbusds.jose.util.a.f25071a);
        }
        return null;
    }

    public Payload(String str) {
        if (str != null) {
            this.f24986a = null;
            this.b = str;
            this.f24987c = null;
            Origin origin = Origin.JSON;
            return;
        }
        c.t("The string must not be null");
        throw null;
    }

    public Payload(Base64URL base64URL) {
        if (base64URL != null) {
            this.f24986a = null;
            this.b = null;
            this.f24987c = base64URL;
            Origin origin = Origin.JSON;
            return;
        }
        c.t("The Base64URL-encoded object must not be null");
        throw null;
    }
}
