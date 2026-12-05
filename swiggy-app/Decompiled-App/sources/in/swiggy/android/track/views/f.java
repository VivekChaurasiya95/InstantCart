package in.swiggy.android.track.views;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;
import java.util.Arrays;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes7.dex */
public final class f extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f67901a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f67902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f67903d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f67904e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Matrix f67905f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RectF f67906g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.web.intentChooser.b f67907h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public SweepGradient f67908i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f67909j;

    public f(int[] iArr, int i2, float f2, float f3) {
        in.swiggy.android.web.intentChooser.b bVar;
        this.f67901a = i2;
        this.b = f2;
        this.f67902c = f3;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(f3);
        paint.setColor(i2);
        this.f67903d = paint;
        Paint paint2 = new Paint(paint);
        paint2.setColor(-16777216);
        this.f67904e = paint2;
        this.f67905f = new Matrix();
        this.f67906g = new RectF();
        if (iArr.length < 2) {
            com.google.gson.internal.c.t("Failed requirement.");
            throw null;
        }
        int i3 = 21;
        if (iArr.length < 4) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            int length = iArr.length;
            float[] fArr = new float[length];
            for (int i4 = 0; i4 < length; i4++) {
                fArr[i4] = i4 / (iArr.length - 1);
            }
            bVar = new in.swiggy.android.web.intentChooser.b(i3, iArrCopyOf, fArr);
        } else {
            bVar = new in.swiggy.android.web.intentChooser.b(i3, new int[]{iArr[3], iArr[2], iArr[1], iArr[0]}, new float[]{0.3f, 0.8f, 0.98f, 1.0f});
        }
        this.f67907h = bVar;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        SweepGradient sweepGradient = this.f67908i;
        if (sweepGradient == null) {
            return;
        }
        float f2 = this.b - (this.f67902c / 2.0f);
        if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f2 = 0.0f;
        }
        Paint paint = this.f67903d;
        RectF rectF = this.f67906g;
        canvas.drawRoundRect(rectF, f2, f2, paint);
        float f3 = this.f67909j;
        float fCenterX = rectF.centerX();
        float fCenterY = rectF.centerY();
        Matrix matrix = this.f67905f;
        matrix.setRotate(f3, fCenterX, fCenterY);
        sweepGradient.setLocalMatrix(matrix);
        canvas.drawRoundRect(rectF, f2, f2, this.f67904e);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        SweepGradient sweepGradient;
        rect.getClass();
        super.onBoundsChange(rect);
        float f2 = this.f67902c / 2.0f;
        float f3 = rect.left + f2;
        float f4 = rect.top + f2;
        float f5 = rect.right - f2;
        float f6 = rect.bottom - f2;
        RectF rectF = this.f67906g;
        rectF.set(f3, f4, f5, f6);
        if (rect.isEmpty()) {
            sweepGradient = null;
        } else {
            float fCenterX = rectF.centerX();
            float fCenterY = rectF.centerY();
            in.swiggy.android.web.intentChooser.b bVar = this.f67907h;
            sweepGradient = new SweepGradient(fCenterX, fCenterY, (int[]) bVar.b, (float[]) bVar.f68557c);
        }
        this.f67908i = sweepGradient;
        this.f67904e.setShader(sweepGradient);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        int iD = r.d(i2, 0, 255);
        this.f67903d.setAlpha(kotlin.math.c.b(((this.f67901a >>> 24) * iD) / 255.0f));
        this.f67904e.setAlpha(iD);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f67903d.setColorFilter(colorFilter);
        this.f67904e.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
