package in.swiggy.android.commonsui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
public final class PunchHoleFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32737a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f32738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f32739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Bitmap f32740e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PunchHoleFrameLayout(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        context.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, in.swiggy.android.commonsui.ui.p.PunchHoleFrameLayout, i2, i3);
        typedArrayObtainStyledAttributes.getClass();
        this.f32737a = typedArrayObtainStyledAttributes.getColor(in.swiggy.android.commonsui.ui.p.PunchHoleFrameLayout_phfl_background_color, context.getColor(in.swiggy.android.commonsui.ui.f.transparent_10));
        this.b = typedArrayObtainStyledAttributes.getInteger(in.swiggy.android.commonsui.ui.p.PunchHoleFrameLayout_phfl_alpha, 200);
        this.f32738c = typedArrayObtainStyledAttributes.getDimension(in.swiggy.android.commonsui.ui.p.PunchHoleFrameLayout_phfl_hole_radius, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.f32739d = typedArrayObtainStyledAttributes.getDimension(in.swiggy.android.commonsui.ui.p.PunchHoleFrameLayout_phfl_y_offset, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        super.dispatchDraw(canvas);
        if (getHeight() <= 0 || getWidth() <= 0) {
            return;
        }
        if (this.f32740e == null) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            this.f32740e = bitmapCreateBitmap;
            if (bitmapCreateBitmap != null) {
                Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                RectF rectF = new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, getWidth(), getHeight());
                Paint paint = new Paint(1);
                paint.setColor(this.f32737a);
                paint.setAlpha(this.b);
                canvas2.drawRect(rectF, paint);
                paint.setColor(0);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OUT));
                canvas2.drawCircle(getWidth() / 2, (getHeight() / 2) - this.f32739d, this.f32738c, paint);
            }
        }
        Bitmap bitmap = this.f32740e;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (Paint) null);
        }
    }

    @Override // android.view.View
    public final boolean isInEditMode() {
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        this.f32740e = null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PunchHoleFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PunchHoleFrameLayout(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, 0, 8, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PunchHoleFrameLayout(Context context) {
        this(context, null, 0, 0, 14, null);
        context.getClass();
    }

    public /* synthetic */ PunchHoleFrameLayout(Context context, AttributeSet attributeSet, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? 0 : i3);
    }
}
