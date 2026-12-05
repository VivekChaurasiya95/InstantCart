package com.nimbusds.jose.jwk;

import com.google.gson.internal.c;
import com.nimbusds.jose.Requirement;
import in.juspay.hypersdk.core.Constants;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class KeyType implements Serializable {
    public static final KeyType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final KeyType f25017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final KeyType f25018d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final KeyType f25019e;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25020a;

    static {
        Requirement requirement = Requirement.REQUIRED;
        b = new KeyType("EC");
        f25017c = new KeyType(Constants.ALG_RSA);
        f25018d = new KeyType("oct");
        f25019e = new KeyType("OKP");
    }

    public KeyType(String str) {
        if (str != null) {
            this.f25020a = str;
        } else {
            c.t("The key type value must not be null");
            throw null;
        }
    }

    public static KeyType a(String str) {
        if (str == null) {
            c.t("The key type to parse must not be null");
            return null;
        }
        KeyType keyType = b;
        if (str.equals(keyType.f25020a)) {
            return keyType;
        }
        KeyType keyType2 = f25017c;
        if (str.equals(keyType2.f25020a)) {
            return keyType2;
        }
        KeyType keyType3 = f25018d;
        if (str.equals(keyType3.f25020a)) {
            return keyType3;
        }
        KeyType keyType4 = f25019e;
        return str.equals(keyType4.f25020a) ? keyType4 : new KeyType(str);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof KeyType) {
            return this.f25020a.equals(((KeyType) obj).f25020a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f25020a.hashCode();
    }

    public final String toString() {
        return this.f25020a;
    }
}
