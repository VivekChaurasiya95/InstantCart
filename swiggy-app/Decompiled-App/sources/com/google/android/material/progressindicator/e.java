package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f22219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f22220d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f22221e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f22222f;

    public e(h hVar) {
        this.f22257a = hVar;
        this.f22219c = 1;
    }

    public final void b(Canvas canvas, Paint paint, float f2, float f3, float f4, boolean z, RectF rectF) {
        float f5 = z ? -1.0f : 1.0f;
        canvas.save();
        canvas.rotate(f4);
        float f6 = f2 / 2.0f;
        float f7 = f5 * f3;
        canvas.drawRect((this.f22222f - f6) + f3, Math.min(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, this.f22219c * f7), (this.f22222f + f6) - f3, Math.max(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f7 * this.f22219c), paint);
        canvas.translate((this.f22222f - f6) + f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        canvas.drawArc(rectF, 180.0f, (-f5) * 90.0f * this.f22219c, true, paint);
        canvas.translate(f2 - (f3 * 2.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        canvas.drawArc(rectF, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f5 * 90.0f * this.f22219c, true, paint);
        canvas.restore();
    }

    public final void c(Canvas canvas, Paint paint, float f2, float f3, int i2) {
        if (f2 == f3) {
            return;
        }
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        paint.setColor(i2);
        paint.setStrokeWidth(this.f22220d);
        float f4 = this.f22219c;
        float f5 = f2 * 360.0f * f4;
        float f6 = (f3 >= f2 ? f3 - f2 : (1.0f + f3) - f2) * 360.0f * f4;
        float f7 = this.f22222f;
        float f8 = -f7;
        canvas.drawArc(new RectF(f8, f8, f7, f7), f5, f6, false, paint);
        if (this.f22221e <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || Math.abs(f6) >= 360.0f) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        float f9 = this.f22221e;
        float f10 = -f9;
        RectF rectF = new RectF(f10, f10, f9, f9);
        b(canvas, paint, this.f22220d, this.f22221e, f5, true, rectF);
        b(canvas, paint, this.f22220d, this.f22221e, f5 + f6, false, rectF);
    }

    public final void d(Canvas canvas, Paint paint) {
        int iU = u.u(this.f22257a.f22238d, this.b.f22256j);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        paint.setColor(iU);
        paint.setStrokeWidth(this.f22220d);
        float f2 = this.f22222f;
        float f3 = -f2;
        canvas.drawArc(new RectF(f3, f3, f2, f2), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 360.0f, false, paint);
    }

    public final int e() {
        h hVar = this.f22257a;
        return (hVar.f22242h * 2) + hVar.f22241g;
    }
}
