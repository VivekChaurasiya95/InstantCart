package in.swiggy.android.blpathways.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
public final class BlPathwaysIndicatorView extends View {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final float[] f30670k = {in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f30671a;
    public final Paint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f30672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RectF f30673d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f30674e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f30675f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f30676g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f30677h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f30678i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f30679j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlPathwaysIndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.f30671a = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        this.b = paint2;
        this.f30672c = new RectF();
        this.f30673d = new RectF();
        this.f30677h = 1.0f;
    }

    public final void a(float f2, float f3) {
        if (f3 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f3 = 0.0f;
        }
        if (this.f30678i == f2 && this.f30679j == f3) {
            return;
        }
        this.f30678i = f2;
        this.f30679j = f3;
        invalidate();
    }

    public final float getBarWidth$blpathways() {
        return this.f30679j;
    }

    public final int getIndicatorContentHeight$blpathways() {
        return this.f30675f;
    }

    public final float getStartX$blpathways() {
        return this.f30678i;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        if (this.f30679j <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || this.f30675f == 0 || getHeight() == 0 || Color.alpha(this.f30674e) == 0) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.android.blpathways.h.bl_pathways_indicator_height);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(in.swiggy.android.blpathways.h.bl_pathways_baseline_height);
        int i2 = this.f30675f;
        int height = getHeight();
        if (i2 > height) {
            i2 = height;
        }
        float height2 = getHeight() - dimensionPixelSize2;
        float f2 = dimensionPixelSize;
        float f3 = height2 - f2;
        float height3 = (getHeight() - i2) - dimensionPixelSize2;
        float f4 = this.f30678i;
        float f5 = this.f30679j + f4;
        if (f5 <= f4) {
            return;
        }
        canvas.save();
        canvas.clipRect(this.f30676g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, getWidth(), getHeight());
        RectF rectF = this.f30673d;
        rectF.set(f4, height3, f5, f3);
        if (!rectF.isEmpty()) {
            float fCenterX = rectF.centerX();
            float f6 = rectF.bottom;
            float fWidth = (rectF.width() / 2.0f) * 1.0f;
            float fHeight = rectF.height() * 1.0f;
            int iAlpha = Color.alpha(this.f30674e);
            Integer numValueOf = Integer.valueOf(iAlpha);
            if (iAlpha <= 0) {
                numValueOf = null;
            }
            int iIntValue = (int) ((numValueOf != null ? numValueOf.intValue() : 255) * (this.f30674e == Color.parseColor("#FF5200") ? 0.2f : 0.3f) * this.f30677h);
            RadialGradient radialGradient = new RadialGradient(fCenterX, f6, 1.0f, new int[]{Color.argb(iIntValue <= 255 ? iIntValue : 255, Color.red(this.f30674e), Color.green(this.f30674e), Color.blue(this.f30674e)), Color.argb(0, Color.red(this.f30674e), Color.green(this.f30674e), Color.blue(this.f30674e))}, f30670k, Shader.TileMode.CLAMP);
            Matrix matrix = new Matrix();
            matrix.setScale(fWidth, fHeight, fCenterX, f6);
            radialGradient.setLocalMatrix(matrix);
            Paint paint = this.b;
            paint.setShader(radialGradient);
            canvas.drawRect(rectF, paint);
        }
        RectF rectF2 = this.f30672c;
        rectF2.set(f4, f3, f5, height2);
        int i3 = this.f30674e;
        Paint paint2 = this.f30671a;
        paint2.setColor(i3);
        float f7 = f2 / 2.0f;
        canvas.drawRoundRect(rectF2, f7, f7, paint2);
        canvas.restore();
    }

    public final void setDrawingStartX(float f2) {
        if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f2 = 0.0f;
        }
        if (this.f30676g == f2) {
            return;
        }
        this.f30676g = f2;
        invalidate();
    }

    public final void setIndicatorColor(int i2) {
        if (this.f30674e == i2) {
            return;
        }
        this.f30674e = i2;
        this.b.setShader(null);
        invalidate();
    }

    public final void setIndicatorContentHeight(int i2) {
        if (i2 < 0) {
            i2 = 0;
        }
        if (this.f30675f == i2) {
            return;
        }
        this.f30675f = i2;
        invalidate();
    }

    public final void setVerticalOrientation(boolean z) {
        float f2 = z ? 0.7f : 1.0f;
        if (this.f30677h == f2) {
            return;
        }
        this.f30677h = f2;
        this.b.setShader(null);
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BlPathwaysIndicatorView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ BlPathwaysIndicatorView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
