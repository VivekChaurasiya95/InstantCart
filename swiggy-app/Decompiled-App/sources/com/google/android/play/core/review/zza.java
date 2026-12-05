package com.google.android.play.core.review;

import android.app.PendingIntent;

/* JADX INFO: loaded from: classes4.dex */
final class zza extends ReviewInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PendingIntent f22750a;
    public final boolean b;

    public zza(PendingIntent pendingIntent, boolean z) {
        if (pendingIntent == null) {
            com.google.gson.internal.c.s("Null pendingIntent");
            throw null;
        }
        this.f22750a = pendingIntent;
        this.b = z;
    }

    @Override // com.google.android.play.core.review.ReviewInfo
    public final PendingIntent a() {
        return this.f22750a;
    }

    @Override // com.google.android.play.core.review.ReviewInfo
    public final boolean b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ReviewInfo)) {
            return false;
        }
        ReviewInfo reviewInfo = (ReviewInfo) obj;
        return this.f22750a.equals(reviewInfo.a()) && this.b == reviewInfo.b();
    }

    public final int hashCode() {
        return (true != this.b ? 1237 : 1231) ^ ((this.f22750a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return com.google.android.gms.internal.ads.a.g("ReviewInfo{pendingIntent=", this.f22750a.toString(), ", isNoOp=", this.b, "}");
    }
}
