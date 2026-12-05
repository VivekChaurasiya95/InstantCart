package com.swiggy.android.dw.renderer.view.utils.analytics;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f25797a;

    public c(boolean z) {
        this.f25797a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f25797a == ((c) obj).f25797a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f25797a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("MuteUnMuteEvent(isMuted=", ")", this.f25797a);
    }
}
