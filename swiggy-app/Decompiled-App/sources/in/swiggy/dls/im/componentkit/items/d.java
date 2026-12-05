package in.swiggy.dls.im.componentkit.items;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import in.swiggy.dls.im.componentkit.utils.Corner;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f83790a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f83791c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f83792d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f83793e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Path f83794f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f83795g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RectF f83796h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f83797i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f83798j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f83799k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f83800l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f83801m;
    public final float n;
    public final float o;
    public final Paint p;
    public final Paint q;
    public final RectF r;

    public d(float f2, float f3, Set set) {
        set.getClass();
        this.f83790a = f2;
        this.b = f3;
        this.f83791c = set;
        this.f83792d = -65281;
        this.f83793e = -1;
        this.f83794f = new Path();
        this.f83795g = new Path();
        this.f83796h = new RectF();
        this.f83797i = (float) Math.sqrt(3.0d);
        float fHypot = (float) Math.hypot(3.0d, -6.694999694824219d);
        this.f83798j = fHypot;
        this.f83799k = 62.5f;
        this.f83800l = 12.6445f;
        float f4 = 3.0f / fHypot;
        this.f83801m = f4;
        this.n = (-6.6949997f) / fHypot;
        this.o = -f4;
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.p = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        this.q = paint2;
        this.r = new RectF();
        paint2.setColor(this.f83792d);
        paint.setColor(this.f83793e);
    }

    public final Pair a(float f2, float f3, float f4) {
        float f5 = f2 - this.f83799k;
        float f6 = f3 - this.f83800l;
        float f7 = f4 / this.f83798j;
        float f8 = this.f83801m * f5;
        float f9 = this.n;
        return new Pair(Float.valueOf(((f6 * f9) + f8) * f7), Float.valueOf(((f6 * this.o) + (f5 * f9)) * f7));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        canvas.drawPath(this.f83794f, this.q);
        Set<Corner> set = this.f83791c;
        if (set.isEmpty()) {
            return;
        }
        float f2 = this.b;
        if ((f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0.0f : f2) <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return;
        }
        RectF rectF = this.r;
        float f3 = rectF.left;
        float f4 = rectF.top;
        float f5 = rectF.right;
        float f6 = rectF.bottom;
        float f7 = f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0.0f : f2;
        if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f2 = 0.0f;
        }
        float f8 = f2 * this.f83797i;
        double d2 = f8;
        double d3 = f7;
        double d4 = -d3;
        float degrees = ((float) Math.toDegrees(Math.atan2(d2, d4))) - in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float degrees2 = ((float) Math.toDegrees(Math.atan2(-d2, d4))) - in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float degrees3 = ((float) Math.toDegrees(Math.atan2(d2, d3))) - in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float degrees4 = ((float) Math.toDegrees(Math.atan2(d2, d4))) - in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        for (Corner corner : set) {
            int iSave = canvas.save();
            try {
                int i2 = c.f83767a[corner.ordinal()];
                if (i2 == 1) {
                    canvas.translate(f3, f4);
                    canvas.translate(f7 * 0.5f, f8 * 0.5f);
                    canvas.rotate(degrees4);
                    canvas.translate(-0.0f, -0.0f);
                } else if (i2 == 2) {
                    canvas.translate(f5 - f7, f4);
                    canvas.translate(f7 * 0.5f, f8 * 0.5f);
                    canvas.rotate(degrees3);
                    canvas.translate(-0.0f, -0.0f);
                } else if (i2 == 3) {
                    canvas.translate(f5 - f7, f6 - f8);
                    canvas.translate(f7 * 0.5f, f8 * 0.5f);
                    canvas.rotate(degrees);
                    canvas.translate(-0.0f, -0.0f);
                } else {
                    if (i2 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    canvas.translate(f3, f6 - f8);
                    canvas.translate(f7 * 0.5f, f8 * 0.5f);
                    canvas.rotate(degrees2);
                    canvas.translate(-0.0f, -0.0f);
                }
                canvas.drawPath(this.f83795g, this.p);
                canvas.restoreToCount(iSave);
            } catch (Throwable th) {
                canvas.restoreToCount(iSave);
                throw th;
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return (this.q.getAlpha() >= 255 && Color.alpha(this.f83792d) >= 255 && Color.alpha(this.f83793e) >= 255) ? -1 : -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        rect.getClass();
        super.onBoundsChange(rect);
        RectF rectF = this.r;
        rectF.set(rect);
        Path path = this.f83794f;
        path.reset();
        float f2 = rectF.left;
        float f3 = rectF.top;
        float f4 = rectF.right;
        float f5 = rectF.bottom;
        float f6 = this.f83790a;
        if (f6 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f6 = 0.0f;
        }
        float f7 = this.b;
        float f8 = f7 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0.0f : f7;
        float f9 = f7 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0.0f : f7;
        float f10 = this.f83797i;
        float f11 = f9 * f10;
        if (f6 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || f8 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            Corner corner = Corner.TOP_LEFT;
            Set set = this.f83791c;
            boolean zContains = set.contains(corner);
            boolean zContains2 = set.contains(Corner.TOP_RIGHT);
            boolean zContains3 = set.contains(Corner.BOTTOM_RIGHT);
            boolean zContains4 = set.contains(Corner.BOTTOM_LEFT);
            path.moveTo(zContains ? f2 + f8 : f2 + f6, f3);
            path.lineTo(zContains2 ? f4 - f8 : f4 - f6, f3);
            if (zContains2) {
                path.lineTo(f4, f3 + f11);
            } else {
                float f12 = 2.0f * f6;
                path.arcTo(new RectF(f4 - f12, f3, f4, f3 + f12), 270.0f, 90.0f);
            }
            path.lineTo(f4, zContains3 ? f5 - f11 : f5 - f6);
            if (zContains3) {
                path.lineTo(f4 - f8, f5);
            } else {
                float f13 = 2.0f * f6;
                path.arcTo(new RectF(f4 - f13, f5 - f13, f4, f5), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 90.0f);
            }
            path.lineTo(zContains4 ? f2 + f8 : f2 + f6, f5);
            if (zContains4) {
                path.lineTo(f2, f5 - f11);
            } else {
                float f14 = 2.0f * f6;
                path.arcTo(new RectF(f2, f5 - f14, f14 + f2, f5), 90.0f, 90.0f);
            }
            path.lineTo(f2, zContains != 0 ? f11 + f3 : f3 + f6);
            if (zContains) {
                path.lineTo(f2 + f8, f3);
            } else {
                float f15 = 2.0f * f6;
                path.arcTo(new RectF(f2, f3, f2 + f15, f15 + f3), 180.0f, 90.0f);
            }
            path.close();
        } else {
            path.addRect(rectF, Path.Direction.CW);
        }
        Path path2 = this.f83795g;
        path2.reset();
        float f16 = f7 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0.0f : f7;
        if (f7 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f7 = 0.0f;
        }
        float f17 = f7 * f10;
        RectF rectF2 = this.f83796h;
        if (f16 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            rectF2.setEmpty();
            return;
        }
        float fHypot = (float) Math.hypot(f16, f17);
        Pair pairA = a(60.24f, 12.184f, fHypot);
        float fFloatValue = ((Number) pairA.f87263a).floatValue();
        float fFloatValue2 = ((Number) pairA.b).floatValue();
        Pair pairA2 = a(61.0f, 15.992f, fHypot);
        float fFloatValue3 = ((Number) pairA2.f87263a).floatValue();
        float fFloatValue4 = ((Number) pairA2.b).floatValue();
        Pair pairA3 = a(64.0f, 9.297f, fHypot);
        float fFloatValue5 = ((Number) pairA3.f87263a).floatValue();
        float fFloatValue6 = ((Number) pairA3.b).floatValue();
        Pair pairA4 = a(61.128f, 10.509f, fHypot);
        float fFloatValue7 = ((Number) pairA4.f87263a).floatValue();
        float fFloatValue8 = ((Number) pairA4.b).floatValue();
        Pair pairA5 = a(60.471f, 10.786f, fHypot);
        float fFloatValue9 = ((Number) pairA5.f87263a).floatValue();
        float fFloatValue10 = ((Number) pairA5.b).floatValue();
        Pair pairA6 = a(60.1f, 11.486f, fHypot);
        float fFloatValue11 = ((Number) pairA6.f87263a).floatValue();
        float fFloatValue12 = ((Number) pairA6.b).floatValue();
        path2.moveTo(fFloatValue, fFloatValue2);
        path2.lineTo(fFloatValue3, fFloatValue4);
        path2.lineTo(fFloatValue5, fFloatValue6);
        path2.lineTo(fFloatValue7, fFloatValue8);
        path2.cubicTo(fFloatValue9, fFloatValue10, fFloatValue11, fFloatValue12, fFloatValue, fFloatValue2);
        path2.close();
        path2.computeBounds(rectF2, true);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.q.setAlpha(i2);
        this.p.setAlpha(i2);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.q.setColorFilter(colorFilter);
        this.p.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
