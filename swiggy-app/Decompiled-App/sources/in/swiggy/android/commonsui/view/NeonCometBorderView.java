package in.swiggy.android.commonsui.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class NeonCometBorderView extends View {
    public static final int[] v = {Color.parseColor("#2450E8"), Color.parseColor("#D73DE7"), Color.parseColor("#EF5233")};
    public static final float[] w = {in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.5f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f32724a;
    public final Path b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Path f32725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PathMeasure f32726d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Path f32727e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Path f32728f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f32729g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f32730h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f32731i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Paint f32732j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f32733k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f32734l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f32735m;
    public float n;
    public final float o;
    public final float p;
    public final float q;
    public final int[] r;
    public final float[] s;
    public final ValueAnimator t;
    public final ValueAnimator u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NeonCometBorderView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        final int i3 = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, in.swiggy.android.commonapp.o.NeonCometBorderView, i2, 0);
        try {
            final int i4 = 1;
            boolean z = typedArrayObtainStyledAttributes.getBoolean(in.swiggy.android.commonapp.o.NeonCometBorderView_animateNeonComet, true);
            typedArrayObtainStyledAttributes.recycle();
            this.f32724a = z;
            this.b = new Path();
            this.f32725c = new Path();
            this.f32726d = new PathMeasure();
            this.f32727e = new Path();
            this.f32728f = new Path();
            Paint paint = new Paint(1);
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            Paint.Cap cap = Paint.Cap.ROUND;
            paint.setStrokeCap(cap);
            this.f32729g = paint;
            Paint paint2 = new Paint(1);
            paint2.setStyle(style);
            paint2.setStrokeCap(cap);
            this.f32730h = paint2;
            Paint paint3 = new Paint(1);
            paint3.setStyle(style);
            paint3.setStrokeCap(cap);
            paint3.setStrokeWidth(getResources().getDisplayMetrics().density * 2.5f);
            float f2 = getResources().getDisplayMetrics().density * 8.0f;
            BlurMaskFilter.Blur blur = BlurMaskFilter.Blur.NORMAL;
            paint3.setMaskFilter(new BlurMaskFilter(f2, blur));
            paint3.setAlpha(110);
            this.f32731i = paint3;
            Paint paint4 = new Paint(1);
            paint4.setStyle(style);
            paint4.setStrokeCap(cap);
            paint4.setStrokeWidth(getResources().getDisplayMetrics().density * 1.0f);
            this.f32732j = paint4;
            int color = Color.parseColor("#CC0050FF");
            int color2 = Color.parseColor("#330050FF");
            int color3 = Color.parseColor("#CCF332F9");
            int color4 = Color.parseColor("#CCFF5200");
            int color5 = Color.parseColor("#55FF5200");
            float f3 = getResources().getDisplayMetrics().density;
            float f4 = 1.0f * f3;
            this.o = f4;
            float f5 = 2.0f * f3;
            this.p = f5;
            this.q = 0.22f;
            this.r = new int[]{color2, color, color3, color4, color5};
            this.s = new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.42f, 0.74f, 0.9f, 1.0f};
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat.setDuration(2400L);
            valueAnimatorOfFloat.setRepeatCount(-1);
            valueAnimatorOfFloat.setRepeatMode(1);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: in.swiggy.android.commonsui.view.g
                public final /* synthetic */ NeonCometBorderView b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    int i5 = i3;
                    NeonCometBorderView neonCometBorderView = this.b;
                    switch (i5) {
                        case 0:
                            int[] iArr = NeonCometBorderView.v;
                            neonCometBorderView.f32734l = neonCometBorderView.f32733k * ((Float) com.appsflyer.internal.k.f(valueAnimator)).floatValue();
                            neonCometBorderView.invalidate();
                            break;
                        default:
                            int[] iArr2 = NeonCometBorderView.v;
                            neonCometBorderView.n = kotlin.ranges.r.c(((Float) com.appsflyer.internal.k.f(valueAnimator)).floatValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                            neonCometBorderView.d();
                            neonCometBorderView.invalidate();
                            break;
                    }
                }
            });
            this.t = valueAnimatorOfFloat;
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
            valueAnimatorOfFloat2.setDuration(800L);
            valueAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
            valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: in.swiggy.android.commonsui.view.g
                public final /* synthetic */ NeonCometBorderView b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    int i5 = i4;
                    NeonCometBorderView neonCometBorderView = this.b;
                    switch (i5) {
                        case 0:
                            int[] iArr = NeonCometBorderView.v;
                            neonCometBorderView.f32734l = neonCometBorderView.f32733k * ((Float) com.appsflyer.internal.k.f(valueAnimator)).floatValue();
                            neonCometBorderView.invalidate();
                            break;
                        default:
                            int[] iArr2 = NeonCometBorderView.v;
                            neonCometBorderView.n = kotlin.ranges.r.c(((Float) com.appsflyer.internal.k.f(valueAnimator)).floatValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                            neonCometBorderView.d();
                            neonCometBorderView.invalidate();
                            break;
                    }
                }
            });
            this.u = valueAnimatorOfFloat2;
            setLayerType(1, null);
            paint.setStrokeWidth(f5);
            paint.setMaskFilter(new BlurMaskFilter(f3 * 10.0f, blur));
            paint2.setStrokeWidth(f4);
            d();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final float a(float f2) {
        if (this.f32733k <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        while (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f2 += this.f32733k;
        }
        while (true) {
            float f3 = this.f32733k;
            if (f2 <= f3) {
                return f2;
            }
            f2 -= f3;
        }
    }

    public final void b(Canvas canvas, Path path, Float f2, Float f3, int[] iArr, float[] fArr, float[] fArr2) {
        if (path.isEmpty() || f2 == null || f3 == null || Intrinsics.d(f2, f3)) {
            return;
        }
        float fFloatValue = f2.floatValue();
        float fFloatValue2 = f3.floatValue();
        float fA = a(fFloatValue);
        float fA2 = a(fFloatValue2);
        PathMeasure pathMeasure = this.f32726d;
        pathMeasure.getPosTan(fA, fArr, null);
        pathMeasure.getPosTan(fA2, fArr2, null);
        LinearGradient linearGradient = new LinearGradient(fArr[0], fArr[1], fArr2[0], fArr2[1], iArr, this.s, Shader.TileMode.CLAMP);
        Paint paint = this.f32729g;
        paint.setShader(linearGradient);
        Paint paint2 = this.f32730h;
        paint2.setShader(linearGradient);
        canvas.drawPath(path, paint);
        canvas.drawPath(path, paint2);
    }

    public final void c() {
        ValueAnimator valueAnimator = this.u;
        boolean z = this.f32724a;
        ValueAnimator valueAnimator2 = this.t;
        if (!z) {
            valueAnimator2.cancel();
            valueAnimator.cancel();
            invalidate();
            return;
        }
        if (!valueAnimator2.isStarted() || !valueAnimator2.isRunning()) {
            valueAnimator2.start();
        }
        valueAnimator.cancel();
        this.n = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        d();
        invalidate();
        valueAnimator.start();
    }

    public final void d() {
        int iD = kotlin.ranges.r.d((int) (kotlin.ranges.r.c(this.n, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f) * 255.0f), 0, 255);
        this.f32729g.setAlpha(iD);
        this.f32730h.setAlpha(iD);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        c();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        this.t.cancel();
        this.u.cancel();
        this.n = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        d();
        invalidate();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Float fValueOf;
        Float fValueOf2;
        Float fValueOf3;
        Float fValueOf4;
        Float fValueOf5;
        Canvas canvas2 = canvas;
        canvas2.getClass();
        super.onDraw(canvas);
        if (this.f32733k <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return;
        }
        int iSave = canvas2.save();
        canvas2.clipPath(this.f32725c);
        if (!this.f32724a) {
            Paint paint = this.f32731i;
            Path path = this.b;
            canvas2.drawPath(path, paint);
            canvas2.drawPath(path, this.f32732j);
            canvas2.restoreToCount(iSave);
            return;
        }
        d();
        float f2 = this.f32733k * this.q;
        float fA = a(this.f32734l);
        float f3 = fA - f2;
        float[] fArr = new float[2];
        float[] fArr2 = new float[2];
        Path path2 = this.f32727e;
        path2.reset();
        Path path3 = this.f32728f;
        path3.reset();
        float f4 = this.f32733k;
        Float fValueOf6 = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        h hVar = null;
        if (f4 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && f3 != fA) {
            PathMeasure pathMeasure = this.f32726d;
            if (f3 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                float fC = kotlin.ranges.r.c(f3 + f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4);
                float fC2 = kotlin.ranges.r.c(fA, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, this.f32733k);
                if (fC2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || !pathMeasure.getSegment(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fC2, path2, true)) {
                    fValueOf2 = null;
                    fValueOf6 = null;
                } else {
                    fValueOf2 = Float.valueOf(fC2);
                }
                float f5 = this.f32733k;
                if (fC >= f5 || !pathMeasure.getSegment(fC, f5, path3, true)) {
                    fValueOf = null;
                    fValueOf3 = null;
                } else {
                    fValueOf = Float.valueOf(fC);
                    fValueOf3 = Float.valueOf(this.f32733k);
                }
            } else if (fA > f4) {
                float fC3 = kotlin.ranges.r.c(f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4);
                float f6 = this.f32733k;
                if (fC3 >= f6 || !pathMeasure.getSegment(fC3, f6, path2, true)) {
                    fValueOf4 = null;
                    fValueOf5 = null;
                } else {
                    fValueOf4 = Float.valueOf(fC3);
                    fValueOf5 = Float.valueOf(this.f32733k);
                }
                float f7 = this.f32733k;
                float f8 = fA - f7;
                if (f8 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    f8 = 0.0f;
                }
                if (f8 <= f7) {
                    f7 = f8;
                }
                if (f7 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || !pathMeasure.getSegment(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f7, path3, true)) {
                    fValueOf6 = fValueOf4;
                    fValueOf2 = fValueOf5;
                    fValueOf = null;
                    fValueOf3 = null;
                } else {
                    fValueOf3 = Float.valueOf(f7);
                    fValueOf6 = fValueOf4;
                    fValueOf = fValueOf6;
                    fValueOf2 = fValueOf5;
                }
            } else if (pathMeasure.getSegment(f3, fA, path2, true)) {
                fValueOf6 = Float.valueOf(f3);
                fValueOf2 = Float.valueOf(fA);
                fValueOf = null;
                fValueOf3 = null;
            } else {
                fValueOf = null;
                fValueOf2 = null;
                fValueOf3 = null;
                fValueOf6 = null;
            }
            if (fValueOf6 != null || fValueOf != null) {
                hVar = new h(fValueOf6, fValueOf2, fValueOf, fValueOf3);
            }
        }
        if (hVar != null) {
            Float f9 = hVar.f32837c;
            Float f10 = hVar.f32838d;
            int[] iArr = this.r;
            b(canvas2, path3, f9, f10, iArr, fArr, fArr2);
            canvas2 = canvas;
            b(canvas2, path2, hVar.f32836a, hVar.b, iArr, fArr, fArr2);
        }
        canvas2.restoreToCount(iSave);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        float dimension;
        super.onSizeChanged(i2, i3, i4, i5);
        Path path = this.b;
        path.reset();
        Path path2 = this.f32725c;
        path2.reset();
        try {
            dimension = getResources().getDimension(in.swiggy.android.foodcommons.c.search_query_border_radius);
        } catch (Exception unused) {
            dimension = 0.0f;
        }
        float f2 = i2;
        float f3 = i3;
        RectF rectF = new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, f3);
        Path.Direction direction = Path.Direction.CW;
        path2.addRoundRect(rectF, dimension, dimension, direction);
        Paint paint = this.f32732j;
        Paint paint2 = this.f32731i;
        boolean z = this.f32724a;
        float fMax = (z ? Math.max(this.p, this.o) : Math.max(paint2.getStrokeWidth(), paint.getStrokeWidth())) / 2.0f;
        this.f32735m = Math.max(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, dimension - fMax);
        RectF rectF2 = new RectF(fMax, fMax, f2 - fMax, f3 - fMax);
        float f4 = this.f32735m;
        path.addRoundRect(rectF2, f4, f4, direction);
        PathMeasure pathMeasure = this.f32726d;
        pathMeasure.setPath(path, false);
        this.f32733k = pathMeasure.getLength();
        if (z || i2 <= 0) {
            return;
        }
        LinearGradient linearGradient = new LinearGradient(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, v, w, Shader.TileMode.CLAMP);
        paint2.setShader(linearGradient);
        paint.setShader(linearGradient);
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i2) {
        view.getClass();
        super.onVisibilityChanged(view, i2);
        if (i2 == 0) {
            c();
            return;
        }
        this.t.cancel();
        this.u.cancel();
        this.n = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        d();
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NeonCometBorderView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NeonCometBorderView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ NeonCometBorderView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
