package androidx.cardview.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f2041a;
    public final Paint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f2042c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f2043d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f2044e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ColorStateList f2047h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PorterDuffColorFilter f2048i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f2049j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2045f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2046g = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public PorterDuff.Mode f2050k = PorterDuff.Mode.SRC_IN;

    public a(ColorStateList colorStateList, float f2) {
        this.f2041a = f2;
        Paint paint = new Paint(5);
        this.b = paint;
        colorStateList = colorStateList == null ? ColorStateList.valueOf(0) : colorStateList;
        this.f2047h = colorStateList;
        paint.setColor(colorStateList.getColorForState(getState(), this.f2047h.getDefaultColor()));
        this.f2042c = new RectF();
        this.f2043d = new Rect();
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    public final void b(Rect rect) {
        float f2;
        if (rect == null) {
            rect = getBounds();
        }
        float f3 = rect.left;
        float f4 = rect.top;
        float f5 = rect.right;
        float f6 = rect.bottom;
        RectF rectF = this.f2042c;
        rectF.set(f3, f4, f5, f6);
        Rect rect2 = this.f2043d;
        rect2.set(rect);
        if (this.f2045f) {
            float f7 = this.f2044e;
            float f8 = this.f2041a;
            boolean z = this.f2046g;
            if (z) {
                f2 = (float) (((1.0d - b.f2051a) * ((double) f8)) + ((double) (1.5f * f7)));
            } else {
                int i2 = b.b;
                f2 = 1.5f * f7;
            }
            if (z) {
                f7 = (float) (((1.0d - b.f2051a) * ((double) f8)) + ((double) f7));
            }
            rect2.inset((int) Math.ceil(f7), (int) Math.ceil(f2));
            rectF.set(rect2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z;
        PorterDuffColorFilter porterDuffColorFilter = this.f2048i;
        Paint paint = this.b;
        if (porterDuffColorFilter == null || paint.getColorFilter() != null) {
            z = false;
        } else {
            paint.setColorFilter(this.f2048i);
            z = true;
        }
        RectF rectF = this.f2042c;
        float f2 = this.f2041a;
        canvas.drawRoundRect(rectF, f2, f2, paint);
        if (z) {
            paint.setColorFilter(null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        outline.setRoundRect(this.f2043d, this.f2041a);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList = this.f2049j;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f2047h;
        return (colorStateList2 != null && colorStateList2.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        b(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f2047h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        Paint paint = this.b;
        boolean z = colorForState != paint.getColor();
        if (z) {
            paint.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f2049j;
        if (colorStateList2 == null || (mode = this.f2050k) == null) {
            return z;
        }
        this.f2048i = a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.b.setAlpha(i2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        this.f2049j = colorStateList;
        this.f2048i = a(colorStateList, this.f2050k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        this.f2050k = mode;
        this.f2048i = a(this.f2049j, mode);
        invalidateSelf();
    }
}
