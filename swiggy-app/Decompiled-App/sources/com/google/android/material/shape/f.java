package com.google.android.material.shape;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends e {
    public final float b;

    public f(float f2) {
        super(0);
        this.b = f2 - 0.001f;
    }

    @Override // com.google.android.material.shape.e
    public final void p(float f2, float f3, float f4, y yVar) {
        double d2 = this.b;
        float fSqrt = (float) ((Math.sqrt(2.0d) * d2) / 2.0d);
        float fSqrt2 = (float) Math.sqrt(Math.pow(d2, 2.0d) - Math.pow(fSqrt, 2.0d));
        yVar.e(f3 - fSqrt, ((float) (-((Math.sqrt(2.0d) * d2) - d2))) + fSqrt2, 270.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        yVar.d(f3, (float) (-((Math.sqrt(2.0d) * d2) - d2)));
        yVar.d(f3 + fSqrt, ((float) (-((Math.sqrt(2.0d) * d2) - d2))) + fSqrt2);
    }
}
