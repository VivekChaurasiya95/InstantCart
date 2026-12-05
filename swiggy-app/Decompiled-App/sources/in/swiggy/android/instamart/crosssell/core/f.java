package in.swiggy.android.instamart.crosssell.core;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f53509a;

    public f(long j2) {
        this.f53509a = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && this.f53509a == ((f) obj).f53509a;
    }

    public final int hashCode() {
        return Integer.hashCode(120) + l.c(-2100275479, 31, this.f53509a);
    }

    public final String toString() {
        return w.h(this.f53509a, "IMCrossSellReveal(transientId=im_cross_sell_transient, delayMs=", ", revealOffsetPx=120)");
    }
}
