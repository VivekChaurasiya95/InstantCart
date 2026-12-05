package androidx.swiperefreshlayout.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes.dex */
public final class e extends Drawable implements Animatable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final LinearInterpolator f12040g = new LinearInterpolator();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final androidx.interpolator.view.animation.b f12041h = new androidx.interpolator.view.animation.b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f12042i = {-16777216};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f12043a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Resources f12044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ValueAnimator f12045d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f12046e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12047f;

    public e(Context context) {
        context.getClass();
        this.f12044c = context.getResources();
        d dVar = new d();
        this.f12043a = dVar;
        dVar.f12035i = f12042i;
        dVar.a(0);
        dVar.f12034h = 2.5f;
        dVar.b.setStrokeWidth(2.5f);
        invalidateSelf();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new b(this, dVar));
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(f12040g);
        valueAnimatorOfFloat.addListener(new c(this, dVar));
        this.f12045d = valueAnimatorOfFloat;
    }

    public static void d(float f2, d dVar) {
        if (f2 <= 0.75f) {
            dVar.u = dVar.f12035i[dVar.f12036j];
            return;
        }
        float f3 = (f2 - 0.75f) / 0.25f;
        int[] iArr = dVar.f12035i;
        int i2 = dVar.f12036j;
        int i3 = iArr[i2];
        int i4 = iArr[(i2 + 1) % iArr.length];
        int i5 = (i3 >> 24) & 255;
        int i6 = (i3 >> 16) & 255;
        int i7 = (i3 >> 8) & 255;
        int i8 = i3 & 255;
        dVar.u = ((i5 + ((int) ((((i4 >> 24) & 255) - i5) * f3))) << 24) | ((i6 + ((int) ((((i4 >> 16) & 255) - i6) * f3))) << 16) | ((i7 + ((int) ((((i4 >> 8) & 255) - i7) * f3))) << 8) | (i8 + ((int) (f3 * ((i4 & 255) - i8))));
    }

    public final void a(float f2, d dVar, boolean z) {
        float interpolation;
        if (this.f12047f) {
            d(f2, dVar);
            float fFloor = (float) (Math.floor(dVar.f12039m / 0.8f) + 1.0d);
            float f3 = dVar.f12037k;
            float f4 = dVar.f12038l;
            dVar.f12031e = (((f4 - 0.01f) - f3) * f2) + f3;
            dVar.f12032f = f4;
            float f5 = dVar.f12039m;
            dVar.f12033g = a1.a(fFloor, f5, f2, f5);
            return;
        }
        if (f2 != 1.0f || z) {
            float f6 = dVar.f12039m;
            float interpolation2 = dVar.f12037k;
            androidx.interpolator.view.animation.b bVar = f12041h;
            if (f2 < 0.5f) {
                interpolation = (bVar.getInterpolation(f2 / 0.5f) * 0.79f) + 0.01f + interpolation2;
            } else {
                float f7 = interpolation2 + 0.79f;
                interpolation2 = f7 - (((1.0f - bVar.getInterpolation((f2 - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                interpolation = f7;
            }
            float f8 = (0.20999998f * f2) + f6;
            float f9 = (f2 + this.f12046e) * 216.0f;
            dVar.f12031e = interpolation2;
            dVar.f12032f = interpolation;
            dVar.f12033g = f8;
            this.b = f9;
        }
    }

    public final void b(float f2, float f3, float f4, float f5) {
        float f6 = this.f12044c.getDisplayMetrics().density;
        float f7 = f3 * f6;
        d dVar = this.f12043a;
        dVar.f12034h = f7;
        dVar.b.setStrokeWidth(f7);
        dVar.q = f2 * f6;
        dVar.a(0);
        dVar.r = (int) (f4 * f6);
        dVar.s = (int) (f5 * f6);
    }

    public final void c(int i2) {
        if (i2 == 0) {
            b(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            b(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.b, bounds.exactCenterX(), bounds.exactCenterY());
        d dVar = this.f12043a;
        Paint paint = dVar.b;
        RectF rectF = dVar.f12028a;
        float f2 = dVar.q;
        float fMin = (dVar.f12034h / 2.0f) + f2;
        if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            fMin = (Math.min(bounds.width(), bounds.height()) / 2.0f) - Math.max((dVar.r * dVar.p) / 2.0f, dVar.f12034h / 2.0f);
        }
        rectF.set(bounds.centerX() - fMin, bounds.centerY() - fMin, bounds.centerX() + fMin, bounds.centerY() + fMin);
        float f3 = dVar.f12031e;
        float f4 = dVar.f12033g;
        float f5 = (f3 + f4) * 360.0f;
        float f6 = ((dVar.f12032f + f4) * 360.0f) - f5;
        paint.setColor(dVar.u);
        paint.setAlpha(dVar.t);
        float f7 = dVar.f12034h / 2.0f;
        rectF.inset(f7, f7);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, dVar.f12030d);
        float f8 = -f7;
        rectF.inset(f8, f8);
        canvas.drawArc(rectF, f5, f6, false, paint);
        Paint paint2 = dVar.f12029c;
        if (dVar.n) {
            Path path = dVar.o;
            if (path == null) {
                Path path2 = new Path();
                dVar.o = path2;
                path2.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.reset();
            }
            float fMin2 = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float f9 = (dVar.r * dVar.p) / 2.0f;
            dVar.o.moveTo(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            dVar.o.lineTo(dVar.r * dVar.p, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            Path path3 = dVar.o;
            float f10 = dVar.r;
            float f11 = dVar.p;
            path3.lineTo((f10 * f11) / 2.0f, dVar.s * f11);
            dVar.o.offset((rectF.centerX() + fMin2) - f9, (dVar.f12034h / 2.0f) + rectF.centerY());
            dVar.o.close();
            paint2.setColor(dVar.u);
            paint2.setAlpha(dVar.t);
            canvas.save();
            canvas.rotate(f5 + f6, rectF.centerX(), rectF.centerY());
            canvas.drawPath(dVar.o, paint2);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f12043a.t;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f12045d.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.f12043a.t = i2;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f12043a.b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        ValueAnimator valueAnimator = this.f12045d;
        valueAnimator.cancel();
        d dVar = this.f12043a;
        float f2 = dVar.f12031e;
        dVar.f12037k = f2;
        float f3 = dVar.f12032f;
        dVar.f12038l = f3;
        dVar.f12039m = dVar.f12033g;
        if (f3 != f2) {
            this.f12047f = true;
            valueAnimator.setDuration(666L);
            valueAnimator.start();
            return;
        }
        dVar.a(0);
        dVar.f12037k = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        dVar.f12038l = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        dVar.f12039m = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        dVar.f12031e = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        dVar.f12032f = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        dVar.f12033g = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        valueAnimator.setDuration(1332L);
        valueAnimator.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f12045d.cancel();
        this.b = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        d dVar = this.f12043a;
        if (dVar.n) {
            dVar.n = false;
        }
        dVar.a(0);
        dVar.f12037k = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        dVar.f12038l = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        dVar.f12039m = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        dVar.f12031e = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        dVar.f12032f = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        dVar.f12033g = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        invalidateSelf();
    }
}
