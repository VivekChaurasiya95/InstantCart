package com.google.android.material.shape;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes.dex */
public final class s extends x {
    public final u b;

    public s(u uVar) {
        this.b = uVar;
    }

    @Override // com.google.android.material.shape.x
    public final void a(Matrix matrix, com.google.android.material.shadow.a aVar, int i2, Canvas canvas) {
        u uVar = this.b;
        float f2 = uVar.f22369f;
        float f3 = uVar.f22370g;
        RectF rectF = new RectF(uVar.b, uVar.f22366c, uVar.f22367d, uVar.f22368e);
        Paint paint = aVar.b;
        boolean z = f3 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        Path path = aVar.f22295g;
        int[] iArr = com.google.android.material.shadow.a.f22288k;
        if (z) {
            iArr[0] = 0;
            iArr[1] = aVar.f22294f;
            iArr[2] = aVar.f22293e;
            iArr[3] = aVar.f22292d;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f2, f3);
            path.close();
            float f4 = -i2;
            rectF.inset(f4, f4);
            iArr[0] = 0;
            iArr[1] = aVar.f22292d;
            iArr[2] = aVar.f22293e;
            iArr[3] = aVar.f22294f;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return;
        }
        float f5 = 1.0f - (i2 / fWidth);
        float fA = androidx.camera.camera2.internal.l.a(1.0f, f5, 2.0f, f5);
        float[] fArr = com.google.android.material.shadow.a.f22289l;
        fArr[1] = f5;
        fArr[2] = fA;
        paint.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, iArr, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, aVar.f22296h);
        }
        canvas.drawArc(rectF, f2, f3, true, paint);
        canvas.restore();
    }
}
