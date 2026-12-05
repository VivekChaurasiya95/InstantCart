package in.swiggy.dls.im.componentkit.items.switchstyle;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends Drawable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final float[] f84040k = {1.833f, 5.5f, 9.167f, 12.833f, 16.5f, 20.167f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f84041a;
    public final Path b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Path f84042c = new Path();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f84043d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f84044e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Rect f84045f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Rect f84046g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f84047h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f84048i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f84049j;

    public c(float f2) {
        this.f84041a = f2;
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.f84043d = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        this.f84044e = paint2;
        this.f84045f = new Rect();
        this.f84046g = new Rect();
        this.f84048i = 255;
    }

    public final void a(float f2) {
        float fC = r.c(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        if (this.f84047h == fC) {
            return;
        }
        this.f84047h = fC;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        Rect rect = this.f84046g;
        if (rect.isEmpty()) {
            return;
        }
        int iSave = canvas.save();
        canvas.clipRect(rect);
        int i2 = this.f84048i;
        Paint paint = this.f84043d;
        paint.setAlpha(i2);
        Path path = this.b;
        canvas.drawPath(path, paint);
        int iB = kotlin.math.c.b(this.f84048i * this.f84047h);
        Paint paint2 = this.f84044e;
        paint2.setAlpha(iB);
        if (paint2.getAlpha() > 0) {
            canvas.drawPath(path, paint2);
        }
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return kotlin.math.c.b(this.f84041a * 22.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return kotlin.math.c.b(this.f84041a * 36.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        rect.getClass();
        Rect rect2 = this.f84045f;
        if (Intrinsics.e(rect2, rect)) {
            return;
        }
        rect2.set(rect);
        Rect rect3 = this.f84046g;
        rect3.set(rect);
        rect3.inset(0, this.f84049j);
        Path path = this.b;
        path.reset();
        Path path2 = this.f84042c;
        path2.reset();
        if (!rect3.isEmpty()) {
            path.addRect(rect3.left, rect3.top, rect3.right, rect3.bottom, Path.Direction.CW);
            float fHeight = rect3.height() / 22.0f;
            float f2 = 1.8335f * fHeight;
            float f3 = 1.0005f * fHeight;
            float f4 = rect3.left - f3;
            float f5 = rect3.right + f3;
            for (int i2 = 0; i2 < 6; i2++) {
                float f6 = (f84040k[i2] * fHeight) + rect3.top;
                Path.Direction direction = Path.Direction.CW;
                path2.addCircle(f4, f6, f2, direction);
                path2.addCircle(f5, f6, f2, direction);
            }
            path.op(path2, Path.Op.DIFFERENCE);
        }
        boolean zIsEmpty = rect3.isEmpty();
        Paint paint = this.f84044e;
        Paint paint2 = this.f84043d;
        if (zIsEmpty) {
            paint2.setShader(null);
            paint.setShader(null);
            return;
        }
        float fWidth = rect3.width();
        float fHeight2 = rect3.height();
        float f7 = rect3.left;
        float f8 = rect3.top;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint2.setShader(new LinearGradient((((-14.0f) * fWidth) / 36.0f) + f7, (((-17.0f) * fHeight2) / 22.0f) + f8, ((fWidth * 38.4107f) / 36.0f) + f7, ((fHeight2 * 10.3063f) / 22.0f) + f8, -5454853, -1905923, tileMode));
        paint.setShader(new LinearGradient(rect3.left, rect3.exactCenterY(), rect3.right, rect3.exactCenterY(), -16638395, -16634740, tileMode));
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.f84048i = r.d(i2, 0, 255);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f84043d.setColorFilter(colorFilter);
        this.f84044e.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
