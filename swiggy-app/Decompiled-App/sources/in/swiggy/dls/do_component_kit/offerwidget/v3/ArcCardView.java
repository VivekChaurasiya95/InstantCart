package in.swiggy.dls.do_component_kit.offerwidget.v3;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes8.dex */
public final class ArcCardView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f83119a;
    public final Paint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f83120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f83121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f83122e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f83123f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f83124g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f83125h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f83126i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArcCardView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.f83119a = new Path();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.b = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        this.f83120c = paint2;
        this.f83124g = 1;
        setWillNotDraw(false);
        setLayerType(1, null);
        setOutlineProvider(new com.google.android.material.chip.b(this, 4));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        int iSave = canvas.save();
        canvas.clipPath(this.f83119a);
        try {
            super.dispatchDraw(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    public final int getBorderColor() {
        return this.f83126i;
    }

    public final float getBorderWidth() {
        return this.f83125h;
    }

    public final float getCornerRadius() {
        return this.f83121d;
    }

    public final int getNotchPosition() {
        return this.f83124g;
    }

    public final float getNotchRadiusX() {
        return this.f83122e;
    }

    public final float getNotchRadiusY() {
        return this.f83123f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        float width = getWidth();
        float height = getHeight();
        Path path = this.f83119a;
        path.reset();
        float f2 = this.f83125h / 2.0f;
        RectF rectF = new RectF(f2, f2, width - f2, height - f2);
        float f3 = this.f83121d - f2;
        if (f3 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f3 = 0.0f;
        }
        Path path2 = new Path();
        float f4 = f3 * 0.4f;
        path2.moveTo(rectF.left, rectF.top + f3);
        float f5 = rectF.left;
        float f6 = rectF.top;
        path2.cubicTo(f5, f6 + f4, f5 + f4, f6, f5 + f3, f6);
        path2.lineTo(rectF.right - f3, rectF.top);
        float f7 = rectF.right;
        float f8 = rectF.top;
        path2.cubicTo(f7 - f4, f8, f7, f8 + f4, f7, f8 + f3);
        path2.lineTo(rectF.right, rectF.bottom - f3);
        float f9 = rectF.right;
        float f10 = rectF.bottom;
        path2.cubicTo(f9, f10 - f4, f9 - f4, f10, f9 - f3, f10);
        path2.lineTo(rectF.left + f3, rectF.bottom);
        float f11 = rectF.left;
        float f12 = rectF.bottom;
        path2.cubicTo(f11 + f4, f12, f11, f12 - f4, f11, f12 - f3);
        path2.lineTo(rectF.left, rectF.top + f3);
        path2.close();
        if (this.f83123f <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || this.f83122e <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            path.addPath(path2);
        } else {
            Path path3 = new Path();
            float f13 = width / 2.0f;
            float f14 = this.f83122e;
            float f15 = this.f83123f;
            int i2 = this.f83124g;
            if (i2 == 0) {
                float f16 = f15 - f14;
                path3.addOval(new RectF(f13 - f14, f16 - f14, f13 + f14, f16 + f14), Path.Direction.CW);
            } else if (i2 == 1) {
                float f17 = (height - f15) + f14;
                path3.addOval(new RectF(f13 - f14, f17 - f14, f13 + f14, f17 + f14), Path.Direction.CW);
            }
            path.op(path2, path3, Path.Op.DIFFERENCE);
        }
        canvas.drawPath(path, this.b);
        if (this.f83125h > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            canvas.drawPath(path, this.f83120c);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i2) {
        this.b.setColor(i2);
        invalidate();
    }

    public final void setBorderColor(int i2) {
        this.f83126i = i2;
        this.f83120c.setColor(i2);
        invalidate();
    }

    public final void setBorderWidth(float f2) {
        this.f83125h = f2;
        this.f83120c.setStrokeWidth(f2);
        invalidate();
    }

    public final void setCornerRadius(float f2) {
        this.f83121d = f2;
        invalidateOutline();
        invalidate();
    }

    public final void setNotchPosition(int i2) {
        this.f83124g = i2;
        invalidate();
    }

    public final void setNotchRadiusX(float f2) {
        this.f83122e = f2;
        invalidate();
    }

    public final void setNotchRadiusY(float f2) {
        this.f83123f = f2;
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ArcCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ArcCardView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ ArcCardView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
