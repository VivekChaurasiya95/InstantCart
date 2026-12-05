package com.google.android.play.core.integrity;

/* JADX INFO: loaded from: classes4.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f22720a;

    public y(long j2) {
        this.f22720a = j2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof y) && this.f22720a == ((y) obj).f22720a;
    }

    public final int hashCode() {
        long j2 = this.f22720a;
        return (((int) ((j2 >>> 32) ^ j2)) ^ 1000003) * 1000003;
    }

    public final String toString() {
        return defpackage.w.i(this.f22720a, ", webViewRequestMode=0}", new StringBuilder("PrepareIntegrityTokenRequest{cloudProjectNumber="));
    }
}
