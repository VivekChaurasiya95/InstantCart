package in.swiggy.android.docamerapaybill.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import in.swiggy.android.dls.f;
import in.swiggy.android.docamerapaybill.b;
import in.swiggy.android.feature.logout.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class MaskView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f45402a;
    public final Paint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f45403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f45404d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f45405e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f45406f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f45407g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f45408h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f45409i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaskView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        Paint paint = new Paint(1);
        paint.setColor(a.g0(context, f.colorBackgroundOverlayDark));
        this.f45402a = paint;
        Paint paint2 = new Paint(1);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.b = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(getResources().getDisplayMetrics().density * 1.0f);
        paint3.setColor(a.g0(context, f.colorBorderSecondary));
        this.f45403c = paint3;
        this.f45405e = a.g0(context, f.canvasSecondary);
        this.f45406f = getResources().getDimensionPixelSize(b.dineout_camera_mask_hole_size);
        this.f45407g = getResources().getDimension(b.dineout_camera_mask_hole_radius);
        this.f45408h = 0.312f;
        setLayerType(1, null);
        this.f45409i = new RectF();
    }

    @NotNull
    public final RectF getBoxRect() {
        return this.f45409i;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        if (!this.f45404d) {
            canvas.drawColor(this.f45405e);
        }
        canvas.drawRect(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, getWidth(), getHeight(), this.f45402a);
        int width = getWidth();
        int i2 = this.f45406f;
        float f2 = (width - i2) * 0.5f;
        float height = (getHeight() - i2) * this.f45408h;
        RectF rectF = this.f45409i;
        rectF.set(f2, height, i2 + f2, i2 + height);
        boolean z = this.f45404d;
        Paint paint = this.b;
        float f3 = this.f45407g;
        if (z) {
            canvas.drawRoundRect(rectF, f3, f3, paint);
        } else {
            canvas.drawRoundRect(rectF, f3, f3, paint);
            canvas.drawRoundRect(rectF, f3, f3, this.f45403c);
        }
    }

    public final void setBackgroundTransparent(boolean z) {
        this.f45404d = z;
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MaskView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MaskView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ MaskView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
