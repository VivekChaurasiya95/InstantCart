package in.swiggy.android.dls.filterchip.inline;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.animation.PathInterpolator;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f45109a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f45110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f45111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f45112e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f45113f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f45114g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RectF f45115h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f45116i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f45117j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ValueAnimator f45118k;

    public f(Context context) {
        context.getClass();
        this.f45109a = LazyKt.lazy(new in.swiggy.android.discovery.utils.cache.c(26));
        this.b = kotlin.jvm.internal.m.S(context, in.swiggy.android.dls.f.colorBackgroundQuaternary);
        this.f45110c = kotlin.jvm.internal.m.S(context, in.swiggy.android.dls.f.colorBorderTertiary);
        float dimensionPixelSize = context.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.dimen_1dp);
        this.f45111d = dimensionPixelSize;
        this.f45112e = context.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.dimen_8dp);
        Paint paint = new Paint(1);
        this.f45113f = paint;
        Paint paint2 = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.f45114g = paint2;
        this.f45115h = new RectF();
        Paint paint3 = new Paint(1);
        paint3.setColor(-1);
        paint3.setStyle(style);
        paint3.setStrokeWidth(context.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.dimen_1dp));
        this.f45116i = paint3;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        valueAnimatorOfFloat.setDuration(1000L);
        valueAnimatorOfFloat.addListener(new androidx.camera.view.n(this, 8));
        valueAnimatorOfFloat.addUpdateListener(new e(this, 2));
        this.f45118k = valueAnimatorOfFloat;
        paint.setColor(this.b);
        paint.setShadowLayer(10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, Color.parseColor("#1F000000"));
        paint2.setColor(this.f45110c);
        paint2.setStrokeWidth(dimensionPixelSize);
    }

    public final void a(int i2) {
        this.b = i2;
        this.f45113f.setColor(i2);
        invalidateSelf();
    }

    public final void b(int i2) {
        this.f45110c = i2;
        this.f45114g.setColor(i2);
        invalidateSelf();
    }

    public final void c(int i2, long j2) {
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject((ArgbEvaluator) this.f45109a.getF87262a(), Integer.valueOf(this.b), Integer.valueOf(i2));
        valueAnimatorOfObject.setDuration(j2);
        valueAnimatorOfObject.addUpdateListener(new e(this, 0));
        valueAnimatorOfObject.start();
    }

    public final void d(int i2, long j2) {
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject((ArgbEvaluator) this.f45109a.getF87262a(), Integer.valueOf(this.f45110c), Integer.valueOf(i2));
        PathInterpolator pathInterpolator = new PathInterpolator(0.4f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.2f, 1.0f);
        valueAnimatorOfObject.setDuration(j2);
        valueAnimatorOfObject.setInterpolator(pathInterpolator);
        valueAnimatorOfObject.addUpdateListener(new e(this, 1));
        valueAnimatorOfObject.start();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        Paint paint = this.f45113f;
        RectF rectF = this.f45115h;
        float f2 = this.f45112e;
        canvas.drawRoundRect(rectF, f2, f2, paint);
        canvas.drawRoundRect(rectF, f2, f2, this.f45114g);
        if (this.f45117j) {
            float f3 = f2 - (this.f45111d / 2.0f);
            canvas.drawRoundRect(rectF, f3, f3, this.f45116i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        rect.getClass();
        super.onBoundsChange(rect);
        float f2 = this.f45111d / 2.0f;
        this.f45115h.set(rect.left + f2 + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, rect.top + f2 + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (rect.right - f2) - in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (rect.bottom - f2) - in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.f45113f.setAlpha(i2);
        this.f45114g.setAlpha(i2);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f45113f.setColorFilter(colorFilter);
        this.f45114g.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
