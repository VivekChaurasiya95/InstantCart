package in.swiggy.android.commonsui.drawables;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ComposeShader;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32226a = 0;
    public final Paint b;

    public a(float f2, float f3, float f4, int i2) {
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(i2);
        paint.setStrokeWidth(f2);
        paint.setPathEffect(new DashPathEffect(new float[]{f3, f4}, b.DEFAULT_ASPECT_RATIO));
        this.b = paint;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i2 = this.f32226a;
        canvas.getClass();
        switch (i2) {
            case 0:
                Rect bounds = getBounds();
                bounds.getClass();
                float fExactCenterY = bounds.exactCenterY();
                canvas.drawLine(bounds.left, fExactCenterY, bounds.right, fExactCenterY, this.b);
                break;
            default:
                canvas.drawRect(getBounds(), this.b);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        switch (this.f32226a) {
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        switch (this.f32226a) {
            case 0:
                this.b.setAlpha(i2);
                invalidateSelf();
                break;
            default:
                this.b.setAlpha(i2);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        switch (this.f32226a) {
            case 0:
                this.b.setColorFilter(colorFilter);
                invalidateSelf();
                break;
            default:
                this.b.setColorFilter(colorFilter);
                break;
        }
    }

    public a(ComposeShader composeShader) {
        Paint paint = new Paint(1);
        paint.setShader(composeShader);
        this.b = paint;
    }
}
