package com.google.android.material.floatingactionbutton;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;
import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements TypeEvaluator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f22145a = new float[9];
    public final float[] b = new float[9];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix f22146c = new Matrix();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f22147d;

    public c(h hVar) {
        this.f22147d = hVar;
    }

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f2, Object obj, Object obj2) {
        this.f22147d.q = f2;
        float[] fArr = this.f22145a;
        ((Matrix) obj).getValues(fArr);
        float[] fArr2 = this.b;
        ((Matrix) obj2).getValues(fArr2);
        for (int i2 = 0; i2 < 9; i2++) {
            float f3 = fArr2[i2];
            float f4 = fArr[i2];
            fArr2[i2] = a1.a(f3, f4, f2, f4);
        }
        Matrix matrix = this.f22146c;
        matrix.setValues(fArr2);
        return matrix;
    }
}
