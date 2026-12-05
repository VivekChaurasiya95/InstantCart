package in.swiggy.android.commonsui.ui.view;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f32486a;
    public ValueAnimator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f32488d;

    public e(Drawable drawable) {
        drawable.getClass();
        this.f32486a = drawable;
        Paint paint = new Paint();
        paint.setColor(-1);
        paint.setAntiAlias(true);
        this.f32488d = paint;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        canvas.drawRect(getBounds(), this.f32488d);
        Rect bounds = getBounds();
        Drawable drawable = this.f32486a;
        drawable.setBounds(bounds);
        if (!(drawable instanceof LayerDrawable) || ((LayerDrawable) drawable).getNumberOfLayers() < 2) {
            drawable.setAlpha(this.f32487c);
            drawable.draw(canvas);
        } else {
            ((LayerDrawable) drawable).getDrawable(0).setAlpha(this.f32487c);
            ((LayerDrawable) drawable).getDrawable(1).setAlpha(255);
            ((LayerDrawable) drawable).draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f32486a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f32486a.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.f32487c = i2;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f32486a.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
