package in.swiggy.android.instamart_widgets.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import in.swiggy.android.instamart_widgets.i;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
public final class PerforationDividerView extends View {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f54947e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f54948a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f54949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f54950d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerforationDividerView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        float f2 = context.getResources().getDisplayMetrics().density;
        this.f54948a = -1;
        float f3 = 8.0f * f2;
        this.b = f3;
        float f4 = f2 * 4.0f;
        this.f54949c = f4;
        Paint paint = new Paint(1);
        paint.setColor(-1);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        this.f54950d = paint;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.PerforationDividerView);
            typedArrayObtainStyledAttributes.getClass();
            setDashWidth(typedArrayObtainStyledAttributes.getDimension(i.PerforationDividerView_dashWidth, f3));
            setDashGap(typedArrayObtainStyledAttributes.getDimension(i.PerforationDividerView_dashGap, f4));
            typedArrayObtainStyledAttributes.recycle();
        }
        a();
    }

    public final void a() {
        this.f54950d.setPathEffect(new DashPathEffect(new float[]{this.b, this.f54949c}, b.DEFAULT_ASPECT_RATIO));
        invalidate();
    }

    public final int getBarColor() {
        return this.f54948a;
    }

    public final float getDashGap() {
        return this.f54949c;
    }

    public final float getDashWidth() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        float height = getHeight() / 2.0f;
        canvas.drawLine(b.DEFAULT_ASPECT_RATIO, height, getWidth(), height, this.f54950d);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.f54950d.setStrokeWidth(i3);
        a();
    }

    public final void setBarColor(int i2) {
        this.f54948a = i2;
        this.f54950d.setColor(i2);
        invalidate();
    }

    public final void setDashGap(float f2) {
        this.f54949c = f2;
        a();
    }

    public final void setDashWidth(float f2) {
        this.b = f2;
        a();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PerforationDividerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PerforationDividerView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ PerforationDividerView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
