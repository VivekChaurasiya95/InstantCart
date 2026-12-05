package com.google.android.exoplayer2;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class h1 extends t1 {
    public final float b;

    public h1(float f2) {
        com.google.android.exoplayer2.util.c.f(f2 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && f2 <= 100.0f, "percent must be in the range of [0, 100]");
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h1) {
            return this.b == ((h1) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.b)});
    }

    public h1() {
        this.b = -1.0f;
    }
}
