package in.swiggy.android.commonsui.ui.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f32521a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f32522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f32523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f32524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RectF f32525f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f32526g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final PathMeasure f32527h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f32528i;

    public n(Context context) {
        float dimensionPixelSize = context.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_12dp);
        float dimensionPixelSize2 = context.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_1_5dp);
        int color = context.getColor(in.swiggy.android.dls.g.slate05);
        int color2 = context.getColor(in.swiggy.android.dls.g.brightBlue);
        context.getClass();
        this.f32521a = dimensionPixelSize;
        this.b = dimensionPixelSize2;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(color);
        this.f32522c = paint;
        Paint paint2 = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(dimensionPixelSize2);
        paint2.setColor(color2);
        this.f32523d = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(style);
        paint3.setStrokeWidth(dimensionPixelSize2);
        paint3.setColor(color2);
        this.f32524e = paint3;
        this.f32525f = new RectF();
        this.f32526g = new Path();
        this.f32527h = new PathMeasure();
    }

    public final void a(float f2) {
        float fC = r.c(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        float f3 = this.f32528i;
        if (f3 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || f3 >= 1.0f || fC >= f3) {
            this.f32528i = r.c(fC, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        Rect bounds = getBounds();
        bounds.getClass();
        RectF rectF = this.f32525f;
        rectF.set(bounds);
        float f2 = this.f32521a;
        Paint paint = this.f32522c;
        canvas.drawRoundRect(rectF, f2, f2, paint);
        canvas.drawRoundRect(rectF, f2, f2, paint);
        float f3 = this.f32528i;
        if (f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            float f4 = this.b * (f3 <= 0.5f ? f3 * 2.0f : 1.5f - f3);
            if (f4 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                return;
            }
            Paint paint2 = this.f32524e;
            paint2.setStrokeWidth(f4);
            float f5 = f4 / 2.0f;
            RectF rectF2 = new RectF(bounds.left + f5, bounds.top + f5, bounds.right - f5, bounds.bottom - f5);
            Path path = this.f32526g;
            path.reset();
            path.addRoundRect(rectF2, f2, f2, Path.Direction.CW);
            PathMeasure pathMeasure = this.f32527h;
            pathMeasure.setPath(path, false);
            float length = pathMeasure.getLength() * this.f32528i;
            Path path2 = new Path();
            pathMeasure.getSegment(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, length, path2, true);
            canvas.drawPath(path2, paint2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.f32522c.setAlpha(i2);
        this.f32523d.setAlpha(i2);
        this.f32524e.setAlpha(i2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f32522c.setColorFilter(colorFilter);
        this.f32523d.setColorFilter(colorFilter);
        this.f32524e.setColorFilter(colorFilter);
    }
}
