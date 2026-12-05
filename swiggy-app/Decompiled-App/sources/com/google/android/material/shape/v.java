package com.google.android.material.shape;

import android.graphics.Matrix;
import android.graphics.Path;

/* JADX INFO: loaded from: classes.dex */
public final class v extends w {
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f22371c;

    @Override // com.google.android.material.shape.w
    public final void a(Matrix matrix, Path path) {
        Matrix matrix2 = this.f22372a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        path.lineTo(this.b, this.f22371c);
        path.transform(matrix);
    }
}
