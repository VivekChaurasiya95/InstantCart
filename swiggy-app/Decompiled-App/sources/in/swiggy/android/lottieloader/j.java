package in.swiggy.android.lottieloader;

import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f55612a;

    public j(String str) {
        this.f55612a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && this.f55612a.equals(((j) obj).f55612a);
    }

    public final int hashCode() {
        return Integer.hashCode(1) + androidx.camera.camera2.internal.l.b(-1, this.f55612a.hashCode() * 31, 31);
    }

    public final String toString() {
        return w.D("LottieFullScreenShimmerViewModel(lottieUrl=", this.f55612a, ", repeatCount=-1, repeatMode=1)");
    }
}
