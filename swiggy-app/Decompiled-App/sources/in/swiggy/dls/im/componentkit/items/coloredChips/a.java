package in.swiggy.dls.im.componentkit.items.coloredChips;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f83781a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f83782c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f83783d = new Paint(1);

    public a(float f2, float f3, float f4) {
        this.f83781a = f2;
        this.b = f3;
        this.f83782c = f4;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        RectF rectF = new RectF(getBounds());
        float f2 = this.b;
        rectF.inset(f2, f2);
        if (rectF.isEmpty()) {
            return;
        }
        float f3 = rectF.bottom;
        LinearGradient linearGradient = new LinearGradient(b.DEFAULT_ASPECT_RATIO, f3 - this.f83782c, b.DEFAULT_ASPECT_RATIO, f3, new int[]{0, Color.argb(10, 209, 196, 255), Color.argb(40, 209, 196, 255)}, new float[]{b.DEFAULT_ASPECT_RATIO, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
        Paint paint = this.f83783d;
        paint.setShader(linearGradient);
        float f4 = this.f83781a;
        canvas.drawRoundRect(rectF, f4, f4, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.f83783d.setAlpha(i2);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f83783d.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
