package androidx.core.graphics.drawable;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.Gravity;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bitmap f9765a;
    public final int b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BitmapShader f9768e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f9770g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f9774k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f9775l;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9766c = 119;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f9767d = new Paint(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Matrix f9769f = new Matrix();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Rect f9771h = new Rect();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f9772i = new RectF();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f9773j = true;

    public a(Resources resources, Bitmap bitmap) {
        this.b = 160;
        if (resources != null) {
            this.b = resources.getDisplayMetrics().densityDpi;
        }
        this.f9765a = bitmap;
        if (bitmap == null) {
            this.f9775l = -1;
            this.f9774k = -1;
            this.f9768e = null;
        } else {
            int i2 = this.b;
            this.f9774k = bitmap.getScaledWidth(i2);
            this.f9775l = bitmap.getScaledHeight(i2);
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.f9768e = new BitmapShader(bitmap, tileMode, tileMode);
        }
    }

    public final void a() {
        if (this.f9773j) {
            Gravity.apply(this.f9766c, this.f9774k, this.f9775l, getBounds(), this.f9771h, 0);
            Rect rect = this.f9771h;
            RectF rectF = this.f9772i;
            rectF.set(rect);
            BitmapShader bitmapShader = this.f9768e;
            if (bitmapShader != null) {
                float f2 = rectF.left;
                float f3 = rectF.top;
                Matrix matrix = this.f9769f;
                matrix.setTranslate(f2, f3);
                float fWidth = rectF.width();
                Bitmap bitmap = this.f9765a;
                matrix.preScale(fWidth / bitmap.getWidth(), rectF.height() / bitmap.getHeight());
                bitmapShader.setLocalMatrix(matrix);
                this.f9767d.setShader(bitmapShader);
            }
            this.f9773j = false;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Bitmap bitmap = this.f9765a;
        if (bitmap == null) {
            return;
        }
        a();
        Paint paint = this.f9767d;
        if (paint.getShader() == null) {
            canvas.drawBitmap(bitmap, (Rect) null, this.f9771h, paint);
            return;
        }
        RectF rectF = this.f9772i;
        float f2 = this.f9770g;
        canvas.drawRoundRect(rectF, f2, f2, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f9767d.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.f9767d.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f9775l;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f9774k;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Bitmap bitmap;
        return (this.f9766c != 119 || (bitmap = this.f9765a) == null || bitmap.hasAlpha() || this.f9767d.getAlpha() < 255 || this.f9770g > 0.05f) ? -3 : -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        a();
        outline.setRoundRect(this.f9771h, this.f9770g);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f9773j = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        Paint paint = this.f9767d;
        if (i2 != paint.getAlpha()) {
            paint.setAlpha(i2);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f9767d.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setDither(boolean z) {
        this.f9767d.setDither(z);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setFilterBitmap(boolean z) {
        this.f9767d.setFilterBitmap(z);
        invalidateSelf();
    }
}
