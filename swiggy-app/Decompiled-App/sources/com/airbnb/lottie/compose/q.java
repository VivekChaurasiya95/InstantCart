package com.airbnb.lottie.compose;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f14259a;

    public /* synthetic */ q(int i2) {
        this.f14259a = i2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q) {
            return this.f14259a == ((q) obj).f14259a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f14259a);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.j(this.f14259a, "RawRes(resId=", ")");
    }
}
