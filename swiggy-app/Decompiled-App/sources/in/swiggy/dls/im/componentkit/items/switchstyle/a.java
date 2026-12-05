package in.swiggy.dls.im.componentkit.items.switchstyle;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f84024a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f84025c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f84026d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f84027e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f84028f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f84029g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Path f84030h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Rect f84031i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f84032j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f84033k;

    public a(float f2, float f3, int i2) {
        this.f84024a = f2;
        this.b = i2;
        this.f84025c = f3;
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setColor(-1643010);
        this.f84026d = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        this.f84027e = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setColor(this.b);
        paint3.setStrokeWidth(this.f84025c);
        paint3.setStrokeJoin(Paint.Join.ROUND);
        this.f84028f = paint3;
        this.f84029g = new Path();
        this.f84030h = new Path();
        this.f84031i = new Rect();
        this.f84033k = 255;
    }

    public final void a(Path path, Rect rect, float f2) {
        float f3 = rect.left + f2;
        float f4 = rect.top + f2;
        float f5 = rect.right - f2;
        float f6 = rect.bottom - f2;
        float f7 = f6 - f4;
        if (f7 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f7 = 0.0f;
        }
        float f8 = f5 - f3;
        if (f8 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f8 = 0.0f;
        }
        if (f7 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || f8 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return;
        }
        float f9 = f7 / 19.0f;
        float fMin = Math.min(this.f84024a * 8.5f, f8);
        float f10 = fMin / 8.5159f;
        float f11 = f5 - fMin;
        float fMin2 = Math.min(this.f84024a * 3.0f, f7 / 2.0f);
        float f12 = fMin2 * 0.5522848f;
        float f13 = f4 + fMin2;
        path.moveTo(f3, f13);
        float f14 = f3 + fMin2;
        float f15 = f14 - f12;
        path.cubicTo(f3, f13 - f12, f15, f4, f14, f4);
        path.lineTo(f11, f4);
        float f16 = (0.9532f * f10) + f11;
        float f17 = (1.8497f * f10) + f11;
        float f18 = (2.4151f * f10) + f11;
        path.cubicTo(f16, f4, f17, (0.453005f * f9) + f4, f18, (1.2204f * f9) + f4);
        float f19 = f5 - (1.3113f * f10);
        path.lineTo(f19, (7.7204f * f9) + f4);
        float f20 = f5 - (f10 * 0.5315f);
        path.cubicTo(f20, (8.77867f * f9) + f4, f20, (10.2213f * f9) + f4, f19, (11.2796f * f9) + f4);
        path.lineTo(f18, (17.7796f * f9) + f4);
        path.cubicTo(f17, (f9 * 18.547f) + f4, f16, f6, f11, f6);
        path.lineTo(f14, f6);
        float f21 = f6 - fMin2;
        path.cubicTo(f15, f6, f3, f21 + f12, f3, f21);
        path.close();
    }

    public final void b(Rect rect) {
        Path path = this.f84029g;
        path.reset();
        Path path2 = this.f84030h;
        path2.reset();
        boolean zIsEmpty = rect.isEmpty();
        Paint paint = this.f84027e;
        if (zIsEmpty) {
            paint.setShader(null);
            return;
        }
        a(path, rect, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        a(path2, rect, this.f84025c / 2.0f);
        paint.setShader(new LinearGradient(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), -16638655, -16634477, Shader.TileMode.CLAMP));
    }

    public final void c() {
        this.f84032j = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f84033k = 255;
        Paint paint = this.f84026d;
        paint.setColorFilter(null);
        Paint paint2 = this.f84027e;
        paint2.setColorFilter(null);
        Paint paint3 = this.f84028f;
        paint3.setColorFilter(null);
        paint.setAlpha(255);
        paint2.setAlpha(0);
        paint3.setAlpha(255);
        this.f84031i.setEmpty();
        this.f84029g.reset();
        this.f84030h.reset();
        paint2.setShader(null);
    }

    public final void d(float f2) {
        float fC = r.c(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        if (this.f84032j == fC) {
            return;
        }
        this.f84032j = fC;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        int i2 = this.f84033k;
        Paint paint = this.f84026d;
        paint.setAlpha(i2);
        Path path = this.f84029g;
        canvas.drawPath(path, paint);
        int iB = kotlin.math.c.b(this.f84033k * this.f84032j);
        Paint paint2 = this.f84027e;
        paint2.setAlpha(iB);
        if (paint2.getAlpha() > 0) {
            canvas.drawPath(path, paint2);
        }
        int iB2 = kotlin.math.c.b((1.0f - this.f84032j) * this.f84033k);
        Paint paint3 = this.f84028f;
        paint3.setAlpha(iB2);
        if (paint3.getAlpha() > 0) {
            canvas.drawPath(this.f84030h, paint3);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        rect.getClass();
        Rect rect2 = this.f84031i;
        if (Intrinsics.e(rect2, rect)) {
            return;
        }
        rect2.set(rect);
        b(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.f84033k = r.d(i2, 0, 255);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f84026d.setColorFilter(colorFilter);
        this.f84027e.setColorFilter(colorFilter);
        this.f84028f.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public /* synthetic */ a(float f2) {
        this(f2, 0.75f * f2, -5258775);
    }
}
