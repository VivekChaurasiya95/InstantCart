package com.swiggy.android.dw.renderer.view.utils.analytics;

/* JADX INFO: loaded from: classes4.dex */
public final class q extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25810a;

    public q(int i2) {
        this.f25810a = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q) && this.f25810a == ((q) obj).f25810a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f25810a);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.j(this.f25810a, "OnPartialVisible(percentage=", ")");
    }
}
