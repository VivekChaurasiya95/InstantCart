package com.nimbusds.jose.crypto.impl;

import com.nimbusds.jose.JWEAlgorithm;
import com.nimbusds.jose.KeyLengthException;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b extends com.moengage.pushbase.model.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Set f24990e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SecretKeySpec f24991d;

    static {
        Set set = a.f24989a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(JWEAlgorithm.f24965i);
        f24990e = Collections.unmodifiableSet(linkedHashSet);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(SecretKeySpec secretKeySpec) throws KeyLengthException {
        byte[] encoded = secretKeySpec.getEncoded();
        Set set = (Set) a.b.get(Integer.valueOf(encoded == null ? 0 : encoded.length * 8));
        if (set == null) {
            throw new KeyLengthException("The Content Encryption Key length must be 128 bits (16 bytes), 192 bits (24 bytes), 256 bits (32 bytes), 384 bits (48 bytes) or 512 bites (64 bytes)");
        }
        super(f24990e, set);
        this.f24991d = secretKeySpec;
    }
}
