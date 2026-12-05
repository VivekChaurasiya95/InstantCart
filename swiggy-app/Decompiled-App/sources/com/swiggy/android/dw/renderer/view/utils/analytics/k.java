package com.swiggy.android.dw.renderer.view.utils.analytics;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f25805a;

    public k(boolean z) {
        this.f25805a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k) && this.f25805a == ((k) obj).f25805a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f25805a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("VideoLoaderVisibility(isVisible=", ")", this.f25805a);
    }
}
