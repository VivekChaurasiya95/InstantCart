package in.swiggy.android.commonsui.ui.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.view.animation.PathInterpolator;
import androidx.compose.foundation.pager.h0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f32474a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f32475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f32476d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f32477e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RectF f32478f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f32479g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final PathMeasure f32480h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f32481i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Handler f32482j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ValueAnimator f32483k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ValueAnimator f32484l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f32485m;
    public boolean n;
    public a o;
    public h0 p;
    public final int[] q;
    public final float[] r;

    public d(Context context) {
        float dimensionPixelSize = context.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_12dp);
        float dimensionPixelSize2 = context.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_1_5dp);
        int color = context.getColor(in.swiggy.android.dls.g.slate05);
        context.getClass();
        this.f32474a = dimensionPixelSize;
        this.b = dimensionPixelSize2;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(color);
        this.f32475c = paint;
        Paint paint2 = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(dimensionPixelSize2);
        paint2.setColor(color);
        this.f32476d = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(style);
        paint3.setStrokeWidth(dimensionPixelSize2);
        paint3.setAntiAlias(true);
        this.f32477e = paint3;
        this.f32478f = new RectF();
        this.f32479g = new Path();
        this.f32480h = new PathMeasure();
        this.f32482j = new Handler(Looper.getMainLooper());
        this.q = new int[]{Color.parseColor("#0050FF"), Color.parseColor("#F332F9"), Color.parseColor("#FF5200")};
        this.r = new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.5f, 1.0f};
    }

    public final void a() {
        ValueAnimator valueAnimator = this.f32483k;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            ValueAnimator valueAnimator2 = this.f32484l;
            if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                a aVar = this.o;
                if (aVar != null) {
                    this.f32482j.removeCallbacks(aVar);
                    this.o = null;
                }
                this.f32485m = false;
                this.n = false;
                this.f32483k = null;
                this.f32484l = null;
                h0 h0Var = this.p;
                if (h0Var != null) {
                    this.p = null;
                    h0Var.invoke();
                }
            }
        }
    }

    public final void b() {
        boolean zE = Intrinsics.e(Looper.myLooper(), Looper.getMainLooper());
        Handler handler = this.f32482j;
        if (!zE) {
            handler.post(new a(this, 0));
            return;
        }
        if (this.f32485m) {
            return;
        }
        this.f32485m = true;
        this.n = false;
        a aVar = this.o;
        if (aVar != null) {
            handler.removeCallbacks(aVar);
            this.o = null;
        }
        this.f32477e.setAlpha(255);
        e(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        c();
    }

    public final void c() {
        if (!this.f32485m || this.n) {
            a();
            return;
        }
        ValueAnimator valueAnimator = this.f32483k;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        valueAnimatorOfFloat.setDuration(1500L);
        valueAnimatorOfFloat.setInterpolator(new PathInterpolator(0.16f, 1.0f, 0.3f, 1.0f));
        valueAnimatorOfFloat.addUpdateListener(new b(this, 0));
        valueAnimatorOfFloat.addListener(new c(this, 1));
        valueAnimatorOfFloat.start();
        this.f32483k = valueAnimatorOfFloat;
    }

    public final void d(h0 h0Var) {
        ValueAnimator valueAnimator;
        boolean zE = Intrinsics.e(Looper.myLooper(), Looper.getMainLooper());
        Handler handler = this.f32482j;
        if (!zE) {
            handler.post(new in.swiggy.android.commonsui.bindingadapters.b(3, this, h0Var));
            return;
        }
        this.p = h0Var;
        if (!this.f32485m) {
            a aVar = this.o;
            if (aVar != null) {
                handler.removeCallbacks(aVar);
                this.o = null;
            }
            h0 h0Var2 = this.p;
            if (h0Var2 != null) {
                this.p = null;
                h0Var2.invoke();
                return;
            }
            return;
        }
        boolean z = true;
        this.n = true;
        ValueAnimator valueAnimator2 = this.f32483k;
        if ((valueAnimator2 == null || !valueAnimator2.isRunning()) && ((valueAnimator = this.f32484l) == null || !valueAnimator.isRunning())) {
            z = false;
        }
        a aVar2 = this.o;
        if (aVar2 != null) {
            handler.removeCallbacks(aVar2);
            this.o = null;
        }
        if (z) {
            return;
        }
        a();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        Rect bounds = getBounds();
        bounds.getClass();
        RectF rectF = this.f32478f;
        rectF.set(bounds);
        float f2 = this.f32474a;
        Paint paint = this.f32475c;
        canvas.drawRoundRect(rectF, f2, f2, paint);
        canvas.drawRoundRect(rectF, f2, f2, paint);
        float f3 = this.f32481i;
        if (f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            float f4 = this.b * (f3 <= 0.5f ? f3 * 2.0f : 1.5f - f3);
            if (f4 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                return;
            }
            Paint paint2 = this.f32477e;
            paint2.setStrokeWidth(f4);
            float f5 = f4 / 2.0f;
            RectF rectF2 = new RectF(bounds.left + f5, bounds.top + f5, bounds.right - f5, bounds.bottom - f5);
            Path path = this.f32479g;
            path.reset();
            path.addRoundRect(rectF2, f2, f2, Path.Direction.CW);
            PathMeasure pathMeasure = this.f32480h;
            pathMeasure.setPath(path, false);
            float length = pathMeasure.getLength() * this.f32481i;
            Path path2 = new Path();
            pathMeasure.getSegment(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, length, path2, true);
            paint2.setShader(new LinearGradient(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, length, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, this.q, this.r, Shader.TileMode.CLAMP));
            canvas.drawPath(path2, paint2);
        }
    }

    public final void e(float f2) {
        this.f32481i = r.c(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.f32475c.setAlpha(i2);
        this.f32476d.setAlpha(i2);
        this.f32477e.setAlpha(i2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f32475c.setColorFilter(colorFilter);
        this.f32476d.setColorFilter(colorFilter);
        this.f32477e.setColorFilter(colorFilter);
    }
}
