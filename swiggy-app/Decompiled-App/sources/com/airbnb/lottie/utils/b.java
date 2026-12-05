package com.airbnb.lottie.utils;

import android.graphics.Color;
import android.graphics.Matrix;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f14535a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f14536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14537d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f14538e = null;

    public b(b bVar) {
        this.f14535a = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.b = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f14536c = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f14537d = 0;
        this.f14535a = bVar.f14535a;
        this.b = bVar.b;
        this.f14536c = bVar.f14536c;
        this.f14537d = bVar.f14537d;
    }

    public final void a(int i2, com.airbnb.lottie.animation.a aVar) {
        int iAlpha = Color.alpha(this.f14537d);
        int iC = h.c(i2);
        Matrix matrix = k.f14569a;
        int i3 = (int) ((((iAlpha / 255.0f) * iC) / 255.0f) * 255.0f);
        if (i3 <= 0) {
            aVar.clearShadowLayer();
        } else {
            aVar.setShadowLayer(Math.max(this.f14535a, Float.MIN_VALUE), this.b, this.f14536c, Color.argb(i3, Color.red(this.f14537d), Color.green(this.f14537d), Color.blue(this.f14537d)));
        }
    }

    public final void b(int i2) {
        this.f14537d = Color.argb(Math.round((h.c(i2) * Color.alpha(this.f14537d)) / 255.0f), Color.red(this.f14537d), Color.green(this.f14537d), Color.blue(this.f14537d));
    }

    public final void c(Matrix matrix) {
        if (this.f14538e == null) {
            this.f14538e = new float[2];
        }
        float[] fArr = this.f14538e;
        fArr[0] = this.b;
        fArr[1] = this.f14536c;
        matrix.mapVectors(fArr);
        float[] fArr2 = this.f14538e;
        this.b = fArr2[0];
        this.f14536c = fArr2[1];
        this.f14535a = matrix.mapRadius(this.f14535a);
    }
}
