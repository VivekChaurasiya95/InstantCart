package in.swiggy.android.widget.animated.carousel.compose.kit;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f68928a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f68929c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f68930d;

    public p(float f2, float f3, float f4, float f5) {
        this.f68928a = f2;
        this.b = f3;
        this.f68929c = f4;
        this.f68930d = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Float.compare(this.f68928a, pVar.f68928a) == 0 && Float.compare(this.b, pVar.b) == 0 && Float.compare(this.f68929c, pVar.f68929c) == 0 && Float.compare(this.f68930d, pVar.f68930d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f68930d) + a1.c(this.f68929c, a1.c(this.b, Float.hashCode(this.f68928a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.activity.a.m(w.t("CarouselPadding(startDp=", this.f68928a, ", topDp=", this.b, ", endDp="), this.f68929c, ", bottomDp=", this.f68930d, ")");
    }
}
