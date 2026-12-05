package com.nimbusds.jose.jwk;

import com.google.gson.internal.c;
import com.nimbusds.jose.Algorithm;
import com.nimbusds.jose.util.Base64URL;
import java.net.URI;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class OctetSequenceKey extends JWK {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Base64URL f25026k;

    public OctetSequenceKey(Base64URL base64URL, KeyUse keyUse, Set set, Algorithm algorithm, String str, URI uri, Base64URL base64URL2, Base64URL base64URL3, LinkedList linkedList) {
        super(KeyType.f25018d, keyUse, set, algorithm, str, uri, base64URL2, base64URL3, linkedList);
        if (base64URL != null) {
            this.f25026k = base64URL;
        } else {
            c.t("The key value must not be null");
            throw null;
        }
    }

    @Override // com.nimbusds.jose.jwk.JWK
    public final boolean b() {
        return true;
    }

    @Override // com.nimbusds.jose.jwk.JWK
    public final HashMap d() {
        HashMap mapD = super.d();
        mapD.put("k", this.f25026k.f25070a);
        return mapD;
    }

    @Override // com.nimbusds.jose.jwk.JWK
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof OctetSequenceKey) && super.equals(obj)) {
            return Objects.equals(this.f25026k, ((OctetSequenceKey) obj).f25026k);
        }
        return false;
    }

    @Override // com.nimbusds.jose.jwk.JWK
    public final int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), this.f25026k);
    }
}
