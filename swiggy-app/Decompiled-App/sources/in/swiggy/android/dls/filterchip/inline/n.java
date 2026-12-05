package in.swiggy.android.dls.filterchip.inline;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes6.dex */
public final class n extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f45127a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f45128c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f45129d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f45130e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f45131f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RectF f45132g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RectF f45133h;

    public n(float f2, float f3, int[] iArr, Integer num, int[] iArr2, int i2) {
        num = (i2 & 16) != 0 ? null : num;
        iArr2 = (i2 & 32) != 0 ? null : iArr2;
        this.f45127a = f2;
        this.b = f3;
        this.f45128c = iArr;
        this.f45129d = iArr2;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        if (num != null) {
            paint.setColor(num.intValue());
        }
        paint.setShadowLayer(10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, Color.parseColor("#1F000000"));
        this.f45130e = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(f2);
        this.f45131f = paint2;
        this.f45132g = new RectF();
        this.f45133h = new RectF();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        Paint paint = this.f45130e;
        float f2 = this.b;
        int[] iArr = this.f45129d;
        RectF rectF = this.f45132g;
        if (iArr != null) {
            canvas.drawRoundRect(rectF, f2, f2, paint);
        } else {
            canvas.drawRoundRect(rectF, f2, f2, paint);
        }
        canvas.drawRoundRect(rectF, f2, f2, this.f45131f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        rect.getClass();
        super.onBoundsChange(rect);
        float f2 = this.f45127a;
        float f3 = f2 / 2.0f;
        float f4 = rect.left + f3;
        float f5 = rect.top + f3;
        float f6 = rect.right - f3;
        float f7 = rect.bottom - f3;
        RectF rectF = this.f45132g;
        rectF.set(f4, f5, f6, f7);
        float f8 = rect.left + f2;
        float f9 = rect.top + f2;
        float f10 = rect.right - f2;
        float f11 = rect.bottom - f2;
        RectF rectF2 = this.f45133h;
        rectF2.set(f8, f9, f10, f11);
        double radians = Math.toRadians(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        float f12 = fWidth / 2.0f;
        float fCenterX = rectF.centerX() - (((float) Math.cos(radians)) * f12);
        float f13 = fHeight / 2.0f;
        float fCenterY = rectF.centerY() - (((float) Math.sin(radians)) * f13);
        float fCos = (f12 * ((float) Math.cos(radians))) + rectF.centerX();
        float fSin = (f13 * ((float) Math.sin(radians))) + rectF.centerY();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.f45131f.setShader(new LinearGradient(fCenterX, fCenterY, fCos, fSin, this.f45128c, (float[]) null, tileMode));
        int[] iArr = this.f45129d;
        if (iArr != null) {
            float fWidth2 = rectF2.width() / 2.0f;
            this.f45130e.setShader(new LinearGradient(rectF2.centerX() - (((float) Math.cos(radians)) * fWidth2), rectF2.centerY() - (((float) Math.sin(radians)) * fWidth2), (((float) Math.cos(radians)) * fWidth2) + rectF2.centerX(), (fWidth2 * ((float) Math.sin(radians))) + rectF2.centerY(), iArr, (float[]) null, tileMode));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.f45130e.setAlpha(i2);
        this.f45131f.setAlpha(i2);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f45130e.setColorFilter(colorFilter);
        this.f45131f.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
