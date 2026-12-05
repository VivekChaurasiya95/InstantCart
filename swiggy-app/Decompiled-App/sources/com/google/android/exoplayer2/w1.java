package com.google.android.exoplayer2;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class w1 extends t1 {
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f19910c;

    public w1(float f2, int i2) {
        boolean z = false;
        com.google.android.exoplayer2.util.c.f(i2 > 0, "maxStars must be a positive integer");
        if (f2 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && f2 <= i2) {
            z = true;
        }
        com.google.android.exoplayer2.util.c.f(z, "starRating is out of range [0, maxStars]");
        this.b = i2;
        this.f19910c = f2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof w1)) {
            return false;
        }
        w1 w1Var = (w1) obj;
        return this.b == w1Var.b && this.f19910c == w1Var.f19910c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Float.valueOf(this.f19910c)});
    }

    public w1(int i2) {
        com.google.android.exoplayer2.util.c.f(i2 > 0, "maxStars must be a positive integer");
        this.b = i2;
        this.f19910c = -1.0f;
    }
}
