package in.swiggy.dls.do_component_kit.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes8.dex */
public final class DashedLineView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f83277a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DashedLineView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        float f2 = getResources().getDisplayMetrics().density;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.5f * f2);
        paint.setColor(-12348036);
        float f3 = f2 * 2.5f;
        paint.setPathEffect(new DashPathEffect(new float[]{f3, f3}, b.DEFAULT_ASPECT_RATIO));
        this.f83277a = paint;
        setLayerType(1, null);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        float width = getWidth() / 2.0f;
        canvas.drawLine(width, b.DEFAULT_ASPECT_RATIO, width, getHeight(), this.f83277a);
    }

    public final void setLineColor(int i2) {
        Paint paint = this.f83277a;
        if (paint.getColor() != i2) {
            paint.setColor(i2);
            invalidate();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DashedLineView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DashedLineView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ DashedLineView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
