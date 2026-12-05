package in.swiggy.android.commonsui.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public final class r extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DisplayMetrics f32902a;
    public final Paint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32904d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f32905e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f32906f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f32907g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f32908h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f32909i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f32910j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f32911k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f32912l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f32913m;
    public final float n;
    public final float o;
    public final RectF p;
    public final RectF q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(Context context) {
        super(context, null);
        context.getClass();
        this.f32902a = context.getResources().getDisplayMetrics();
        Paint paint = new Paint(1);
        paint.setStrokeWidth(c(1.0f));
        paint.setStyle(Paint.Style.STROKE);
        this.b = paint;
        this.f32903c = -16777216;
        this.f32904d = -16777216;
        this.f32906f = true;
        this.f32907g = true;
        this.f32910j = c(8.0f);
        this.f32911k = c(16.0f);
        this.f32912l = c(2.0f);
        this.f32913m = c(10.0f);
        this.n = c(96.0f);
        this.o = c(1.0f);
        this.p = new RectF();
        this.q = new RectF();
    }

    public static int a(float f2, int i2) {
        return Color.argb((int) (255.0f * f2), Color.red(i2), Color.green(i2), Color.blue(i2));
    }

    private final float getPlateauWidthPx() {
        float f2 = this.f32909i;
        return f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? f2 : this.n;
    }

    public final Path b(float f2, float f3, float f4, float f5) {
        float f6;
        float f7 = f4 - f5;
        float f8 = this.f32910j;
        float f9 = this.f32911k;
        float f10 = f2 + f8 + f9;
        float f11 = f7 + f9;
        float f12 = (f3 - f8) - f9;
        float f13 = f4 - f9;
        float f14 = f2 - f10;
        float f15 = f13 - f11;
        float f16 = f15 * f15;
        float fSqrt = (float) Math.sqrt((f14 * f14) + f16);
        double d2 = f15;
        float fAtan2 = (float) Math.atan2(d2, f14);
        float f17 = f9 / fSqrt;
        if (f17 > 1.0f) {
            f17 = 1.0f;
            f6 = 1.0f;
        } else {
            f6 = 1.0f;
        }
        double dAcos = fAtan2 + ((float) Math.acos(f17));
        float fCos = (((float) Math.cos(dAcos)) * f9) + f10;
        float fSin = (f9 * ((float) Math.sin(dAcos))) + f11;
        float degrees = (float) Math.toDegrees(dAcos);
        float f18 = f3 - f12;
        float fSqrt2 = (float) Math.sqrt((f18 * f18) + f16);
        float fAtan3 = (float) Math.atan2(d2, f18);
        float f19 = f9 / fSqrt2;
        if (f19 > f6) {
            f19 = f6;
        }
        float fAcos = fAtan3 - ((float) Math.acos(f19));
        if (fAcos < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            fAcos += 6.2831855f;
        }
        double d3 = fAcos;
        Math.cos(d3);
        Math.sin(d3);
        float degrees2 = (float) Math.toDegrees(d3);
        float f20 = f11 - f9;
        float f21 = f11 + f9;
        RectF rectF = this.p;
        rectF.set(f10 - f9, f20, f10 + f9, f21);
        RectF rectF2 = this.q;
        rectF2.set(f12 - f9, f20, f12 + f9, f21);
        float f22 = 270.0f - degrees;
        if (f22 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f22 += 360.0f;
        }
        float f23 = degrees2 - 270.0f;
        if (f23 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f23 += 360.0f;
        }
        Path path = new Path();
        float f24 = f2 - f9;
        float f25 = this.f32913m;
        path.moveTo(f24 - f25, f4);
        path.lineTo(f24, f4);
        float f26 = this.f32912l;
        path.quadTo(f2 - f26, f4 - f26, f2, f13);
        path.lineTo(fCos, fSin);
        path.arcTo(rectF, degrees, f22);
        path.lineTo(f12, f7);
        path.arcTo(rectF2, 270.0f, f23);
        path.lineTo(f3, f13);
        float f27 = f3 + f9;
        path.quadTo(f3 + f26, f4 - f26, f27, f4);
        path.lineTo(f27 + f25, f4);
        return path;
    }

    public final float c(float f2) {
        return TypedValue.applyDimension(1, f2, this.f32902a);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Shader shader;
        float f2;
        float f3;
        canvas.getClass();
        super.onDraw(canvas);
        float width = getWidth();
        float height = getHeight();
        Paint paint = this.b;
        float f4 = this.o;
        paint.setStrokeWidth(f4);
        float f5 = height - (f4 / 2.0f);
        float plateauWidthPx = this.f32908h + getPlateauWidthPx();
        float f6 = this.f32908h;
        float f7 = this.f32911k;
        float f8 = this.f32913m;
        float f9 = (f6 - f7) - f8;
        boolean z = this.f32907g;
        if (f9 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || !z) {
            canvas2 = canvas;
            shader = null;
        } else {
            paint.setShader(new LinearGradient(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, height + 20.0f, new int[]{a(0.8f, this.f32904d), a(0.6f, this.f32904d), a(0.3f, this.f32904d), a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, this.f32904d)}, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.7f, 0.8f, 1.0f}, Shader.TileMode.CLAMP));
            canvas2 = canvas;
            shader = null;
            canvas2.drawLine(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f5, f9, f5, paint);
            paint.setShader(null);
        }
        if (!this.f32906f) {
            if (z) {
                paint.setStyle(Paint.Style.STROKE);
                paint.setColor(this.f32904d);
                paint.setShader(shader);
                f2 = plateauWidthPx;
                canvas2.drawLine(this.f32908h, f5, f2, f5, paint);
            }
            f3 = f2 + f7 + f8;
            if (f3 < width || !z) {
            }
            paint.setShader(new LinearGradient(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, height + 20.0f, new int[]{a(0.8f, this.f32904d), a(0.6f, this.f32904d), a(0.3f, this.f32904d), a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, this.f32904d)}, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.7f, 0.8f, 1.0f}, Shader.TileMode.CLAMP));
            canvas.drawLine(f3, f5, width, f5, paint);
            paint.setShader(null);
            return;
        }
        float f10 = 0.88f * height;
        float f11 = f5 - f10;
        float f12 = height + 20.0f;
        if (this.f32905e) {
            Path pathB = b(this.f32908h, plateauWidthPx, height, f10);
            paint.setStyle(Paint.Style.FILL);
            int i2 = this.f32903c;
            paint.setShader(new LinearGradient(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f11, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f12, new int[]{i2, i2, i2}, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.85f, 1.0f}, Shader.TileMode.CLAMP));
            canvas2.drawPath(pathB, paint);
            paint.setShader(shader);
        }
        if (z) {
            Path pathB2 = b(this.f32908h, plateauWidthPx, f5, f10);
            paint.setStyle(Paint.Style.STROKE);
            paint.setShader(new LinearGradient(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f11, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f12, new int[]{a(1.0f, this.f32904d), a(0.6f, this.f32904d), a(0.3f, this.f32904d), a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, this.f32904d)}, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.7f, 0.8f, 1.0f}, Shader.TileMode.CLAMP));
            canvas2.drawPath(pathB2, paint);
            paint.setShader(null);
        }
        f2 = plateauWidthPx;
        f3 = f2 + f7 + f8;
        if (f3 < width) {
        }
    }

    public final void setFilled(boolean z) {
        this.f32905e = z;
    }

    public final void setIndicatorColor(int i2) {
        this.f32904d = i2;
    }

    public final void setPlateauBackgroundColor(int i2) {
        this.f32903c = i2;
    }

    public final void setPlateauWidthPx(float f2) {
        if (this.f32909i == f2) {
            return;
        }
        this.f32909i = f2;
        postInvalidateOnAnimation();
    }

    public final void setShowPlateau(boolean z) {
        if (this.f32906f != z) {
            this.f32906f = z;
            postInvalidateOnAnimation();
        }
    }

    public final void setUpdateXPosition(float f2) {
        if (this.f32908h == f2) {
            return;
        }
        this.f32908h = f2;
        postInvalidateOnAnimation();
    }
}
