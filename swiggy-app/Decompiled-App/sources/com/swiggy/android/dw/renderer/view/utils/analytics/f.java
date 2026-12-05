package com.swiggy.android.dw.renderer.view.utils.analytics;

import defpackage.w;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f25800a;

    public f(long j2) {
        this.f25800a = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && this.f25800a == ((f) obj).f25800a;
    }

    public final int hashCode() {
        return Long.hashCode(this.f25800a);
    }

    public final String toString() {
        return w.h(this.f25800a, "OnVideoPlayerScrubStopped(currentPosition=", ")");
    }
}
