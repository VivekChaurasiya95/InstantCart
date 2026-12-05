package com.google.android.datatransport.runtime.backends;

import defpackage.w;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BackendResponse$Status f16710a;
    public final long b;

    public a(BackendResponse$Status backendResponse$Status, long j2) {
        if (backendResponse$Status == null) {
            com.google.gson.internal.c.s("Null status");
            throw null;
        }
        this.f16710a = backendResponse$Status;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f16710a.equals(aVar.f16710a) && this.b == aVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f16710a.hashCode() ^ 1000003) * 1000003;
        long j2 = this.b;
        return ((int) ((j2 >>> 32) ^ j2)) ^ iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackendResponse{status=");
        sb.append(this.f16710a);
        sb.append(", nextRequestWaitMillis=");
        return w.i(this.b, "}", sb);
    }
}
