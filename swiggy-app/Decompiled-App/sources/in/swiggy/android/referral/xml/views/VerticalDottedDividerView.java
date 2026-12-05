package in.swiggy.android.referral.xml.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import in.swiggy.android.dls.f;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
public final class VerticalDottedDividerView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f62715a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerticalDottedDividerView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        float f2 = getResources().getDisplayMetrics().density;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(2.0f * f2);
        paint.setStrokeCap(Paint.Cap.BUTT);
        float f3 = f2 * 4.0f;
        paint.setPathEffect(new DashPathEffect(new float[]{f3, f3}, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{f.colorBorderTertiary});
        typedArrayObtainStyledAttributes.getClass();
        try {
            int color = typedArrayObtainStyledAttributes.getColor(0, -7829368);
            typedArrayObtainStyledAttributes.recycle();
            paint.setColor(color);
            this.f62715a = paint;
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        float width = getWidth() / 2.0f;
        canvas.drawLine(width, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, width, getHeight(), this.f62715a);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VerticalDottedDividerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VerticalDottedDividerView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ VerticalDottedDividerView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
