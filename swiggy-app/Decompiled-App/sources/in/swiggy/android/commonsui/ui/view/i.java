package in.swiggy.android.commonsui.ui.view;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends Drawable {
    public float b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f32501a = new Paint();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32502c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32503d = -16777216;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f32504e = true;

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        boolean z = this.f32504e;
        Paint paint = this.f32501a;
        if (z) {
            Rect bounds = getBounds();
            bounds.getClass();
            int iHeight = bounds.height();
            int iWidth = bounds.width();
            paint.setColor(this.f32502c);
            canvas.drawRect(bounds, paint);
            float f2 = this.b;
            if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                paint.setColor(this.f32503d);
                canvas.drawRect(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, iWidth, iHeight * f2, paint);
                return;
            }
            return;
        }
        Rect bounds2 = getBounds();
        bounds2.getClass();
        int iHeight2 = bounds2.height();
        int iWidth2 = bounds2.width();
        paint.setColor(this.f32502c);
        canvas.drawRect(bounds2, paint);
        float f3 = this.b;
        if (f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            float f4 = iHeight2;
            paint.setColor(this.f32503d);
            canvas.drawRect(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4 - (f3 * f4), iWidth2, f4, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return this.f32501a.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.f32501a.setAlpha(i2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f32501a.setColorFilter(colorFilter);
    }
}
