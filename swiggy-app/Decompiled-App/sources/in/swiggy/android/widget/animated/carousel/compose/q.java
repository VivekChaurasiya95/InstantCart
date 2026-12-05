package in.swiggy.android.widget.animated.carousel.compose;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f68946a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f68947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f68948d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f68949e;

    public /* synthetic */ q(float f2, float f3, float f4, int i2) {
        this((i2 & 1) != 0 ? 0.0f : f2, 1.0f, 1.0f, (i2 & 8) != 0 ? 1.0f : f3, (i2 & 16) != 0 ? 0.0f : f4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Float.compare(this.f68946a, qVar.f68946a) == 0 && Float.compare(this.b, qVar.b) == 0 && Float.compare(this.f68947c, qVar.f68947c) == 0 && Float.compare(this.f68948d, qVar.f68948d) == 0 && Float.compare(this.f68949e, qVar.f68949e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f68949e) + a1.c(this.f68948d, a1.c(this.f68947c, a1.c(this.b, Float.hashCode(this.f68946a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbT = w.t("LegacyPageTransform(translationXPx=", this.f68946a, ", scaleX=", this.b, ", scaleY=");
        com.google.android.gms.internal.ads.a.x(sbT, this.f68947c, ", alpha=", this.f68948d, ", zIndex=");
        return androidx.activity.a.h(this.f68949e, ")", sbT);
    }

    public q(float f2, float f3, float f4, float f5, float f6) {
        this.f68946a = f2;
        this.b = f3;
        this.f68947c = f4;
        this.f68948d = f5;
        this.f68949e = f6;
    }
}
