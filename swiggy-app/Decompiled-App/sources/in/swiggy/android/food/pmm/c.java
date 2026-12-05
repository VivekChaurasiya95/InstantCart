package in.swiggy.android.food.pmm;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends Drawable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f51017g = Color.parseColor("#1243AF");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f51018h = Color.parseColor("#C811CE");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f51019i = Color.parseColor("#D85A1F");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f51020j = Color.parseColor("#90FFFFFF");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f51021k = Color.parseColor("#38FFFFFF");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f51022l = Color.parseColor("#3DFFFFFF");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f51023a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f51024c = new RectF();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f51025d = new Paint(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f51026e = new Paint(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f51027f = new Paint(1);

    public c(float f2) {
        this.f51023a = f2;
        this.b = f2 * 12.0f;
    }

    public static int a(int i2, int i3, float f2) {
        return Color.argb(Color.alpha(i2) + ((int) ((Color.alpha(i3) - Color.alpha(i2)) * f2)), Color.red(i2) + ((int) ((Color.red(i3) - Color.red(i2)) * f2)), Color.green(i2) + ((int) ((Color.green(i3) - Color.green(i2)) * f2)), Color.blue(i2) + ((int) ((Color.blue(i3) - Color.blue(i2)) * f2)));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        Paint paint = this.f51025d;
        RectF rectF = this.f51024c;
        float f2 = this.b;
        canvas.drawRoundRect(rectF, f2, f2, paint);
        canvas.drawRoundRect(rectF, f2, f2, this.f51026e);
        canvas.drawRoundRect(rectF, f2, f2, this.f51027f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        rect.getClass();
        super.onBoundsChange(rect);
        RectF rectF = this.f51024c;
        rectF.set(rect);
        if (rectF.isEmpty()) {
            return;
        }
        double radians = Math.toRadians(8.0d);
        float fCos = (float) Math.cos(radians);
        float fSin = (float) Math.sin(radians);
        float fHeight = ((rectF.height() * Math.abs(fSin)) / 2.0f) + ((rectF.width() * Math.abs(fCos)) / 2.0f);
        float fCenterX = rectF.centerX();
        float fCenterY = rectF.centerY();
        float f2 = fCos * fHeight;
        float f3 = fSin * fHeight;
        int i2 = f51017g;
        int i3 = f51018h;
        int[] iArr = {a(i2, i3, 0.2623f), i3, a(i3, f51019i, 0.7795f)};
        float[] fArr = {in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.5344f, 1.0f};
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.f51025d.setShader(new LinearGradient(fCenterX - f2, fCenterY - f3, fCenterX + f2, fCenterY + f3, iArr, fArr, tileMode));
        float fCenterX2 = rectF.centerX();
        float fHeight2 = (rectF.height() * 1.18f) + rectF.top;
        float fWidth = rectF.width() * 0.5f;
        float fHeight3 = rectF.height() * 1.1f;
        RadialGradient radialGradient = new RadialGradient(fCenterX2, fHeight2, fWidth, new int[]{f51020j, f51021k, 0}, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.45f, 1.0f}, tileMode);
        Matrix matrix = new Matrix();
        matrix.setScale(1.0f, fHeight3 / fWidth, fCenterX2, fHeight2);
        radialGradient.setLocalMatrix(matrix);
        this.f51026e.setShader(radialGradient);
        float f4 = rectF.top;
        this.f51027f.setShader(new LinearGradient(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (this.f51023a * 9.0f) + f4, new int[]{f51022l, 0}, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f}, tileMode));
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.f51025d.setAlpha(i2);
        this.f51026e.setAlpha(i2);
        this.f51027f.setAlpha(i2);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f51025d.setColorFilter(colorFilter);
        this.f51026e.setColorFilter(colorFilter);
        this.f51027f.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
