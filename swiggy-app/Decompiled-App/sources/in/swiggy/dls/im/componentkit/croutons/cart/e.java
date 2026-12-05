package in.swiggy.dls.im.componentkit.croutons.cart;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f83500a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f83501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f83502d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f83503e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f83504f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f83505g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f83506h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f83507i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Paint f83508j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Paint f83509k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Paint f83510l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f83511m;
    public final float n;
    public final float o;
    public final float p;
    public final RectF q;
    public final Lazy r;
    public LinearGradient s;
    public float t;
    public float u;
    public ValueAnimator v;
    public int w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context) {
        super(context, null, 0);
        context.getClass();
        this.b = 10000;
        this.f83501c = -1;
        this.f83502d = -1;
        this.f83503e = -1;
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.f83506h = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        this.f83507i = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(style);
        this.f83508j = paint3;
        Paint paint4 = new Paint(1);
        paint4.setStyle(style);
        this.f83509k = paint4;
        Paint paint5 = new Paint(1);
        paint5.setStyle(style);
        this.f83510l = paint5;
        this.f83511m = getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp);
        this.n = getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_15dp);
        this.o = getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_3dp);
        this.p = getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_40dp);
        this.q = new RectF();
        this.r = LazyKt.lazy(new in.swiggy.dls.componentkit.restaurantlist.datamodels.o(context, 4));
    }

    private final Drawable getMarkerDrawable() {
        return (Drawable) this.r.getF87262a();
    }

    public final void a() {
        ValueAnimator valueAnimator = this.v;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.v = null;
        this.u = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.w = 0;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint;
        float f2;
        canvas.getClass();
        super.onDraw(canvas);
        if (getWidth() == 0 || getHeight() == 0) {
            return;
        }
        int i2 = this.b;
        float f3 = i2 > 0 ? this.f83500a / i2 : 0.0f;
        float width = getWidth() * f3;
        float height = getHeight();
        float f4 = this.o;
        float f5 = 2.0f;
        float f6 = (height - f4) / 2.0f;
        float f7 = f6 + f4;
        float width2 = getWidth();
        RectF rectF = this.q;
        rectF.set(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f6, width2, f7);
        Paint paint2 = this.f83506h;
        float f8 = this.f83511m;
        canvas.drawRoundRect(rectF, f8, f8, paint2);
        if (this.f83505g || f3 >= 1.0f) {
            f5 = 2.0f;
            canvas.drawRoundRect(rectF, f8, f8, this.f83508j);
        } else if (width > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            LinearGradient linearGradient = this.s;
            Paint paint3 = this.f83507i;
            if (linearGradient == null || this.t != width) {
                paint = paint3;
                f2 = f8;
                LinearGradient linearGradient2 = new LinearGradient(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, width, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, this.f83501c, this.f83502d, Shader.TileMode.CLAMP);
                this.s = linearGradient2;
                paint.setShader(linearGradient2);
                this.t = width;
            } else {
                f2 = f8;
                paint = paint3;
            }
            rectF.set(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f6, width, f7);
            float f9 = f2;
            canvas.drawRoundRect(rectF, f9, f9, paint);
            if (this.v != null) {
                float f10 = this.u;
                if (f10 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && width > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    float f11 = this.p;
                    float f12 = ((width + f11) * f10) + (-f11);
                    float f13 = f12 + f11;
                    if (f13 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && f12 <= width) {
                        float f14 = f12 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0.0f : f12;
                        float f15 = f13 > width ? width : f13;
                        if (f15 > f14) {
                            int iArgb = Color.argb(0, 255, 255, 255);
                            Shader linearGradient3 = new LinearGradient(f12, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f13, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new int[]{iArgb, -1, iArgb}, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
                            Paint paint4 = this.f83510l;
                            paint4.setShader(linearGradient3);
                            paint4.setAlpha(180);
                            rectF.set(f14, f6, f15, f7);
                            canvas.drawRoundRect(rectF, f9, f9, paint4);
                            paint4.setAlpha(255);
                        }
                    }
                }
            }
        } else {
            f5 = 2.0f;
        }
        if (!this.f83504f || this.f83505g || f3 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || f3 >= 1.0f) {
            return;
        }
        float height2 = getHeight() / f5;
        Drawable markerDrawable = getMarkerDrawable();
        float f16 = this.n;
        if (markerDrawable == null) {
            canvas.drawCircle(width, height2, f16 / f5, this.f83509k);
            return;
        }
        float f17 = f16 / f5;
        markerDrawable.setBounds((int) (width - f17), (int) (height2 - f17), (int) (width + f17), (int) (f17 + height2));
        markerDrawable.draw(canvas);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.s = null;
        this.t = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public final void setCompleted(boolean z) {
        this.f83505g = z;
        invalidate();
    }

    public final void setProgressValue(float f2) {
        this.f83500a = (int) (kotlin.ranges.r.c(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f) * this.b);
        invalidate();
    }

    public final void setShimmerEnabled(boolean z) {
        if (!z) {
            a();
            return;
        }
        if (this.v != null) {
            this.w = 0;
            return;
        }
        a();
        this.w = 0;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        valueAnimatorOfFloat.setDuration(1500L);
        valueAnimatorOfFloat.addUpdateListener(new in.swiggy.android.widget.instamart.item.component.carousel.b(this, 12));
        valueAnimatorOfFloat.addListener(new in.swiggy.android.clusterwidget.b(19, this, valueAnimatorOfFloat));
        this.v = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
    }

    public final void setShowMarker(boolean z) {
        this.f83504f = z;
        invalidate();
    }
}
