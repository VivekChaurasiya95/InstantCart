package com.swiggy.android.dw.renderer.view.utils.analytics;

import defpackage.w;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f25799a;

    public e(long j2) {
        this.f25799a = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.f25799a == ((e) obj).f25799a;
    }

    public final int hashCode() {
        return Long.hashCode(this.f25799a);
    }

    public final String toString() {
        return w.h(this.f25799a, "OnVideoCompletelyPlayed(currentPosition=", ")");
    }
}
