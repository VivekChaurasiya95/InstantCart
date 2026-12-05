package com.google.android.datatransport.runtime;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.datatransport.c f16758a;
    public final byte[] b;

    public l(com.google.android.datatransport.c cVar, byte[] bArr) {
        if (cVar == null) {
            com.google.gson.internal.c.s("encoding is null");
            throw null;
        }
        if (bArr == null) {
            com.google.gson.internal.c.s("bytes is null");
            throw null;
        }
        this.f16758a = cVar;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (this.f16758a.equals(lVar.f16758a)) {
            return Arrays.equals(this.b, lVar.b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) ^ ((this.f16758a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.f16758a + ", bytes=[...]}";
    }
}
