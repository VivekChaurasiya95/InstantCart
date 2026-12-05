package com.google.android.material.shape;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public final class u extends w {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final RectF f22365h = new RectF();
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f22366c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f22367d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f22368e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f22369f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f22370g;

    public u(float f2, float f3, float f4, float f5) {
        this.b = f2;
        this.f22366c = f3;
        this.f22367d = f4;
        this.f22368e = f5;
    }

    @Override // com.google.android.material.shape.w
    public final void a(Matrix matrix, Path path) {
        Matrix matrix2 = this.f22372a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        float f2 = this.f22367d;
        float f3 = this.f22368e;
        RectF rectF = f22365h;
        rectF.set(this.b, this.f22366c, f2, f3);
        path.arcTo(rectF, this.f22369f, this.f22370g, false);
        path.transform(matrix);
    }
}
