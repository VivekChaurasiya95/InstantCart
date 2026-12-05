package in.swiggy.dls.componentkit.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes8.dex */
public class RoundedFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f82270a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f82271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f82272d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f82273e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f82274f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Path f82275g;

    public /* synthetic */ RoundedFrameLayout(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    private final float[] getCorners() {
        float f2 = this.f82270a;
        float f3 = this.b;
        float f4 = this.f82272d;
        float f5 = this.f82271c;
        return new float[]{f2, f2, f3, f3, f4, f4, f5, f5};
    }

    public final void a(float f2, float f3, float f4, float f5) {
        this.f82270a = f2;
        this.b = f3;
        this.f82271c = f4;
        this.f82272d = f5;
        this.f82273e = !(f2 == b.DEFAULT_ASPECT_RATIO && f3 == b.DEFAULT_ASPECT_RATIO && f4 == b.DEFAULT_ASPECT_RATIO && f5 == b.DEFAULT_ASPECT_RATIO);
        this.f82274f = true;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        if (this.f82273e) {
            if (this.f82274f) {
                float[] corners = getCorners();
                float width = getWidth();
                float height = getHeight();
                Path path = new Path();
                path.addRoundRect(new RectF(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, width, height), corners, Path.Direction.CW);
                this.f82275g = path;
                this.f82274f = false;
            }
            Path path2 = this.f82275g;
            if (path2 != null) {
                canvas.clipPath(path2);
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.f82274f = true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoundedFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundedFrameLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        setWillNotDraw(false);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoundedFrameLayout(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
