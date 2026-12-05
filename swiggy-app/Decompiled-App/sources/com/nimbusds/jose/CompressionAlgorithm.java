package com.nimbusds.jose;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class CompressionAlgorithm implements Serializable {
    public static final CompressionAlgorithm b = new CompressionAlgorithm("DEF");
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24941a;

    public CompressionAlgorithm(String str) {
        this.f24941a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof CompressionAlgorithm) {
            return this.f24941a.equals(((CompressionAlgorithm) obj).f24941a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f24941a.hashCode();
    }

    public final String toString() {
        return this.f24941a;
    }
}
