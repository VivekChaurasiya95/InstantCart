package com.swiggy.android.dw.renderer.view.utils.analytics;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f25801a;

    public g(boolean z) {
        this.f25801a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && this.f25801a == ((g) obj).f25801a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f25801a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("PlayPauseEvent(isPlayed=", ")", this.f25801a);
    }
}
