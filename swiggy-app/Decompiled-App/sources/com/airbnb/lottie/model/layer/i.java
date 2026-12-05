package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.animation.keyframe.r;
import com.airbnb.lottie.b0;
import com.airbnb.lottie.x;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends b {
    public final RectF D;
    public final com.airbnb.lottie.animation.a E;
    public final float[] F;
    public final Path G;
    public final f H;
    public r I;
    public r J;

    public i(x xVar, f fVar) {
        super(xVar, fVar);
        this.D = new RectF();
        com.airbnb.lottie.animation.a aVar = new com.airbnb.lottie.animation.a();
        this.E = aVar;
        this.F = new float[8];
        this.G = new Path();
        this.H = fVar;
        aVar.setAlpha(0);
        aVar.setStyle(Paint.Style.FILL);
        aVar.setColor(fVar.f14447l);
    }

    @Override // com.airbnb.lottie.model.layer.b, com.airbnb.lottie.model.f
    public final void f(in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar, Object obj) {
        super.f(jVar, obj);
        if (obj == b0.I) {
            if (jVar == null) {
                this.I = null;
                return;
            } else {
                this.I = new r(jVar, null);
                return;
            }
        }
        if (obj == 1) {
            if (jVar != null) {
                this.J = new r(jVar, null);
                return;
            }
            this.J = null;
            this.E.setColor(this.H.f14447l);
        }
    }

    @Override // com.airbnb.lottie.model.layer.b, com.airbnb.lottie.animation.content.f
    public final void g(RectF rectF, Matrix matrix, boolean z) {
        super.g(rectF, matrix, z);
        f fVar = this.H;
        float f2 = fVar.f14445j;
        float f3 = fVar.f14446k;
        RectF rectF2 = this.D;
        rectF2.set(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, f3);
        this.n.mapRect(rectF2);
        rectF.set(rectF2);
    }

    @Override // com.airbnb.lottie.model.layer.b
    public final void k(Canvas canvas, Matrix matrix, int i2, com.airbnb.lottie.utils.b bVar) {
        f fVar = this.H;
        int iAlpha = Color.alpha(fVar.f14447l);
        if (iAlpha == 0) {
            return;
        }
        r rVar = this.J;
        Integer num = rVar == null ? null : (Integer) rVar.f();
        com.airbnb.lottie.animation.a aVar = this.E;
        if (num != null) {
            aVar.setColor(num.intValue());
        } else {
            aVar.setColor(fVar.f14447l);
        }
        com.airbnb.lottie.animation.keyframe.e eVar = this.w.p;
        int iIntValue = (int) ((((iAlpha / 255.0f) * (eVar == null ? 100 : ((Integer) eVar.f()).intValue())) / 100.0f) * (i2 / 255.0f) * 255.0f);
        aVar.setAlpha(iIntValue);
        if (bVar == null || Color.alpha(bVar.f14537d) <= 0) {
            aVar.clearShadowLayer();
        } else {
            aVar.setShadowLayer(Math.max(bVar.f14535a, Float.MIN_VALUE), bVar.b, bVar.f14536c, bVar.f14537d);
        }
        r rVar2 = this.I;
        if (rVar2 != null) {
            aVar.setColorFilter((ColorFilter) rVar2.f());
        }
        if (iIntValue > 0) {
            float[] fArr = this.F;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            float f2 = fVar.f14445j;
            fArr[2] = f2;
            fArr[3] = 0.0f;
            fArr[4] = f2;
            float f3 = fVar.f14446k;
            fArr[5] = f3;
            fArr[6] = 0.0f;
            fArr[7] = f3;
            matrix.mapPoints(fArr);
            Path path = this.G;
            path.reset();
            path.moveTo(fArr[0], fArr[1]);
            path.lineTo(fArr[2], fArr[3]);
            path.lineTo(fArr[4], fArr[5]);
            path.lineTo(fArr[6], fArr[7]);
            path.lineTo(fArr[0], fArr[1]);
            path.close();
            canvas.drawPath(path, aVar);
        }
    }
}
