package in.swiggy.dls.common_component_kit.view.dotIndicator.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends View implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f79890a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f79891c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f79892d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f79893e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f79894f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f79895g;

    public b(Context context) {
        super(context, null, 0);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.f79892d = paint;
        Paint paint2 = new Paint(1);
        paint2.setStrokeWidth(getResources().getDimensionPixelSize(in.swiggy.dls.common_component_kit.b.dls_ck_dimen_1dp) / 2.0f);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        this.f79893e = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(style);
        this.f79894f = paint3;
        Paint paint4 = new Paint(1);
        paint4.setStyle(style);
        this.f79895g = paint4;
        setLayerType(1, null);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f2;
        Paint paint;
        canvas.getClass();
        super.onDraw(canvas);
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
        float fMin = Math.min(width, height) / 2.0f;
        float f3 = width;
        float paddingLeft = (f3 / 2.0f) + getPaddingLeft();
        float f4 = height;
        float f5 = f4 / 2.0f;
        float paddingTop = getPaddingTop() + f5;
        Paint paint2 = this.f79893e;
        if (width <= height) {
            if (this.f79890a) {
                float f6 = 0.9f * fMin;
                if (this.b) {
                    f6 *= 0.75f;
                }
                canvas.drawCircle(paddingLeft, paddingTop, f6, paint2);
            }
            if (this.b) {
                fMin *= 0.625f;
            }
            canvas.drawCircle(paddingLeft, paddingTop, fMin, this.f79892d);
            return;
        }
        float paddingLeft2 = getPaddingLeft();
        float paddingTop2 = getPaddingTop();
        float f7 = paddingLeft2 + f3;
        float f8 = paddingTop2 + f4;
        canvas.drawRoundRect(paddingLeft2, paddingTop2, f7, f8, f5, f5, this.f79895g);
        float f9 = this.f79891c;
        if (f9 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            canvas.save();
            Path path = new Path();
            f2 = f7;
            paint = paint2;
            path.addRoundRect(paddingLeft2, paddingTop2, f2, f8, f5, f5, Path.Direction.CW);
            canvas.clipPath(path);
            canvas.drawRect(paddingLeft2, paddingTop2, (f3 * f9) + paddingLeft2, f8, this.f79894f);
            canvas.restore();
        } else {
            f2 = f7;
            paint = paint2;
        }
        if (this.f79890a) {
            Paint paint3 = new Paint(paint);
            paint3.setStyle(Paint.Style.STROKE);
            canvas.drawRoundRect(paddingLeft2, paddingTop2, f2, f8, f5, f5, paint3);
        }
    }

    public void setBackgroundAlpha(int i2) {
        this.f79892d.setAlpha(i2);
    }

    @Override // in.swiggy.dls.common_component_kit.view.dotIndicator.view.c
    public void setColor(int i2) {
        this.f79892d.setColor(i2);
        this.f79894f.setColor(i2);
    }

    @Override // in.swiggy.dls.common_component_kit.view.dotIndicator.view.c
    public void setDotShadow(Integer num) {
        this.f79893e.setShadowLayer(4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, num != null ? num.intValue() : 0);
        invalidate();
    }

    @Override // in.swiggy.dls.common_component_kit.view.dotIndicator.view.c
    public void setDrawShadow(Boolean bool) {
        this.b = bool != null ? bool.booleanValue() : false;
    }

    public final void setFillProgress(float f2) {
        this.f79891c = r.c(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        invalidate();
    }

    public final void setInactiveColor(int i2) {
        this.f79895g.setColor(i2);
        invalidate();
    }

    @Override // in.swiggy.dls.common_component_kit.view.dotIndicator.view.c
    public void setStrokeColor(Integer num) {
        if (num == null) {
            this.f79890a = false;
            return;
        }
        this.f79893e.setColor(num.intValue());
        this.f79890a = true;
    }
}
