package in.swiggy.dls.im.componentkit.items;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes8.dex */
public final class v extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f84167a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f84168c = -65281;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f84169d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f84170e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Path f84171f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f84172g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RectF f84173h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f84174i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Paint f84175j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Paint f84176k;

    public v(float f2, float f3, float f4) {
        this.f84167a = f2;
        this.b = f3;
        f4 = f4 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0.0f : f4;
        this.f84170e = f4;
        this.f84171f = new Path();
        this.f84172g = new Path();
        this.f84173h = new RectF();
        this.f84174i = new float[8];
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(this.f84168c);
        this.f84175j = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        paint2.setStrokeCap(Paint.Cap.BUTT);
        paint2.setColor(this.f84169d);
        paint2.setStrokeWidth(f4);
        this.f84176k = paint2;
    }

    public final void a(int i2, int i3) {
        boolean z;
        boolean z2 = true;
        if (this.f84168c != i2) {
            this.f84168c = i2;
            this.f84175j.setColor(i2);
            z = true;
        } else {
            z = false;
        }
        if (this.f84169d != i3) {
            this.f84169d = i3;
            this.f84176k.setColor(i3);
        } else {
            z2 = z;
        }
        if (z2) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        Path path = this.f84171f;
        if (path.isEmpty()) {
            return;
        }
        canvas.drawPath(path, this.f84175j);
        if (this.f84170e <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || Color.alpha(this.f84169d) <= 0) {
            return;
        }
        Path path2 = this.f84172g;
        if (path2.isEmpty()) {
            return;
        }
        canvas.drawPath(path2, this.f84176k);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return (this.f84175j.getAlpha() >= 255 && Color.alpha(this.f84168c) >= 255 && Color.alpha(this.f84169d) >= 255) ? -1 : -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        rect.getClass();
        super.onBoundsChange(rect);
        Path path = this.f84171f;
        path.reset();
        Path path2 = this.f84172g;
        path2.reset();
        if (getBounds().isEmpty()) {
            return;
        }
        float f2 = this.f84170e / 2.0f;
        float f3 = getBounds().left + f2;
        float f4 = getBounds().top + f2;
        float f5 = getBounds().right - f2;
        float f6 = getBounds().bottom - f2;
        RectF rectF = this.f84173h;
        rectF.set(f3, f4, f5, f6);
        if (rectF.width() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || rectF.height() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return;
        }
        float[] fArr = this.f84174i;
        float f7 = this.f84167a;
        fArr[0] = f7;
        fArr[1] = f7;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        float f8 = this.b;
        fArr[4] = f8;
        fArr[5] = f8;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        path.addRoundRect(rectF, fArr, Path.Direction.CW);
        float f9 = rectF.left;
        float f10 = rectF.top;
        float f11 = rectF.right;
        float f12 = rectF.bottom;
        float fWidth = rectF.width() / 2.0f;
        if (in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO <= fWidth) {
            fWidth = 0.0f;
        }
        float fHeight = rectF.height() / 2.0f;
        if (fWidth > fHeight) {
            fWidth = fHeight;
        }
        float fWidth2 = rectF.width() / 2.0f;
        if (f8 > fWidth2) {
            f8 = fWidth2;
        }
        float fHeight2 = rectF.height() / 2.0f;
        if (f8 > fHeight2) {
            f8 = fHeight2;
        }
        float fWidth3 = rectF.width() / 2.0f;
        if (in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO <= fWidth3) {
            fWidth3 = 0.0f;
        }
        float fHeight3 = rectF.height() / 2.0f;
        if (fWidth3 > fHeight3) {
            fWidth3 = fHeight3;
        }
        path2.moveTo(f11, f10 + fWidth);
        path2.lineTo(f11, f12 - f8);
        if (f8 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            float f13 = f8 * 2.0f;
            path2.arcTo(new RectF(f11 - f13, f12 - f13, f11, f12), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 90.0f, false);
        }
        path2.lineTo(f9 + fWidth3, f12);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.f84175j.setAlpha(i2);
        this.f84176k.setAlpha(i2);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f84175j.setColorFilter(colorFilter);
        this.f84176k.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
