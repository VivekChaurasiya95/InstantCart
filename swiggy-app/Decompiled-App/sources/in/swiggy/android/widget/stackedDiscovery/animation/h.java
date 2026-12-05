package in.swiggy.android.widget.stackedDiscovery.animation;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f78584a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f78585c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f78586d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f78587e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f78588f;

    public h(float f2, float f3, float f4, float f5, float f6, float f7) {
        this.f78584a = f2;
        this.b = f3;
        this.f78585c = f4;
        this.f78586d = f5;
        this.f78587e = f6;
        this.f78588f = f7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Float.compare(this.f78584a, hVar.f78584a) == 0 && Float.compare(this.b, hVar.b) == 0 && Float.compare(this.f78585c, hVar.f78585c) == 0 && Float.compare(this.f78586d, hVar.f78586d) == 0 && Float.compare(this.f78587e, hVar.f78587e) == 0 && Float.compare(this.f78588f, hVar.f78588f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f78588f) + a1.c(this.f78587e, a1.c(this.f78586d, a1.c(this.f78585c, a1.c(this.b, Float.hashCode(this.f78584a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbT = w.t("Frame(starSizeDp=", this.f78584a, ", starScale=", this.b, ", starTranslationYDp=");
        com.google.android.gms.internal.ads.a.x(sbT, this.f78585c, ", titleTranslationYDp=", this.f78586d, ", titleBgAlpha=");
        return androidx.activity.a.m(sbT, this.f78587e, ", titleHeightDp=", this.f78588f, ")");
    }
}
