package com.google.android.material.shape;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes.dex */
public final class t extends x {
    public final v b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f22363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f22364d;

    public t(v vVar, float f2, float f3) {
        this.b = vVar;
        this.f22363c = f2;
        this.f22364d = f3;
    }

    @Override // com.google.android.material.shape.x
    public final void a(Matrix matrix, com.google.android.material.shadow.a aVar, int i2, Canvas canvas) {
        v vVar = this.b;
        float f2 = vVar.f22371c;
        float f3 = this.f22364d;
        float f4 = vVar.b;
        float f5 = this.f22363c;
        RectF rectF = new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (float) Math.hypot(f2 - f3, f4 - f5), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        Matrix matrix2 = new Matrix(matrix);
        matrix2.preTranslate(f5, f3);
        matrix2.preRotate(b());
        aVar.getClass();
        rectF.bottom += i2;
        rectF.offset(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -i2);
        int i3 = aVar.f22294f;
        int[] iArr = com.google.android.material.shadow.a.f22286i;
        iArr[0] = i3;
        iArr[1] = aVar.f22293e;
        iArr[2] = aVar.f22292d;
        Paint paint = aVar.f22291c;
        float f6 = rectF.left;
        paint.setShader(new LinearGradient(f6, rectF.top, f6, rectF.bottom, iArr, com.google.android.material.shadow.a.f22287j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawRect(rectF, paint);
        canvas.restore();
    }

    public final float b() {
        v vVar = this.b;
        return (float) Math.toDegrees(Math.atan((vVar.f22371c - this.f22364d) / (vVar.b - this.f22363c)));
    }
}
