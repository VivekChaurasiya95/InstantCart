package in.swiggy.dls.common_component_kit.view.dotIndicator.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends View implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f79887a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f79888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f79889d;

    public a(Context context) {
        super(context, null, 0);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.f79888c = paint;
        Paint paint2 = new Paint(1);
        paint2.setStrokeWidth(getResources().getDimensionPixelSize(in.swiggy.dls.common_component_kit.b.dls_ck_dimen_1dp) / 2.0f);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        this.f79889d = paint2;
        setLayerType(1, null);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
        float fMin = Math.min(width, height) / 2.0f;
        float paddingLeft = (width / 2.0f) + getPaddingLeft();
        float paddingTop = (height / 2.0f) + getPaddingTop();
        if (this.f79887a) {
            float f2 = 0.9f * fMin;
            if (this.b) {
                f2 *= 0.75f;
            }
            canvas.drawCircle(paddingLeft, paddingTop, f2, this.f79889d);
        }
        if (this.b) {
            fMin *= 0.625f;
        }
        canvas.drawCircle(paddingLeft, paddingTop, fMin, this.f79888c);
    }

    public void setBackgroundAlpha(int i2) {
        this.f79888c.setAlpha(i2);
    }

    @Override // in.swiggy.dls.common_component_kit.view.dotIndicator.view.c
    public void setColor(int i2) {
        this.f79888c.setColor(i2);
    }

    @Override // in.swiggy.dls.common_component_kit.view.dotIndicator.view.c
    public void setDotShadow(Integer num) {
        this.f79889d.setShadowLayer(4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, num != null ? num.intValue() : 0);
        invalidate();
    }

    @Override // in.swiggy.dls.common_component_kit.view.dotIndicator.view.c
    public void setDrawShadow(Boolean bool) {
        this.b = bool != null ? bool.booleanValue() : false;
    }

    @Override // in.swiggy.dls.common_component_kit.view.dotIndicator.view.c
    public void setStrokeColor(Integer num) {
        if (num == null) {
            this.f79887a = false;
            return;
        }
        this.f79889d.setColor(num.intValue());
        this.f79887a = true;
    }
}
