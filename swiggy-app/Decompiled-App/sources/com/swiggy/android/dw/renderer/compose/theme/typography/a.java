package com.swiggy.android.dw.renderer.compose.theme.typography;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f25524a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f25525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f25526d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f25527e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f25528f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f25529g;

    public /* synthetic */ a(float f2, float f3, float f4, float f5, float f6, float f7, float f8, int i2) {
        this((i2 & 1) != 0 ? 0.0f : f2, (i2 & 2) != 0 ? 0.0f : f3, (i2 & 4) != 0 ? 0.0f : f4, (i2 & 8) != 0 ? 0.0f : f5, (i2 & 16) != 0 ? 0.0f : f6, (i2 & 32) != 0 ? 0.0f : f7, (i2 & 64) != 0 ? 0.0f : f8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(this.f25524a, aVar.f25524a) == 0 && Float.compare(this.b, aVar.b) == 0 && Float.compare(this.f25525c, aVar.f25525c) == 0 && Float.compare(this.f25526d, aVar.f25526d) == 0 && Float.compare(this.f25527e, aVar.f25527e) == 0 && Float.compare(this.f25528f, aVar.f25528f) == 0 && Float.compare(this.f25529g, aVar.f25529g) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f25529g) + a1.c(this.f25528f, a1.c(this.f25527e, a1.c(this.f25526d, a1.c(this.f25525c, a1.c(this.b, Float.hashCode(this.f25524a) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbT = w.t("ComposeFontMetricsCorrection(top=", this.f25524a, ", ascent=", this.b, ", bottom=");
        com.google.android.gms.internal.ads.a.x(sbT, this.f25525c, ", descent=", this.f25526d, ", lineHeight=");
        com.google.android.gms.internal.ads.a.x(sbT, this.f25527e, ", characterSpacing=", this.f25528f, ", fontSize=");
        return androidx.activity.a.h(this.f25529g, ")", sbT);
    }

    public a(float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        this.f25524a = f2;
        this.b = f3;
        this.f25525c = f4;
        this.f25526d = f5;
        this.f25527e = f6;
        this.f25528f = f7;
        this.f25529g = f8;
    }
}
