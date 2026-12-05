package in.swiggy.android.food.pmm;

import android.animation.ValueAnimator;
import android.content.Context;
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
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
public final class AiSearchPmmNeonBorderView extends View {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f50998l = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RectF f50999a;
    public final Path b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Path f51000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PathMeasure f51001d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f51002e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f51003f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f51004g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f51005h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ValueAnimator f51006i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Paint f51007j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Paint f51008k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiSearchPmmNeonBorderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        float f2 = getResources().getDisplayMetrics().density;
        this.f50999a = new RectF();
        this.b = new Path();
        this.f51000c = new Path();
        this.f51001d = new PathMeasure();
        this.f51003f = getResources().getDimension(in.swiggy.android.food.c.ai_search_pmm_neon_inset);
        this.f51004g = 12.0f * f2;
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(2.5f * f2);
        paint.setAlpha(110);
        paint.setMaskFilter(new BlurMaskFilter(8.0f * f2, BlurMaskFilter.Blur.NORMAL));
        this.f51007j = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setStrokeWidth(f2 * 2.0f);
        this.f51008k = paint2;
        setLayerType(1, null);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.f51006i;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f51006i = null;
        this.f51005h = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        float f2 = this.f51005h;
        Paint paint = this.f51008k;
        Paint paint2 = this.f51007j;
        if (f2 >= 1.0f) {
            RectF rectF = this.f50999a;
            float f3 = this.f51004g;
            canvas.drawRoundRect(rectF, f3, f3, paint2);
            canvas.drawRoundRect(rectF, f3, f3, paint);
            return;
        }
        if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return;
        }
        Path path = this.f51000c;
        path.reset();
        this.f51001d.getSegment(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, this.f51002e * this.f51005h, path, true);
        canvas.drawPath(path, paint2);
        canvas.drawPath(path, paint);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        float f2 = this.f51003f;
        RectF rectF = this.f50999a;
        rectF.set(f2, f2, i2 - f2, i3 - f2);
        Path path = this.b;
        path.reset();
        float f3 = rectF.left;
        float f4 = rectF.top;
        float f5 = rectF.right;
        float f6 = rectF.bottom;
        float f7 = this.f51004g;
        float f8 = f4 + f7;
        path.moveTo(f3, f8);
        float f9 = 2.0f * f7;
        float f10 = f3 + f9;
        float f11 = f4 + f9;
        path.arcTo(new RectF(f3, f4, f10, f11), 180.0f, 90.0f, false);
        path.lineTo(f5 - f7, f4);
        float f12 = f5 - f9;
        path.arcTo(new RectF(f12, f4, f5, f11), 270.0f, 90.0f, false);
        path.lineTo(f5, f6 - f7);
        float f13 = f6 - f9;
        path.arcTo(new RectF(f12, f13, f5, f6), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 90.0f, false);
        path.lineTo(f7 + f3, f6);
        path.arcTo(new RectF(f3, f13, f10, f6), 90.0f, 90.0f, false);
        path.lineTo(f3, f8);
        PathMeasure pathMeasure = this.f51001d;
        pathMeasure.setPath(path, false);
        this.f51002e = pathMeasure.getLength();
        LinearGradient linearGradient = new LinearGradient(rectF.left, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, rectF.right, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new int[]{Color.parseColor("#2450E8"), Color.parseColor("#D73DE7"), Color.parseColor("#EF5233")}, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
        this.f51007j.setShader(linearGradient);
        this.f51008k.setShader(linearGradient);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AiSearchPmmNeonBorderView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ AiSearchPmmNeonBorderView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
