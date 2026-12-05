package in.swiggy.android.instamart_widgets_kit.bindingadapters;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import kotlin.Pair;
import kotlin.collections.x;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f54992a;
    public final float[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f54993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f54994d = 98.32f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f54995e = new Paint(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RectF f54996f = new RectF();

    public h(int[] iArr, float[] fArr, float f2) {
        this.f54992a = iArr;
        this.b = fArr;
        this.f54993c = f2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        float f2 = this.f54993c;
        canvas.drawRoundRect(this.f54996f, f2, f2, this.f54995e);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        rect.getClass();
        super.onBoundsChange(rect);
        if (rect.isEmpty()) {
            return;
        }
        this.f54996f.set(rect);
        float fWidth = rect.width();
        float fHeight = rect.height();
        float f2 = rect.left;
        float f3 = rect.top;
        int[] iArr = this.f54992a;
        iArr.getClass();
        float[] fArr = this.b;
        fArr.getClass();
        double radians = Math.toRadians(this.f54994d);
        float fSin = (float) Math.sin(radians);
        float fCos = (float) Math.cos(radians);
        m mVar = new m(fWidth / 2.0f, fHeight / 2.0f, fSin, -fCos, Math.abs(fCos * fHeight) + Math.abs(fWidth * fSin));
        Float fL = x.L(fArr);
        float fFloatValue = fL != null ? fL.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        Float fJ = x.J(fArr);
        float fFloatValue2 = fJ != null ? fJ.floatValue() : 100.0f;
        float f4 = fFloatValue2 - fFloatValue;
        if (f4 < 1.0E-4f) {
            f4 = 1.0E-4f;
        }
        Pair pairA = mVar.a(fFloatValue);
        float fFloatValue3 = ((Number) pairA.f87263a).floatValue();
        float fFloatValue4 = ((Number) pairA.b).floatValue();
        Pair pairA2 = mVar.a(fFloatValue2);
        float fFloatValue5 = ((Number) pairA2.f87263a).floatValue();
        float fFloatValue6 = ((Number) pairA2.b).floatValue();
        int length = fArr.length;
        float[] fArr2 = new float[length];
        for (int i2 = 0; i2 < length; i2++) {
            fArr2[i2] = (fArr[i2] - fFloatValue) / f4;
        }
        this.f54995e.setShader(new LinearGradient(f2 + fFloatValue3, fFloatValue4 + f3, f2 + fFloatValue5, f3 + fFloatValue6, iArr, fArr2, Shader.TileMode.CLAMP));
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.f54995e.setAlpha(i2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f54995e.setColorFilter(colorFilter);
    }
}
