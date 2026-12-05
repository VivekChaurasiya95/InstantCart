package in.swiggy.dls.componentkit.view;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f82276a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f82277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f82278d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f82279e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f82280f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f82281g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RectF f82282h;

    public a(int i2, int i3, int i4, float f2, float f3) {
        this.f82276a = f2;
        this.b = f3;
        this.f82277c = i2;
        this.f82278d = i3;
        this.f82279e = i4;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(f2);
        this.f82280f = paint;
        this.f82281g = new Path();
        this.f82282h = new RectF();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        Rect bounds = getBounds();
        bounds.getClass();
        if (bounds.isEmpty()) {
            return;
        }
        float fWidth = bounds.width();
        float fHeight = bounds.height();
        double radians = Math.toRadians(this.f82279e);
        float f2 = fWidth / 2.0f;
        float f3 = fHeight / 2.0f;
        float fSqrt = ((float) Math.sqrt((fHeight * fHeight) + (fWidth * fWidth))) / 2.0f;
        float fCos = ((float) Math.cos(radians)) * fSqrt;
        float fSin = ((float) Math.sin(radians)) * fSqrt;
        float[] fArr = {f2 - fCos, f3 - fSin, f2 + fCos, f3 + fSin};
        LinearGradient linearGradient = new LinearGradient(fArr[0], fArr[1], fArr[2], fArr[3], this.f82277c, this.f82278d, Shader.TileMode.CLAMP);
        Paint paint = this.f82280f;
        paint.setShader(linearGradient);
        float f4 = this.f82276a / 2.0f;
        float f5 = bounds.left + f4;
        float f6 = bounds.top + f4;
        float f7 = bounds.right - f4;
        float f8 = bounds.bottom - f4;
        RectF rectF = this.f82282h;
        rectF.set(f5, f6, f7, f8);
        Path path = this.f82281g;
        path.reset();
        float f9 = this.b;
        path.addRoundRect(rectF, f9, f9, Path.Direction.CW);
        canvas.drawPath(path, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.f82280f.setAlpha(i2);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f82280f.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
