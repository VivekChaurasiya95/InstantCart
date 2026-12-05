package com.google.android.exoplayer2;

import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class j1 implements g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j1 f17873d = new j1(1.0f, 1.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f17874a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17875c;

    public j1(float f2, float f3) {
        com.google.android.exoplayer2.util.c.e(f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        com.google.android.exoplayer2.util.c.e(f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.f17874a = f2;
        this.b = f3;
        this.f17875c = Math.round(f2 * 1000.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && j1.class == obj.getClass()) {
            j1 j1Var = (j1) obj;
            if (this.f17874a == j1Var.f17874a && this.b == j1Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.b) + ((Float.floatToRawIntBits(this.f17874a) + 527) * 31);
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.f17874a), Float.valueOf(this.b)};
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        return String.format(Locale.US, "PlaybackParameters(speed=%.2f, pitch=%.2f)", objArr);
    }
}
