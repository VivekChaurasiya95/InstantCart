package in.swiggy.dls.im.componentkit.items.switchstyle;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f84034a;
    public final Path b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f84035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f84036d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f84037e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f84038f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f84039g;

    public b(float f2) {
        this.f84034a = f2;
        Paint paint = new Paint(1);
        paint.setColor(-1643010);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.f84035c = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(-5258775);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(f2 * 0.75f);
        this.f84036d = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(style);
        this.f84037e = paint3;
        this.f84039g = 255;
    }

    public static final float a(boolean z, Rect rect, float f2, b bVar, float f3, float f4, float f5) {
        float f6;
        float f7;
        float f8 = bVar.f84034a;
        if (!z) {
            f6 = rect.left;
            f7 = (f5 / 65.0f) * f2;
        } else {
            if (f5 > 8.0f) {
                if (f5 >= 53.958f) {
                    return rect.right - ((65.0f - f5) * f8);
                }
                return (((f2 - f3) - f4) * ((f5 - 8.0f) / 45.958f)) + rect.left + f3;
            }
            f6 = rect.left;
            f7 = f5 * f8;
        }
        return f7 + f6;
    }

    public static final float b(Rect rect, float f2, float f3) {
        return ((f3 / 19.0f) * f2) + rect.top;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        Path path = this.b;
        if (path.isEmpty()) {
            return;
        }
        int i2 = this.f84039g;
        Paint paint = this.f84035c;
        paint.setAlpha(i2);
        canvas.drawPath(path, paint);
        int iB = kotlin.math.c.b(this.f84039g * this.f84038f);
        Paint paint2 = this.f84037e;
        paint2.setAlpha(iB);
        if (paint2.getAlpha() > 0) {
            canvas.drawPath(path, paint2);
        }
        int iB2 = kotlin.math.c.b((1.0f - this.f84038f) * this.f84039g);
        Paint paint3 = this.f84036d;
        paint3.setAlpha(iB2);
        canvas.drawPath(path, paint3);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return kotlin.math.c.b(this.f84034a * 19.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return kotlin.math.c.b(this.f84034a * 65.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        rect.getClass();
        super.onBoundsChange(rect);
        Path path = this.b;
        path.reset();
        boolean zIsEmpty = rect.isEmpty();
        Paint paint = this.f84037e;
        if (zIsEmpty) {
            paint.setShader(null);
            return;
        }
        float fWidth = rect.width();
        float fHeight = rect.height();
        float f2 = this.f84034a;
        float f3 = f2 * 8.0f;
        float f4 = f2 * 11.042f;
        boolean z = fWidth >= f3 + f4;
        path.moveTo(a(z, rect, fWidth, this, f3, f4, 8.0f), b(rect, fHeight, 0.38f));
        path.lineTo(a(z, rect, fWidth, this, f3, f4, 53.958f), b(rect, fHeight, 0.38f));
        boolean z2 = z;
        path.cubicTo(a(z, rect, fWidth, this, f3, f4, 55.979f), b(rect, fHeight, 0.38f), a(z, rect, fWidth, this, f3, f4, 56.86f), b(rect, fHeight, 0.39f), a(z, rect, fWidth, this, f3, f4, 57.611f), b(rect, fHeight, 0.77f));
        path.cubicTo(a(z2, rect, fWidth, this, f3, f4, 58.362f), b(rect, fHeight, 1.149f), a(z2, rect, fWidth, this, f3, f4, 58.893f), b(rect, fHeight, 1.852f), a(z2, rect, fWidth, this, f3, f4, 60.092f), b(rect, fHeight, 3.479f));
        path.lineTo(a(z2, rect, fWidth, this, f3, f4, 62.071f), b(rect, fHeight, 6.166f));
        path.cubicTo(a(z2, rect, fWidth, this, f3, f4, 62.709f), b(rect, fHeight, 7.031f), a(z2, rect, fWidth, this, f3, f4, 63.167f), b(rect, fHeight, 7.654f), a(z2, rect, fWidth, this, f3, f4, 63.47f), b(rect, fHeight, 8.183f));
        path.cubicTo(a(z2, rect, fWidth, this, f3, f4, 63.767f), b(rect, fHeight, 8.703f), a(z2, rect, fWidth, this, f3, f4, 63.894f), b(rect, fHeight, 9.097f), a(z2, rect, fWidth, this, f3, f4, 63.894f), b(rect, fHeight, 9.5f));
        path.cubicTo(a(z2, rect, fWidth, this, f3, f4, 63.894f), b(rect, fHeight, 9.903f), a(z2, rect, fWidth, this, f3, f4, 63.767f), b(rect, fHeight, 10.297f), a(z2, rect, fWidth, this, f3, f4, 63.47f), b(rect, fHeight, 10.817f));
        path.cubicTo(a(z2, rect, fWidth, this, f3, f4, 63.167f), b(rect, fHeight, 11.346f), a(z2, rect, fWidth, this, f3, f4, 62.709f), b(rect, fHeight, 11.969f), a(z2, rect, fWidth, this, f3, f4, 62.071f), b(rect, fHeight, 12.834f));
        path.lineTo(a(z2, rect, fWidth, this, f3, f4, 60.092f), b(rect, fHeight, 15.521f));
        path.cubicTo(a(z2, rect, fWidth, this, f3, f4, 58.893f), b(rect, fHeight, 17.148f), a(z2, rect, fWidth, this, f3, f4, 58.362f), b(rect, fHeight, 17.851f), a(z2, rect, fWidth, this, f3, f4, 57.611f), b(rect, fHeight, 18.23f));
        path.cubicTo(a(z2, rect, fWidth, this, f3, f4, 56.86f), b(rect, fHeight, 18.61f), a(z2, rect, fWidth, this, f3, f4, 55.979f), b(rect, fHeight, 18.62f), a(z2, rect, fWidth, this, f3, f4, 53.958f), b(rect, fHeight, 18.62f));
        path.lineTo(a(z2, rect, fWidth, this, f3, f4, 8.0f), b(rect, fHeight, 18.62f));
        path.cubicTo(a(z2, rect, fWidth, this, f3, f4, 6.104f), b(rect, fHeight, 18.62f), a(z2, rect, fWidth, this, f3, f4, 4.719f), b(rect, fHeight, 18.619f), a(z2, rect, fWidth, this, f3, f4, 3.661f), b(rect, fHeight, 18.477f));
        path.cubicTo(a(z2, rect, fWidth, this, f3, f4, 2.614f), b(rect, fHeight, 18.336f), a(z2, rect, fWidth, this, f3, f4, 1.944f), b(rect, fHeight, 18.063f), a(z2, rect, fWidth, this, f3, f4, 1.44f), b(rect, fHeight, 17.56f));
        path.cubicTo(a(z2, rect, fWidth, this, f3, f4, 0.937f), b(rect, fHeight, 17.056f), a(z2, rect, fWidth, this, f3, f4, 0.664f), b(rect, fHeight, 16.386f), a(z2, rect, fWidth, this, f3, f4, 0.523f), b(rect, fHeight, 15.339f));
        path.cubicTo(a(z2, rect, fWidth, this, f3, f4, 0.381f), b(rect, fHeight, 14.281f), a(z2, rect, fWidth, this, f3, f4, 0.38f), b(rect, fHeight, 12.896f), a(z2, rect, fWidth, this, f3, f4, 0.38f), b(rect, fHeight, 11.0f));
        path.lineTo(a(z2, rect, fWidth, this, f3, f4, 0.38f), b(rect, fHeight, 8.0f));
        path.cubicTo(a(z2, rect, fWidth, this, f3, f4, 0.38f), b(rect, fHeight, 6.104f), a(z2, rect, fWidth, this, f3, f4, 0.381f), b(rect, fHeight, 4.719f), a(z2, rect, fWidth, this, f3, f4, 0.523f), b(rect, fHeight, 3.661f));
        path.cubicTo(a(z2, rect, fWidth, this, f3, f4, 0.664f), b(rect, fHeight, 2.614f), a(z2, rect, fWidth, this, f3, f4, 0.937f), b(rect, fHeight, 1.944f), a(z2, rect, fWidth, this, f3, f4, 1.44f), b(rect, fHeight, 1.44f));
        path.cubicTo(a(z2, rect, fWidth, this, f3, f4, 1.944f), b(rect, fHeight, 0.937f), a(z2, rect, fWidth, this, f3, f4, 2.614f), b(rect, fHeight, 0.664f), a(z2, rect, fWidth, this, f3, f4, 3.661f), b(rect, fHeight, 0.523f));
        path.cubicTo(a(z2, rect, fWidth, this, f3, f4, 4.719f), b(rect, fHeight, 0.381f), a(z2, rect, fWidth, this, f3, f4, 6.104f), b(rect, fHeight, 0.38f), a(z2, rect, fWidth, this, f3, f4, 8.0f), b(rect, fHeight, 0.38f));
        path.close();
        paint.setShader(new LinearGradient(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), -16638655, -16634477, Shader.TileMode.CLAMP));
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.f84039g = r.d(i2, 0, 255);
        this.f84035c.setAlpha(i2);
        this.f84036d.setAlpha(i2);
        this.f84037e.setAlpha(i2);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f84035c.setColorFilter(colorFilter);
        this.f84036d.setColorFilter(colorFilter);
        this.f84037e.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
