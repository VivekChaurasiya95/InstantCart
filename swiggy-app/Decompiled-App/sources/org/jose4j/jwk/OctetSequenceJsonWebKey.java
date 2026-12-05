package org.jose4j.jwk;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes8.dex */
public class OctetSequenceJsonWebKey extends JsonWebKey {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f90231g;

    @Override // org.jose4j.jwk.JsonWebKey
    public final void a(LinkedHashMap linkedHashMap, JsonWebKey.OutputControlLevel outputControlLevel) {
        if (JsonWebKey.OutputControlLevel.INCLUDE_SYMMETRIC.compareTo(outputControlLevel) >= 0) {
            linkedHashMap.put("k", new org.jose4j.base64url.internal.apache.commons.codec.binary.a(-1, true, null).d(this.f90231g));
        }
    }

    @Override // org.jose4j.jwk.JsonWebKey
    public final String b() {
        return "oct";
    }
}
