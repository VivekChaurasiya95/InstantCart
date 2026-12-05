package com.swiggy.android.dw.renderer.view.utils.analytics;

import defpackage.w;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f25798a;

    public d(long j2) {
        this.f25798a = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.f25798a == ((d) obj).f25798a;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (Long.hashCode(this.f25798a) * 31);
    }

    public final String toString() {
        return w.h(this.f25798a, "OnRenderedFirstFrame(bannerDuration=", ", isAutoPlayOn=true)");
    }
}
