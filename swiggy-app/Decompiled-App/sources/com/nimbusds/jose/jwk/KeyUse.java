package com.nimbusds.jose.jwk;

import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class KeyUse implements Serializable {
    public static final KeyUse b = new KeyUse("sig");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final KeyUse f25021c = new KeyUse("enc");
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25022a;

    public KeyUse(String str) {
        this.f25022a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof KeyUse) {
            return this.f25022a.equals(((KeyUse) obj).f25022a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f25022a);
    }

    public final String toString() {
        return this.f25022a;
    }
}
